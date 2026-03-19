package com.sheetalandjava.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sheetalandjava.entity.User;
import com.sheetalandjava.repo.UserRepository;

@Service
public class CustomUserService implements UserDetailsService {
	
	@Autowired
	UserRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Optional<User> byUsername= repository.findByUsername(username);
		
		if(byUsername.isPresent())
		{
			User user=byUsername.get();
			return org.springframework.security.core.userdetails
					.User.withUsername(user.getUsername())
					.password(user.getPassword()).
					roles(user.getRole()).build();
            
		}
		throw new RuntimeException("Not found");
	}

}
