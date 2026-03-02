package com.recordsystem.users.repository;

import com.recordsystem.users.exception.UserNotFoundException;
import com.recordsystem.users.model.User;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Repository
public class CommonRepository {

    private JdbcTemplate jdbcTemplate;

    public CommonRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveUser(User user){
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        return jdbcTemplate.update(
                sql,
                user.getUsername(),
                user.getPassword() );
    }

    public User findByUsername(String username) {
        String sql = """
            SELECT * FROM users
            WHERE username = ?
            AND is_deleted = FALSE
            """;
        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    new BeanPropertyRowMapper<>(User.class),
                    username
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<User> findAllActiveUsers(){
        String sql="SELECT * FROM users WHERE is_deleted= false";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }

    public User blockUserByUsername(String username){
        String sql = """
        UPDATE users
        SET status = 'BLOCK'
        WHERE username = ?
        AND is_deleted = FALSE
        """;
        int rows = jdbcTemplate.update(sql, username);

        if (rows == 0) {
            return null;
        }

        return findByUsername(username);
    }

    public User unBlockUserByUsername(String username){
        String sql = """
        UPDATE users
        SET status = 'ACTIVE'
        WHERE username = ?
        AND is_deleted = FALSE
        """;
        int rows = jdbcTemplate.update(sql, username);

        if (rows == 0) {
            return null;
        }

        return findByUsername(username);
    }

    public User deleteUser(String username){
        User user=findByUsername(username);
        String sql= """
                UPDATE users
                SET is_deleted=TRUE
                WHERE username=?
                """;
        int i=jdbcTemplate.update(sql,username);
        if(i==0)
            return null;
        user.setDeleted(true);
        return user;
    }
}
