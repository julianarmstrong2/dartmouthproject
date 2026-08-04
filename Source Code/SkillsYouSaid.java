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

public class SkillsYouSaid extends ActionBarActivity {
    
	Button myButton;
	Button myButton2;
	Button myButton3;
	Button myButton4;
	Button myButton5;
	Button myButton6;
	Button myButton7;
	Button myButton8;
	Button myButton9;
	Button myButton10;
	Button myButton11;
	Button myButton12;
	
	Button myButton13;
	Button myButton14;
	Button myButton15;
	Button myButton16;
	Button myButton17;
	Button myButton18;
	Button myButton19;
	Button myButton20;
	Button myButton21;
	Button myButton22;
	Button myButton23;
	
	Button myButton25;
	Button myButton26;
	Button myButton27;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_skills_you_said);
		
		myButton=(Button)findViewById(R.id.said1);
        myButton.setVisibility(View.GONE);

        SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
        String thisString=(sharedPreferences.getString("myCoping1", ""));
        
        if(thisString.length()>0){
        	myButton.setVisibility(View.VISIBLE);
        	myButton.setText(sharedPreferences.getString("myCoping1", ""));
        }
        
        myButton2=(Button)findViewById(R.id.said2);
        myButton2.setVisibility(View.GONE);

        String thisString2=(sharedPreferences.getString("myCoping2", ""));
            
        if(thisString2.length()>0){
           myButton2.setVisibility(View.VISIBLE);
           myButton2.setText(sharedPreferences.getString("myCoping2", ""));
          }
            
        myButton3=(Button)findViewById(R.id.said3);
        myButton3.setVisibility(View.GONE);

        String thisString3=(sharedPreferences.getString("myCoping3", ""));
                
        if(thisString3.length()>0){
           myButton3.setVisibility(View.VISIBLE);
           myButton3.setText(sharedPreferences.getString("myCoping3", ""));
          }
        
        myButton4=(Button)findViewById(R.id.said4);
        myButton4.setVisibility(View.GONE);

        String thisString4=(sharedPreferences.getString("myCoping4", ""));
            
            if(thisString4.length()>0){
            	myButton4.setVisibility(View.VISIBLE);
            	myButton4.setText(sharedPreferences.getString("myCoping4", ""));
            }
            
        myButton5=(Button)findViewById(R.id.said5);
        myButton5.setVisibility(View.GONE);

        String thisString5=(sharedPreferences.getString("myCoping5", ""));
                
        if(thisString5.length()>0){
           myButton5.setVisibility(View.VISIBLE);
           myButton5.setText(sharedPreferences.getString("myCoping5", ""));
           }
        
        myButton6=(Button)findViewById(R.id.said6);
        myButton6.setVisibility(View.GONE);

        String thisString6=(sharedPreferences.getString("myCoping6", ""));
                
        if(thisString6.length()>0){
           myButton6.setVisibility(View.VISIBLE);
           myButton6.setText(sharedPreferences.getString("myCoping6", ""));
           }
        
        myButton7=(Button)findViewById(R.id.said7);
        myButton7.setVisibility(View.GONE);

        String thisString7=(sharedPreferences.getString("myCoping7", ""));
                
        if(thisString7.length()>0){
           myButton7.setVisibility(View.VISIBLE);
           myButton7.setText(sharedPreferences.getString("myCoping7", ""));
           }
        
        myButton8=(Button)findViewById(R.id.said8);
        myButton8.setVisibility(View.GONE);

        String thisString8=(sharedPreferences.getString("myCoping8", ""));
                
        if(thisString8.length()>0){
           myButton8.setVisibility(View.VISIBLE);
           myButton8.setText(sharedPreferences.getString("myCoping8", ""));
           }
        
        myButton9=(Button)findViewById(R.id.said9);
        myButton9.setVisibility(View.GONE);

        String thisString9=(sharedPreferences.getString("myCoping9", ""));
                
        if(thisString9.length()>0){
           myButton9.setVisibility(View.VISIBLE);
           myButton9.setText(sharedPreferences.getString("myCoping9", ""));
           }
        
        myButton10=(Button)findViewById(R.id.said10);
        myButton10.setVisibility(View.GONE);

        String thisString10=(sharedPreferences.getString("myCoping10", ""));
                
        if(thisString10.length()>0){
           myButton10.setVisibility(View.VISIBLE);
           myButton10.setText(sharedPreferences.getString("myCoping10", ""));
           }
        
        myButton11=(Button)findViewById(R.id.said11);
        myButton11.setVisibility(View.GONE);

        String thisString11=(sharedPreferences.getString("myCoping11", ""));
                
        if(thisString11.length()>0){
           myButton11.setVisibility(View.VISIBLE);
           myButton11.setText(sharedPreferences.getString("myCoping11", ""));
           }
        
        myButton12=(Button)findViewById(R.id.said12);
        myButton12.setVisibility(View.GONE);

        String thisString12=(sharedPreferences.getString("myCoping12", ""));
                
        if(thisString12.length()>0){
           myButton12.setVisibility(View.VISIBLE);
           myButton12.setText(sharedPreferences.getString("myCoping12", ""));
           }
        
        myButton13=(Button)findViewById(R.id.said13);
        myButton13.setVisibility(View.GONE);

        String thisString13=(sharedPreferences.getString("myCoping13", ""));
                
        if(thisString13.length()>0){
           myButton13.setVisibility(View.VISIBLE);
           myButton13.setText(sharedPreferences.getString("myCoping13", ""));
           }
        
        myButton14=(Button)findViewById(R.id.said14);
        myButton14.setVisibility(View.GONE);

        String thisString14=(sharedPreferences.getString("myCoping14", ""));
                
        if(thisString14.length()>0){
           myButton14.setVisibility(View.VISIBLE);
           myButton14.setText(sharedPreferences.getString("myCoping14", ""));
           }
        
        myButton15=(Button)findViewById(R.id.said15);
        myButton15.setVisibility(View.GONE);

        String thisString15=(sharedPreferences.getString("myCoping15", ""));
                
        if(thisString15.length()>0){
           myButton15.setVisibility(View.VISIBLE);
           myButton15.setText(sharedPreferences.getString("myCoping15", ""));
           }
        
        myButton16=(Button)findViewById(R.id.said16);
        myButton16.setVisibility(View.GONE);

        String thisString16=(sharedPreferences.getString("myCoping16", ""));
                
        if(thisString16.length()>0){
           myButton16.setVisibility(View.VISIBLE);
           myButton16.setText(sharedPreferences.getString("myCoping16", ""));
           }
        
        myButton17=(Button)findViewById(R.id.said17);
        myButton17.setVisibility(View.GONE);

        String thisString17=(sharedPreferences.getString("myCoping17", ""));
                
        if(thisString17.length()>0){
           myButton17.setVisibility(View.VISIBLE);
           myButton17.setText(sharedPreferences.getString("myCoping17", ""));
           }
        
        myButton18=(Button)findViewById(R.id.said18);
        myButton18.setVisibility(View.GONE);

        String thisString18=(sharedPreferences.getString("myCoping18", ""));
                
        if(thisString18.length()>0){
           myButton18.setVisibility(View.VISIBLE);
           myButton18.setText(sharedPreferences.getString("myCoping18", ""));
           }
        
        myButton19=(Button)findViewById(R.id.said19);
        myButton19.setVisibility(View.GONE);

        String thisString19=(sharedPreferences.getString("myCoping19", ""));
                
        if(thisString19.length()>0){
           myButton19.setVisibility(View.VISIBLE);
           myButton19.setText(sharedPreferences.getString("myCoping19", ""));
           }
        
        myButton20=(Button)findViewById(R.id.said20);
        myButton20.setVisibility(View.GONE);

        String thisString20=(sharedPreferences.getString("myCoping20", ""));
                
        if(thisString20.length()>0){
           myButton20.setVisibility(View.VISIBLE);
           myButton20.setText(sharedPreferences.getString("myCoping", ""));
           }
        
        myButton21=(Button)findViewById(R.id.said21);
        myButton21.setVisibility(View.GONE);

        String thisString21=(sharedPreferences.getString("myCoping21", ""));
                
        if(thisString21.length()>0){
           myButton21.setVisibility(View.VISIBLE);
           myButton21.setText(sharedPreferences.getString("myCoping21", ""));
           }
        
        myButton22=(Button)findViewById(R.id.said22);
        myButton22.setVisibility(View.GONE);

        String thisString22=(sharedPreferences.getString("myCoping22", ""));
                
        if(thisString22.length()>0){
           myButton22.setVisibility(View.VISIBLE);
           myButton22.setText(sharedPreferences.getString("myCoping22", ""));
           }
        
        myButton23=(Button)findViewById(R.id.said23);
        myButton23.setVisibility(View.GONE);

        String thisString23=(sharedPreferences.getString("myCoping23", ""));
                
        if(thisString23.length()>0){
           myButton23.setVisibility(View.VISIBLE);
           myButton23.setText(sharedPreferences.getString("myCoping23", ""));
           }
        
        myButton25=(Button)findViewById(R.id.said25);
        myButton25.setVisibility(View.GONE);

        String thisString25=(sharedPreferences.getString("myCoping25", ""));
                
        if(thisString25.length()>0){
           myButton25.setVisibility(View.VISIBLE);
           myButton25.setText(sharedPreferences.getString("myCoping25", ""));
           }
        
        myButton26=(Button)findViewById(R.id.said26);
        myButton26.setVisibility(View.GONE);

        String thisString26=(sharedPreferences.getString("myCoping26", ""));
                
        if(thisString26.length()>0){
           myButton26.setVisibility(View.VISIBLE);
           myButton26.setText(sharedPreferences.getString("myCoping26", ""));
           }
        
        myButton27=(Button)findViewById(R.id.said27);
        myButton27.setVisibility(View.GONE);

        String thisString27=(sharedPreferences.getString("myCoping27", ""));
                
        if(thisString27.length()>0){
           myButton27.setVisibility(View.VISIBLE);
           myButton27.setText(sharedPreferences.getString("myCoping27", ""));
           }
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.skills_you_said, menu);
		return true;
	}
	
	public void backToStart(View view) {      
    	Intent intent = new Intent(this, MainActivity.class);
    	startActivity(intent);
    }

	public void addMore(View view) {
		Intent intent = new Intent(this, AddASkill.class);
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
			View rootView = inflater.inflate(R.layout.fragment_skills_you_said,
					container, false);
			return rootView;
		}
	}

}
