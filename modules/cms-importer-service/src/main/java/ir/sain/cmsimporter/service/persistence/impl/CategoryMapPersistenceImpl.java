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

package ir.sain.cmsimporter.service.persistence.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;

import ir.sain.cmsimporter.exception.NoSuchCategoryMapException;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.impl.CategoryMapImpl;
import ir.sain.cmsimporter.model.impl.CategoryMapModelImpl;
import ir.sain.cmsimporter.service.persistence.CategoryMapPersistence;
import ir.sain.cmsimporter.service.persistence.impl.constants.CIPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the category map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = CategoryMapPersistence.class)
public class CategoryMapPersistenceImpl
	extends BasePersistenceImpl<CategoryMap> implements CategoryMapPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>CategoryMapUtil</code> to access the category map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		CategoryMapImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindBySG_STP_V_T;
	private FinderPath _finderPathWithoutPaginationFindBySG_STP_V_T;
	private FinderPath _finderPathCountBySG_STP_V_T;

	/**
	 * Returns all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title) {

		return findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, QueryUtil.ALL_POS,
			QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end) {

		return findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, start, end, null);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end, OrderByComparator<CategoryMap> orderByComparator) {

		return findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, start, end,
			orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end, OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");
		title = Objects.toString(title, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_STP_V_T;
				finderArgs = new Object[] {
					srcGroupId, srcTpID, vocabulary, title
				};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_STP_V_T;
			finderArgs = new Object[] {
				srcGroupId, srcTpID, vocabulary, title, start, end,
				orderByComparator
			};
		}

		List<CategoryMap> list = null;

		if (useFinderCache) {
			list = (List<CategoryMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (CategoryMap categoryMap : list) {
					if (!srcGroupId.equals(categoryMap.getSrcGroupId()) ||
						(srcTpID != categoryMap.getSrcTpID()) ||
						!vocabulary.equals(categoryMap.getVocabulary()) ||
						!title.equals(categoryMap.getTitle())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					6 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(6);
			}

			sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCTPID_2);

			boolean bindVocabulary = false;

			if (vocabulary.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_T_VOCABULARY_3);
			}
			else {
				bindVocabulary = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_T_VOCABULARY_2);
			}

			boolean bindTitle = false;

			if (title.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_T_TITLE_3);
			}
			else {
				bindTitle = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_T_TITLE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(srcTpID);

				if (bindVocabulary) {
					queryPos.add(vocabulary);
				}

				if (bindTitle) {
					queryPos.add(title);
				}

				list = (List<CategoryMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySG_STP_V_T_First(
			String srcGroupId, long srcTpID, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySG_STP_V_T_First(
			srcGroupId, srcTpID, vocabulary, title, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(10);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcTpID=");
		sb.append(srcTpID);

		sb.append(", vocabulary=");
		sb.append(vocabulary);

		sb.append(", title=");
		sb.append(title);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySG_STP_V_T_First(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		List<CategoryMap> list = findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySG_STP_V_T_Last(
			String srcGroupId, long srcTpID, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySG_STP_V_T_Last(
			srcGroupId, srcTpID, vocabulary, title, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(10);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcTpID=");
		sb.append(srcTpID);

		sb.append(", vocabulary=");
		sb.append(vocabulary);

		sb.append(", title=");
		sb.append(title);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySG_STP_V_T_Last(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		int count = countBySG_STP_V_T(srcGroupId, srcTpID, vocabulary, title);

		if (count == 0) {
			return null;
		}

		List<CategoryMap> list = findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, count - 1, count,
			orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap[] findBySG_STP_V_T_PrevAndNext(
			long categoryMapId, String srcGroupId, long srcTpID,
			String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");
		title = Objects.toString(title, "");

		CategoryMap categoryMap = findByPrimaryKey(categoryMapId);

		Session session = null;

		try {
			session = openSession();

			CategoryMap[] array = new CategoryMapImpl[3];

			array[0] = getBySG_STP_V_T_PrevAndNext(
				session, categoryMap, srcGroupId, srcTpID, vocabulary, title,
				orderByComparator, true);

			array[1] = categoryMap;

			array[2] = getBySG_STP_V_T_PrevAndNext(
				session, categoryMap, srcGroupId, srcTpID, vocabulary, title,
				orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected CategoryMap getBySG_STP_V_T_PrevAndNext(
		Session session, CategoryMap categoryMap, String srcGroupId,
		long srcTpID, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				7 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(6);
		}

		sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_2);
		}

		sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCTPID_2);

		boolean bindVocabulary = false;

		if (vocabulary.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_STP_V_T_VOCABULARY_3);
		}
		else {
			bindVocabulary = true;

			sb.append(_FINDER_COLUMN_SG_STP_V_T_VOCABULARY_2);
		}

		boolean bindTitle = false;

		if (title.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_STP_V_T_TITLE_3);
		}
		else {
			bindTitle = true;

			sb.append(_FINDER_COLUMN_SG_STP_V_T_TITLE_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		queryPos.add(srcTpID);

		if (bindVocabulary) {
			queryPos.add(vocabulary);
		}

		if (bindTitle) {
			queryPos.add(title);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(categoryMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<CategoryMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 */
	@Override
	public void removeBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title) {

		for (CategoryMap categoryMap :
				findBySG_STP_V_T(
					srcGroupId, srcTpID, vocabulary, title, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(categoryMap);
		}
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the number of matching category maps
	 */
	@Override
	public int countBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title) {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");
		title = Objects.toString(title, "");

		FinderPath finderPath = _finderPathCountBySG_STP_V_T;

		Object[] finderArgs = new Object[] {
			srcGroupId, srcTpID, vocabulary, title
		};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(5);

			sb.append(_SQL_COUNT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_STP_V_T_SRCTPID_2);

			boolean bindVocabulary = false;

			if (vocabulary.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_T_VOCABULARY_3);
			}
			else {
				bindVocabulary = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_T_VOCABULARY_2);
			}

			boolean bindTitle = false;

			if (title.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_T_TITLE_3);
			}
			else {
				bindTitle = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_T_TITLE_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(srcTpID);

				if (bindVocabulary) {
					queryPos.add(vocabulary);
				}

				if (bindTitle) {
					queryPos.add(title);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_2 =
		"categoryMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_T_SRCGROUPID_3 =
		"(categoryMap.srcGroupId IS NULL OR categoryMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_T_SRCTPID_2 =
		"categoryMap.srcTpID = ? AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_T_VOCABULARY_2 =
		"categoryMap.vocabulary = ? AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_T_VOCABULARY_3 =
		"(categoryMap.vocabulary IS NULL OR categoryMap.vocabulary = '') AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_T_TITLE_2 =
		"categoryMap.title = ?";

	private static final String _FINDER_COLUMN_SG_STP_V_T_TITLE_3 =
		"(categoryMap.title IS NULL OR categoryMap.title = '')";

	private FinderPath _finderPathWithPaginationFindBySG_V_T;
	private FinderPath _finderPathWithoutPaginationFindBySG_V_T;
	private FinderPath _finderPathCountBySG_V_T;

	/**
	 * Returns all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		return findBySG_V_T(
			srcGroupId, vocabulary, title, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
			null);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start,
		int end) {

		return findBySG_V_T(srcGroupId, vocabulary, title, start, end, null);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator) {

		return findBySG_V_T(
			srcGroupId, vocabulary, title, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");
		title = Objects.toString(title, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_V_T;
				finderArgs = new Object[] {srcGroupId, vocabulary, title};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_V_T;
			finderArgs = new Object[] {
				srcGroupId, vocabulary, title, start, end, orderByComparator
			};
		}

		List<CategoryMap> list = null;

		if (useFinderCache) {
			list = (List<CategoryMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (CategoryMap categoryMap : list) {
					if (!srcGroupId.equals(categoryMap.getSrcGroupId()) ||
						!vocabulary.equals(categoryMap.getVocabulary()) ||
						!title.equals(categoryMap.getTitle())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					5 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(5);
			}

			sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_V_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_V_T_SRCGROUPID_2);
			}

			boolean bindVocabulary = false;

			if (vocabulary.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_V_T_VOCABULARY_3);
			}
			else {
				bindVocabulary = true;

				sb.append(_FINDER_COLUMN_SG_V_T_VOCABULARY_2);
			}

			boolean bindTitle = false;

			if (title.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_V_T_TITLE_3);
			}
			else {
				bindTitle = true;

				sb.append(_FINDER_COLUMN_SG_V_T_TITLE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindVocabulary) {
					queryPos.add(vocabulary);
				}

				if (bindTitle) {
					queryPos.add(title);
				}

				list = (List<CategoryMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySG_V_T_First(
			String srcGroupId, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySG_V_T_First(
			srcGroupId, vocabulary, title, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", vocabulary=");
		sb.append(vocabulary);

		sb.append(", title=");
		sb.append(title);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySG_V_T_First(
		String srcGroupId, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		List<CategoryMap> list = findBySG_V_T(
			srcGroupId, vocabulary, title, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySG_V_T_Last(
			String srcGroupId, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySG_V_T_Last(
			srcGroupId, vocabulary, title, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", vocabulary=");
		sb.append(vocabulary);

		sb.append(", title=");
		sb.append(title);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySG_V_T_Last(
		String srcGroupId, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		int count = countBySG_V_T(srcGroupId, vocabulary, title);

		if (count == 0) {
			return null;
		}

		List<CategoryMap> list = findBySG_V_T(
			srcGroupId, vocabulary, title, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap[] findBySG_V_T_PrevAndNext(
			long categoryMapId, String srcGroupId, String vocabulary,
			String title, OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");
		title = Objects.toString(title, "");

		CategoryMap categoryMap = findByPrimaryKey(categoryMapId);

		Session session = null;

		try {
			session = openSession();

			CategoryMap[] array = new CategoryMapImpl[3];

			array[0] = getBySG_V_T_PrevAndNext(
				session, categoryMap, srcGroupId, vocabulary, title,
				orderByComparator, true);

			array[1] = categoryMap;

			array[2] = getBySG_V_T_PrevAndNext(
				session, categoryMap, srcGroupId, vocabulary, title,
				orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected CategoryMap getBySG_V_T_PrevAndNext(
		Session session, CategoryMap categoryMap, String srcGroupId,
		String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				6 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(5);
		}

		sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_V_T_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_V_T_SRCGROUPID_2);
		}

		boolean bindVocabulary = false;

		if (vocabulary.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_V_T_VOCABULARY_3);
		}
		else {
			bindVocabulary = true;

			sb.append(_FINDER_COLUMN_SG_V_T_VOCABULARY_2);
		}

		boolean bindTitle = false;

		if (title.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_V_T_TITLE_3);
		}
		else {
			bindTitle = true;

			sb.append(_FINDER_COLUMN_SG_V_T_TITLE_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		if (bindVocabulary) {
			queryPos.add(vocabulary);
		}

		if (bindTitle) {
			queryPos.add(title);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(categoryMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<CategoryMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 */
	@Override
	public void removeBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		for (CategoryMap categoryMap :
				findBySG_V_T(
					srcGroupId, vocabulary, title, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(categoryMap);
		}
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the number of matching category maps
	 */
	@Override
	public int countBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");
		title = Objects.toString(title, "");

		FinderPath finderPath = _finderPathCountBySG_V_T;

		Object[] finderArgs = new Object[] {srcGroupId, vocabulary, title};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_COUNT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_V_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_V_T_SRCGROUPID_2);
			}

			boolean bindVocabulary = false;

			if (vocabulary.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_V_T_VOCABULARY_3);
			}
			else {
				bindVocabulary = true;

				sb.append(_FINDER_COLUMN_SG_V_T_VOCABULARY_2);
			}

			boolean bindTitle = false;

			if (title.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_V_T_TITLE_3);
			}
			else {
				bindTitle = true;

				sb.append(_FINDER_COLUMN_SG_V_T_TITLE_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindVocabulary) {
					queryPos.add(vocabulary);
				}

				if (bindTitle) {
					queryPos.add(title);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_V_T_SRCGROUPID_2 =
		"categoryMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_V_T_SRCGROUPID_3 =
		"(categoryMap.srcGroupId IS NULL OR categoryMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_V_T_VOCABULARY_2 =
		"categoryMap.vocabulary = ? AND ";

	private static final String _FINDER_COLUMN_SG_V_T_VOCABULARY_3 =
		"(categoryMap.vocabulary IS NULL OR categoryMap.vocabulary = '') AND ";

	private static final String _FINDER_COLUMN_SG_V_T_TITLE_2 =
		"categoryMap.title = ?";

	private static final String _FINDER_COLUMN_SG_V_T_TITLE_3 =
		"(categoryMap.title IS NULL OR categoryMap.title = '')";

	private FinderPath _finderPathWithPaginationFindBySG_STP_V;
	private FinderPath _finderPathWithoutPaginationFindBySG_STP_V;
	private FinderPath _finderPathCountBySG_STP_V;

	/**
	 * Returns all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @return the matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		return findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, QueryUtil.ALL_POS,
			QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start,
		int end) {

		return findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, start, end, null);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator) {

		return findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, start, end, orderByComparator,
			true);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_STP_V;
				finderArgs = new Object[] {srcGroupId, srcTpID, vocabulary};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_STP_V;
			finderArgs = new Object[] {
				srcGroupId, srcTpID, vocabulary, start, end, orderByComparator
			};
		}

		List<CategoryMap> list = null;

		if (useFinderCache) {
			list = (List<CategoryMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (CategoryMap categoryMap : list) {
					if (!srcGroupId.equals(categoryMap.getSrcGroupId()) ||
						(srcTpID != categoryMap.getSrcTpID()) ||
						!vocabulary.equals(categoryMap.getVocabulary())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					5 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(5);
			}

			sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_STP_V_SRCTPID_2);

			boolean bindVocabulary = false;

			if (vocabulary.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_VOCABULARY_3);
			}
			else {
				bindVocabulary = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_VOCABULARY_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(srcTpID);

				if (bindVocabulary) {
					queryPos.add(vocabulary);
				}

				list = (List<CategoryMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySG_STP_V_First(
			String srcGroupId, long srcTpID, String vocabulary,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySG_STP_V_First(
			srcGroupId, srcTpID, vocabulary, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcTpID=");
		sb.append(srcTpID);

		sb.append(", vocabulary=");
		sb.append(vocabulary);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySG_STP_V_First(
		String srcGroupId, long srcTpID, String vocabulary,
		OrderByComparator<CategoryMap> orderByComparator) {

		List<CategoryMap> list = findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySG_STP_V_Last(
			String srcGroupId, long srcTpID, String vocabulary,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySG_STP_V_Last(
			srcGroupId, srcTpID, vocabulary, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcTpID=");
		sb.append(srcTpID);

		sb.append(", vocabulary=");
		sb.append(vocabulary);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySG_STP_V_Last(
		String srcGroupId, long srcTpID, String vocabulary,
		OrderByComparator<CategoryMap> orderByComparator) {

		int count = countBySG_STP_V(srcGroupId, srcTpID, vocabulary);

		if (count == 0) {
			return null;
		}

		List<CategoryMap> list = findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, count - 1, count,
			orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap[] findBySG_STP_V_PrevAndNext(
			long categoryMapId, String srcGroupId, long srcTpID,
			String vocabulary, OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");

		CategoryMap categoryMap = findByPrimaryKey(categoryMapId);

		Session session = null;

		try {
			session = openSession();

			CategoryMap[] array = new CategoryMapImpl[3];

			array[0] = getBySG_STP_V_PrevAndNext(
				session, categoryMap, srcGroupId, srcTpID, vocabulary,
				orderByComparator, true);

			array[1] = categoryMap;

			array[2] = getBySG_STP_V_PrevAndNext(
				session, categoryMap, srcGroupId, srcTpID, vocabulary,
				orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected CategoryMap getBySG_STP_V_PrevAndNext(
		Session session, CategoryMap categoryMap, String srcGroupId,
		long srcTpID, String vocabulary,
		OrderByComparator<CategoryMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				6 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(5);
		}

		sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_STP_V_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_STP_V_SRCGROUPID_2);
		}

		sb.append(_FINDER_COLUMN_SG_STP_V_SRCTPID_2);

		boolean bindVocabulary = false;

		if (vocabulary.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_STP_V_VOCABULARY_3);
		}
		else {
			bindVocabulary = true;

			sb.append(_FINDER_COLUMN_SG_STP_V_VOCABULARY_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		queryPos.add(srcTpID);

		if (bindVocabulary) {
			queryPos.add(vocabulary);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(categoryMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<CategoryMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 */
	@Override
	public void removeBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		for (CategoryMap categoryMap :
				findBySG_STP_V(
					srcGroupId, srcTpID, vocabulary, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(categoryMap);
		}
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @return the number of matching category maps
	 */
	@Override
	public int countBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		srcGroupId = Objects.toString(srcGroupId, "");
		vocabulary = Objects.toString(vocabulary, "");

		FinderPath finderPath = _finderPathCountBySG_STP_V;

		Object[] finderArgs = new Object[] {srcGroupId, srcTpID, vocabulary};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_COUNT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_STP_V_SRCTPID_2);

			boolean bindVocabulary = false;

			if (vocabulary.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_STP_V_VOCABULARY_3);
			}
			else {
				bindVocabulary = true;

				sb.append(_FINDER_COLUMN_SG_STP_V_VOCABULARY_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(srcTpID);

				if (bindVocabulary) {
					queryPos.add(vocabulary);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_STP_V_SRCGROUPID_2 =
		"categoryMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_SRCGROUPID_3 =
		"(categoryMap.srcGroupId IS NULL OR categoryMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_SRCTPID_2 =
		"categoryMap.srcTpID = ? AND ";

	private static final String _FINDER_COLUMN_SG_STP_V_VOCABULARY_2 =
		"categoryMap.vocabulary = ?";

	private static final String _FINDER_COLUMN_SG_STP_V_VOCABULARY_3 =
		"(categoryMap.vocabulary IS NULL OR categoryMap.vocabulary = '')";

	private FinderPath _finderPathWithPaginationFindBySrcGroupId;
	private FinderPath _finderPathWithoutPaginationFindBySrcGroupId;
	private FinderPath _finderPathCountBySrcGroupId;

	/**
	 * Returns all the category maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching category maps
	 */
	@Override
	public List<CategoryMap> findBySrcGroupId(String srcGroupId) {
		return findBySrcGroupId(
			srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end) {

		return findBySrcGroupId(srcGroupId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator) {

		return findBySrcGroupId(
			srcGroupId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	@Override
	public List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySrcGroupId;
				finderArgs = new Object[] {srcGroupId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySrcGroupId;
			finderArgs = new Object[] {
				srcGroupId, start, end, orderByComparator
			};
		}

		List<CategoryMap> list = null;

		if (useFinderCache) {
			list = (List<CategoryMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (CategoryMap categoryMap : list) {
					if (!srcGroupId.equals(categoryMap.getSrcGroupId())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				list = (List<CategoryMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySrcGroupId_First(
			String srcGroupId, OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySrcGroupId_First(
			srcGroupId, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySrcGroupId_First(
		String srcGroupId, OrderByComparator<CategoryMap> orderByComparator) {

		List<CategoryMap> list = findBySrcGroupId(
			srcGroupId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBySrcGroupId_Last(
			String srcGroupId, OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBySrcGroupId_Last(
			srcGroupId, orderByComparator);

		if (categoryMap != null) {
			return categoryMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchCategoryMapException(sb.toString());
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBySrcGroupId_Last(
		String srcGroupId, OrderByComparator<CategoryMap> orderByComparator) {

		int count = countBySrcGroupId(srcGroupId);

		if (count == 0) {
			return null;
		}

		List<CategoryMap> list = findBySrcGroupId(
			srcGroupId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap[] findBySrcGroupId_PrevAndNext(
			long categoryMapId, String srcGroupId,
			OrderByComparator<CategoryMap> orderByComparator)
		throws NoSuchCategoryMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		CategoryMap categoryMap = findByPrimaryKey(categoryMapId);

		Session session = null;

		try {
			session = openSession();

			CategoryMap[] array = new CategoryMapImpl[3];

			array[0] = getBySrcGroupId_PrevAndNext(
				session, categoryMap, srcGroupId, orderByComparator, true);

			array[1] = categoryMap;

			array[2] = getBySrcGroupId_PrevAndNext(
				session, categoryMap, srcGroupId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected CategoryMap getBySrcGroupId_PrevAndNext(
		Session session, CategoryMap categoryMap, String srcGroupId,
		OrderByComparator<CategoryMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(CategoryMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(categoryMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<CategoryMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	@Override
	public void removeBySrcGroupId(String srcGroupId) {
		for (CategoryMap categoryMap :
				findBySrcGroupId(
					srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(categoryMap);
		}
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching category maps
	 */
	@Override
	public int countBySrcGroupId(String srcGroupId) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBySrcGroupId;

		Object[] finderArgs = new Object[] {srcGroupId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_CATEGORYMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2 =
		"categoryMap.srcGroupId = ?";

	private static final String _FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3 =
		"(categoryMap.srcGroupId IS NULL OR categoryMap.srcGroupId = '')";

	public CategoryMapPersistenceImpl() {
		setModelClass(CategoryMap.class);

		setModelImplClass(CategoryMapImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the category map in the entity cache if it is enabled.
	 *
	 * @param categoryMap the category map
	 */
	@Override
	public void cacheResult(CategoryMap categoryMap) {
		entityCache.putResult(
			CategoryMapImpl.class, categoryMap.getPrimaryKey(), categoryMap);

		categoryMap.resetOriginalValues();
	}

	/**
	 * Caches the category maps in the entity cache if it is enabled.
	 *
	 * @param categoryMaps the category maps
	 */
	@Override
	public void cacheResult(List<CategoryMap> categoryMaps) {
		for (CategoryMap categoryMap : categoryMaps) {
			if (entityCache.getResult(
					CategoryMapImpl.class, categoryMap.getPrimaryKey()) ==
						null) {

				cacheResult(categoryMap);
			}
			else {
				categoryMap.resetOriginalValues();
			}
		}
	}

	/**
	 * Clears the cache for all category maps.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(CategoryMapImpl.class);

		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the category map.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(CategoryMap categoryMap) {
		entityCache.removeResult(
			CategoryMapImpl.class, categoryMap.getPrimaryKey());

		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	@Override
	public void clearCache(List<CategoryMap> categoryMaps) {
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (CategoryMap categoryMap : categoryMaps) {
			entityCache.removeResult(
				CategoryMapImpl.class, categoryMap.getPrimaryKey());
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(CategoryMapImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new category map with the primary key. Does not add the category map to the database.
	 *
	 * @param categoryMapId the primary key for the new category map
	 * @return the new category map
	 */
	@Override
	public CategoryMap create(long categoryMapId) {
		CategoryMap categoryMap = new CategoryMapImpl();

		categoryMap.setNew(true);
		categoryMap.setPrimaryKey(categoryMapId);

		return categoryMap;
	}

	/**
	 * Removes the category map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map that was removed
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap remove(long categoryMapId)
		throws NoSuchCategoryMapException {

		return remove((Serializable)categoryMapId);
	}

	/**
	 * Removes the category map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the category map
	 * @return the category map that was removed
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap remove(Serializable primaryKey)
		throws NoSuchCategoryMapException {

		Session session = null;

		try {
			session = openSession();

			CategoryMap categoryMap = (CategoryMap)session.get(
				CategoryMapImpl.class, primaryKey);

			if (categoryMap == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchCategoryMapException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(categoryMap);
		}
		catch (NoSuchCategoryMapException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected CategoryMap removeImpl(CategoryMap categoryMap) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(categoryMap)) {
				categoryMap = (CategoryMap)session.get(
					CategoryMapImpl.class, categoryMap.getPrimaryKeyObj());
			}

			if (categoryMap != null) {
				session.delete(categoryMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (categoryMap != null) {
			clearCache(categoryMap);
		}

		return categoryMap;
	}

	@Override
	public CategoryMap updateImpl(CategoryMap categoryMap) {
		boolean isNew = categoryMap.isNew();

		if (!(categoryMap instanceof CategoryMapModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(categoryMap.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(categoryMap);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in categoryMap proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom CategoryMap implementation " +
					categoryMap.getClass());
		}

		CategoryMapModelImpl categoryMapModelImpl =
			(CategoryMapModelImpl)categoryMap;

		Session session = null;

		try {
			session = openSession();

			if (categoryMap.isNew()) {
				session.save(categoryMap);

				categoryMap.setNew(false);
			}
			else {
				categoryMap = (CategoryMap)session.merge(categoryMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);

		if (isNew) {
			Object[] args = new Object[] {
				categoryMapModelImpl.getSrcGroupId(),
				categoryMapModelImpl.getSrcTpID(),
				categoryMapModelImpl.getVocabulary(),
				categoryMapModelImpl.getTitle()
			};

			finderCache.removeResult(_finderPathCountBySG_STP_V_T, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySG_STP_V_T, args);

			args = new Object[] {
				categoryMapModelImpl.getSrcGroupId(),
				categoryMapModelImpl.getVocabulary(),
				categoryMapModelImpl.getTitle()
			};

			finderCache.removeResult(_finderPathCountBySG_V_T, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySG_V_T, args);

			args = new Object[] {
				categoryMapModelImpl.getSrcGroupId(),
				categoryMapModelImpl.getSrcTpID(),
				categoryMapModelImpl.getVocabulary()
			};

			finderCache.removeResult(_finderPathCountBySG_STP_V, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySG_STP_V, args);

			args = new Object[] {categoryMapModelImpl.getSrcGroupId()};

			finderCache.removeResult(_finderPathCountBySrcGroupId, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySrcGroupId, args);

			finderCache.removeResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindAll, FINDER_ARGS_EMPTY);
		}
		else {
			if ((categoryMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySG_STP_V_T.
					 getColumnBitmask()) != 0) {

				Object[] args = new Object[] {
					categoryMapModelImpl.getOriginalSrcGroupId(),
					categoryMapModelImpl.getOriginalSrcTpID(),
					categoryMapModelImpl.getOriginalVocabulary(),
					categoryMapModelImpl.getOriginalTitle()
				};

				finderCache.removeResult(_finderPathCountBySG_STP_V_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_STP_V_T, args);

				args = new Object[] {
					categoryMapModelImpl.getSrcGroupId(),
					categoryMapModelImpl.getSrcTpID(),
					categoryMapModelImpl.getVocabulary(),
					categoryMapModelImpl.getTitle()
				};

				finderCache.removeResult(_finderPathCountBySG_STP_V_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_STP_V_T, args);
			}

			if ((categoryMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySG_V_T.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					categoryMapModelImpl.getOriginalSrcGroupId(),
					categoryMapModelImpl.getOriginalVocabulary(),
					categoryMapModelImpl.getOriginalTitle()
				};

				finderCache.removeResult(_finderPathCountBySG_V_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_V_T, args);

				args = new Object[] {
					categoryMapModelImpl.getSrcGroupId(),
					categoryMapModelImpl.getVocabulary(),
					categoryMapModelImpl.getTitle()
				};

				finderCache.removeResult(_finderPathCountBySG_V_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_V_T, args);
			}

			if ((categoryMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySG_STP_V.
					 getColumnBitmask()) != 0) {

				Object[] args = new Object[] {
					categoryMapModelImpl.getOriginalSrcGroupId(),
					categoryMapModelImpl.getOriginalSrcTpID(),
					categoryMapModelImpl.getOriginalVocabulary()
				};

				finderCache.removeResult(_finderPathCountBySG_STP_V, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_STP_V, args);

				args = new Object[] {
					categoryMapModelImpl.getSrcGroupId(),
					categoryMapModelImpl.getSrcTpID(),
					categoryMapModelImpl.getVocabulary()
				};

				finderCache.removeResult(_finderPathCountBySG_STP_V, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_STP_V, args);
			}

			if ((categoryMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySrcGroupId.
					 getColumnBitmask()) != 0) {

				Object[] args = new Object[] {
					categoryMapModelImpl.getOriginalSrcGroupId()
				};

				finderCache.removeResult(_finderPathCountBySrcGroupId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySrcGroupId, args);

				args = new Object[] {categoryMapModelImpl.getSrcGroupId()};

				finderCache.removeResult(_finderPathCountBySrcGroupId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySrcGroupId, args);
			}
		}

		entityCache.putResult(
			CategoryMapImpl.class, categoryMap.getPrimaryKey(), categoryMap,
			false);

		categoryMap.resetOriginalValues();

		return categoryMap;
	}

	/**
	 * Returns the category map with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the category map
	 * @return the category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap findByPrimaryKey(Serializable primaryKey)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchByPrimaryKey(primaryKey);

		if (categoryMap == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchCategoryMapException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return categoryMap;
	}

	/**
	 * Returns the category map with the primary key or throws a <code>NoSuchCategoryMapException</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap findByPrimaryKey(long categoryMapId)
		throws NoSuchCategoryMapException {

		return findByPrimaryKey((Serializable)categoryMapId);
	}

	/**
	 * Returns the category map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map, or <code>null</code> if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap fetchByPrimaryKey(long categoryMapId) {
		return fetchByPrimaryKey((Serializable)categoryMapId);
	}

	/**
	 * Returns all the category maps.
	 *
	 * @return the category maps
	 */
	@Override
	public List<CategoryMap> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of category maps
	 */
	@Override
	public List<CategoryMap> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of category maps
	 */
	@Override
	public List<CategoryMap> findAll(
		int start, int end, OrderByComparator<CategoryMap> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of category maps
	 */
	@Override
	public List<CategoryMap> findAll(
		int start, int end, OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<CategoryMap> list = null;

		if (useFinderCache) {
			list = (List<CategoryMap>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_CATEGORYMAP);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_CATEGORYMAP;

				sql = sql.concat(CategoryMapModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<CategoryMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the category maps from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (CategoryMap categoryMap : findAll()) {
			remove(categoryMap);
		}
	}

	/**
	 * Returns the number of category maps.
	 *
	 * @return the number of category maps
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_CATEGORYMAP);

				count = (Long)query.uniqueResult();

				finderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "categoryMapId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_CATEGORYMAP;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return CategoryMapModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the category map persistence.
	 */
	@Activate
	public void activate() {
		_finderPathWithPaginationFindAll = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findAll", new String[0]);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findAll", new String[0]);

		_finderPathCountAll = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0]);

		_finderPathWithPaginationFindBySG_STP_V_T = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySG_STP_V_T",
			new String[] {
				String.class.getName(), Long.class.getName(),
				String.class.getName(), String.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySG_STP_V_T = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySG_STP_V_T",
			new String[] {
				String.class.getName(), Long.class.getName(),
				String.class.getName(), String.class.getName()
			},
			CategoryMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			CategoryMapModelImpl.SRCTPID_COLUMN_BITMASK |
			CategoryMapModelImpl.VOCABULARY_COLUMN_BITMASK |
			CategoryMapModelImpl.TITLE_COLUMN_BITMASK);

		_finderPathCountBySG_STP_V_T = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySG_STP_V_T",
			new String[] {
				String.class.getName(), Long.class.getName(),
				String.class.getName(), String.class.getName()
			});

		_finderPathWithPaginationFindBySG_V_T = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySG_V_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySG_V_T = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySG_V_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				String.class.getName()
			},
			CategoryMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			CategoryMapModelImpl.VOCABULARY_COLUMN_BITMASK |
			CategoryMapModelImpl.TITLE_COLUMN_BITMASK |
			CategoryMapModelImpl.SRCTPID_COLUMN_BITMASK);

		_finderPathCountBySG_V_T = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySG_V_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				String.class.getName()
			});

		_finderPathWithPaginationFindBySG_STP_V = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySG_STP_V",
			new String[] {
				String.class.getName(), Long.class.getName(),
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySG_STP_V = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySG_STP_V",
			new String[] {
				String.class.getName(), Long.class.getName(),
				String.class.getName()
			},
			CategoryMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			CategoryMapModelImpl.SRCTPID_COLUMN_BITMASK |
			CategoryMapModelImpl.VOCABULARY_COLUMN_BITMASK);

		_finderPathCountBySG_STP_V = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySG_STP_V",
			new String[] {
				String.class.getName(), Long.class.getName(),
				String.class.getName()
			});

		_finderPathWithPaginationFindBySrcGroupId = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySrcGroupId",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySrcGroupId = new FinderPath(
			CategoryMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySrcGroupId", new String[] {String.class.getName()},
			CategoryMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			CategoryMapModelImpl.SRCTPID_COLUMN_BITMASK);

		_finderPathCountBySrcGroupId = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySrcGroupId", new String[] {String.class.getName()});
	}

	@Deactivate
	public void deactivate() {
		entityCache.removeCache(CategoryMapImpl.class.getName());
		finderCache.removeCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.removeCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.removeCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	@Override
	@Reference(
		target = CIPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = CIPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = CIPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_CATEGORYMAP =
		"SELECT categoryMap FROM CategoryMap categoryMap";

	private static final String _SQL_SELECT_CATEGORYMAP_WHERE =
		"SELECT categoryMap FROM CategoryMap categoryMap WHERE ";

	private static final String _SQL_COUNT_CATEGORYMAP =
		"SELECT COUNT(categoryMap) FROM CategoryMap categoryMap";

	private static final String _SQL_COUNT_CATEGORYMAP_WHERE =
		"SELECT COUNT(categoryMap) FROM CategoryMap categoryMap WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "categoryMap.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No CategoryMap exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No CategoryMap exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		CategoryMapPersistenceImpl.class);

	static {
		try {
			Class.forName(CIPersistenceConstants.class.getName());
		}
		catch (ClassNotFoundException classNotFoundException) {
			throw new ExceptionInInitializerError(classNotFoundException);
		}
	}

}