package ir.sain.cmsimporter.source;
import org.osgi.annotation.versioning.ProviderType;

import java.sql.SQLException;
import java.util.List;

@ProviderType
public interface SourceOrganizationService {

    public String getKey();

    List<SourceOrganization> getAllSrcOrganizations() throws SQLException, ClassNotFoundException;
}
