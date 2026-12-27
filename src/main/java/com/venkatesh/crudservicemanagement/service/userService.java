package com.venkatesh.crudservicemanagement.service;

import com.venkatesh.crudservicemanagement.exception.ResourceNotFoundException;
import com.venkatesh.crudservicemanagement.model.user;
import com.venkatesh.crudservicemanagement.repository.userRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class userService {

    private final userRepository userRepository;

    public userService(userRepository userRepository) {
        this.userRepository = userRepository;
    }
    // CREATE USER
    public user CreateUser(user User){
        return userRepository.save(User);
    }
    // GET THE USER INFORMATION USING BY ID
    public user getByID(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
    // TO UPDATE THE EXISTING RESOURCE
    @Transactional
    public user updateUser(Long id, user updatedUser){
        user existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        existingUser.setName(updatedUser.getName());
        existingUser.setStatus(updatedUser.getStatus());

        return userRepository.save(existingUser);
    }

    // TO DELETE THE RESOURCE
    @Transactional
    public void deleteUser(Long id){
        user existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userRepository.delete(existingUser);
    }

}
