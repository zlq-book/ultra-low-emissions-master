package com.park.oss.exception;

/**
 * OSS异常类
 *
 * @author Xhao
 */
public class OssException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public OssException(String msg) {
		super(msg);
	}

}
