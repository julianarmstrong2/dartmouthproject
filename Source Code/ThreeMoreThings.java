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
import android.widget.Button;
import android.widget.EditText;
import android.os.Build;

public class ThreeMoreThings extends Activity {
	
	Button myButton;
    EditText myEditText;
    EditText myEditText2;
    EditText myEditText3;
    
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_three_more_things);

		if (savedInstanceState == null) {
			getFragmentManager().beginTransaction()
					.add(R.id.container, new PlaceholderFragment()).commit();
		}
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.three_more_things, menu);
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
	
	public void addMore(View view) {
		myButton = (Button)findViewById(R.id.threethingsbutton1);
	    myEditText = (EditText)findViewById(R.id.threethingsedittext1);
	    myEditText2 = (EditText)findViewById(R.id.threethingsedittext2);
	    myEditText3 = (EditText)findViewById(R.id.threethingsedittext3);
	    
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString("myCoping25", myEditText.getText().toString());
		editor.putString("myCoping26", myEditText2.getText().toString());
		editor.putString("myCoping27", myEditText3.getText().toString());
		editor.commit();
		
    	Intent intent = new Intent(this, MyCopingSkills.class);
    	startActivity(intent);
    }
	
	public void viewSummary(View view) {
		myButton = (Button)findViewById(R.id.threethingsbutton1);
	    myEditText = (EditText)findViewById(R.id.threethingsedittext1);
	    myEditText2 = (EditText)findViewById(R.id.threethingsedittext2);
	    myEditText3 = (EditText)findViewById(R.id.threethingsedittext3);
	    
		SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPreferences.edit();
		editor.putString("myCoping25", myEditText.getText().toString());
		editor.putString("myCoping26", myEditText2.getText().toString());
		editor.putString("myCoping27", myEditText3.getText().toString());
		editor.commit();
		
    	Intent intent = new Intent(this, SkillsYouSaid.class);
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
					R.layout.fragment_three_more_things, container, false);
			return rootView;
		}
	}

}
