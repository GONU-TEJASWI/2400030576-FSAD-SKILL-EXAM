package com.klef.springboot.service;

import com.klef.springboot.entity.Transport;

public interface TransportService 
{
	public String addTransport(Transport t);
	public String deleteTransport(int id);
}