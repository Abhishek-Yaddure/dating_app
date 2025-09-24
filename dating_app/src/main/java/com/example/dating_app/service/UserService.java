package com.example.dating_app.service;

import com.example.dating_app.entity.UserDetails;
import com.example.dating_app.repository.UserDetailsRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;

@Service
public class UserService {
    @Autowired
    private UserDetailsRepo  repository;



//    private final UserDetailsRepo repository;
//
//    public UserService(UserDetailsRepo repository) {
//        this.repository = repository;
//    }
    @Autowired
    private  EmbeddingService embeddingService;



    @Transactional
    public UserDetails createUser(UserDetails request) {
        UserDetails user = new UserDetails();
        user.setFirstName(request.getFirstName());
        user.setGender(request.getGender());
        user.setDob(request.getDob());
        user.setHeight(request.getHeight());
        user.setLanguages(request.getLanguages());
        user.setSign(request.getSign());
        user.setLookingFor(request.getLookingFor());
        user.setEducation(request.getEducation());
        user.setSummary(request.getSummary());
        user.setPublicSummary(request.getPublicSummary());

        float[] embedding = null;
        if (request.getSummary() != null && !request.getSummary().isBlank()) {
            embedding = embeddingService.generateEmbedding(request.getSummary());
        }

        float[] originalEmbedding = embedding;
        user.setEmbedding(null);

        UserDetails savedUser = repository.save(user);

        if (originalEmbedding != null) {
            String embeddingStr = Arrays.toString(originalEmbedding);
            repository.updateEmbedding(savedUser.getId(), embeddingStr);
            savedUser.setEmbedding(originalEmbedding); // keep it in memory for return
        }

//        if (request.getSummary() != null && !request.getSummary().isBlank()) {
//            float[] embedding = embeddingService.generateEmbedding(request.getSummary());
//            user.setEmbedding(embedding);
//        }
        return  repository.save(user);
    }

    public UserDetails getUserById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    public void embedding(String summary) {
        if (summary != null && !summary.isBlank()) {
            System.out.println(Arrays.toString(embeddingService.generateEmbedding(summary)));
        }
    }

    public void addProfilePhoto(Long userId, MultipartFile file) {

        UserDetails user = repository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        try {
            user.setProfilePicture(file.getBytes());
            repository.save(user);
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload file", e);
        }
    }


    public byte[] getProfilePhoto(Long userId) {

        UserDetails user = repository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        return user.getProfilePicture();
    }
}
