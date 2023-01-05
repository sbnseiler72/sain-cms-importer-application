/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.service.DLFileEntryLocalService;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleLocalService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.OrganizationLocalService;
import com.liferay.portal.kernel.util.HttpUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;

import java.io.StringReader;

import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import net.htmlparser.jericho.Attribute;
import net.htmlparser.jericho.Attributes;
import net.htmlparser.jericho.HTMLElementName;
import net.htmlparser.jericho.Source;
import net.htmlparser.jericho.StartTag;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import org.xml.sax.InputSource;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMS_IMPORTER_RECOVERY,
		"mvc.command.name=brokenLink"
	},
	service = MVCActionCommand.class
)
public class CalculateJournalBrokenLinkMVCActionCommand
	extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		long groupId = ParamUtil.getLong(actionRequest, "groupId");

		int totalJournals;

		if (groupId == 987654321) {
			totalJournals =
				_journalArticleLocalService.getJournalArticlesCount();
		}
		else {
			totalJournals = _journalArticleLocalService.getArticlesCount(
				groupId);
		}

		_log.info("totalJournals = " + totalJournals);

		int journalCount = 0;

		int step = 100;

		int totalTags = 0;

		int invalidImgTagCount = 0;

		int invalidATagCount = 0;

		int nullImgTagCount = 0;

		int notFoundFile = 0;

		for (int s = 0; s <= totalJournals; s += step) {
			List<JournalArticle> journalArticles;

			if (groupId == 987654321) {
				journalArticles =
					_journalArticleLocalService.getJournalArticles(s, s + step);
			}
			else {
				journalArticles = _journalArticleLocalService.getArticles(
					groupId, s, s + step);
			}

			for (JournalArticle journalArticle : journalArticles) {
				JournalArticle journalArticleVersion =
					_journalArticleLocalService.getLatestArticle(
						journalArticle.getResourcePrimKey());

				if (journalArticleVersion.getId() != journalArticle.getId()) {
					continue;
				}

				journalCount++;

				try {
					DocumentBuilderFactory instance =
						DocumentBuilderFactory.newInstance();

					DocumentBuilder documentBuilder =
						instance.newDocumentBuilder();

					Document doc = documentBuilder.parse(
						new InputSource(
							new StringReader(journalArticle.getContent())));

					NodeList nodeList = doc.getElementsByTagName(
						"dynamic-element");

					for (int j = 0; j < nodeList.getLength(); j++) {
						Element e1 = (Element)nodeList.item(j);

						CharSequence charSequence = e1.getTextContent();

						Source source = new Source(charSequence);

						List<net.htmlparser.jericho.Element> elements =
							source.getAllElements();

						for (net.htmlparser.jericho.Element element :
								elements) {

							String name = element.getName();

							if (name.equals(HTMLElementName.IMG)) {
								totalTags++;

								StartTag startTag = element.getStartTag();

								Attributes attributes =
									startTag.getAttributes();

								Attribute srcAttribute = attributes.get("src");

								String src = srcAttribute.getValue();

								src = src.trim();

								if (!src.startsWith("/documents/") &&
									!src.startsWith("http") &&
									!src.startsWith("null")) {

									invalidImgTagCount++;
								}

								if (src.startsWith("/documents/")) {
									String[] slot = src.split("/");

									long folderId = Long.parseLong(slot[3]);

									String fileName = HttpUtil.decodeURL(
										slot[4]);

									DLFileEntry fileEntry =
										_dlFileEntryLocalService.fetchFileEntry(
											journalArticle.getGroupId(),
											folderId, fileName);

									if (fileEntry == null) {
										_log.info("SRC not found = " + src);

										notFoundFile++;
									}
								}

								if (src.startsWith("null")) {
									nullImgTagCount++;
								}
							}
							else {
								String elementName = element.getName();

								if (elementName.equals(HTMLElementName.A)) {
									totalTags++;

									StartTag startTag = element.getStartTag();

									Attributes attributes =
										startTag.getAttributes();

									Attribute hrefAttribute = attributes.get(
										"href");

									String href = hrefAttribute.getValue();

									href = href.trim();

									if (!href.startsWith("/documents/") &&
										!href.startsWith("http")) {

										invalidATagCount++;
									}

									if (href.startsWith("/documents/")) {
										String[] slot = href.split("/");

										long folderId = Long.parseLong(slot[3]);

										String fileName = HttpUtil.decodeURL(
											slot[4]);

										DLFileEntry fileEntry =
											_dlFileEntryLocalService.
												fetchFileEntry(
													journalArticle.getGroupId(),
													folderId, fileName);

										if (fileEntry == null) {
											_log.info(
												"Not found link = " + href);

											notFoundFile++;
										}
									}
								}
							}
						}
					}
				}
				catch (Exception exception) {
					exception.printStackTrace();
				}
			}
		}

		_log.info("journalCount = " + journalCount);

		_log.info("totalTags = " + totalTags);

		_log.info("invalidATagCount = " + invalidATagCount);

		_log.info("invalidImgTagCount = " + invalidImgTagCount);

		_log.info("nullImgTagCount = " + nullImgTagCount);

		_log.info("notFoundFile = " + notFoundFile);
	}

	private static final Log _log = LogFactoryUtil.getLog(
		CalculateJournalBrokenLinkMVCActionCommand.class);

	@Reference
	private DLFileEntryLocalService _dlFileEntryLocalService;

	@Reference
	private GroupLocalService _groupLocalService;

	@Reference
	private JournalArticleLocalService _journalArticleLocalService;

	@Reference
	private OrganizationLocalService _organizationLocalService;

}