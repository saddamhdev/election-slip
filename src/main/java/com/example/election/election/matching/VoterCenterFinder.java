package com.example.election.election.matching;
import java.util.List;

public class VoterCenterFinder {

    private static final double THRESHOLD = 0.50;

    public static VoterAreaCenter findCenter(
            String inputText,
            List<VoterAreaCenter> data
    ) {

        VoterAreaCenter bestMatch = null;
        double bestScore = 0;

        for (VoterAreaCenter row : data) {

            double score = BanglaSimilarityUtil.similarity(
                    inputText,
                    row.getVoterArea()
            );

            if (score > bestScore) {
                bestScore = score;
                bestMatch = row;
            }
        }

        return (bestScore >= THRESHOLD) ? bestMatch : null;
    }
}
