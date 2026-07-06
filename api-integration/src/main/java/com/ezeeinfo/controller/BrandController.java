package com.ezeeinfo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ezeeinfo.controller.io.BrandIO;
import com.ezeeinfo.service.BrandService;

@RestController
@RequestMapping("{authtoken}/brand")
public class BrandController {
	@Autowired
	BrandService brandService;

	@RequestMapping(value = "/{namespaceCode}", method = RequestMethod.GET)
	public List<BrandIO> getAllBrands(@PathVariable("authtoken") String token,
			@PathVariable("namespaceCode") String namespaceCode) {
		return brandService.getAllBrands(token, namespaceCode);
	}

	@RequestMapping(value = "/code/{code}", method = RequestMethod.GET)
	public BrandIO getBrandByCode(@PathVariable("authtoken") String token, @PathVariable("code") String code) {
		return brandService.getBrandByCode(token, code);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public BrandIO update(@PathVariable("authtoken") String token, @RequestBody BrandIO brandIO) {
		return brandService.update(token, brandIO);
	}
}
