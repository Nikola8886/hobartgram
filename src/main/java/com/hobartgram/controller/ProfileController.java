package com.hobartgram.controller;

import com.hobartgram.dto.UserProfileForm;
import com.hobartgram.entity.User;
import com.hobartgram.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.UUID;

@Controller
public class ProfileController {

	private final UserRepository userRepository;

	public ProfileController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	// Show profile page for the currently logged-in user
	@GetMapping("/profile")
	public String showProfile(Model model, Principal principal) {
		if (principal == null) {
			// should normally be blocked by security, but just in case
			return "redirect:/login";
		}

		User user = userRepository.findByUsername(principal.getName())
			.orElseThrow(() -> new IllegalStateException("User not found"));

		if (!model.containsAttribute("profileForm")) {
			UserProfileForm form = new UserProfileForm();
			form.setUsername(user.getUsername());
			form.setProfileImageUrl(user.getProfileImageUrl());
			model.addAttribute("profileForm", form);
		}

		return "profile"; // profile.html template
	}

	// Handle profile picture update
	@PostMapping("/profile")
	public String updateProfile(
		@ModelAttribute("profileForm") UserProfileForm profileForm,
		@RequestParam(name = "profileImageFile", required = false) MultipartFile profileImageFile,
		Principal principal,
		RedirectAttributes redirectAttributes
	) {
		if (principal == null) {
			return "redirect:/login";
		}

		User user = userRepository.findByUsername(principal.getName())
			.orElseThrow(() -> new IllegalStateException("User not found"));

		// If a new image file is uploaded, save it
		if (profileImageFile != null && !profileImageFile.isEmpty()) {
			try {
				String uploadRoot = System.getProperty("user.dir") + "/uploads/profile/";
				Files.createDirectories(Paths.get(uploadRoot));

				String originalName = profileImageFile.getOriginalFilename();
				String extension = "";
				if (originalName != null && originalName.contains(".")) {
					extension = originalName.substring(originalName.lastIndexOf("."));
				}

				String filename = "profile_" + user.getId() + "_" + UUID.randomUUID() + extension;
				Path targetPath = Paths.get(uploadRoot, filename);
				Files.copy(profileImageFile.getInputStream(), targetPath);

				// public URL
				String publicPath = "/uploads/profile/" + filename;
				user.setProfileImageUrl(publicPath);

			} catch (IOException e) {
				e.printStackTrace();
				redirectAttributes.addFlashAttribute("flashError", "Could not save profile image.");
			}
		}

		// we’re not changing username here, just the image
		userRepository.save(user);

		redirectAttributes.addFlashAttribute("flashMessage", "Profile updated successfully.");
		return "redirect:/profile";
	}
}
