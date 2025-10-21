package com.crudapp.dao;

import com.crudapp.model.User;
import java.util.List;

public interface UserDao {
        void save(User user);
        User findById(Long id);
        List<User> findAll();
        void update(User user);
        void delete(Long id);
}
