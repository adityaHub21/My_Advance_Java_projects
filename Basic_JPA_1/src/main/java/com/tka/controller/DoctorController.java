package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Doctor;
import com.tka.service.DoctorService;

@RestController
@RequestMapping("WWW.TkaHospital.com/")
public class DoctorController {

	@Autowired
	private DoctorService ds;

	@PostMapping("add-doctor")
	public Doctor addDoctor(@RequestBody Doctor doc) {

		return ds.addDoctor(doc);
	}

	@PutMapping("update")
	public Doctor updateDoctor(@RequestBody Doctor doc) {

		return ds.updateDoctor(doc);
	}

	@GetMapping("showAll-Doctors")
	public List<Doctor> showAllDoctor() {

		return ds.showAllDoctor();
	}

	@GetMapping("/show-Doc-By-Id/{id}")
	public Doctor showDoctorById(@PathVariable int id) {

		return ds.showDoctorById(id);
	}

	@DeleteMapping("delete-Doc-By-Id/{id}")
	public String deleteDoctorById(@PathVariable int id) {

		ds.deleteDoctorById(id);
		
		return "Doctor with Id "+id +" Deleted Successfully..";
	}

}
