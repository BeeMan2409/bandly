package org.example.db;

import org.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserDB extends JpaRepository<User, UUID> {

    public Optional<User> findByName(String name);

}
