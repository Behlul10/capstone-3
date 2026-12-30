package org.yearup.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.repository.ProfileRepository;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;
import java.util.List;

@RestController
@PreAuthorize("isAuthenticated()")
@RequestMapping("profile")
@CrossOrigin
public class ProfileController {

    private final UserService userService;
    private ProfileService profileService;
    private ProfileRepository profileRepository;

    public ProfileController(ProfileService profileService, ProfileRepository profileRepository, UserService userService) {
        this.profileRepository = profileRepository;
        this.profileService = profileService;
        this.userService = userService;
    }

    @GetMapping
    public Profile getProfile(Principal principal) {
        User user = userService.getByUserName(principal.getName());
        return profileRepository.findById(user.getId()).orElse(null);
    }

    @PutMapping
    public Profile putProfile(@RequestBody Profile profile, Principal principal) {
        User user = userService.getByUserName(principal.getName());
        profile.setUserId(user.getId());
        return profileRepository.save(profile);
    }
}
