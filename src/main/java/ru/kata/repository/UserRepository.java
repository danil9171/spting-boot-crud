package ru.kata.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kata.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
