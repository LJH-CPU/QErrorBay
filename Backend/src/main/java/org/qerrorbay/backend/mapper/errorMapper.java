package org.qerrorbay.backend.mapper;


import org.apache.ibatis.annotations.*;
import org.qerrorbay.backend.pojo.Error;
import org.qerrorbay.backend.pojo.ErrorReturn;
import org.qerrorbay.backend.pojo.SubmitAnswer;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface errorMapper {
    // 给数据库插入数据
    @Insert("INSERT INTO errorBook " +
            "(title, description, answer,image, tags, phoneId,created_at) " +
            "VALUES " +
            "(#{title}, #{description}, #{answer},#{imgUrl}, #{tagsJson}, #{phoneId},#{created_at})")
    @Options(useGeneratedKeys = true, keyProperty = "error.id")
    void addError(@Param("title")   String title,
                  @Param("description") String description,
                  @Param("answer")      String answer,
                  @Param("imgUrl")      String imgUrl,
                  @Param("tagsJson")    String tagsJson,   // 传字符串 ["语文"]
                  @Param("phoneId")     String phoneId,
                  @Param(("created_at")) LocalDateTime created_at,

                  Error error);   // 字符串

    @Update("UPDATE errorBook " +
            "SET link = CONCAT('/errorBook/', #{id}) " +
            "WHERE id = #{id}")
    void updateLink(@Param("id") Long id);


    @Select("SELECT id            AS id, " +
            "       title         AS title, " +
            "       description   AS description, " +
            "       answer        AS answer, " +
            "       image         AS img, " +
            "       JSON_UNQUOTE(tags) AS tagsArray, " +
            "       link          AS link, " +
            "       number        AS number, " +
            "       created_at    AS createdAt, " +
            "       updated_at    AS updatedAt " +  // ← 这里加空格
            "FROM   errorBook " +
            "WHERE  phoneId = #{phoneId}")
    ErrorReturn[] getErrorList(String phoneId);

}

