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

package ir.sain.cmsimporter.source;

/**
 * @author Nader Jafari
 */
public interface SourceOrganization {

	public String getDestLanguageId();

	public String getDomain();

	public String getGroupId();

	public String getLanguageId();

	public String getName();

	public String getOrganizationId();

	public String getURL();

	public void setDestLanguageId(String destLanguageId);

	public void setDomain(String domain);

	public void setGroupId(String groupId);

	public void setLanguageId(String languageId);

	public void setName(String name);

	public void setOrganizationId(String organizationId);

	public void setURL(String url);

}