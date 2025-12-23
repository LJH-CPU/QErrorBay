package org.qerrorbay.backend.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.qerrorbay.backend.pojo.SubmitAnswer;
import org.qerrorbay.backend.pojo.User;

@Mapper
public interface submitAnswer {

        /**
         * 提交答案并自动把错题本次数+1（调存储过程）
         */
        @Select("{call sp_submit_answer(" +
                "#{phoneId,mode=IN}," +
                "#{answer.id,mode=IN}," +
                "#{answer.userAnswer,mode=IN}," +
                "#{answer.solution,mode=IN}," +
                "#{answer.update_at,mode=IN})}")
        void submitAnswer( String phoneId,
                           SubmitAnswer answer);

}

//   (String phoneId, SubmitAnswer answer);
