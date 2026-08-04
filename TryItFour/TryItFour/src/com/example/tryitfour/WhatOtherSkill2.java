package com.example.tryitfour;

import android.app.Activity;
import android.app.ActionBar;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.os.Build;

public class WhatOtherSkill2 extends Activity {
	
	String skillString24="putSkill24";
	EditText whatotheredittext;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_what_other_skill2);

		if (savedInstanceState == null) {
			getFragmentManager().beginTransaction()
					.add(R.id.container, new PlaceholderFragment()).commit();
		}
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.what_other_skill2, menu);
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
	
    public void getDone(View view) {
    	SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		whatotheredittext = (EditText)findViewById(R.id.whatother2edittext2);
		editor.putString(skillString24, whatotheredittext.getText().toString());
		int defaultValue=sharedPreferences.getInt("putSkill24_counter", 0);
		++defaultValue;
		editor.putInt("putSkill24_counter", defaultValue);
		editor.commit();
		Intent intent = new Intent(this, AllOfTheSkills.class);
    	startActivity(intent);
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
					R.layout.fragment_what_other_skill2, container, false);
			return rootView;
		}
	}

}
