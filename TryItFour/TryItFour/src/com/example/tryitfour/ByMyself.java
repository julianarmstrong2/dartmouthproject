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

public class ByMyself extends ActionBarActivity {
    
	String feelingKey = "putFeeling1";
	String feelingKey2 = "putFeeling2";
	String feelingKey3 = "putFeeling3";
	String feelingKey4 = "putFeeling4";
	String feelingKey5 = "putFeeling5";
	String feelingKey6 = "putFeeling6";
	String feelingKey7 = "putFeeling7";
	String feelingKey8 = "putFeeling8";
	String feelingKey9 = "putFeeling9";
	String feelingKey10 = "putFeeling10";
	String feelingKey11 = "putFeeling11";
	String feelingKey12 = "putFeeling12";
	String feelingKey13 = "putFeeling13";
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_by_myself);	
	}
	
	  public void whereWereYou(View view) {
	    	Intent intent = new Intent(this, WhereWereYou.class);
	    	startActivity(intent);
		
	    }
	  
	  public void onClick(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling1);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey, getResources().getString(R.string.bymyselfhowfeelingt1));
			editor.commit();
		}
		
		public void onClick2(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling2);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey2, getResources().getString(R.string.bymyselfhowfeelingt2));
			editor.commit();
		}
		
		public void onClick3(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling3);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey3, getResources().getString(R.string.bymyselfhowfeelingt3));
			editor.commit();
		}
		
		public void onClick4(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling4);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey4, getResources().getString(R.string.bymyselfhowfeelingt4));
			editor.commit();
		}
		
		public void onClick5(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling5);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey5, getResources().getString(R.string.bymyselfhowfeelingt5));
			editor.commit();
		}
		public void onClick6(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling6);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey6, getResources().getString(R.string.bymyselfhowfeelingt6));
			editor.commit();
		}
		
		public void onClick7(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling7);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey7, getResources().getString(R.string.bymyselfhowfeelingt7));
			editor.commit();
		}
		
		public void onClick8(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling8);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey8, getResources().getString(R.string.bymyselfhowfeelingt8));
			editor.commit();
		}
		
		public void onClick9(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling9);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey9, getResources().getString(R.string.bymyselfhowfeelingt9));
			editor.commit();
		}
		public void onClick10(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling10);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey10, getResources().getString(R.string.bymyselfhowfeelingt10));
			editor.commit();
		}
		
		public void onClick11(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling11);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey11, getResources().getString(R.string.bymyselfhowfeelingt11));
			editor.commit();
		}
		
		public void onClick12(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling12);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
			SharedPreferences.Editor editor = sharedPreferences.edit();
			editor.putString(feelingKey12, getResources().getString(R.string.bymyselfhowfeelingt12));
			editor.commit();
		}
		
		public void somethingElse(View view) {
			final Button clickButton = (Button) findViewById(R.id.bymyselfhowfeeling13);
			clickButton.setBackgroundResource(R.drawable.mybutton2);
			Intent intent = new Intent(this, HowElseFeeling.class);
	    	startActivity(intent);
		}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.by_myself, menu);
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

	/**
	 * A placeholder fragment containing a simple view.
	 */
	public static class PlaceholderFragment extends Fragment {

		public PlaceholderFragment() {
		}

		@Override
		public View onCreateView(LayoutInflater inflater, ViewGroup container,
				Bundle savedInstanceState) {
			View rootView = inflater.inflate(R.layout.fragment_by_myself,
					container, false);
			return rootView;
		}
	}

}
