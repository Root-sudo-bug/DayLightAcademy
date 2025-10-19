package com.daylightAcademy.DaylightAcademy.Repository;

import com.daylightAcademy.DaylightAcademy.Entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends jpaRepository<User, Long> {

}
