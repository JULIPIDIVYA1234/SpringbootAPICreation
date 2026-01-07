package com.example.demo;

//import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


  
@RestController
public class HelloController {
	/** List<User> users = new ArrayList<>(); **/
	  
    @GetMapping("/hello")
	public String hello() {
		return "Hello from Spring Boot";
	}
    
   /** @PostMapping("/hello")
    public String helloPost() {
    	return "Hello from POST API";
    } **/
    
   /** @PostMapping("/hello")
    public String postHello(@RequestBody String name) {
    	return "Hello"+name;
    	
        }   
         	**/
  /**  @PostMapping("/hello")
    public String postHello(@RequestBody NameRequest request) {
    	return "Hello" + request.getName();
    }
    
    @GetMapping("/hello/{name}")
    public String  helloWithPath(@PathVariable String name) {
    	return "Hello"+name;
    }
    @GetMapping("/hello")
    public String helloWithQuery(@RequestParam String name) {
    	return "Hello"+name;
    }
    
    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
    	users.add(user);
    	return user;
    }
    
    @GetMapping("/users")
    public List<User> getAllUsers(){
    	return users;
    }
    
    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User updatedUser) {
    	for(User user:users) {
    		if(user.getId()==id) {
    			user.setName(updatedUser.getName());
    			return user;
    		}
    	}
    	return null;
    }
    
    @DeleteMapping("users/{id}")
    public String deleteUser(@PathVariable int id) {
    	for(User user:users) {
    		if(user.getId()==id) {
    			users.remove(user);
    			return "User deleted successfully";
    		}
    	}
    	return "User not found";
    }  **/
}




