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
import android.widget.EditText;
import android.os.Build;

public class CravingNotNow extends ActionBarActivity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_craving_not_now);

		if (savedInstanceState == null) {
			getSupportFragmentManager().beginTransaction()
					.add(R.id.container, new PlaceholderFragment()).commit();
		}
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.craving_not_now, menu);
		return true;
	}
	
	public void morningOnClick(View view) {
		final Button clickButton = (Button) findViewById(R.id.cravingnotnow4);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString("cravingTime", "Morning");
		editor.commit();
    }
	
	public void afternoonOnClick(View view) {
		final Button clickButton = (Button) findViewById(R.id.cravingnotnow5);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString("cravingTime", "Afternoon");
		editor.commit();
    }
	
	public void eveningOnClick(View view) {
		final Button clickButton = (Button) findViewById(R.id.cravingnotnow6);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString("cravingTime", "Evening");
		editor.commit();
    }
	
	public void nightOnClick(View view) {
		final Button clickButton = (Button) findViewById(R.id.cravingnotnow7);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString("cravingTime", "Night");
		editor.commit();
    }
	
	public void onClick(View view) {
		final Button clickButton = (Button) findViewById(R.id.cravingnotnow8);
		clickButton.setBackgroundResource(R.drawable.mybutton2);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		EditText timeEdit;
		timeEdit = (EditText) findViewById(R.id.cravingnotnowt2);
		editor.putString("timeAccessCraving_String", timeEdit.getText().toString());
		editor.commit();
    	Intent intent = new Intent(this, RateIntensity.class);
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
			View rootView = inflater.inflate(R.layout.fragment_craving_not_now,
					container, false);
			return rootView;
		}
	}

}
