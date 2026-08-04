package com.example.tryitfour;

import com.example.tryitfour.AccessCraving.PlaceholderFragment;

import android.support.v4.app.Fragment;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.TextView;
import android.support.v4.app.Fragment;
import android.support.v7.app.ActionBarActivity;

public class RateIntensity extends ActionBarActivity {

	RadioGroup rG1;
	TextView textCheckedID, textCheckedIndex;

	final String KEY_SAVED_RADIO_BUTTON_INDEX = "SAVED_RADIO_BUTTON_INDEX";
	
@Override
protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_rate_intensity);
	    rG1 = (RadioGroup)findViewById(R.id.rateCraving);
	    rG1.setOnCheckedChangeListener(radioGroupOnCheckedChangeListener);
	
	textCheckedID = (TextView)findViewById(R.id.checkedid);
    textCheckedIndex = (TextView)findViewById(R.id.checkedindex);
    
    LoadPreferences();
}

OnCheckedChangeListener radioGroupOnCheckedChangeListener =
new OnCheckedChangeListener(){

@Override
public void onCheckedChanged(RadioGroup group, int checkedId) {

RadioButton checkedRadioButton = (RadioButton)rG1.findViewById(checkedId);
int checkedIndex = rG1.indexOfChild(checkedRadioButton);

textCheckedID.setText("checkedID = " + checkedId);
textCheckedIndex.setText("checkedIndex = " + checkedIndex);
SavePreferences(KEY_SAVED_RADIO_BUTTON_INDEX, checkedIndex);
}};		        		        	
				 private void SavePreferences(String key, int value){
					  SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
					  SharedPreferences.Editor editor = sharedPreferences.edit();
					  editor.putInt(key, value);
					  editor.commit(); 
					 }
				 private void LoadPreferences(){
					  SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
					  int savedRadioIndex = sharedPreferences.getInt(KEY_SAVED_RADIO_BUTTON_INDEX, 0);
					  RadioButton savedCheckedRadioButton = (RadioButton)rG1.getChildAt(savedRadioIndex);
					  savedCheckedRadioButton.setChecked(true);
					 }
				 @Override
					public boolean onCreateOptionsMenu(Menu menu) {

						// Inflate the menu; this adds items to the action bar if it is present.
						getMenuInflater().inflate(R.menu.rate_intensity, menu);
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
					
					 public void rateCravingProceed(View view) {
							Intent intent = new Intent(this, RateCravingProceed.class);
					    	startActivity(intent);
					    }
					 public static class PlaceholderFragment extends Fragment {

					        public PlaceholderFragment() {
					        }

					        @Override
					        public View onCreateView(LayoutInflater inflater, ViewGroup container,
					                Bundle savedInstanceState) {
					            View rootView = inflater.inflate(R.layout.fragment_rate_intensity, container, false);
					            return rootView;
					        }
					    }
}