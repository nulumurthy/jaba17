package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

import com.common.Person;

public class Average {

	public static void main(String[] args) {
		
		List<Person> persons = Arrays.asList(
			    new Person("Alice", 25),
			    new Person("Bob", 30),
			    new Person("Charlie", 35));
		List<Integer> numList = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		double val =persons.stream().mapToInt(Person::getAge).average().orElse(0);
		System.out.println(val);
		
		OptionalDouble avList = numList.stream().mapToInt(Integer::intValue).average();
		if(avList.isPresent()) {
			System.out.println("Average ::: "+avList.getAsDouble());
		}else {
            System.out.println("List is empty, cannot calculate average.");
		}
		
		System.out.println("Added to Git Repo Successfully !!!");
	}
	
	
}
