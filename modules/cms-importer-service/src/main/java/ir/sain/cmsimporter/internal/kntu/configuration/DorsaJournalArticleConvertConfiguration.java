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

package ir.sain.cmsimporter.internal.kntu.configuration;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;
import aQute.bnd.annotation.metatype.Meta;
import org.osgi.service.component.annotations.ConfigurationPolicy;

/**
 * @author Alessio Antonio Rendina
 */
@ExtendedObjectClassDefinition(
	category = "cms-importer",
	scope = ExtendedObjectClassDefinition.Scope.COMPANY
)
@Meta.OCD(
	id = "ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration",
	localization = "content/Language",
	name = "dorsa-journal-article-configuration-name"
)
public interface DorsaJournalArticleConvertConfiguration {

	@Meta.AD(name = "news-structure-id", required = false, deflt = "0")
	public long newsStructureId();

	@Meta.AD(name = "news-template-id", required = false, deflt = "0")
	public long newsTemplateId();

    @Meta.AD(name = "dorsa-news-structure-id", required = false, deflt = "0")
    public long dorsaNewsStructureId();

    @Meta.AD(name = "dorsa-news-template-id", required = false, deflt = "0")
    public long dorsaNewsTemplateId();

	@Meta.AD(name = "dorsa-data-path", required = false, deflt = "")
	public String dorsaDataPath();

	@Meta.AD(name = "dorsa-user-profile-path", required = false, deflt = "")
	public String dorsaUserProfilePath();
}
