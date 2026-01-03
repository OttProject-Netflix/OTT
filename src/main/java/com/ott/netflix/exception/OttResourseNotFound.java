package com.ott.netflix.exception;

public class OttResourseNotFound  extends RuntimeException{

	public OttResourseNotFound() {

	}
	public OttResourseNotFound(String massage) {
		super(massage);
	}

}
