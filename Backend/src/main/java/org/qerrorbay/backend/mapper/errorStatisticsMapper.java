package org.qerrorbay.backend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.qerrorbay.backend.pojo.ErrorReturn;
import org.qerrorbay.backend.pojo.Statistics;

import java.util.List;
import java.util.Map;

@Mapper
public interface errorStatisticsMapper {

    /* 三个计数 */
    @Select("""
        SELECT
            (SELECT COUNT(*) FROM errorBook WHERE phoneId = #{phone}) AS errorNumber,
            (SELECT COUNT(*) FROM errorBook WHERE phoneId = #{phone} AND number != 0) AS errorCompletion,
            (SELECT COUNT(*) FROM errorBook
             WHERE phoneId = #{phone}
               AND number != 0
               AND DATE(updated_at) = CURDATE()) AS todayError
        """)
    Map<String, Long> getThreeCount(@Param("phone") String phone);

    /* 当前用户的所有 tags 字符串 */
    @Select("SELECT tags FROM errorBook WHERE phoneId = #{phone}")
    List<String> getTagsByPhone(@Param("phone") String phone);
}