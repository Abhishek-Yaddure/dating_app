package com.example.dating_app.service;
import com.example.dating_app.entity.UserDetails;
import com.example.dating_app.repository.UserDetailsRepo;
import com.example.dating_app.response.MatchResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;

@Service
public class MatchService {

    @Autowired
    private UserDetailsRepo userRepository;

    @Autowired
    private UserDetailsRepo userRepo;

    public List<MatchResponse> findMatches(Long userId) {
        UserDetails user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String gender = user.getGender().name(); // Enum -> String

        // Convert float[] embedding to Postgres vector string
        String embeddingStr = Arrays.toString(user.getEmbedding())
                .replace("[", "[")
                .replace("]", "]");

        List<Object[]> results = userRepository.findTopMatches(embeddingStr, userId,gender);

        return results.stream()
                .map(row -> {
                    Long candidateId = ((Number) row[0]).longValue();
                    String name = row[1] != null ? row[1].toString() : null;
//                    String summary = row[2] != null ? row[2].toString() : null;
                    String publicSummary = row[3] != null ? row[3].toString() : null;
                    String sign = row[4] != null ? row[4].toString() : null;
                    int height = row[5] != null ? ((Number) row[5]).intValue() : 0;
                    String[] languages = row[6] != null ? (String[]) row[6] : new String[]{};
                    String[] lookingFor = row[7] != null ? (String[]) row[7] : new String[]{};

                    String education = row[8] != null ? row[8].toString() : null;

                    double embeddingScore = row[9] != null ? ((Number) row[9]).doubleValue() : 0.0;

                    UserDetails candidate = userRepository.findById(candidateId)
                            .orElse(null);
                    if (candidate == null) return null;

                    double attributeScore = calculateAttributeScore(user, candidate);

                    // Weighted score: 40% embedding + 70% attributes
                    double finalScore = (embeddingScore * 0.3) + (attributeScore * 0.7);

                    return new MatchResponse(
                            candidateId,
                            name,
//                            summary,
                            publicSummary,
                            candidate.getSign() != null ? candidate.getSign().name() : null,
                            Math.round(finalScore * 100),
                            candidate.getLanguages(),
                            candidate.getLookingFor(),
                            education,
                            height


                    );
                })
                .filter(Objects::nonNull)
                .sorted(Comparator.comparingLong(MatchResponse::getMatchPercentage).reversed())
                .toList();
    }

    private double calculateAttributeScore(UserDetails user, UserDetails candidate) {
        double score = 0.0;
        double totalWeight = 0.0;

        // 1. Zodiac - 20% of attribute score
        totalWeight += 0.3;
        String userSign = user.getSign().toString();
        String candidateSign = candidate.getSign().toString();

        // Convert to Title Case (first letter uppercase, rest lowercase)
        userSign = userSign.substring(0, 1).toUpperCase() + userSign.substring(1).toLowerCase();
        candidateSign = candidateSign.substring(0, 1).toUpperCase() + candidateSign.substring(1).toLowerCase();

        List<String> compatible = zodiacCompatibility.get(userSign);
        if (compatible != null && compatible.contains(candidateSign)) {
            score += 0.2;
        }

        // 2. Looking For - 20%
        totalWeight += 0.2;
        if (user.getLookingFor() != null && candidate.getLookingFor() != null) {
            boolean hasCommonLookingFor = user.getLookingFor().stream()
                    .anyMatch(candidate.getLookingFor()::contains);

            if (hasCommonLookingFor) {
                score += 0.2;
            }
        }

        // 3. Age - 10%
        totalWeight += 0.1;
        int userAge = calculateAge(user.getDob());
        int candidateAge = calculateAge(candidate.getDob());
        if (Math.abs(userAge - candidateAge) <= 5) score += 0.1;

        // 4. Language - 10%
        totalWeight += 0.1;
        totalWeight += 0.1;
        if (user.getLanguages() != null && candidate.getLanguages() != null) {
            boolean hasCommonLanguage = user.getLanguages().stream()
                    .anyMatch(candidate.getLanguages()::contains);

            if (hasCommonLanguage) {
                score += 0.1;
            }
        }

        return totalWeight > 0 ? (score / totalWeight) : 0.0;
    }

    private int calculateAge(LocalDate dob) {
        return dob != null ? Period.between(dob, LocalDate.now()).getYears() : 0;
    }

    private String arrayToPgVector(float[] embedding) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < embedding.length; i++) {
            sb.append(embedding[i]);
            if (i < embedding.length - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    private static final Map<String, List<String>> zodiacCompatibility = Map.ofEntries(
            Map.entry("Aries", List.of("Leo", "Sagittarius", "Gemini", "Aquarius")),
            Map.entry("Taurus", List.of("Virgo", "Capricorn", "Cancer", "Pisces")),
            Map.entry("Gemini", List.of("Libra", "Aquarius", "Aries", "Leo")),
            Map.entry("Cancer", List.of("Scorpio", "Pisces", "Taurus", "Virgo")),
            Map.entry("Leo", List.of("Aries", "Sagittarius", "Gemini", "Libra")),
            Map.entry("Virgo", List.of("Taurus", "Capricorn", "Cancer", "Scorpio")),
            Map.entry("Libra", List.of("Gemini", "Aquarius", "Leo", "Sagittarius")),
            Map.entry("Scorpio", List.of("Cancer", "Pisces", "Virgo", "Capricorn")),
            Map.entry("Sagittarius", List.of("Aries", "Leo", "Libra", "Aquarius")),
            Map.entry("Capricorn", List.of("Taurus", "Virgo", "Scorpio", "Pisces")),
            Map.entry("Aquarius", List.of("Gemini", "Libra", "Aries", "Sagittarius")),
            Map.entry("Pisces", List.of("Cancer", "Scorpio", "Taurus", "Capricorn"))
    );
}
