package com.coding.repo;

import com.coding.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long> {

    public boolean existsByEmail(String email);

    public UserEntity findByEmailAndPwd(String email, String pwd);

    public UserEntity findByEmail(String email);
}
