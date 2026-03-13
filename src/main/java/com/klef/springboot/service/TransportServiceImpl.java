package com.klef.springboot.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.springboot.entity.Transport;
import com.klef.springboot.repository.TransportRepository;

@Service
public class TransportServiceImpl implements TransportService
{

	@Autowired
	private TransportRepository repository;

	@Override
	public String addTransport(Transport t) 
	{
		repository.save(t);
		return "Transport Added Successfully";
	}

	@Override
	public String deleteTransport(int id)
	{
		Optional<Transport> transport = repository.findById(id);

		if(transport.isPresent())
		{
			Transport t = transport.get();
			repository.delete(t);
			return "Transport Deleted Successfully";
		}
		else
		{
			return "Transport ID Not Found";
		}
	}
}