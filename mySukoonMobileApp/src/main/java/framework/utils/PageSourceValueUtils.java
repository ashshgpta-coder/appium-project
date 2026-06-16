package framework.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PageSourceValueUtils {

    private static final Pattern ATTRIBUTE_PATTERN =
            Pattern.compile("(text|name|label|content-desc|value)=\"([^\"]*)\"");

    private PageSourceValueUtils() {
    }

    public static String extractNodeValue(String pageSource, String nodeIdentifier) {
        if (isBlank(pageSource) || isBlank(nodeIdentifier)) {
            return "";
        }

        Pattern nodePattern = Pattern.compile(
                "<[^>]*" + Pattern.quote(nodeIdentifier) + "[^>]*>",
                Pattern.DOTALL);
        Matcher nodeMatcher = nodePattern.matcher(pageSource);

        while (nodeMatcher.find()) {
            String node = nodeMatcher.group();
            String value = firstAttributeValue(node, "text", "value", "label", "content-desc", "name");
            if (!isBlank(value)) {
                return value.trim();
            }
        }

        return "";
    }

    public static String normalizeDigits(String value) {
        if (value == null) {
            return "";
        }

        return value.replaceAll("\\D+", "");
    }

    public static String lastDigits(String value, int count) {
        String digits = normalizeDigits(value);
        if (digits.isEmpty() || count <= 0) {
            return "";
        }

        if (digits.length() <= count) {
            return digits;
        }

        return digits.substring(digits.length() - count);
    }

    private static String firstAttributeValue(String node, String... attributeNames) {
        for (String attributeName : attributeNames) {
            Matcher attributeMatcher = Pattern.compile(
                    attributeName + "=\"([^\"]*)\"").matcher(node);
            if (attributeMatcher.find()) {
                return attributeMatcher.group(1);
            }
        }

        Matcher fallbackMatcher = ATTRIBUTE_PATTERN.matcher(node);
        if (fallbackMatcher.find()) {
            return fallbackMatcher.group(2);
        }

        return "";
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
