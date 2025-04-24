package ir.sain.cmsimporter.internal.auto;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Utility class for extracting query parameters from URLs.
 */
public class DLURLParameterExtractor{

    private static final Logger LOGGER = Logger.getLogger(DLURLParameterExtractor.class.getName());

    /**
     * Extracts query parameters from a URL string.
     *
     * @param urlString The URL string to extract parameters from. Can be a full URL or just a path with query.
     * @return A map containing parameter names as keys and parameter values as values.
     * @throws IllegalArgumentException If the URL is null or empty
     */
    public static Map<String, String> extractParameters(String urlString) {
        // Validate input
        if (urlString == null || urlString.trim().isEmpty()) {
            throw new IllegalArgumentException("URL string cannot be null or empty");
        }

        try {
            // Check if the URL is a path (starting with /) or a full URL
            final String normalizedUrl;
            if (urlString.startsWith("/")) {
                // It's a path, prepend a dummy host to make it parseable
                normalizedUrl = "http://example.com" + urlString;
            } else {
                normalizedUrl = urlString;
            }

            // Parse the URL
            URL url = new URL(normalizedUrl);

            // Extract query part
            String query = url.getQuery();

            // If there's no query, return an empty map
            if (query == null || query.isEmpty()) {
                return Collections.emptyMap();
            }

            // Parse the query string and put parameters into a map
            Map<String, String> parameters = new LinkedHashMap<>();
            String[] pairs = query.split("&");

            for (String pair : pairs) {
                int equalsPos = pair.indexOf('=');
                if (equalsPos > 0) {
                    String key = pair.substring(0, equalsPos);
                    String value = equalsPos < pair.length() - 1 ?
                            pair.substring(equalsPos + 1) : "";
                    parameters.put(key, value);
                } else if (!pair.isEmpty()) {
                    // Handle params without values (e.g., ?param1&param2)
                    parameters.put(pair, "");
                }
            }

            return parameters;

        } catch (MalformedURLException e) {
            LOGGER.log(Level.WARNING, "Malformed URL: {0}", urlString);
            throw new IllegalArgumentException("Malformed URL: " + e.getMessage(), e);
        }
    }

    /**
     * A more robust version that uses URI instead of URL and handles more exceptions.
     *
     * @param urlString The URL string to extract parameters from
     * @return A map containing parameter names as keys and parameter values as values
     * @throws IllegalArgumentException If the URL is invalid or parameters cannot be extracted
     */
    public static Map<String, String> extractParametersRobust(String urlString) {
        // Validate input
        if (urlString == null || urlString.trim().isEmpty()) {
            throw new IllegalArgumentException("URL string cannot be null or empty");
        }

        try {
            // Check if the URL is a path (starting with /) or a full URL
            final String normalizedUrl;
            if (urlString.startsWith("/")) {
                // It's a path, prepend a dummy host to make it parseable
                normalizedUrl = "http://example.com" + urlString;
            } else if (!urlString.contains("://")) {
                // It doesn't have a protocol, assume http
                normalizedUrl = "http://" + urlString;
            } else {
                normalizedUrl = urlString;
            }

            // Parse as URI which is more robust for certain edge cases
            URI uri = new URI(normalizedUrl);

            // Extract the query part
            String query = uri.getRawQuery();

            // If there's no query, return an empty map
            if (query == null || query.isEmpty()) {
                return Collections.emptyMap();
            }

            // Parse the query string and put parameters into a map
            Map<String, String> parameters = new LinkedHashMap<>();
            String[] pairs = query.split("&");

            for (String pair : pairs) {
                int equalsPos = pair.indexOf('=');
                if (equalsPos > 0) {
                    String key = pair.substring(0, equalsPos);
                    String value = equalsPos < pair.length() - 1 ?
                            pair.substring(equalsPos + 1) : "";
                    parameters.put(key, value);
                } else if (!pair.isEmpty()) {
                    // Handle params without values (e.g., ?param1&param2)
                    parameters.put(pair, "");
                }
            }

            return parameters;

        } catch (URISyntaxException e) {
            LOGGER.log(Level.WARNING, "Invalid URI: {0}", urlString);
            throw new IllegalArgumentException("Invalid URI: " + e.getMessage(), e);
        }
    }

    /**
     * Example usage demonstrating the URL parameter extraction.
     */
    public static void main(String[] args) {
        // Example URLs from the requirement
        String[] urls = {
                "http://qazvin.ir/c/document_library/get_file?uuid=97591b13-99af-4624-9d80-277925d20a30&groupId=10136",
                "/image/image_gallery?uuid=cc615749-906f-48bd-8f40-8e6424502181&groupId=10136&t=1369119930297",
                "/c/document_library/get_file?&folderId=217120&name=DLFE-34799.pdf",
                "http://www.qazvin.ir/c/document_library/get_file?&folderId=56081&name=DLFE-2219.pdf",
                "/c/document_library/get_file?&folderId=56081&name=DLFE-2219.pdf",
                "/c/document_library/get_file?uuid=381a0613-1478-45ac-85fe-fb24d02e5c21&groupId=10136"
        };

        // Process each URL and print the extracted parameters
        for (String url : urls) {
            try {
                System.out.println("URL: " + url);
                Map<String, String> params = extractParametersRobust(url);

                Optional<String> liferay61DocumentLinks =DocumentLinkGenerator.tryGenerateDocumentLink(params);
                liferay61DocumentLinks.ifPresent(link -> System.out.println("Optional link: " + link));


                if (params.isEmpty()) {
                    System.out.println("  No parameters found");
                } else {
                    System.out.println("  Parameters:");
                    params.forEach((key, value) ->
                            System.out.println("    " + key + " = " + value));
                }
                System.out.println();

            } catch (Exception e) {
                System.err.println("Error processing URL: " + url);
                System.err.println("  " + e.getMessage());
                System.out.println();
            }
        }
    }
}
