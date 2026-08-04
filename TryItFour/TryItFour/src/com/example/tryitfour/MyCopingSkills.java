package com.example.tryitfour;

import android.support.v7.app.ActionBarActivity;
import android.support.v7.app.ActionBar;
import android.support.v4.app.Fragment;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.os.Build;
import android.view.ViewGroup.LayoutParams;
import android.widget.Button;

public class MyCopingSkills extends ActionBarActivity {
	
//	Button skillscouldhave_a = (Button) findViewById(R.id.skillscouldhave_);
	
	String copingString = "myCoping1";
	String copingString2 = "myCoping2";
	String copingString3 = "myCoping3";
	String copingString4 = "myCoping4";
	String copingString5 = "myCoping5";
	String copingString6 = "myCoping6";
	String copingString7 = "myCoping7";
	String copingString8 = "myCoping8";
	String copingString9 = "myCoping9";
	String copingString10 = "myCoping10";
	String copingString11 = "myCoping11";
	String copingString12 = "myCoping12";
	
	String copingString13 = "myCoping13";
	String copingString14 = "myCoping14";
	String copingString15 = "myCoping15";
	String copingString16 = "myCoping16";
	String copingString17 = "myCoping17";
	String copingString18 = "myCoping18";
	String copingString19 = "myCoping19";
	String copingString20 = "myCoping20";
	String copingString21 = "myCoping21";
	String copingString22 = "myCoping22";
	String copingString23 = "myCoping23";
	String copingString24 = "myCoping24";
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_my_coping_skills);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.my_coping_skills, menu);
		return true;
	}
	
	public void copingSkillsList(View view) {
    	 Intent intent = new Intent(this, CopingSkillsList.class);
    	 startActivity(intent);
	}
	
	public void backToStart(View view) {
   	 Intent intent = new Intent(this, MainActivity.class);
   	 startActivity(intent);
	}
	
	public void onClick(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave_);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString, getResources().getString(R.string.skillscouldhavetext1));
		editor.commit();
	}
	
	public void onClick2(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave2);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString2, getResources().getString(R.string.skillscouldhavetext2));
		editor.commit();
	}
	
	public void onClick3(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave3);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString3, getResources().getString(R.string.skillscouldhavetext3));
		editor.commit();
	}
	
	public void onClick4(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave4);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString4, getResources().getString(R.string.skillscouldhavetext4));
		editor.commit();
	}
	
	public void onClick5(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave5);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString5, getResources().getString(R.string.skillscouldhavetext5));
		editor.commit();
	}
	
	public void onClick6(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave6);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString6, getResources().getString(R.string.skillscouldhavetext6));
		editor.commit();
	}
	
	public void onClick7(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave7);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString7, getResources().getString(R.string.skillscouldhavetext7));
		editor.commit();
	}
	
	public void onClick8(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave8);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString8, getResources().getString(R.string.skillscouldhavetext8));
		editor.commit();
	}
	
	public void onClick9(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave9);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString9, getResources().getString(R.string.skillscouldhavetext9));
		editor.commit();
	}
	
	public void onClick10(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave10);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString10, getResources().getString(R.string.skillscouldhavetext10));
		editor.commit();
	}
	
	public void onClick11(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave11);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString11, getResources().getString(R.string.skillscouldhavetext11));
		editor.commit();
	}
	
	public void onClick12(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave12);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString12, getResources().getString(R.string.skillscouldhavetext12));
		editor.commit();
	}
	public void onClick13(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave13);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString13, getResources().getString(R.string.skillscouldhavetext13));
		editor.commit();
	}
	
	public void onClick14(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave14);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString14, getResources().getString(R.string.skillscouldhavetext14));
		editor.commit();
	}
	
	public void onClick15(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave15);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString15, getResources().getString(R.string.skillscouldhavetext15));
		editor.commit();
	}
	
	public void onClick16(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave16);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString16, getResources().getString(R.string.skillscouldhavetext16));
		editor.commit();
	}
	
	public void onClick17(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave17);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString17, getResources().getString(R.string.skillscouldhavetext17));
		editor.commit();
	}
	
	public void onClick18(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave18);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString18, getResources().getString(R.string.skillscouldhavetext18));
		editor.commit();
	}
	
	public void onClick19(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave19);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString19, getResources().getString(R.string.skillscouldhavetext19));
		editor.commit();
	}
	
	public void onClick20(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave20);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString20, getResources().getString(R.string.skillscouldhavetext20));
		editor.commit();
	}
	
	public void onClick21(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave21);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString21, getResources().getString(R.string.skillscouldhavetext21));
		editor.commit();
	}
	
	public void onClick22(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave22);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString22, getResources().getString(R.string.skillscouldhavetext22));
		editor.commit();
	}
	
	public void onClick23(View view) {
		final Button clickButton = (Button) findViewById(R.id.skillscouldhave23);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString(copingString23, getResources().getString(R.string.skillscouldhavetext23));
		editor.commit();
	}
	
	public void onClick24(View view) {
   	 Intent intent = new Intent(this, ThreeMoreThings.class);
   	 startActivity(intent);
	}
	
	public void addASkill(View view) {
	   	 Intent intent = new Intent(this, AddASkill.class);
	   	 startActivity(intent);
		}
	
	public void viewSummary(View view) {
	   	 Intent intent = new Intent(this, SkillsYouSaid.class);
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
    
	// skillscouldhave_a.setBackgroundColor(getResources().getColors(R.color.red));
	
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
					R.layout.fragment_my_coping_skills, container, false);
			return rootView;
		}
	}

}
