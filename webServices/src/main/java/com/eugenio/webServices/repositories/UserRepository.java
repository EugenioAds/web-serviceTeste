package com.eugenio.webServices.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eugenio.webServices.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
