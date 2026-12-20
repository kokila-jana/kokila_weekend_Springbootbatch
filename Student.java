package com.example.demo1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student 
{
@GetMapping("/g")
public String demo()
{
	return "<h1 'style=color:red'>Kokila</h1>";
}
@GetMapping("/h")
void fun()
{
	System.out.println("dfcghjkl");
}
	
}