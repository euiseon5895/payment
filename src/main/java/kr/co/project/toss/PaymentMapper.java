package kr.co.project.toss;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PaymentMapper {
	int insert(PaymentVO vo);
}
