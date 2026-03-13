package com.klef.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.springboot.entity.Transport;
import com.klef.springboot.service.TransportService;

@RestController
@RequestMapping("transportapi")


public class TransportController 
{
	@Autowired
	private TransportService service;

	@PostMapping("/add")
	public ResponseEntity<String> addTransport(@RequestBody Transport t)
	{
		String output = service.addTransport(t);
		return ResponseEntity.status(201).body(output);
	}

	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteTransport(@RequestParam int id)
	{
		String output = service.deleteTransport(id);
		return ResponseEntity.status(200).body(output);
	}
}