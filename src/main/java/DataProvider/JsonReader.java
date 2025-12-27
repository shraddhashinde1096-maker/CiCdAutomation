package DataProvider;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.apache.commons.io.FileUtils;

public class JsonReader {

	public List<HashMap<String, String>> getDatareader() throws IOException {
		
		//scan json file and convert into String value
	String jsonFile= FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//main//java//DataProvider//JsonReader.java"),
			StandardCharsets.UTF_8);
	
	// convert string to HashMap
		ObjectMapper obj= new ObjectMapper();
		List<HashMap<String,String>> data = obj.readValue(jsonFile, new TypeReference<List<HashMap<String,String>>>(){});
	return data;	
	
	}
	}

