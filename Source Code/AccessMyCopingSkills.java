package com.example.tryitfour;

import android.support.v7.app.ActionBarActivity;
import android.support.v7.app.ActionBar;
import android.support.v4.app.Fragment;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.os.Build;

public class AccessMyCopingSkills extends ActionBarActivity {
    
	SharedPreferences prefs = null;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_access_my_coping_skills);
		
		prefs = getSharedPreferences("com.example.tryitfour", MODE_PRIVATE);
		
		if (savedInstanceState == null) {
			getSupportFragmentManager().beginTransaction()
					.add(R.id.container, new PlaceholderFragment()).commit();
		}
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.access_my_coping_skills, menu);
		return true;
	}
	
	public void myCopingSkills(View view) {
		if (prefs.getBoolean("firstrunchoose", true)) {    		
        	prefs.edit().putBoolean("firstrunchoose", false).commit();
        	Intent intent = new Intent(this, MyCopingSkills.class);
        	startActivity(intent);
        }
		else {
    	Intent intent = new Intent(this, SkillsYouSaid.class);
    	startActivity(intent);
		}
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
			View rootView = inflater
					.inflate(R.layout.fragment_access_my_coping_skills,
							container, false);
			return rootView;
		}
	}

}
