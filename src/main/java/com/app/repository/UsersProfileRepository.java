package com.app.repository;

import com.app.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsersProfileRepository extends JpaRepository<UserDetails, Long> {

    public List<UserDetails> findAllByEmailId(String emailId);

    public List<UserDetails> findAllByAge(int age);


}
