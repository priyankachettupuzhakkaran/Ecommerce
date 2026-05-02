package com.priyanka.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.priyanka.userservice.entity.UserRole;
@Repository
public interface RoleRepository extends JpaRepository<UserRole, Integer> {

	UserRole findByName(String role);

}
