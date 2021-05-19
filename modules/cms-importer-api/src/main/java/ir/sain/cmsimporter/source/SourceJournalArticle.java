package ir.sain.cmsimporter.source;

import java.util.Date;
import java.util.Map;

public interface SourceJournalArticle {

    public Map<String,String> getTitleMap();

    public String getArticleId();

    public String getExternalReferenceCode();

    public Date getModifiedDate();

    public String getContent();

    public Map<String,String> getDescriptionMap();

    public long[] getCategoryIds();

    public String[] getTagNames();

    public String getLanguageId();

    public long getSmallImageId();

    public String getSmallImageURL();



}
