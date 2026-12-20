package com.example.demo1;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kk")
public class dd 
{
//	@PostMapping("/post")
//public  String demo(@RequestBody Data d)
//{
//	String s=d.getName();
//	int s1=d.getAge();
//	String a="Welcome...."+s;
//	System.out.println(s+" "+s1);
//	return a;
//	
//}
	
	@PutMapping("/post")
	public  String demo(@RequestBody Data d)
	{
		String s=d.getName();
		int s1=d.getAge();
		String a="Welcome...."+s;
		System.out.println(s+" "+s1);
		return a;
		
	}
}
