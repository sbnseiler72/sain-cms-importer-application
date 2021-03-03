create index IX_B1FE64F8 on CI_CategoryMap (srcGroupId[$COLUMN_LENGTH:75$], srcTpID, vocabulary[$COLUMN_LENGTH:75$], title[$COLUMN_LENGTH:500$]);
create index IX_501E6C59 on CI_CategoryMap (srcGroupId[$COLUMN_LENGTH:75$], vocabulary[$COLUMN_LENGTH:75$], title[$COLUMN_LENGTH:500$]);

create index IX_D7F7F5D9 on CI_ConvertSetting (type_[$COLUMN_LENGTH:75$]);

create index IX_758653E1 on CI_DocumentMap (desFileEntryId);
create index IX_36C37BBF on CI_DocumentMap (desUrl[$COLUMN_LENGTH:75$]);
create index IX_D483655D on CI_DocumentMap (srcFileId[$COLUMN_LENGTH:75$]);
create index IX_1E608490 on CI_DocumentMap (srcFolderId[$COLUMN_LENGTH:75$], srcName[$COLUMN_LENGTH:4000$]);
create index IX_322E7CA6 on CI_DocumentMap (srcFolderId[$COLUMN_LENGTH:75$], type_);
create index IX_45A82ECB on CI_DocumentMap (srcGroupId[$COLUMN_LENGTH:75$], contentType);
create index IX_FA461F18 on CI_DocumentMap (srcGroupId[$COLUMN_LENGTH:75$], desParentFolderId, type_);
create unique index IX_C1BEE9B3 on CI_DocumentMap (srcGroupId[$COLUMN_LENGTH:75$], srcFileId[$COLUMN_LENGTH:75$]);
create unique index IX_C2FBCD25 on CI_DocumentMap (srcGroupId[$COLUMN_LENGTH:75$], srcFolderId[$COLUMN_LENGTH:75$]);
create index IX_A7156097 on CI_DocumentMap (srcGroupId[$COLUMN_LENGTH:75$], srcUrl[$COLUMN_LENGTH:4000$]);
create index IX_49485C3 on CI_DocumentMap (srcGroupId[$COLUMN_LENGTH:75$], type_, status);
create index IX_3CD9E831 on CI_DocumentMap (srcName[$COLUMN_LENGTH:4000$]);
create index IX_E158952D on CI_DocumentMap (srcUrl[$COLUMN_LENGTH:4000$]);
create index IX_4971AA74 on CI_DocumentMap (status);
create index IX_4B7F5402 on CI_DocumentMap (uuid_[$COLUMN_LENGTH:75$], companyId);

create index IX_26607238 on CI_JournalMap (desJournalId);
create index IX_FDE663C5 on CI_JournalMap (srcGroupId[$COLUMN_LENGTH:75$], srcJournalId[$COLUMN_LENGTH:75$], type_[$COLUMN_LENGTH:75$]);
create index IX_FF2E5581 on CI_JournalMap (srcGroupId[$COLUMN_LENGTH:75$], status, type_[$COLUMN_LENGTH:75$]);
create index IX_A84F7527 on CI_JournalMap (srcGroupId[$COLUMN_LENGTH:75$], type_[$COLUMN_LENGTH:75$]);
create index IX_4281FA0C on CI_JournalMap (srcJournalId[$COLUMN_LENGTH:75$], status);
create index IX_2799B1EF on CI_JournalMap (srcJournalId[$COLUMN_LENGTH:75$], type_[$COLUMN_LENGTH:75$]);
create index IX_687B936A on CI_JournalMap (status);
create index IX_EB2834B0 on CI_JournalMap (uuid_[$COLUMN_LENGTH:75$]);

create index IX_556E0A6E on CI_OrganizationMap (companyId, desGroupId);
create index IX_AE5F295E on CI_OrganizationMap (companyId, desOrganizationId);
create index IX_13DCBCDC on CI_OrganizationMap (companyId, srcGroupId[$COLUMN_LENGTH:75$]);
create index IX_AC257F30 on CI_OrganizationMap (companyId, srcOrganizationId[$COLUMN_LENGTH:75$]);
create index IX_CC91C16A on CI_OrganizationMap (uuid_[$COLUMN_LENGTH:75$], companyId);