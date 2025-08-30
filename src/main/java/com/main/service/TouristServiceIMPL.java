package com.main.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.entity.TouristEntity;
import com.main.repository.ITouristRepository;
import com.main.vo.TouristVO;

@Service
public class TouristServiceIMPL implements ITouristService {


	@Autowired
	private ITouristRepository repo;

	@Override
	public String Register(TouristVO vo) {
	 TouristEntity entity=new TouristEntity();
	 //copy vo to entiy
	 BeanUtils.copyProperties(vo, entity);
	 int idval=repo.save(entity).getId();
	 return "register with the idval :: "+idval;
	}

	@Override
	public List<TouristVO> showAll() {
		List<TouristEntity> listenity=repo.findAll();
		
		//copy entity to Vo
		List<TouristVO> ListData=new ArrayList<>();
		for(TouristEntity entity:listenity)
		{
			TouristVO vo=new TouristVO();
			BeanUtils.copyProperties(entity, vo);
			ListData.add(vo);
		}
		
		return ListData;
	}

	@Override
	public TouristVO showTouristDataByID(int id) {
		TouristEntity entity=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Data"));
		//copy entity to vo
		TouristVO vo=new TouristVO();
		BeanUtils.copyProperties(entity, vo);
		return vo;
		
	}

	@Override
	public String updateTouristData(TouristVO vo) {
		TouristEntity entity=repo.findById(vo.getId()).orElseThrow(()->new IllegalArgumentException("Invalid Data"));
		//copy vo to entity
		BeanUtils.copyProperties(vo, entity);
		int save = repo.save(entity).getId();
		//Long count=repo.count();
		return  "Tourist data is updated with the id value :: "+save;
	}

	@Override
	public String updateTouristDataByCountry(int id, String country) {
		TouristEntity entity=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Data"));
		entity.setCountry(country);
		int idval=repo.save(entity).getId();
		return idval+" data is updated ";
	}

	@Override
	public String deleteTouristdata(int id) {
		Optional<TouristEntity> opt = repo.findById(id);
		if(opt.isPresent())
		{
			repo.deleteById(id);
			return  id+" Tourist Data is dleted Successfully!!!!!";
		}
		return "Data is Not deleted please Check Again !!";
	}

	

	
}
