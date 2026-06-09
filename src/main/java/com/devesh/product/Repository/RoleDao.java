package com.devesh.product.Repository;

import com.devesh.product.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleDao extends JpaRepository<Role,Integer> {


    Role findByName(String roleUser);
}
