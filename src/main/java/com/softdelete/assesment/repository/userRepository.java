package com.softdelete.assesment.repository;

import com.softdelete.assesment.entity.User;
import com.softdelete.assesment.enums.status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface userRepository extends JpaRepository<User,Long> {
    List<User> findByStatus(status status);
}
