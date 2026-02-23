package com.recordsystem.users.repository;

import com.recordsystem.users.model.User;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveUser(User user){
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        return jdbcTemplate.update(
                sql,
                user.getUsername(),
                user.getPassword() );
    }

    public User findByUsername(String username){
        String sql="SELECT * FROM users WHERE username = ? AND is_deleted = false";
        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(User.class),
                username);
    }

    public List<User> findAllActiveUsers(){
        String sql="SELECT * FROM users WHERE is_deleted= false";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }


}
