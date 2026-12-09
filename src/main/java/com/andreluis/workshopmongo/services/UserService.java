
package com.andreluis.workshopmongo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.andreluis.workshopmongo.domain.User;
import com.andreluis.workshopmongo.dto.UserDTO;
import com.andreluis.workshopmongo.repository.UserRepository;
import com.andreluis.workshopmongo.services.exception.ObjectNotFoundException;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public List<User> findAll() {
        return repo.findAll();
    }

    public User findById(String id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException(
                        "Objeto não encontrado. Id: " + id));

        return user;
    }
    
    public  User insert(User obj) {
    	return repo.insert(obj);
    }
    
    public void delete (String id) {
    	findById(id);
    	repo.deleteById(id);
    }

    public User fromDTO(UserDTO objDTO){
    	return new User (objDTO.getId(),objDTO.getName(),objDTO.getEmail());	
    }
    
    
    
    
}
