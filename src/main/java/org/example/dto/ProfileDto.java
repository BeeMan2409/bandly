package org.example.dto;

import org.example.entity.Profile;

import java.util.UUID;

public class ProfileDto {

    public static class ProfileCreateRequest{
        private String name;
        public enum Type { MUSICIAN, BAND }
        private Type profileType;
        private String owner;

        public ProfileCreateRequest(){}

        public String getName() {return name;}
        public Type getType() {return profileType;}
        public String getOwner() {return owner;}
        public void setName(String name) {this.name = name;}
        public void setType(Type type) {this.profileType = type;}
        public void setOwner(String owner) {this.owner = owner;}
    }

    public static class ProfileDeleteRequest{
        private UUID userId;
        private UUID profileId;

        public ProfileDeleteRequest(){}

        public UUID getUserId() {
            return userId;
        }

        public void setUserId(UUID userId) {
            this.userId = userId;
        }

        public UUID getProfileId() {
            return profileId;
        }

        public void setProfileId(UUID profileId) {
            this.profileId = profileId;
        }
    }

    public static class DeleteSuccessful{
        private UUID id;

        public DeleteSuccessful(UUID id){
            this.id = id;
        }

        public static DeleteSuccessful from(Profile profile){
            return new DeleteSuccessful(profile.getId());
        }
    }

}
