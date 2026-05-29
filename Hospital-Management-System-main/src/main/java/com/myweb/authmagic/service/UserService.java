package com.myweb.authmagic.service;

import com.myweb.authmagic.models.MyUser;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;

    public UserService(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(MyUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // Encrypt password
        saveUserToDb(user);
    }

    public MyUser getUserFromDb(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        List<MyUser> users = jdbcTemplate.query(sql,
                new Object[]{username},
                new BeanPropertyRowMapper<>(MyUser.class));

        return users.isEmpty() ? null : users.get(0);
    }

    public void saveUserToDb(MyUser user) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword());
    }
}
