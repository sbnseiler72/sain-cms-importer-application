package ir.sain.cmsimporter.internal.auto;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Utility class for generating document links from parameter maps.
 * Transforms query parameters into clean URL formats:
 * - /documents/[group_id]/[uuid]
 * - /documents/[group_id]/[folder_id]/[name]
 */
public class DocumentLinkGenerator {

    private static final Logger LOGGER = Logger.getLogger(DocumentLinkGenerator.class.getName());

    /**
     * Base path for document links
     */
    private static final String BASE_PATH = "/documents";

    /**
     * Required parameters for different link types
     */
    private static final String UUID = "uuid";
    private static final String GROUP_ID = "groupId";
    private static final String FOLDER_ID = "folderId";
    private static final String NAME = "name";

    /**
     * Generates a clean document link based on the provided parameters.
     *
     * @param params Map of URL parameters extracted from the original URL
     * @return A clean document link in the format /documents/[group_id]/[uuid] or 
     *         /documents/[group_id]/[folder_id]/[name]
     * @throws IllegalArgumentException If required parameters are missing
     */
    public static String generateDocumentLink(Map<String, String> params) {
        if (params == null || params.isEmpty()) {
            throw new IllegalArgumentException("Parameter map cannot be null or empty");
        }

        // Check if we have uuid and groupId (first format)
        if (params.containsKey(UUID) && params.containsKey(GROUP_ID)) {
            String uuid = params.get(UUID);
            String groupId = params.get(GROUP_ID);

            validateParameter(UUID, uuid);
            validateParameter(GROUP_ID, groupId);

            return String.format("%s/%s/%s", BASE_PATH, groupId, uuid);
        }
        // Check if we have folderId and name (second format)
        else if (params.containsKey(FOLDER_ID) && params.containsKey(NAME)) {
            String folderId = params.get(FOLDER_ID);
            String name = params.get(NAME);
            String groupId = params.getOrDefault(GROUP_ID, "default");

            validateParameter(FOLDER_ID, folderId);
            validateParameter(NAME, name);

            return String.format("%s/%s/%s/%s", BASE_PATH, groupId, folderId, name);
        }
        // Neither format matches
        else {
            LOGGER.log(Level.WARNING, "Unable to generate document link: missing required parameters");
            throw new IllegalArgumentException(
                    "Missing required parameters. Need either (uuid and groupId) or (folderId and name)");
        }
    }

    /**
     * Tries to determine the most appropriate document link format based on available parameters.
     * Falls back to reasonable defaults when possible.
     *
     * @param params Map of URL parameters
     * @return An Optional containing the generated link, or empty if link cannot be generated
     */
    public static Optional<String> tryGenerateDocumentLink(Map<String, String> params) {
        if (params == null || params.isEmpty()) {
            return Optional.empty();
        }

        try {
            return Optional.of(generateDocumentLink(params));
        } catch (IllegalArgumentException e) {
            LOGGER.log(Level.INFO, "Could not generate document link: {0}", e.getMessage());

            // Try to build a partial link with whatever we have
            if (params.containsKey(UUID)) {
                String uuid = params.get(UUID);
                String groupId = params.getOrDefault(GROUP_ID, "unknown");

                if (uuid != null && !uuid.trim().isEmpty()) {
                    return Optional.of(String.format("%s/%s/%s", BASE_PATH, groupId, uuid));
                }
            }
            else if (params.containsKey(FOLDER_ID)) {
                String folderId = params.get(FOLDER_ID);
                String groupId = params.getOrDefault(GROUP_ID, "unknown");
                String name = params.getOrDefault(NAME, "undefined");

                if (folderId != null && !folderId.trim().isEmpty()) {
                    return Optional.of(String.format("%s/%s/%s/%s", BASE_PATH, groupId, folderId, name));
                }
            }

            return Optional.empty();
        }
    }

    /**
     * Validates that a parameter is not null or empty.
     *
     * @param paramName Name of the parameter
     * @param paramValue Value of the parameter
     * @throws IllegalArgumentException If the parameter is null or empty
     */
    private static void validateParameter(String paramName, String paramValue) {
        if (paramValue == null || paramValue.trim().isEmpty()) {
            LOGGER.log(Level.WARNING, "Parameter {0} is null or empty", paramName);
            throw new IllegalArgumentException("Parameter '" + paramName + "' cannot be null or empty");
        }
    }

    /**
     * Example usage demonstrating the document link generation.
     */
    public static void main(String[] args) {
        // Create a test parameter map with uuid and groupId
        Map<String, String> uuidParams = new HashMap<>();
        uuidParams.put(UUID, "97591b13-99af-4624-9d80-277925d20a30");
        uuidParams.put(GROUP_ID, "10136");

        // Create a test parameter map with folderId and name
        Map<String, String> folderParams = new HashMap<>();
        folderParams.put(FOLDER_ID, "217120");
        folderParams.put(NAME, "DLFE-34799.pdf");
        folderParams.put(GROUP_ID, "default");

        // Create a test parameter map with incomplete parameters
        Map<String, String> incompleteParams = new HashMap<>();
        incompleteParams.put(FOLDER_ID, "56081");

        // Test the strict method
        try {
            String uuidLink = generateDocumentLink(uuidParams);
            System.out.println("UUID link: " + uuidLink);

            String folderLink = generateDocumentLink(folderParams);
            System.out.println("Folder link: " + folderLink);

            // This will throw an exception
            String incompleteLink = generateDocumentLink(incompleteParams);
            System.out.println("Incomplete link: " + incompleteLink);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }

        // Test the flexible method
        Optional<String> uuidLinkOpt = tryGenerateDocumentLink(uuidParams);
        uuidLinkOpt.ifPresent(link -> System.out.println("Optional UUID link: " + link));

        Optional<String> folderLinkOpt = tryGenerateDocumentLink(folderParams);
        folderLinkOpt.ifPresent(link -> System.out.println("Optional folder link: " + link));

        Optional<String> incompleteLinkOpt = tryGenerateDocumentLink(incompleteParams);
        incompleteLinkOpt.ifPresent(link -> System.out.println("Optional incomplete link: " + link));

        // Test with empty map
        Optional<String> emptyLinkOpt = tryGenerateDocumentLink(Collections.emptyMap());
        System.out.println("Empty link present: " + emptyLinkOpt.isPresent());
    }
}
