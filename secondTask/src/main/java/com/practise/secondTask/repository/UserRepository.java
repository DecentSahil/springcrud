package com.practise.secondTask.repository;

import com.practise.secondTask.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
    public User deleteByRollno(int rollno);
    public User findByRollno(int rollno);
}
