package com.edu.dsa.common;

public class PathManager {

	private static String parenDirectory ="documents";
	public static String logMarker = "--->";
	public PathManager(String parenDirectory ) {
		this.parenDirectory = parenDirectory ;
	}
	
	public static PathManager getPathManager(){
		return new PathManager(parenDirectory);
	}

	public static String getParenDirectory() {
		return parenDirectory;
	}

	public static void setParenDirectory(String parenDirectory) {
		PathManager.parenDirectory = parenDirectory;
	}

	public static String getLogMarker() {
		return logMarker;
	}

	public static void setLogMarker(String logMarker) {
		PathManager.logMarker = logMarker;
	}
}
