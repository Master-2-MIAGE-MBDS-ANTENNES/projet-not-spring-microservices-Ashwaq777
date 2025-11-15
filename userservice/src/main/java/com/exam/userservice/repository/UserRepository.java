package com.exam.userservice.repository;

import com.exam.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Pas besoin d'ajouter de méthodes pour l'instant, JpaRepository fournit :
    // save, findAll, findById, delete, etc.
}
