package ir.sain.cmsimporter.source;

import java.util.Date;

public interface SourceJournalArticle {

    public String getTitle();

    public String getArticleId();

    public String getExternalReferenceCode();

    public Date getModifiedDate();

    public String getContent();

    public String getDescription();

    public long[] getCategoryIds();

    public String[] getTagNames();

    public String getLanguageId();

    public long getSmallImageId();

    public String getSmallImageURL();



}
