package com.example.tryitfour;

import android.support.v7.app.ActionBarActivity;
import android.support.v7.app.ActionBar;
import android.support.v4.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.os.Build;

public class AllOfTheSkills extends ActionBarActivity {
    
	String skillString = "putSkill1";
	String skillString2 = "putSkill2";
	String skillString3 = "putSkill3";
	String skillString4 = "putSkill4";
	String skillString5 = "putSkill5";
	String skillString6 = "putSkill6";
	String skillString7 = "putSkill7";
	String skillString8 = "putSkill8";
	String skillString9 = "putSkill9";
	String skillString10 = "putSkill10";
	String skillString11 = "putSkill11";
	String skillString12 = "putSkill12";
	
	String skillString13 = "putSkill13";
	String skillString14 = "putSkill14";
	String skillString15 = "putSkill15";
	String skillString16 = "putSkill16";
	String skillString17 = "putSkill17";
	String skillString18 = "putSkill18";
	String skillString19 = "putSkill19";
	String skillString20 = "putSkill20";
	String skillString21 = "putSkill21";
	String skillString22 = "putSkill22";
	String skillString23 = "putSkill23";
	String skillString24 = "putSkill24";
	
	String skillCount = "putSkill1_counter";
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_all_of_the_skills);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.all_of_the_skills, menu);
		return true;
	}
	
	public void viewSummary(View view) {
    	Intent intent = new Intent(this, ViewSummary.class);
    	startActivity(intent);
    }
	
	public void onClick(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave_);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString, getResources().getString(R.string.skillscouldhavetext1));
		int defaultValue = sharedPreferences.getInt("putSkill1_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill1_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick2(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave2);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString2, getResources().getString(R.string.skillscouldhavetext2));
		int defaultValue = sharedPreferences.getInt("putSkill2_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill2_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick3(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave3);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString3, getResources().getString(R.string.skillscouldhavetext3));
		int defaultValue = sharedPreferences.getInt("putSkill3_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill3_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick4(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave4);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString4, getResources().getString(R.string.skillscouldhavetext4));
		int defaultValue = sharedPreferences.getInt("putSkill4_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill4_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick5(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave5);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString5, getResources().getString(R.string.skillscouldhavetext5));
		int defaultValue = sharedPreferences.getInt("putSkill5_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill5_counter", defaultValue);
		editor.commit();
	}
	public void onClick6(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave6);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString6, getResources().getString(R.string.skillscouldhavetext6));
		int defaultValue = sharedPreferences.getInt("putSkill6_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill6_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick7(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave7);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString7, getResources().getString(R.string.skillscouldhavetext7));
		int defaultValue = sharedPreferences.getInt("putSkill7_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill7_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick8(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave8);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString8, getResources().getString(R.string.skillscouldhavetext8));
		int defaultValue = sharedPreferences.getInt("putSkill8_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill8_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick9(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave9);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString9, getResources().getString(R.string.skillscouldhavetext9));
		int defaultValue = sharedPreferences.getInt("putSkill9_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill9_counter", defaultValue);
		editor.commit();
	}
	public void onClick10(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave10);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString10, getResources().getString(R.string.skillscouldhavetext10));
		int defaultValue = sharedPreferences.getInt("putSkill10_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill10_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick11(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave11);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString11, getResources().getString(R.string.skillscouldhavetext11));
		int defaultValue = sharedPreferences.getInt("putSkill11_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill11_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick12(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave12);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString12, getResources().getString(R.string.skillscouldhavetext12));
		int defaultValue = sharedPreferences.getInt("putSkill12_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill12_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick13(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave13);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString13, getResources().getString(R.string.skillscouldhavetext13));
		int defaultValue = sharedPreferences.getInt("putSkill13_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill13_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick14(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave14);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString14, getResources().getString(R.string.skillscouldhavetext14));
		int defaultValue = sharedPreferences.getInt("putSkill14_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill14_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick15(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave15);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString15, getResources().getString(R.string.skillscouldhavetext15));
		int defaultValue = sharedPreferences.getInt("putSkill15_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill15_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick16(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave16);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString16, getResources().getString(R.string.skillscouldhavetext16));
		int defaultValue = sharedPreferences.getInt("putSkill16_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill16_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick17(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave17);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString17, getResources().getString(R.string.skillscouldhavetext17));
		int defaultValue = sharedPreferences.getInt("putSkill17_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill17_counter", defaultValue);
		editor.commit();
	}
	public void onClick18(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave18);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString18, getResources().getString(R.string.skillscouldhavetext18));
		int defaultValue = sharedPreferences.getInt("putSkill18_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill18_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick19(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave19);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString19, getResources().getString(R.string.skillscouldhavetext19));
		int defaultValue = sharedPreferences.getInt("putSkill19_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill19_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick20(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave20);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString20, getResources().getString(R.string.skillscouldhavetext20));
		int defaultValue = sharedPreferences.getInt("putSkill20_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill20_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick21(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave21);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString21, getResources().getString(R.string.skillscouldhavetext21));
		int defaultValue = sharedPreferences.getInt("putSkill21_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill21_counter", defaultValue);
		editor.commit();
	}
	public void onClick22(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave22);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString22, getResources().getString(R.string.skillscouldhavetext22));
		int defaultValue = sharedPreferences.getInt("putSkill22_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill22_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick23(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave23);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(skillString23, getResources().getString(R.string.skillscouldhavetext23));
		int defaultValue = sharedPreferences.getInt("putSkill23_counter", 0); 
        ++defaultValue;
        editor.putInt("putSkill23_counter", defaultValue);
		editor.commit();
	}
	
	public void onClick24(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave24);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		int defaultValue=sharedPreferences.getInt("putSkill24_counter", 0);
		++defaultValue;
		editor.putInt("putSkill24_counter", defaultValue);
		editor.commit();
		Intent intent = new Intent(this, WhatOtherSkill2.class);
    	startActivity(intent);	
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

	/**
	 * A placeholder fragment containing a simple view.
	 */
	public static class PlaceholderFragment extends Fragment {

		public PlaceholderFragment() {
		}

		@Override
		public View onCreateView(LayoutInflater inflater, ViewGroup container,
				Bundle savedInstanceState) {
			View rootView = inflater.inflate(
					R.layout.fragment_all_of_the_skills, container, false);
			return rootView;
		}
	}

}
