package com.app.repository;

import com.app.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<UserDetails,Long> {

    Optional<UserDetails> findByEmailIdAndPassword(String emailId, String password);
}
