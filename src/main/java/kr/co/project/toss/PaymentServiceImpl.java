package kr.co.project.toss;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class PaymentServiceImpl implements PaymentService {
	
	@Autowired
	PaymentMapper mapper;
	
	@Override
	public int insert(PaymentVO vo) {
		return mapper.insert(vo);
	}
}
