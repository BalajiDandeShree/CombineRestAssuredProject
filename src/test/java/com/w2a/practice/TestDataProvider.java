package com.w2a.practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Hashtable;

public class TestDataProvider {

    @Test(dataProvider = "getData",enabled = false)
    public static void testData(String u, String p){
        System.out.println("User "+ u);
        System.out.println("Password "+ p);

    }




    @DataProvider(name = "getData")
    public static Object [][] getData(){
        Object [][] ob = new Object[2][2];
        ob[0][0] = "user1";
        ob[0][1] = "passa1";

        ob[1][0] = "user1";
        ob[1][1] = "passa1";
        return ob;
    }

    @Test(dataProvider = "getDataWithHasgTable")
    public static void testDataWithHashTable(Hashtable<String,String> df){
        System.out.println("User "+ df.get("user"));
        System.out.println("Password "+ df.get("pass"));

    }

    @DataProvider(name = "getDataWithHasgTable")
    public static Object [][] getDataWithHasgTable(){
        Object [][] ob = new Object[2][1];
        Hashtable<String,String> hs = new Hashtable<>();
        hs.put("user","asasasa");
        hs.put("pass","dfredsds");
        ob[0][0] = hs;
        Hashtable<String,String> hs1 = new Hashtable<>();
        hs1.put("user","ererere");
        hs1.put("pass","dfresdsdsedsds");
        ob[1][0]  = hs1;
        return ob;
    }
}
