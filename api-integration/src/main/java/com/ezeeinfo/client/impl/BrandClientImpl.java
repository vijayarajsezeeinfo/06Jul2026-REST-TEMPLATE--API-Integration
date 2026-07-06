package com.ezeeinfo.client.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.ezeeinfo.client.BrandClient;
import com.ezeeinfo.controller.io.BrandIO;

@Component
public class BrandClientImpl implements BrandClient {

	@Autowired
	RestTemplate restTemplate;

	private static final String BASE_URL = "http://localhost:8080/ecommerce-services";

	@Override
	public List<BrandIO> getAllBrands(String token, String namespaceCode) {

		String url = BASE_URL + "/" + token + "/brand/" + namespaceCode;

		ResponseEntity<List<BrandIO>> response = restTemplate.exchange(url, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<BrandIO>>() {
				});
		return response.getBody();
	}

	@Override
	public BrandIO getBrandByCode(String token, String code) {
		String url = BASE_URL + "/" + token + "/brand/code/" + code;

		BrandIO brand = restTemplate.getForObject(url, BrandIO.class);
		return brand;
	}

	@Override
	public BrandIO update(String token, BrandIO brandIO) {
		String url = BASE_URL + "/" + token + "/brand/update";

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		HttpEntity<BrandIO> request = new HttpEntity<>(brandIO, headers);
		return restTemplate.postForObject(url, request, BrandIO.class);
	}

}
