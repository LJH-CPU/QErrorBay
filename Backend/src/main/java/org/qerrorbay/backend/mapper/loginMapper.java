package org.qerrorbay.backend.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.qerrorbay.backend.pojo.User;
@Mapper
public interface loginMapper {


    //给数据库插入数据
    @Insert("insert into users(phoneId,username,password) values(#{phoneId},#{username},#{password})")
    public void insert(User user);

    @Select("select * from users where phoneId=#{phoneId}")
    public User getUser(String phoneId);
}
