package ir.sain.cmsimporter.util.impl;

import ir.sain.cmsimporter.source.SourceJournalArticle;

import java.util.Date;
import java.util.Map;

public class SourceJournalArticleImpl implements SourceJournalArticle {

    public SourceJournalArticleImpl(Map<String,String> title, String articleId, String externalReferenceCode,
                                    String content, String languageId, String smallImageURL, long smallImageId,
                                    Date modifiedDate, Map<String,String> description, long[] categoryIds, String[] tagNames) {
        this.title = title;
        this.articleId = articleId;
        this.externalReferenceCode = externalReferenceCode;
        this.content = content;
        this.languageId = languageId;
        this.smallImageURL = smallImageURL;
        this.smallImageId = smallImageId;
        this.modifiedDate = modifiedDate;
        this.description = description;
        this.categoryIds = categoryIds;
        this.tagNames = tagNames;

    }

    @Override
    public Map<String,String> getTitleMap() {
        return title;
    }

    @Override
    public String getArticleId() {
        return articleId;
    }

    @Override
    public String getExternalReferenceCode() {
        return externalReferenceCode;
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public String getLanguageId() {
        return languageId;
    }

    @Override
    public String getSmallImageURL() {
        return smallImageURL;
    }

    @Override
    public long getSmallImageId() {
        return smallImageId;
    }

    @Override
    public Date getModifiedDate() {
        return modifiedDate;
    }

    @Override
    public Map<String,String> getDescriptionMap() {
        return description;
    }

    @Override
    public long[] getCategoryIds() {
        return categoryIds;
    }

    @Override
    public String[] getTagNames() {
        return tagNames;
    }

    private Map<String,String> title;
    private String articleId;
    private String externalReferenceCode;
    private String content;
    private String languageId;
    private String smallImageURL;
    private long smallImageId;
    private Date modifiedDate;
    private Map<String,String> description;
    private long[] categoryIds;
    private String[] tagNames;

}
