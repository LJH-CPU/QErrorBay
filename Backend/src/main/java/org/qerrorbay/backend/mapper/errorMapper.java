package org.qerrorbay.backend.mapper;


import org.apache.ibatis.annotations.*;
import org.qerrorbay.backend.pojo.Error;
import org.qerrorbay.backend.pojo.User;

@Mapper
public interface errorMapper {
    // 给数据库插入数据
    @Insert("INSERT INTO error_book " +
            "(title, description, image, tags, phoneId) " +
            "VALUES " +
            "(#{title}, #{description}, #{imgUrl}, #{tagsJson}, #{phoneId})")
    @Options(useGeneratedKeys = true, keyProperty = "error.id")
    void addError(@Param("title")   String title,
                  @Param("description") String description,
                  @Param("imgUrl")      String imgUrl,
                  @Param("tagsJson")    String tagsJson,   // 传字符串 ["语文"]
                  @Param("phoneId")     String phoneId,
                  Error error);   // 字符串

    @Update("UPDATE error_book " +
            "SET link = CONCAT('/error-book/', #{id}) " +
            "WHERE id = #{id}")
    void updateLink(@Param("id") Long id);


}

