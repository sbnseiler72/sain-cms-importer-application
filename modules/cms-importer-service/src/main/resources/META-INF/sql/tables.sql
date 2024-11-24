create table CI_CategoryMap (
	categoryMapId LONG not null primary key,
	srcGroupId VARCHAR(75) null,
	srcCategoryId LONG,
	desVocabularyId LONG,
	desGroupId LONG,
	desCategoryId LONG,
	title VARCHAR(500) null,
	status INTEGER
);

create table CI_ConvertSetting (
	convertSettingId LONG not null primary key,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	type_ VARCHAR(75) null,
	typeSettings TEXT null
);

create table CI_DocumentMap (
	uuid_ VARCHAR(75) null,
	documentMapId LONG not null primary key,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	srcGroupId VARCHAR(75) null,
	srcFolderId VARCHAR(75) null,
	srcParentFolderId VARCHAR(75) null,
	srcFileId VARCHAR(75) null,
	srcName STRING null,
	desUrl STRING null,
	desFileEntryId LONG,
	desFolderId LONG,
	desParentFolderId LONG,
	type_ INTEGER,
	extension VARCHAR(75) null,
	contentType INTEGER,
	title STRING null,
	srcUrl STRING null,
	status INTEGER
);

create table CI_JournalMap (
	uuid_ VARCHAR(75) null,
	journalMapId LONG not null primary key,
	srcGroupId VARCHAR(75) null,
	srcJournalId VARCHAR(75) null,
	desJournalId LONG,
	type_ VARCHAR(75) null,
	status INTEGER
);

create table CI_LayoutMap (
	layoutMapId LONG not null primary key,
	srcGroupId VARCHAR(75) null,
	srcLayoutId LONG,
	desGroupId LONG,
	desLayoutId LONG,
	status INTEGER
);

create table CI_OrganizationMap (
	uuid_ VARCHAR(75) null,
	organizationMapId LONG not null primary key,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	srcOrganizationId VARCHAR(75) null,
	srcGroupId VARCHAR(75) null,
	srcDomain VARCHAR(75) null,
	srcURL VARCHAR(75) null,
	srcLanguageId VARCHAR(75) null,
	desOrganizationId LONG,
	desGroupId LONG,
	desLanguageId VARCHAR(75) null,
	desDomain VARCHAR(75) null,
	title VARCHAR(75) null
);

create table CI_StructureMap (
	uuid_ VARCHAR(75) null,
	structureMapId LONG not null primary key,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	srcStructureId VARCHAR(75) null,
	srcGroupId VARCHAR(75) null,
	desStructureId LONG,
	desGroupId LONG,
	title STRING null
);