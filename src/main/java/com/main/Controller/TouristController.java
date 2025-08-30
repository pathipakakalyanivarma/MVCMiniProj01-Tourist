package com.main.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.service.ITouristService;
import com.main.vo.TouristVO;

@RestController
@RequestMapping("/tourist")
public class TouristController {
	
	@Autowired
	private ITouristService service;
	
	@PostMapping("/save")
	public ResponseEntity<String> registerSeat(@RequestBody TouristVO vo)
	{
		String res=service.Register(vo);
		return new ResponseEntity<String>(res,HttpStatus.OK);
	}
	@GetMapping("/all")
	public ResponseEntity<List<TouristVO>> showAll()
	{
		List<TouristVO> showall = service.showAll();
		return new ResponseEntity<List<TouristVO>>(showall,HttpStatus.OK);
	}
	@GetMapping("/all/{id}")
	public ResponseEntity<TouristVO> findByTouristID(@PathVariable Integer id) {
	    TouristVO byid = service.showTouristDataByID(id);
	    return new ResponseEntity<TouristVO>(byid, HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateTouristData(@RequestBody TouristVO vo)
	{
		String res=service.updateTouristData(vo);
		 return new ResponseEntity<String>(res, HttpStatus.OK); 
	}
	@PatchMapping("/update/{id}/{country}")
	public ResponseEntity<String> updaTouristCountry(@PathVariable int id,@PathVariable String country)
	{
		String res=service.updateTouristDataByCountry(id, country);
		 return new ResponseEntity<String>(res, HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteTouristData(@PathVariable int id)
	{
		String res=service.deleteTouristdata(id);
		return new ResponseEntity<String>(res,HttpStatus.OK);
	}

}
