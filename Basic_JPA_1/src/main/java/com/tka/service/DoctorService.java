package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entity.Doctor;
import com.tka.repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	private DoctorRepository dr;

	public Doctor addDoctor(Doctor doc) {

		return dr.save(doc);
	}

	public Doctor updateDoctor(Doctor doc) {

		return dr.save(doc);
	}
	
	public List<Doctor> showAllDoctor() {
		
		return dr.findAll();
	}
	
	public Doctor showDoctorById(int id) {
		
	    return dr.findById(id).orElse(null);
	}
	
	public void deleteDoctorById(int id) {
		
		dr.deleteById(id);
	}


}
