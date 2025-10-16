package com.daylightAcademy.DaylightAcademy.Repository;

import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends jpaRepository<User, Long> {

}
