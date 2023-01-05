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

import com.liferay.document.library.kernel.util.DLUtil;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleService;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;

import java.net.URLDecoder;

import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import net.htmlparser.jericho.Attribute;
import net.htmlparser.jericho.Attributes;
import net.htmlparser.jericho.Element;
import net.htmlparser.jericho.HTMLElementName;
import net.htmlparser.jericho.OutputDocument;
import net.htmlparser.jericho.Source;
import net.htmlparser.jericho.StartTag;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
		"mvc.command.name=rewriteWebPart"
	},
	service = MVCActionCommand.class
)
public class EditRewriteWebPartMVCActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		long organizationMapId = ParamUtil.getLong(
			actionRequest, "organizationMapId");

		OrganizationMap organizationMap =
			_organizationMapLocalService.getOrganizationMap(organizationMapId);

		List<JournalArticle> journalArticleList =
			_journalArticleService.getLatestArticles(
				organizationMap.getDesGroupId(), 0, -1, -1, null);

		for (JournalArticle journalArticle : journalArticleList) {
			_replaceOldLinks(journalArticle.getContent());
		}
	}

	private String _getLiferayFileLink(String src) throws PortalException {
		src = URLDecoder.decode(src);

		if (src.startsWith("http://") || src.startsWith("https://")) {
			return null;
		}

		DocumentMap documentMap =
			_documentMapLocalService.getDocumentMapBySrcUrl(src);

		if (documentMap == null) {
			System.err.println("not found file link");

			return null;
		}

		long fileEntryId = documentMap.getDesFileEntryId();

		FileEntry fileEntry = _documentMapLocalService.getFileEntry(
			fileEntryId);

		return DLUtil.getDownloadURL(
			fileEntry, fileEntry.getLatestFileVersion(), null, StringPool.BLANK,
			false, false);
	}

	private String _replaceOldLinks(String xml) {
		CharSequence charSequence = xml;

		if (charSequence == null) {
			return null;
		}

		Source source = new Source(charSequence);

		OutputDocument outputDocument = new OutputDocument(source);
		List<Element> elements = source.getAllElements();

		try {
			System.out.println("elements.size() = " + elements.size());

			for (Element element : elements) {
				String name = element.getName();

				if (name.equals(HTMLElementName.IMG)) {
					StartTag startTag = element.getStartTag();

					Attributes attributes = startTag.getAttributes();

					Attribute srcAttribute = attributes.get("src");

					String src = srcAttribute.getValue();

					String desUrl = _getLiferayFileLink(src);

					StringBuilder builder = new StringBuilder();

					builder.append(
						"<img"
					).append(
						" "
					).append(
						"src=\""
					).append(
						desUrl
					).append(
						"\""
					);

					for (Attribute attribute : attributes) {
						String attributeName = attribute.getName();

						if (attributeName.equals("src")) {
							continue;
						}

						builder.append(" ");
						builder.append(attribute);
					}

					builder.append("/>");

					outputDocument.replace(startTag, builder);
				}
				else {
					String elementName = element.getName();

					if (elementName.equals(HTMLElementName.A)) {
						StartTag startTag = element.getStartTag();

						Attributes attributes = startTag.getAttributes();

						Attribute srcAttribute = attributes.get("href");

						if ((srcAttribute != null) &&
							(srcAttribute.getValue() != null)) {

							String src = srcAttribute.getValue();

							String desUrl = _getLiferayFileLink(src);

							if (Validator.isNull(desUrl)) {
								continue;
							}

							StringBuilder builder = new StringBuilder();

							builder.append(
								"<a"
							).append(
								" "
							).append(
								"href=\""
							).append(
								desUrl
							).append(
								"\""
							);

							for (Attribute attribute : attributes) {
								String attributeName = attribute.getName();

								if (attributeName.equals("href")) {
									continue;
								}

								builder.append(" ");
								builder.append(attribute);
							}

							builder.append("/>");

							outputDocument.replace(startTag, builder);
						}
						else {
							System.out.println("Invalide A tag!!!!!");
						}
					}
				}
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}

		return outputDocument.toString();
	}

	@Reference
	private DocumentMapLocalService _documentMapLocalService;

	@Reference
	private JournalArticleService _journalArticleService;

	@Reference
	private OrganizationMapLocalService _organizationMapLocalService;

}