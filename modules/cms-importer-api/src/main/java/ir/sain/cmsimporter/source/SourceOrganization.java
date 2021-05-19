package ir.sain.cmsimporter.source;

public interface SourceOrganization {
    public String getGroupId();

    public String getOrganizationId();

    public String getName();

    public String getDomain();

    abstract String getURL();

    abstract String getLanguageId();

    void setOrganizationId(String organizationId);

    void setGroupId(String groupId);

    void setName(String name);

    void setDomain(String domain);

    void setURL(String URL);

    void setLanguageId(String languageId);
}
