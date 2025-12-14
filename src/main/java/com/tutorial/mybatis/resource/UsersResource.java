package com.tutorial.mybatis.resource;

import com.tutorial.mybatis.mapper.UsersMapper;
import com.tutorial.mybatis.model.Users;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/users")
public class UsersResource {

    private UsersMapper usersMapper;

    public UsersResource(UsersMapper usersMapper) {
        this.usersMapper = usersMapper;
    }

    @GetMapping("/all")
    public List<Users> getAll(){
        return usersMapper.findAll();
    }

    @GetMapping("/insert")
    public List<Users> insert(){

        Users user = new Users();
        user.setName("test");
        user.setSalary(16123l);
        usersMapper.insert(user);
        return usersMapper.findAll();
    }

    @GetMapping("/update/{name}")
    public List<Users> update(@PathVariable String name){
        List<Users> users = usersMapper.findAll();

        Users u = users.stream().filter(x -> x.getName().equals(name)).findFirst().get();
        u.setName("updatedUser");

        usersMapper.update(u, name);
        return usersMapper.findAll();
    }

    @GetMapping("/delete/{name}")
    public List<Users> delete(@PathVariable String name){
        usersMapper.delete(name);
        return usersMapper.findAll();
    }

}
