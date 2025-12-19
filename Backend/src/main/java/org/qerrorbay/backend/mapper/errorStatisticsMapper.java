package org.qerrorbay.backend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.qerrorbay.backend.pojo.ErrorReturn;
import org.qerrorbay.backend.pojo.Statistics;

@Mapper
public interface errorStatisticsMapper {

    @Select("""
   
            SELECT
       (SELECT COUNT(*) FROM errorBook WHERE phoneId = #{phone}) AS errorNumber,
       (SELECT COUNT(*) FROM errorBook WHERE phoneId = #{phone} AND number != 0) AS errorCompletion,
       (SELECT COUNT(*) FROM errorBook
        WHERE phoneId = #{phone}
          AND number != 0
          AND DATE(updated_at) = CURDATE()) AS todayError,
       JSON_ARRAYAGG(CONCAT(t.tag, ':', t.cnt)) AS fakeData
   FROM (
       SELECT
           JSON_UNQUOTE(jt.jt_tag) AS tag,
           COUNT(*)                AS cnt
       FROM errorBook,
            JSON_TABLE( CAST(tags AS CHAR) , '$[*]' COLUMNS (jt_tag VARCHAR(20) PATH '$') ) jt
       WHERE errorBook.phoneId = #{phone}
       GROUP BY JSON_UNQUOTE(jt.jt_tag)
   ) t
        """)
    Statistics getStatistics(@Param("phone") String phone);
}