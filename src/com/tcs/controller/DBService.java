package com.tcs.controller;
import java.util.ArrayList;

import org.json.simple.JSONObject;


public class DBService {
	public static ArrayList<Student> getStudents(){
		
		ArrayList<Student> sList = new ArrayList<Student>();
		sList.add(new Student("Sample","Student",10,"student@example.com","0000000000","City"));
		sList.add(new Student("Sample","Student",10,"student@example.com","0000000000","City"));
		sList.add(new Student("Sample","Student",10,"student@example.com","0000000000","City"));
		sList.add(new Student("Sample","Student",10,"student@example.com","0000000000","City"));
		sList.add(new Student("Sample","Student",10,"student@example.com","0000000000","City"));
		
		return sList;
	}
	
	public static ArrayList<JSONObject> getJSONStudents(){
		ArrayList<Student> sList = DBService.getStudents();
		ArrayList<JSONObject> jList = new ArrayList<JSONObject>();
		
		for(Student s : sList){
			jList.add(s.toJSON());
		}
		
		return jList;
	}
}
