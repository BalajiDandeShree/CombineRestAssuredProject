package com.stripe.util;

import io.cucumber.datatable.DataTable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DataMapping {

    public static Map<String, String> readData(DataTable dataTable) {
        Map<String, String> map = new LinkedHashMap<>();
        List<Map<String, String>> data = dataTable.asMaps();
        for (Map<String, String> d : data) {
            map.put(d.get("FieldName"), d.get("Value"));
        }
        return map;
    }

    public static boolean userProvided(Map<String,String> inputDataMap,String key){
        Object value = inputDataMap.get(key);
        return value != null && !value.toString().trim().isEmpty();
    }
}
