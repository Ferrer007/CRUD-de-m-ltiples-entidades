package com.sena.database_connection.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.sena.database_connection.entities.Profile;
import com.sena.database_connection.repositories.ProfileRepository;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public List<Profile> findAll() {
        return profileRepository.findAll();
    }

    public Optional<Profile> findById(Long id) {
        return profileRepository.findById(id);
    }

    public Profile save(Profile profile) {
        return profileRepository.save(profile);
    }

    public Optional<Profile> update(Long id, Profile profileDetails) {
        return profileRepository.findById(id).map(existingProfile -> {
            existingProfile.setUsername(profileDetails.getUsername());
            existingProfile.setDescription(profileDetails.getDescription());
            existingProfile.setUser(profileDetails.getUser());
            return profileRepository.save(existingProfile);
        });
    }

    public boolean delete(Long id) {
        return profileRepository.findById(id).map(profile -> {
            profileRepository.delete(profile);
            return true;
        }).orElse(false);
    }
}