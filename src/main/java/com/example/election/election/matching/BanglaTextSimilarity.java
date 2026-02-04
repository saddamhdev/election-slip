package com.example.election.election.matching;

public class BanglaTextSimilarity {

    public static boolean isSimilar(String s1, String s2) {

        if (s1 == null || s2 == null) return false;

        s1 = normalize(s1);
        s2 = normalize(s2);

        int distance = levenshteinDistance(s1, s2);
        int maxLen = Math.max(s1.length(), s2.length());

        if (maxLen == 0) return true;

        double similarity = 1.0 - ((double) distance / maxLen);

        return similarity >= 0.40;
    }

    // 🔹 Normalize Bangla text
    private static String normalize(String s) {
        return s
                .replaceAll("\\s+", "")   // remove spaces
                .replaceAll("[।,]", "")   // remove Bangla punctuation
                .trim();
    }

    // 🔹 Levenshtein distance
    private static int levenshteinDistance(String a, String b) {

        int[][] dp = new int[a.length() + 1][b.length() + 1];

        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {

                int cost = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;

                dp[i][j] = Math.min(
                        Math.min(
                                dp[i - 1][j] + 1,
                                dp[i][j - 1] + 1
                        ),
                        dp[i - 1][j - 1] + cost
                );
            }
        }

        return dp[a.length()][b.length()];
    }
}

