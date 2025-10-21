package com.daylightAcademy.DaylightAcademy.Repository;

import com.daylightAcademy.DaylightAcademy.Entity.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends jpaRepository<User, Long> {

    Optional<User> findById(long id);
}
