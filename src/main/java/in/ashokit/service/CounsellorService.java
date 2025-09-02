package in.ashokit.service;

import in.ashokit.entity.Counsellor;

public interface CounsellorService {

	//registration
	public boolean saveCounsellor(Counsellor counsellor);
	
	//login
	public Counsellor getCounsellor(String email, String pwd);
}
