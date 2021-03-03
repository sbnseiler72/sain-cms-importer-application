package ir.sain.cmsimporter.setting.portlet;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;

import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.setting.context.SettingDisplayContext;
import org.osgi.service.component.annotations.Component;

import java.io.IOException;

/**
 * @author ParsFarhangAfzar
 */
@Component(
	immediate = true,
	property = {
			"com.liferay.portlet.display-category=category.sample",
			"com.liferay.portlet.header-portlet-css=/css/main.css",
			"com.liferay.portlet.preferences-owned-by-group=true",
			"com.liferay.portlet.instanceable=false",
			"javax.portlet.display-name=CmsImporterSetting",
			"javax.portlet.init-param.template-path=/",
			"javax.portlet.init-param.view-template=/view.jsp",
			"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
			"javax.portlet.resource-bundle=content.Language",
			"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class CmsImporterSettingPortlet extends MVCPortlet {
	@Override
	public void render(
			RenderRequest renderRequest, RenderResponse renderResponse)
			throws IOException, PortletException {

		ThemeDisplay themeDisplay = (ThemeDisplay)renderRequest.getAttribute(
				WebKeys.THEME_DISPLAY);

		System.out.println("themeDisplay.getScopeGroupId() = " + themeDisplay.getScopeGroupId());

		try {
			ServiceContext serviceContext = ServiceContextFactory.getInstance(
					JournalMap.class.getName(), renderRequest);

			System.out.println("serviceContext.getScopeGroupId() = " + serviceContext.getScopeGroupId());
		} catch (PortalException e) {
			e.printStackTrace();
		}


		SettingDisplayContext settingDisplayContext = new SettingDisplayContext(renderResponse, renderRequest, "current-database");
		renderRequest.setAttribute("currentPage", "/setting/currentDatabase.jsp");
		renderRequest.setAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT, settingDisplayContext);

		super.render(renderRequest, renderResponse);
	}

	@Override
	public void doView(
			RenderRequest renderRequest, RenderResponse renderResponse)
			throws IOException, PortletException {

		System.out.println("HERE View");
		super.doView(renderRequest, renderResponse);
	}
}
