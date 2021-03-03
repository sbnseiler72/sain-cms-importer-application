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

package ir.sain.cmsimporter.service.persistence;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import ir.sain.cmsimporter.exception.NoSuchConvertSettingException;
import ir.sain.cmsimporter.model.ConvertSetting;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the convert setting service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see ConvertSettingUtil
 * @generated
 */
@ProviderType
public interface ConvertSettingPersistence
	extends BasePersistence<ConvertSetting> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link ConvertSettingUtil} to access the convert setting persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the convert settings where type = &#63;.
	 *
	 * @param type the type
	 * @return the matching convert settings
	 */
	public java.util.List<ConvertSetting> findByType(String type);

	/**
	 * Returns a range of all the convert settings where type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param type the type
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @return the range of matching convert settings
	 */
	public java.util.List<ConvertSetting> findByType(
		String type, int start, int end);

	/**
	 * Returns an ordered range of all the convert settings where type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param type the type
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching convert settings
	 */
	public java.util.List<ConvertSetting> findByType(
		String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
			orderByComparator);

	/**
	 * Returns an ordered range of all the convert settings where type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param type the type
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching convert settings
	 */
	public java.util.List<ConvertSetting> findByType(
		String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching convert setting
	 * @throws NoSuchConvertSettingException if a matching convert setting could not be found
	 */
	public ConvertSetting findByType_First(
			String type,
			com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
				orderByComparator)
		throws NoSuchConvertSettingException;

	/**
	 * Returns the first convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching convert setting, or <code>null</code> if a matching convert setting could not be found
	 */
	public ConvertSetting fetchByType_First(
		String type,
		com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
			orderByComparator);

	/**
	 * Returns the last convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching convert setting
	 * @throws NoSuchConvertSettingException if a matching convert setting could not be found
	 */
	public ConvertSetting findByType_Last(
			String type,
			com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
				orderByComparator)
		throws NoSuchConvertSettingException;

	/**
	 * Returns the last convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching convert setting, or <code>null</code> if a matching convert setting could not be found
	 */
	public ConvertSetting fetchByType_Last(
		String type,
		com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
			orderByComparator);

	/**
	 * Returns the convert settings before and after the current convert setting in the ordered set where type = &#63;.
	 *
	 * @param convertSettingId the primary key of the current convert setting
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next convert setting
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	public ConvertSetting[] findByType_PrevAndNext(
			long convertSettingId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
				orderByComparator)
		throws NoSuchConvertSettingException;

	/**
	 * Removes all the convert settings where type = &#63; from the database.
	 *
	 * @param type the type
	 */
	public void removeByType(String type);

	/**
	 * Returns the number of convert settings where type = &#63;.
	 *
	 * @param type the type
	 * @return the number of matching convert settings
	 */
	public int countByType(String type);

	/**
	 * Caches the convert setting in the entity cache if it is enabled.
	 *
	 * @param convertSetting the convert setting
	 */
	public void cacheResult(ConvertSetting convertSetting);

	/**
	 * Caches the convert settings in the entity cache if it is enabled.
	 *
	 * @param convertSettings the convert settings
	 */
	public void cacheResult(java.util.List<ConvertSetting> convertSettings);

	/**
	 * Creates a new convert setting with the primary key. Does not add the convert setting to the database.
	 *
	 * @param convertSettingId the primary key for the new convert setting
	 * @return the new convert setting
	 */
	public ConvertSetting create(long convertSettingId);

	/**
	 * Removes the convert setting with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting that was removed
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	public ConvertSetting remove(long convertSettingId)
		throws NoSuchConvertSettingException;

	public ConvertSetting updateImpl(ConvertSetting convertSetting);

	/**
	 * Returns the convert setting with the primary key or throws a <code>NoSuchConvertSettingException</code> if it could not be found.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	public ConvertSetting findByPrimaryKey(long convertSettingId)
		throws NoSuchConvertSettingException;

	/**
	 * Returns the convert setting with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting, or <code>null</code> if a convert setting with the primary key could not be found
	 */
	public ConvertSetting fetchByPrimaryKey(long convertSettingId);

	/**
	 * Returns all the convert settings.
	 *
	 * @return the convert settings
	 */
	public java.util.List<ConvertSetting> findAll();

	/**
	 * Returns a range of all the convert settings.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @return the range of convert settings
	 */
	public java.util.List<ConvertSetting> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the convert settings.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of convert settings
	 */
	public java.util.List<ConvertSetting> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
			orderByComparator);

	/**
	 * Returns an ordered range of all the convert settings.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of convert settings
	 */
	public java.util.List<ConvertSetting> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<ConvertSetting>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the convert settings from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of convert settings.
	 *
	 * @return the number of convert settings
	 */
	public int countAll();

}