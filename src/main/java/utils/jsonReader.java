package utils;


import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;

public class jsonReader
{
    public static String getTestData(String key) throws IOException, ParseException, org.json.simple.parser.ParseException {
        String testData;
//        return testData = (String) getJsonData().get(key);
        return testData = (String) getJsonData().get(key);
    }

    public static JSONObject getJsonData() throws IOException, ParseException, org.json.simple.parser.ParseException {
        File f = new File("resources//testData//testdata.json");
        String json = FileUtils.readFileToString(f, "UTF-8");
//        System.out.println(json);
        Object obj = new JSONParser().parse(json);
        JSONObject jsonObject = (JSONObject) obj;
        return jsonObject;
    }

//    public static String getdatafromjson(String path) throws IOException
//    {
//        File f = new File("resources//testData//testdata.json");
//        String json = FileUtils.readFileToString(f, "UTF-8");
//        System.out.println(json);
//        String result;
//        return result = JsonPath.read(json, path);
//    }

    public static JSONArray getJsonArray(String key) throws IOException, ParseException, org.json.simple.parser.ParseException
    {
        JSONObject jsonObject = getJsonData();
        JSONArray jsonArray = (JSONArray) jsonObject.get(key);
        return jsonArray;
    }

    public static Object getJsonArrayData(String key, int index) throws IOException, ParseException, org.json.simple.parser.ParseException
    {
        JSONArray languages = getJsonArray(key);
        return languages.get(index);
    }
}
