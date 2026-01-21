package com.codegnan.service;

import com.codegnan.dao.*;

public class UserServiceImpl implements UserService {
    private UserDao dao=new UserDaoImpl();
    public String login(String u,String p){
        return dao.validate(u,p);
    }
}
