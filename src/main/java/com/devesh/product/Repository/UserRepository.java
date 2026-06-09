package com.devesh.product.Repository;

import com.devesh.product.dto.Req.UserReq;
import com.devesh.product.dto.Res.UserRes;
import com.devesh.product.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    @Query(" select u from User as u")
    List<User> getAllUsers();

    @Query("select u from User as u where u.id=:id")
    Optional<User> getsById(@Param("id") int id);

    @Modifying
    @Transactional
    @Query(" Update User as u " +
            "set u.email=:email " +
            "where u.id=:id")
    void updateEmail(@Param("email") String email,@Param("id") int id);

    @Query("select new com.devesh.product.dto.Res.UserRes(u.id,u.name,u.phone,u.email,u.status,u.profilePicture,u.password) " +
            "from User as u " +
            "where u.id=:id")
    Optional<UserRes> getusById(int id);

    Optional<User> findByEmail(String email);

    Optional<User> findByPhone(String phone);

    boolean existsByEmailOrPhone(String email,String phone);

    Optional<User> findByPhoneOrEmail(String phone,String email);

}
