package org.example.tpgitspring.repository;

import org.example.tpgitspring.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
