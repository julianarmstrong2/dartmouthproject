package com.example.tryitfour;

import android.support.v7.app.ActionBarActivity;
import android.support.v7.app.ActionBar;
import android.support.v4.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.os.Build;
import android.preference.PreferenceManager;

public class RateCravingProceed extends ActionBarActivity {
	
	EditText whatWasHappening_;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_rate_craving_proceed);

		if (savedInstanceState == null) {
			getSupportFragmentManager().beginTransaction()
					.add(R.id.container, new PlaceholderFragment()).commit();
		}
	}
		/*EditText rateCravingProceedET;
	
		SharedPreferences RCPprefs = getSharedPreferences("RCPprefs", Context.MODE_PRIVATE);
		rateCravingProceedET = (EditText)findViewById(R.id.whatwashappening);
		
		Editor myEditor = RCPprefs.edit();
		myEditor.putString("RCPprefs", null);
        myEditor.commit(); */
        
     //   rateCravingProceedET.setText((CharSequence) RCPprefs);
//	}
	
	public void whoWereYouWith(View view) {
		whatWasHappening_ = (EditText)findViewById(R.id.whatwashappening);
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString("whatHappening", whatWasHappening_.getText().toString());
		editor.commit(); 
		
		Intent intent = new Intent(this, WhoWereYouWith.class);
    	startActivity(intent);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.rate_craving_proceed, menu);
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
			View rootView = inflater.inflate(
					R.layout.fragment_rate_craving_proceed, container, false);
			return rootView;
		}
	}

}
