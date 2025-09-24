package com.example.dating_app.repository;

import com.example.dating_app.entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserDetails, Long> {

//    @Query(value = """
//    SELECT id, first_name, summary, public_summary,
//           (1 - (embedding <-> CAST(:embedding AS vector))) AS similarity
//    FROM user_details
//    WHERE id != :userId
//      AND LOWER(gender) != LOWER(:gender)
//    ORDER BY similarity DESC
//    LIMIT 10
//""", nativeQuery = true)
//    List<Object[]> findTopMatches(@Param("embedding") String embedding,
//                                  @Param("userId") Long userId,
//                                  @Param("gender") String gender);


    @Query(value = """
    SELECT ud.id,
           ud.first_name,
           ud.summary,
           ud.public_summary,
           ud.zodiac_sign,
           ud.height,
           ARRAY_REMOVE(ARRAY_AGG(DISTINCT ul.language), NULL) AS languages,
           ARRAY_REMOVE(ARRAY_AGG(DISTINCT ulf.looking_for), NULL) AS looking_for,
           ud.education,
           (1 - (ud.embedding <#> CAST(:embedding AS vector))) AS similarity
    FROM user_details ud
    LEFT JOIN user_languages ul ON ul.user_id = ud.id
    LEFT JOIN user_looking_for ulf ON ulf.user_id = ud.id
    WHERE ud.id != :userId
      AND LOWER(ud.gender) != LOWER(:gender)
    GROUP BY ud.id, ud.first_name, ud.summary, ud.public_summary, ud.zodiac_sign,ud.education,ud.height, similarity
    ORDER BY similarity DESC
    LIMIT 20
""", nativeQuery = true)
    List<Object[]> findTopMatches(@Param("embedding") String embedding,
                                  @Param("userId") Long userId,
                                  @Param("gender") String gender);

//    @Query(value = """
//                WITH matched_users AS (
//                    SELECT
//                        ud.id,
//                        ud.first_name,
//                        ud.summary,
//                        ud.public_summary,
//                        ud.zodiac_sign,
//                        ud.education,
//                        ud.height,
//                        ud.dob,
//
//                        ARRAY_REMOVE(ARRAY_AGG(DISTINCT ul.language), NULL) AS languages,
//                        ARRAY_REMOVE(ARRAY_AGG(DISTINCT ulf.looking_for), NULL) AS looking_for,
//
//                        -- Embedding similarity (0..1)
//                        (1 - (ud.embedding <-> CAST(:embedding AS vector))) AS embedding_similarity,
//
//                        -- Zodiac match (1 if same, else 0)
//                     --    CASE
//                     --      WHEN zodiac_sign IS NOT NULL AND LOWER(ud.zodiac_sign::text) = LOWER(:zodiacSign)
//                     --    THEN 1 ELSE 0
//                     --     END AS zodiac_match,
//
//                        CASE
//                                        WHEN :zodiacSign ILIKE 'Aries' AND ud.zodiac_sign IN ('Leo', 'Sagittarius', 'Gemini', 'Aquarius') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Taurus' AND ud.zodiac_sign IN ('Virgo', 'Capricorn', 'Cancer', 'Pisces') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Gemini' AND ud.zodiac_sign IN ('Libra', 'Aquarius', 'Aries', 'Leo') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Cancer' AND ud.zodiac_sign IN ('Scorpio', 'Pisces', 'Taurus', 'Virgo') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Leo' AND ud.zodiac_sign IN ('Aries', 'Sagittarius', 'Gemini', 'Libra') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Virgo' AND ud.zodiac_sign IN ('Taurus', 'Capricorn', 'Cancer', 'Scorpio') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Libra' AND ud.zodiac_sign IN ('Gemini', 'Aquarius', 'Leo', 'Sagittarius') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Scorpio' AND ud.zodiac_sign IN ('Cancer', 'Pisces', 'Virgo', 'Capricorn') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Sagittarius' AND ud.zodiac_sign IN ('Aries', 'Leo', 'Libra', 'Aquarius') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Capricorn' AND ud.zodiac_sign IN ('Taurus', 'Virgo', 'Scorpio', 'Pisces') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Aquarius' AND ud.zodiac_sign IN ('Gemini', 'Libra', 'Aries', 'Sagittarius') THEN 1
//                                        WHEN :zodiacSign ILIKE 'Pisces' AND ud.zodiac_sign IN ('Cancer', 'Scorpio', 'Taurus', 'Capricorn') THEN 1
//                                        ELSE 0
//                                    END AS zodiac_match,
//
//
//                                    -- Age similarity (1 if within ±2 years, 0.5 if within ±5 years, else 0)
//                        CASE
//                            WHEN ud.dob IS NULL THEN 0
//                            ELSE
//                                CASE
//                                    WHEN ABS(EXTRACT(YEAR FROM AGE(ud.dob)) - :userAge) <= 2 THEN 1
//                                    WHEN ABS(EXTRACT(YEAR FROM AGE(ud.dob)) - :userAge) <= 5 THEN 0.5
//                                    ELSE 0
//                                END
//                        END AS age_similarity,
//
//                        -- Language match % overlap
//                        (
//                            SELECT
//                                CASE WHEN COUNT(*) > 0
//                                    THEN COUNT(*)::float / NULLIF(array_length(:languages, 1), 0)
//                                    ELSE 0
//                                END
//                            FROM user_languages ul2
//                            WHERE ul2.user_id = ud.id
//                              AND ul2.language = ANY(:languages)
//                        ) AS language_match,
//
//                        -- Looking-for match % overlap
//                        (
//                            SELECT
//                                CASE WHEN COUNT(*) > 0
//                                    THEN COUNT(*)::float / NULLIF(array_length(:lookingFor, 1), 0)
//                                    ELSE 0
//                                END
//                            FROM user_looking_for ulf2
//                            WHERE ulf2.user_id = ud.id
//                              AND ulf2.looking_for = ANY(:lookingFor)
//                        ) AS looking_for_match
//
//                    FROM user_details ud
//                    LEFT JOIN user_languages ul ON ul.user_id = ud.id
//                    LEFT JOIN user_looking_for ulf ON ulf.user_id = ud.id
//                    WHERE ud.id != :userId
//                      AND LOWER(ud.gender::text) != LOWER(:gender)
//                    GROUP BY ud.id, ud.first_name, ud.summary, ud.public_summary, ud.zodiac_sign, ud.education, ud.height, ud.dob, ud.embedding
//                )
//
//                SELECT *,
//                    -- Weighted Final Score
//                    (
//                        (embedding_similarity * 0.30) +
//                        (zodiac_match * 0.30) +
//                        (age_similarity * 0.10) +
//                        (language_match * 0.10) +
//                        (looking_for_match * 0.20)
//                    ) AS final_score
//                FROM matched_users
//                ORDER BY final_score DESC
//                LIMIT 20
//            """, nativeQuery = true)
//    List<Object[]> findTopMatches(
//            @Param("embedding") String embedding,
//            @Param("userId") Long userId,
//            @Param("gender") String gender,
//            @Param("zodiacSign") String zodiacSign,
//            @Param("userAge") Integer userAge,
//            @Param("languages") String[] languages,
//            @Param("lookingFor") String[] lookingFor
//    );






    @Modifying
    @Query(value = "UPDATE user_details SET embedding = CAST(:embedding AS vector) WHERE id = :id",
            nativeQuery = true)
    void updateEmbedding(@Param("id") Long id, @Param("embedding") String embedding);



}
