package com.tutorial.mybatis.mapper;

import com.tutorial.mybatis.model.Users;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UsersMapper {

   // @Select("select * from users")
    List<Users> findAll();

/*    @Insert(value = "INSERT INTO users (name, salary)\n" +
            "VALUES (#{name}, ${salary})")*/
/*    @SelectKey(statement = "select last_insert_id()", keyProperty = "id",
            before = false, resultType = Integer.class)*/
    void insert(Users user);


    @Update("UPDATE users SET name = #{user.name} WHERE name = #{name}")
    int update(@Param("user") Users user, @Param("name") String name);

    @Delete("delete from users where name =#{name}")
    void delete(@Param("name") String name);

}

