package fr.hadriel.services;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import fr.hadriel.repositories.EmployeeRepository;

@Service 
public class WacdoUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    public WacdoUserDetailsService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var employee = employeeRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User not found : " + username));

        return User.builder()
                .username(employee.getEmail())
                .password(employee.getPassword())
                .roles(employee.isAdministrator() ? "ADMIN" : "USER")
                .build();
    }
}
