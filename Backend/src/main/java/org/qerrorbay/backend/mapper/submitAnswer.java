package org.qerrorbay.backend.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.qerrorbay.backend.pojo.SubmitAnswer;
import org.qerrorbay.backend.pojo.User;

@Mapper
public interface submitAnswer {

    @Insert ("insert into user_answer(phoneId,id,userAnswer,solution,updateAt) values(#{phoneId},#{answer.id},#{answer.userAnswer},#{answer.solution},#{answer.update_at})")
    void submitAnswer(String phoneId, SubmitAnswer answer);

}
