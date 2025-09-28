package com.project.spring_boot.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.spring_boot.dao.DAO;
import com.project.spring_boot.entities.User;
import com.project.spring_boot.exceptions.ResourceAlreadyExist;
import com.project.spring_boot.exceptions.ResourceNotFoundException;
import com.project.spring_boot.repositories.UserRepository;


@Service
public class UserService implements DAO<User> {

    @Autowired
    private UserRepository userRepository;


    @Override
    public User create(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ResourceAlreadyExist("User with email '" + user.getEmail() + "' already exists.");
        }
        return userRepository.save(user);
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User with ID " + id + " not found"));
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(Long id, User user) {
        User existing = findById(id);
        existing.setName(user.getName());
        return userRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        User existing = findById(id);
        userRepository.delete(existing);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User with email '" + email + "' not found"));
    }
}
