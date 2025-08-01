package com.example.myapplication;


import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        jsonParsing2();

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        final String url = "https://fakestoreapi.in/api/products";
        System.out.println("test oncreate");
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {
                System.out.println("onResponse");
                System.out.println(s);
                productData(s);
            }
        }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError volleyError) {
                System.out.println("onErrorResponse");
                System.out.println(volleyError.toString());
            }
        });
        requestQueue.add(stringRequest);
    }

    void productData(String res) {
        List<ProductsData> list = new ArrayList<>();
        try {
           JSONObject obj = new JSONObject(res);
           JSONArray arr = obj.getJSONArray("products");
            for (int i = 0; i < arr.length(); i++) {
                JSONObject jObj = arr.getJSONObject(i);
                int id = jObj.getInt("id");
                String title = jObj.getString("title");
                ProductsData pd = new ProductsData(id, title);
                list.add(pd);
            }

        } catch (Exception e) {
            throw new RuntimeException("Something Went Wrong!!");
        }

        for (int i = 0; i < list.size(); i++) {
            ProductsData pd = list.get(i);
            Log.d("User_ID: ", ""+ pd.getId());
            Log.d("User_Title: ", pd.getTitle());
        }
    }

    private String loadJson() { // this function gives the json data as a string - uni code
        String json = null;
        try {
            InputStream in = getAssets().open("JSON_THREE.json");
            int size = in.available();
            byte[] buffer = new byte[size];
            in.read(buffer);
            in.close();
            json = new String(buffer, StandardCharsets.UTF_8);
        } catch (Exception e) {
            Log.e("Tag", "LoadJson: Error " + e);
            return null;
        }
        return json;
    }

    public void jsonParsing() {
        String myJson = loadJson();
        List<UserData> ans = new ArrayList<>();
        try {
            JSONArray list = new JSONArray(myJson);
            for (int i = 0; i < list.length(); i++) {
                JSONObject jObj = list.getJSONObject(i);

                String name = jObj.getString("name");
                String role = jObj.getString("role");
                String company = jObj.getString("company");

                UserData userData = new UserData(name, role, company);
                ans.add(userData);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error");
        }

        for (int i = 0; i < ans.size(); i++) {
            UserData ud = ans.get(i);
            Log.d("userData:", ud.getName());
            Log.d("userData:", ans.toString());
            Log.d("userData:", ans.get(i).getRole());
        }
    }

    public void jsonParsing2() {
        String myJson2 = loadJson();

        List<UserData2> ans2 = new ArrayList<>();
        try {
            JSONObject obj = new JSONObject(myJson2);
            JSONArray arr = obj.getJSONArray("employees");
            String status = obj.getString("status");
            for (int i = 0; i < arr.length(); i++) {
                JSONObject jobj = arr.getJSONObject(i);
                String name = jobj.getString("name");
                String role = jobj.getString("role");

                UserData2 ud2 = new UserData2(name, role);
                ans2.add(ud2);
            }
            System.out.println(status);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}