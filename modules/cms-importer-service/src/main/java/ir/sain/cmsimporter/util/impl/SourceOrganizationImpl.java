package ir.sain.cmsimporter.util.impl;

import ir.sain.cmsimporter.source.SourceOrganization;

public class SourceOrganizationImpl implements SourceOrganization {

    public SourceOrganizationImpl(String organizationId, String name, String domain, String URL, String languageId) {
        this.organizationId = organizationId;
        this.name = name;
        this.domain = domain;
        this.URL = URL;
        this.languageId = languageId;
    }

    @Override
    public String getOrganizationId() {
        return this.organizationId;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getDomain() {
        return this.domain;
    }

    @Override
    public String getURL() {
        return this.URL;
    }

    @Override
    public String getLanguageId() {
        return this.languageId;
    }

    @Override
    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setDomain(String domain) {
        this.domain = domain;
    }

    @Override
    public void setURL(String URL) {
        this.URL = URL;
    }

    @Override
    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    @Override
    public void setLanguageId(String languageId) {
        this.languageId = languageId;
    }

    private String groupId;
    private String organizationId;
    private String name;
    private String domain;
    private String URL;
    private String languageId;
    private String title;
}
