package org.example.controllers;

import org.example.dto.UserDto;
import org.example.entity.Instrument;
import org.example.entity.Profile;
import org.example.dto.ProfileDto;
import org.example.services.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class ProfileController {

    private final ProfileService service;

    @Autowired
    public ProfileController(ProfileService service){
        this.service = service;
    }

    @GetMapping("/profiles/{id}")
    public Optional<Profile> getById(@PathVariable UUID id){
        return service.search(id);
    }

    @DeleteMapping("/profiles")
    public ResponseEntity<ProfileDto.DeleteSuccessful> delete(@RequestBody ProfileDto.ProfileDeleteRequest request){
        Optional<Profile> profileOpt = service.search(request.getProfileId());
        if (profileOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        Profile profile = profileOpt.get();
        if (profile.getOwner().equals(request.getUserId())){
            return ResponseEntity.ok(ProfileDto.DeleteSuccessful.from(profile));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/profiles")
    public ResponseEntity<Profile> create(@RequestBody ProfileDto.ProfileCreateRequest profileDto){
        return ResponseEntity.ok(service.create(profileDto));
    }

    @GetMapping("/profiles")
    public List<Profile> getAll(){
        return service.getAll();
    }

    @GetMapping("/profiles/filter/{inst}/{gen}")
    public List<ProfileDto.ShortInfo> getFilterAll(@PathVariable String inst, @PathVariable String gen){
        List<Profile> profiles = service.getAll();
        List<Profile> filterProfiles = profiles.stream()
                .filter(profile -> profile.getInstrument().getName().equals(inst))
                .filter(profile -> profile.getGenre().getName().equals(gen))
                .collect(Collectors.toList());
        return ProfileDto.ShortInfo.fromList(filterProfiles);
    }

    @GetMapping("/profiles/filter/{inst}")
    public List<ProfileDto.ShortInfo> getFiletAllInst(@PathVariable String inst){
        List<Profile> filterProfiles = service.getAll().stream()
                .filter(profile -> profile.getInstrument().getName().equals(inst))
                .collect(Collectors.toList());
        return ProfileDto.ShortInfo.fromList(filterProfiles);
    }

    @GetMapping("/profiles/filter/{genre}")
    public List<ProfileDto.ShortInfo> getFiletAllGenre(@PathVariable String genre){
        List<Profile> filterProfiles = service.getAll().stream()
                .filter(profile -> profile.getGenre().getName().equals(genre))
                .collect(Collectors.toList());
        return ProfileDto.ShortInfo.fromList(filterProfiles);
    }
}
