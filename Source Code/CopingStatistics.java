package com.example.tryitfour;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.example.tryitfour.MainActivity.PlaceholderFragment;

import android.content.Context;
import android.content.Intent;
import android.app.Activity;
import android.app.ActionBar;
import android.app.Fragment;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.os.Build;
import android.preference.PreferenceManager;

public class CopingStatistics extends Activity {

	private static String myprefs2 = "com.example.tryitfour";
	private List<Double> data = new ArrayList<Double>();
	
	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_coping_statistics);
        
        SharedPreferences prefs = getSharedPreferences(myprefs2, Context.MODE_PRIVATE);
    	SharedPreferences sharedPreferences = getSharedPreferences("MY_SHARED_PREF", Context.MODE_PRIVATE);
        
        data.add((double) prefs.getInt("permanentcounter", 0));
        data.add((double) prefs.getInt("permanentcounter2", 0));
        data.add((double) prefs.getInt("permanentcounter3", 0));
        data.add((double) prefs.getInt("permanentcounter4", 0));
        data.add((double) prefs.getInt("permanentcounter5", 0));
        data.add((double) prefs.getInt("permanentcounter6", 0));
        data.add((double) prefs.getInt("permanentcounter7", 0));
        data.add((double) prefs.getInt("permanentcounter8", 0));
        data.add((double) prefs.getInt("permanentcounter9", 0));
        data.add((double) prefs.getInt("permanentcounter10", 0));
        data.add((double) prefs.getInt("permanentcounter11", 0));
        data.add((double) prefs.getInt("permanentcounter12", 0));
        data.add((double) prefs.getInt("permanentcounter13", 0));
        data.add((double) prefs.getInt("permanentcounter14", 0));
        data.add((double) prefs.getInt("permanentcounter15", 0));
        data.add((double) prefs.getInt("permanentcounter16", 0));
        data.add((double) prefs.getInt("permanentcounter17", 0));
        data.add((double) prefs.getInt("permanentcounter18", 0));
        data.add((double) prefs.getInt("permanentcounter19", 0));
        data.add((double) prefs.getInt("permanentcounter20", 0));
        data.add((double) prefs.getInt("permanentcounter21", 0));
        data.add((double) prefs.getInt("permanentcounter22", 0));
        data.add((double) prefs.getInt("permanentcounter23", 0));
        data.add((double) prefs.getInt("permanentcounter24", 0));
        
        Collections.sort(data);
        Collections.reverse(data);
        
        double skillone = data.get(1);
        double skilltwo = data.get(2);
        double skillthree = data.get(3);
        
        String stringone="";
        String stringtwo="";
        String stringthree="";
        
        if (skillone==((double)prefs.getInt("permanentcounter", 0)))  
            stringone = "Play with animals";
        else if (skillone==((double)prefs.getInt("permanentcounter2", 0)))
            stringone = "Focus on Kids";
        else if (skillone==((double)prefs.getInt("permanentcounter3", 0)))
            stringone = "Do crafts";
        else if (skillone==((double)prefs.getInt("permanentcounter4", 0)))
            stringone = "Take a bath";
        else if (skillone==((double)prefs.getInt("permanentcounter5", 0)))
            stringone = "Practice meditation";
        else if (skillone==((double)prefs.getInt("permanentcounter6", 0)))
            stringone = "Practice yoga";
        else if (skillone==((double)prefs.getInt("permanentcounter7", 0)))
            stringone = "Go shopping";
        else if (skillone==((double)prefs.getInt("permanentcounter8", 0)))
            stringone = "Lift weights";
        else if (skillone==((double)prefs.getInt("permanentcounter9", 0)))
            stringone = "Listen to or play music";
        else if (skillone==((double)prefs.getInt("permanentcounter10", 0)))
            stringone = "Smoke a cigarette";
        else if (skillone==((double)prefs.getInt("permanentcounter11", 0)))
            stringone = "Eat something";
        else if (skillone==((double)prefs.getInt("permanentcounter12", 0)))
            stringone = "Watch TV or a movie";
        else if (skillone==((double)prefs.getInt("permanentcounter13", 0)))
            stringone = "Go running or walking";
        else if (skillone==((double)prefs.getInt("permanentcounter14", 0)))
            stringone = "Talk to people";
        else if (skillone==((double)prefs.getInt("permanentcounter15", 0)))
            stringone = "Read a book";
        else if (skillone==((double)prefs.getInt("permanentcounter16", 0)))
            stringone = "Go online";
        else if (skillone==((double)prefs.getInt("permanentcounter17", 0)))
            stringone = "Browse Facebook";
        else if (skillone==((double)prefs.getInt("permanentcounter18", 0)))
            stringone = "Play a game";
        else if (skillone==((double)prefs.getInt("permanentcounter19", 0)))
            stringone = "Have sex";
        else if (skillone==((double)prefs.getInt("permanentcounter20", 0)))
            stringone = "Go to sleep";
        else if (skillone==((double)prefs.getInt("permanentcounter21", 0)))
            stringone = "Make a pro|con list";
        else if (skillone==((double)prefs.getInt("permanentcounter22", 0)))
            stringone = "Do chores";
        else if (skillone==((double)prefs.getInt("permanentcounter23", 0)))
            stringone = "Bake or cook something";
        else if (skillone==((double)prefs.getInt("permanentcounter24", 0)))
            stringone = "Something else";
        
        if (skilltwo==((double)prefs.getInt("permanentcounter", 0)) && !stringone.equals("Play with animals"))
            stringtwo = "Play with animals";
          else if (skilltwo==((double)prefs.getInt("permanentcounter2", 0)) && !stringone.equals("Focus on kids"))
              stringtwo = "Focus on Kids";
          else if (skilltwo==((double)prefs.getInt("permanentcounter3", 0)) && !stringone.equals("Do crafts"))
              stringtwo = "Do crafts";
          else if (skilltwo==((double)prefs.getInt("permanentcounter4", 0)) && !stringone.equals("Take a bath"))
              stringtwo = "Take a bath";
          else if (skilltwo==((double)prefs.getInt("permanentcounter5", 0)) && !stringone.equals("Practice meditation"))
              stringtwo = "Practice meditation";
          else if (skilltwo==((double)prefs.getInt("permanentcounter6", 0)) && !stringone.equals("Practice yoga"))
              stringtwo = "Practice yoga";
          else if (skilltwo==((double)prefs.getInt("permanentcounter7", 0)) && !stringone.equals("Go shopping"))
              stringtwo = "Go shopping";
          else if (skilltwo==((double)prefs.getInt("permanentcounter8", 0)) && !stringone.equals("Lift weights"))
              stringtwo = "Lift weights";
          else if (skilltwo==((double)prefs.getInt("permanentcounter9", 0)) && !stringone.equals("Listen to or play music"))
              stringtwo = "Listen to or play music";
          else if (skilltwo==((double)prefs.getInt("permanentcounter10", 0)) && !stringone.equals("Smoke a cigarette"))
              stringtwo = "Smoke a cigarette";
          else if (skilltwo==((double)prefs.getInt("permanentcounter11", 0)) && !stringone.equals("Eat something"))
              stringtwo = "Eat something";
          else if (skilltwo==((double)prefs.getInt("permanentcounter12", 0)) && !stringone.equals("Watch TV or a movie"))
              stringtwo = "Watch TV or a movie";
          else if (skilltwo==((double)prefs.getInt("permanentcounter13", 0)) && !stringone.equals("Go running or walking"))
              stringtwo = "Go running or walking";
          else if (skilltwo==((double)prefs.getInt("permanentcounter14", 0)) && !stringone.equals("Talk to people"))
              stringtwo = "Talk to people";
          else if (skilltwo==((double)prefs.getInt("permanentcounter15", 0)) && !stringone.equals("Read a book"))
              stringtwo = "Read a book";
          else if (skilltwo==((double)prefs.getInt("permanentcounter16", 0)) && !stringone.equals("Go online"))
              stringtwo = "Go online";
          else if (skilltwo==((double)prefs.getInt("permanentcounter17", 0)) && !stringone.equals("Browse Facebook"))
              stringtwo = "Browse Facebook";
          else if (skilltwo==((double)prefs.getInt("permanentcounter18", 0)) && !stringone.equals("Play a game"))
              stringtwo = "Play a game";
          else if (skilltwo==((double)prefs.getInt("permanentcounter19", 0)) && !stringone.equals("Have sex"))
              stringtwo = "Have sex";
          else if (skilltwo==((double)prefs.getInt("permanentcounter20", 0)) && !stringone.equals("Go to sleep"))
              stringtwo = "Go to sleep";
          else if (skilltwo==((double)prefs.getInt("permanentcounter21", 0)) && !stringone.equals("Make a pro|con list"))
              stringtwo = "Make a pro|con list";
          else if (skilltwo==((double)prefs.getInt("permanentcounter22", 0)) && !stringone.equals("Do chores"))
              stringtwo = "Do chores";
          else if (skilltwo==((double)prefs.getInt("permanentcounter23", 0)) && !stringone.equals("Bake or cook something"))
              stringtwo = "Bake or cook something";
          else if (skilltwo==((double)prefs.getInt("permanentcounter24", 0)) && !stringone.equals("Something else"))
              stringtwo = "Something else";
          else
        	  stringtwo = stringone;
        
        if (skillthree==((double)prefs.getInt("permanentcounter", 0)) && !stringone.equals("Play with animals") && !stringtwo.equals("Play with animals"))
            stringthree = "Play with animals";
          else if (skillthree==((double)prefs.getInt("permanentcounter2", 0)) && !stringone.equals("Focus on kids") && !stringtwo.equals("Focus on kids"))
              stringthree = "Focus on Kids";
          else if (skillthree==((double)prefs.getInt("permanentcounter3", 0)) && !stringone.equals("Do crafts") && !stringtwo.equals("Do crafts"))
              stringthree = "Do crafts";
          else if (skillthree==((double)prefs.getInt("permanentcounter4", 0)) && !stringone.equals("Take a bath") && !stringtwo.equals("Take a bath"))
              stringthree = "Take a bath";
          else if (skillthree==((double)prefs.getInt("permanentcounter5", 0)) && !stringone.equals("Practice meditation") && !stringtwo.equals("Practice meditation"))
              stringthree = "Practice meditation";
          else if (skillthree==((double)prefs.getInt("permanentcounter6", 0)) && !stringone.equals("Practice yoga") && !stringtwo.equals("Practice yoga"))
              stringthree = "Practice yoga";
          else if (skillthree==((double)prefs.getInt("permanentcounter7", 0)) && !stringone.equals("Go shopping") && !stringtwo.equals("Go shopping"))
              stringthree = "Go shopping";
          else if (skillthree==((double)prefs.getInt("permanentcounter8", 0)) && !stringone.equals("Lift weights") && !stringtwo.equals("Lift weights"))
              stringthree = "Lift weights";
          else if (skillthree==((double)prefs.getInt("permanentcounter9", 0)) && !stringone.equals("Listen to or play music") && !stringtwo.equals("Listen to or play music"))
              stringthree = "Listen to or play music";
          else if (skillthree==((double)prefs.getInt("permanentcounter10", 0)) && !stringone.equals("Smoke a cigarette") && !stringtwo.equals("Smoke a cigarette"))
              stringthree = "Smoke a cigarette";
          else if (skillthree==((double)prefs.getInt("permanentcounter11", 0)) && !stringone.equals("Eat something") && !stringtwo.equals("Eat something"))
              stringthree = "Eat something";
          else if (skillthree==((double)prefs.getInt("permanentcounter12", 0)) && !stringone.equals("Watch TV or a movie") && !stringtwo.equals("Watch TV or a movie"))
              stringthree = "Watch TV or a movie";
          else if (skillthree==((double)prefs.getInt("permanentcounter13", 0)) && !stringone.equals("Go running or walking") && !stringtwo.equals("Go running or walking"))
              stringthree = "Go running or walking";
          else if (skillthree==((double)prefs.getInt("permanentcounter14", 0)) && !stringone.equals("Talk to people") && !stringtwo.equals("Talk to people"))
              stringthree = "Talk to people";
          else if (skillthree==((double)prefs.getInt("permanentcounter15", 0)) && !stringone.equals("Read a book") && !stringtwo.equals("Read a book"))
              stringthree = "Read a book";
          else if (skillthree==((double)prefs.getInt("permanentcounter16", 0)) && !stringone.equals("Go online") && !stringtwo.equals("Go online"))
              stringthree = "Go online";
          else if (skillthree==((double)prefs.getInt("permanentcounter17", 0)) && !stringone.equals("Browse Facebook") && !stringtwo.equals("Browse Facebook"))
              stringthree = "Browse Facebook";
          else if (skillthree==((double)prefs.getInt("permanentcounter18", 0)) && !stringone.equals("Play a game") && !stringtwo.equals("Play a game"))
              stringthree = "Play a game";
          else if (skillthree==((double)prefs.getInt("permanentcounter19", 0)) && !stringone.equals("Have sex") && !stringtwo.equals("Have sex"))
              stringthree = "Have sex";
          else if (skillthree==((double)prefs.getInt("permanentcounter20", 0)) && !stringone.equals("Go to sleep") && !stringtwo.equals("Go to sleep"))
              stringthree = "Go to sleep";
          else if (skillthree==((double)prefs.getInt("permanentcounter21", 0)) && !stringone.equals("Make a pro|con list") && !stringtwo.equals("Make a pro|con list"))
              stringthree = "Make a pro|con list";
          else if (skillthree==((double)prefs.getInt("permanentcounter22", 0)) && !stringone.equals("Do chores") && !stringtwo.equals("Do chores"))
              stringthree = "Do chores";
          else if (skillthree==((double)prefs.getInt("permanentcounter23", 0)) && !stringone.equals("Bake or cook something") && !stringtwo.equals("Bake or cook something"))
              stringthree = "Bake or cook something";
          else if (skillthree==((double)prefs.getInt("permanentcounter24", 0)) && !stringone.equals("Something else") && !stringtwo.equals("Something else"))
              stringthree = "Something else";
          else
        	  stringthree = stringtwo;
       
        TextView copingstatistics3 = (TextView) findViewById(R.id.copingstatistics3);
        TextView copingstatistics4 = (TextView) findViewById(R.id.copingstatistics4);
        TextView copingstatistics5 = (TextView) findViewById(R.id.copingstatistics5);
        TextView copingstatistics6 = (TextView) findViewById(R.id.copingstatistics6);
        TextView copingstatistics7 = (TextView) findViewById(R.id.copingstatistics7);
        TextView copingstatistics8 = (TextView) findViewById(R.id.copingstatistics8);
        
        copingstatistics3.setText(stringone);
        copingstatistics4.setText(String.valueOf(skillone));
        copingstatistics5.setText(stringtwo);
        copingstatistics6.setText(String.valueOf(skilltwo));
        copingstatistics7.setText(stringthree);
        copingstatistics8.setText(String.valueOf(skillthree));
    }
	
	public void backToStart(View view) {
		Intent intent = new Intent(this, MainActivity.class);
    	startActivity(intent);
    }
	
	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.coping_statistics, menu);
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
					R.layout.fragment_coping_statistics, container, false);
			return rootView;
		}
	}

}
