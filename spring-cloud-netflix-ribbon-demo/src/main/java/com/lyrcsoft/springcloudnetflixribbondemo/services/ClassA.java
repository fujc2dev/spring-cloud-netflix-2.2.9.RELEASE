package com.lyrcsoft.springcloudnetflixribbondemo.services;

/**
 * @author fujc2dev@126.com
 * @date 2024-08-27
 */
public class ClassA  implements  ClassService{

	private String name;

	public ClassA() {
		System.out.println("ClassA");
	}

	public ClassA(String name) {
		this.name = name;
	}

	@Override
	public String doSomething() {
		return null;
	}
}
