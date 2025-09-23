package com.muerte.lenta.repository;


import com.muerte.lenta.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    User findByDocumentNumber(String document);
}


