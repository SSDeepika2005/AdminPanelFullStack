package com.example.AdminPanel.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AdminPanel.model.Product;
import com.example.AdminPanel.repository.ProductRepository;
import com.example.AdminPanel.repository.SystemLogsRepo;



@Service
public class ProductService {

	
	
	  @Autowired
	    private ProductRepository productRepository;
      
	  @Autowired 
	  private SystemLogsService syslogservice;  
	    
	    public Product createProduct(Product product) {
	        if (product.getName() == null || product.getName().isBlank()
	                || product.getPrice() == null || product.getPrice() < 0
	                || product.getCategory() == null || product.getCategory().isBlank()) {
	            throw new IllegalArgumentException("Invalid product data");
	        }
	        return productRepository.save(product);
	    }

	    public List<Product> filterProducts(String category, Double minPrice, Double maxPrice) {
//	        List<Product> all = productRepository.findAll();
//	        return all.stream()
//	                .filter(p -> category == null || p.getCategory().equalsIgnoreCase(category))
//	                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
//	                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)  
//	    	these lines are done in vs code in portal for test case pass
//	                .collect(Collectors.toList());
	    	
	    	List<Product>all=productRepository.findAll();
	    	List<Product>ans=new ArrayList<>();
	    	
	    	boolean match=true;
	    	for(Product p: all)
	    	{
	    		if(p.getCategory()==null || !p.getCategory().equalsIgnoreCase(category))
	    		{
	    			match=false;
	    		}
	    		if(minPrice<0||p.getPrice()<minPrice)
	    		{
	    			match=false;
	    		}
	    		
	    		if(maxPrice<=0 || p.getPrice()>maxPrice)
	    		{
	    			match=false;
	    		}
	    		
	    		if(match==true)
	    		{
	    			ans.add(p);
	    		}
	    	}
	    	return ans;
	    	
	    }
  
	    //getting all 
	    public List<Product> allproducts()
	    {
	        return productRepository.findAll();
	    }
	    
	    public boolean deleteProduct(long id)
	    {
	    	boolean ans=false;
	    Optional<Product>pans=	productRepository.findById(id);
	    	if(pans.isPresent())
	    	{
	    		productRepository.deleteById(id);
	    		ans=true;
	    	}
	    	return ans;
	    }
	    
	    public Boolean updateProductfun(long id,Product pdetail)
	    {
	    	boolean flag=false;
	    	Optional<Product> plist=productRepository.findById(id);
	    	if(plist.isPresent())
	    	{  
	    		Product each_product=plist.get();
	    		each_product.setName(pdetail.getName());
	    		each_product.setPrice(pdetail.getPrice());
	    		each_product.setImageUrl(pdetail.getImageUrl());
	    		each_product.setStockQuantity(pdetail.getStockQuantity());
	    		each_product.setCategory(pdetail.getCategory());
	    		
	    		flag=true;
	    		productRepository.save(each_product);
	    		
	    	}
	    	syslogservice.savelogs("update","updated the product details",pdetail.getId(),"Product");
	    	
	    	return flag;
	    }
	    
	    public Optional<Product> getProductByid(long id)
	    {
	    	return productRepository.findById(id); 
	    }
}
