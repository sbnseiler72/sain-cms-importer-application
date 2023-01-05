<%--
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
--%>

<%@ include file="/init.jsp" %>

<%
ConvertSetting cmsTypeSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.CMS_SETTING);

SettingDisplayContext settingDisplayContext = (SettingDisplayContext)request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);

String[] cmsTypes = settingDisplayContext.getAllCMSTypes();

String cmsTypeSelected = ConvertSettingLocalServiceUtil.getSetting(ConvertSettingConstants.CMS_SETTING, ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);
%>

<portlet:actionURL name="editMainSetting" var="editMainSettingURL" />

<aui:form action="<%= editMainSettingURL %>" cssClass="container-fluid-1280" name="fm">
	<aui:input
		name="<%= Constants.CMD %>"
		type="hidden"
		value="<%= (cmsTypeSelected == null) ? Constants.ADD : Constants.UPDATE %>"
	/>

	<aui:input
		name="cmsTypeSettingId"
		type="hidden"
		value="<%= (cmsTypeSetting == null) ? 0 : cmsTypeSetting.getConvertSettingId() %>"
	/>

	<liferay-ui:error key="completeTheRequiredFields" message="complete-the-required-fields" />

	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="cms-type-setting">
			<aui:row>
				<aui:col width="50">
					<aui:col width="50">
						<aui:select label="cms-type" name="<%= ConvertSettingConstants.CMS_TYPE %>">

							<%
							for (int i = 0; i < cmsTypes.length; i++) {
								String cmsType = cmsTypes[i];
							%>

							<aui:option
								value="<%= cmsType %>"
										selected="<%= cmsType.equals(cmsTypeSelected) %>"><liferay-ui:message
									key="<%= cmsType %>"/></aui:option
							>

							<%
							}
							%>

						</aui:select>
					</aui:col>
				</aui:col>
			</aui:row>
		</aui:fieldset>
	</aui:fieldset-group>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
		<aui:button type="cancel" />
	</aui:button-row>
</aui:form>