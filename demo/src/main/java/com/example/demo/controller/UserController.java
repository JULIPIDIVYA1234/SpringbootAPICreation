package com.example.demo.controller;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

	import com.example.demo.entity.UserEntity;
	import com.example.demo.service.UserService;

	@RestController
	@RequestMapping("/users")
	public class UserController {

	    @Autowired
	    private UserService userService;

	    @PostMapping
	    public UserEntity createUser(@RequestBody UserEntity user) {
	        return userService.saveUser(user);
	    }

	    @GetMapping("/{id}")
	    public UserEntity getUserById(@PathVariable Integer id) {
	        return userService.getUserById(id);
	        
	    }
	}

