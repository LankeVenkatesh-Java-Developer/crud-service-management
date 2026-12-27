package com.venkatesh.crudservicemanagement.controller;

import com.venkatesh.crudservicemanagement.model.user;
import com.venkatesh.crudservicemanagement.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/api")
public class usercontroller {

    private userService userService;

    @Autowired
    public void setUserService(userService userService) {
        this.userService = userService;
    }

    @PostMapping("/createuser")
    public user CreateUser(@RequestBody user user){
       return  userService.CreateUser(user);

    }

    @GetMapping("/getuser/{id}")
    public user getUserById(@PathVariable Long id){
        return userService.getByID(id);
    }

    @PutMapping("/updateuser/{id}")
    public user updateUser(@PathVariable Long id, @RequestBody user updatedUser){
        return userService.updateUser(id, updatedUser);
    }

    @DeleteMapping("/deleteuser/{id}")
    public String deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return "User deleted successfully with id: " + id;
    }

}
