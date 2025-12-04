package org.qerrorbay.backend.mapper;


import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.qerrorbay.backend.pojo.Error;
import org.qerrorbay.backend.pojo.User;

@Mapper
public interface errorMapper {
    // 给数据库插入数据
    @Insert("insert into error_book(title, description, image, tags, phoneId) " +
            "values(#{error.title}, #{error.description}, #{error.imgUrl}, #{error.tagsJson}, #{error.phoneId})")
    void adderror(@Param("error") Error error);
}

