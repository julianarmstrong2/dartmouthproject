package com.example.tryitfour;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Date;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.app.ActionBarActivity;
import android.support.v7.app.ActionBar;
import android.support.v4.app.Fragment;
import android.text.format.Time;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.os.Build;

public class MainActivity extends ActionBarActivity {

	SharedPreferences prefs;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		
		editor.remove("putSkill1");
		editor.remove("putSkill2");
		editor.remove("putSkill3");
		editor.remove("putSkill4");
		editor.remove("putSkill5");
		editor.remove("putSkill6");
		editor.remove("putSkill7");
		editor.remove("putSkill8");
		editor.remove("putSkill9");
		editor.remove("putSkill10");
		editor.remove("putSkill11");
		editor.remove("putSkill12");
		editor.remove("putSkill13");
		editor.remove("putSkill14");
		editor.remove("putSkill15");
		editor.remove("putSkill16");
		editor.remove("putSkill17");
		editor.remove("putSkill18");
		editor.remove("putSkill19");
		editor.remove("putSkill20");
		editor.remove("putSkill21");
		editor.remove("putSkill22");
		editor.remove("putSkill23");
		editor.remove("putSkill24");
		
		editor.remove("putFeeling1");
		editor.remove("putFeeling2");
		editor.remove("putFeeling3");
		editor.remove("putFeeling4");
		editor.remove("putFeeling5");
		editor.remove("putFeeling6");
		editor.remove("putFeeling7");
		editor.remove("putFeeling8");
		editor.remove("putFeeling9");
		editor.remove("putFeeling10");
		editor.remove("putFeeling11");
		editor.remove("putFeeling12");
		editor.remove("putFeeling13");
		
		editor.remove("putSkill1_counter");
		editor.remove("putSkill2_counter");
		editor.remove("putSkill3_counter");
		editor.remove("putSkill4_counter");
		editor.remove("putSkill5_counter");
		editor.remove("putSkill6_counter");
		editor.remove("putSkill7_counter");
		editor.remove("putSkill8_counter");
		editor.remove("putSkill9_counter");
		editor.remove("putSkill10_counter");
		editor.remove("putSkill11_counter");
		editor.remove("putSkill12_counter");
		editor.remove("putSkill13_counter");
		editor.remove("putSkill14_counter");
		editor.remove("putSkill15_counter");
		editor.remove("putSkill16_counter");
		editor.remove("putSkill17_counter");
		editor.remove("putSkill18_counter");
		editor.remove("putSkill19_counter");
		editor.remove("putSkill20_counter");
		editor.remove("putSkill21_counter");
		editor.remove("putSkill22_counter");
		editor.remove("putSkill23_counter");
		editor.remove("putSkill24_counter");
		
		editor.remove("timeAccessCraving_String");
		
		editor.commit();
		
        prefs = getSharedPreferences("com.example.tryitfour", MODE_PRIVATE);
		
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.container, new PlaceholderFragment())
                    .commit();
        }
    }
     
    @Override
    protected void onResume() {
        super.onResume();

        if (prefs.getBoolean("firstrun", true)) {
        	
        	prefs.edit().putBoolean("firstrun", false).commit();
        	
        	SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
    		SharedPreferences.Editor editor = sharedPreferences.edit();
        	
        	editor.putInt("putSkill1_counter", 0).commit();
        	editor.putInt("putSkill2_counter", 0).commit();
        	editor.putInt("putSkill3_counter", 0).commit();
        	editor.putInt("putSkill4_counter", 0).commit();
        	editor.putInt("putSkill5_counter", 0).commit();
        	editor.putInt("putSkill6_counter", 0).commit();
        	editor.putInt("putSkill7_counter", 0).commit();
        	editor.putInt("putSkill8_counter", 0).commit();
        	editor.putInt("putSkill9_counter", 0).commit();
        	editor.putInt("putSkill10_counter", 0).commit();
        	editor.putInt("putSkill11_counter", 0).commit();
        	editor.putInt("putSkill12_counter", 0).commit();
        	editor.putInt("putSkill13_counter", 0).commit();
        	editor.putInt("putSkill14_counter", 0).commit();
        	editor.putInt("putSkill15_counter", 0).commit();
        	editor.putInt("putSkill16_counter", 0).commit();
        	editor.putInt("putSkill17_counter", 0).commit();
        	editor.putInt("putSkill18_counter", 0).commit();
        	editor.putInt("putSkill19_counter", 0).commit();
        	editor.putInt("putSkill20_counter", 0).commit();
        	editor.putInt("putSkill21_counter", 0).commit();
        	editor.putInt("putSkill22_counter", 0).commit();
        	editor.putInt("putSkill23_counter", 0).commit();
        	editor.putInt("putSkill24_counter", 0).commit();
        	editor.putInt("putSkill25_counter", 0).commit();
        	editor.putInt("putSkill26_counter", 0).commit();
        	
        	Intent intent = new Intent(this, AccessMyCopingSkills.class);
        	startActivity(intent);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    
    public void startAccessCraving(View view) {
    	SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		Date date = new Date();
		editor.putLong("timeAccessCraving", date.getTime());
		editor.commit(); 
		  
    	Intent intent = new Intent(this, AccessCraving.class);
    	startActivity(intent);
    }
    
    public void accessMyCopingSkills (View view) {
		Intent intent = new Intent(this, SkillsYouSaid.class);
    	startActivity(intent);
    }
    
    public void viewMyHistory (View view) {
    	Intent intent = new Intent(this, MyHistory.class);
    	startActivity(intent);
    }
    
    public void clearMyHistory (View view) {
		Intent intent = new Intent(this, ClearMyHistory.class);
    	startActivity(intent);
    }
    
    public void loadInternalCache(View view)
    {
    	File folder=getCacheDir();
    	File myFile=new File(folder, "mydata1.txt");
    	String data=readData(myFile);
    	
        // (if(data.contains)...
    }
    
    private String readData(File myFile)
    {
    	FileInputStream fileInputStream=null;
    	try {
    		fileInputStream=new FileInputStream(myFile);
    		int read=-1;
    		StringBuffer stringBuffer=new StringBuffer();
    		while((read=fileInputStream.read())!=-1)
    		{
    			stringBuffer.append((char)read);
    		}
    		return stringBuffer.toString();
    	} catch (FileNotFoundException e) {
    		e.printStackTrace();
    	} catch (IOException e) {
    		e.printStackTrace();
    	}
    	finally {
    		if(fileInputStream!=null)
    		{
    			try {
    				fileInputStream.close();
    			} catch (IOException e) {
    				e.printStackTrace();
    			}
    		}
    	}
        return null;
    }

    /**
     * A placeholder fragment containing a simple view.
     */
    public static class PlaceholderFragment extends Fragment {

        public PlaceholderFragment() {
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                Bundle savedInstanceState) {
            View rootView = inflater.inflate(R.layout.fragment_main, container, false);
            return rootView;
        }
    }

}
