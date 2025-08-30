package com.main.service;

import java.util.List;

import com.main.vo.TouristVO;

public interface ITouristService {
	
	public String Register(TouristVO vo);
	public List<TouristVO> showAll();
	public TouristVO showTouristDataByID(int id);
	public String updateTouristData(TouristVO vo);
	public String updateTouristDataByCountry(int id,String country);
	public String deleteTouristdata(int id);

}
