package utils;

import io.restassured.path.json.JsonPath;

public class JSONparser
{

	
	public static JsonPath getjsonParser(String response) {
		JsonPath js = new JsonPath(response);
		return js;
		
	}
}