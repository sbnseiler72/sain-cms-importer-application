package ir.sain.cmsimporter.internal.kntu;
import java.io.File;
import java.util.*;

public class CaseInsensitivePathFinder {

    /**
     * Find a file by checking all case variations of the absolute path
     * @param absolutePath The absolute path to find
     * @return File object if found, null if not found
     */
    public static File findFile(String absolutePath) {
        // Normalize path separators
        absolutePath = absolutePath.replace('\\', '/');
        String[] pathParts = absolutePath.split("/");

        // Handle root directory or drive letter for Windows
        String root = "";
        int startIndex = 0;

        if (absolutePath.startsWith("/")) {
            root = "/";
        } else if (pathParts.length > 0 && pathParts[0].endsWith(":")) {
            root = pathParts[0] + "/";
            startIndex = 1;
        }

        // Start with root directory
        File currentDir = new File(root);
        return findFileRecursive(currentDir, pathParts, startIndex);
    }

    private static File findFileRecursive(File currentDir, String[] pathParts, int depth) {
        if (depth == pathParts.length) {
            return currentDir;
        }

        File[] entries = currentDir.listFiles();
        if (entries == null) {
            return null;
        }

        String targetName = pathParts[depth];
        for (File entry : entries) {
            if (entry.getName().equalsIgnoreCase(targetName)) {
                File result = findFileRecursive(entry, pathParts, depth + 1);
                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    /**
     * Find all possible variations of an absolute path that exist
     * @param absolutePath The absolute path to find variations for
     * @return List of all existing path variations
     */
    public static List<String> findAllVariations(String absolutePath) {
        List<String> results = new ArrayList<>();

        // Normalize path separators
        absolutePath = absolutePath.replace('\\', '/');
        String[] pathParts = absolutePath.split("/");

        // Handle root directory or drive letter
        String root = "";
        int startIndex = 0;

        if (absolutePath.startsWith("/")) {
            root = "/";
        } else if (pathParts.length > 0 && pathParts[0].endsWith(":")) {
            root = pathParts[0] + "/";
            startIndex = 1;
        }

        File rootDir = new File(root);
        findAllVariationsRecursive(rootDir, pathParts, startIndex, root, results);
        return results;
    }

    private static void findAllVariationsRecursive(File currentDir, String[] pathParts, int depth,
                                                   String currentPath, List<String> results) {
        if (depth == pathParts.length) {
            results.add(currentPath);
            return;
        }

        File[] entries = currentDir.listFiles();
        if (entries == null) {
            return;
        }

        String targetName = pathParts[depth];
        for (File entry : entries) {
            if (entry.getName().equalsIgnoreCase(targetName)) {
                String newPath = currentPath + (currentPath.endsWith("/") ? "" : "/") + entry.getName();
                findAllVariationsRecursive(entry, pathParts, depth + 1, newPath, results);
            }
        }
    }

    /**
     * Verify if a specific path variation exists
     * @param absolutePath The absolute path to check
     * @return boolean indicating if the path exists
     */
    public static boolean pathExists(String absolutePath) {
        return findFile(absolutePath) != null;
    }

    /**
     * Get the actual case-sensitive path if it exists
     * @param absolutePath The absolute path to resolve
     * @return The actual case-sensitive path or null if not found
     */
    public static String getActualPath(String absolutePath) {
        File file = findFile(absolutePath);
        return file != null ? file.getAbsolutePath() : null;
    }
}
