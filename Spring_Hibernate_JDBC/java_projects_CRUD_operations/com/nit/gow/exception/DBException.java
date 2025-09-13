package com.nit.gow.exception;
public class DBException extends Exception{
	private static final long serialVersionUID =1L;
	
	public DBException() {
	}
	public DBException(String errMsg) {
		super(errMsg);
	}
	public DBException(Throwable t) {
		super(t);
	}
}