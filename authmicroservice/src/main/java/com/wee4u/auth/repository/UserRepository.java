package com.wee4u.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wee4u.auth.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

}
