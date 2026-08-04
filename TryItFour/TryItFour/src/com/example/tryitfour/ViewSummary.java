package com.example.tryitfour;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import android.app.Activity;
import android.app.ActionBar;
import android.app.Fragment;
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
import android.widget.RadioButton;
import android.widget.TextView;
import android.os.Build;
import android.preference.PreferenceManager;
import android.support.v7.app.ActionBarActivity;

public class ViewSummary extends ActionBarActivity {
	
	long date;
	int rate;
	String whathappened = "";
	String whoyouwith = "";
	String whereyou = "";
	String used = "";
	
	int permanentrate;
	int permanentrate2;
	int permanentrate3;
	int permanentrate4;
	
	String FeelingString = "";
	String SkillsString = "";
	
	private static String KEY_SAVED_RADIO_BUTTON_INDEX = "SAVED_RADIO_BUTTON_INDEX";
	private static String msp = "MY_SHARED_PREF";
	
	private static String count1 = "permanentcounter";
	private static String count2 = "permanentcounter2";
	
	private static String myprefs2 = "com.example.tryitfour";
	
	private static String nottoday = "timeAccessCraving_String";
	private static String pref0 = "cravingTime";
	private static String pref1 = "timeAccessCraving";
	private static String pref2 = "SAVED_RADIO_BUTTON_INDEX";
	private static String pref3 = "whatHappening";
	private static String pref4 = "whoWereYouWith";
	private static String pref5 = "whereYou";
	private static String pref6 = "endUpUsing_";
	
	private static String pref7 = "Intensity1";
	private static String pref8 = "Intensity2";
	private static String pref9 = "Intensity3";
	private static String pref10 = "Intensity4";
	
	private static String prefs_Skill = "putSkill1";
	private static String prefs_Skill2 = "putSkill2";
	private static String prefs_Skill3 = "putSkill3";
	private static String prefs_Skill4 = "putSkill4";
	private static String prefs_Skill5 = "putSkill5";
	private static String prefs_Skill6 = "putSkill6";
	private static String prefs_Skill7 = "putSkill7";
	private static String prefs_Skill8 = "putSkill8";
	private static String prefs_Skill9 = "putSkill9";
	private static String prefs_Skill10 = "putSkill10";
	private static String prefs_Skill11 = "putSkill11";
	private static String prefs_Skill12 = "putSkill12";
	
	private static String prefs_Skill13 = "putSkill13";
	private static String prefs_Skill14 = "putSkill14";
	private static String prefs_Skill15 = "putSkill15";
	private static String prefs_Skill16 = "putSkill16";
	private static String prefs_Skill17 = "putSkill17";
	private static String prefs_Skill18 = "putSkill18";
	private static String prefs_Skill19 = "putSkill19";
	private static String prefs_Skill20 = "putSkill20";
	private static String prefs_Skill21 = "putSkill21";
	private static String prefs_Skill22 = "putSkill22";
	private static String prefs_Skill23 = "putSkill23";
	private static String prefs_Skill24 = "putSkill24";
	private static String prefs_Skill25 = "putSkill25";
	private static String prefs_Skill26 = "putSkill26";
	
//	private static String coping_Skill = "myCoping1";
	
	private static String how_Feeling = "putFeeling1";
	private static String how_Feeling2 = "putFeeling2";
	private static String how_Feeling3 = "putFeeling3";
	private static String how_Feeling4 = "putFeeling4";
	private static String how_Feeling5 = "putFeeling5";
	private static String how_Feeling6 = "putFeeling6";
	private static String how_Feeling7 = "putFeeling7";
	private static String how_Feeling8 = "putFeeling8";
	private static String how_Feeling9 = "putFeeling9";
	private static String how_Feeling10 = "putFeeling10";
	private static String how_Feeling11 = "putFeeling11";
	private static String how_Feeling12 = "putFeeling12";
	private static String how_Feeling13 = "putFeeling13";
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_view_summary);
		
		SharedPreferences sharedPreferences = getSharedPreferences(msp, Context.MODE_PRIVATE);
		SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
		SharedPreferences prefs2 = getSharedPreferences(myprefs2, Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = prefs2.edit();
		
		date = sharedPreferences.getLong(pref1, 0);
		
		SimpleDateFormat dateformatMMDDYYYY = new SimpleDateFormat("MM/dd/yyyy");
		StringBuilder nowMMDDYYYY = new StringBuilder( dateformatMMDDYYYY.format( date ) );
		
		rate = sharedPreferences.getInt(pref2, 0);
		rate = rate + 1;
		whathappened = sharedPreferences.getString(pref3, "");
		whoyouwith = sharedPreferences.getString(pref4, "");
		whereyou = sharedPreferences.getString(pref5, "");
		used = sharedPreferences.getString(pref6, "");
		
		// SharedPreferences.Editor editor = sharedPreferences.edit();
		
		permanentrate = prefs.getInt(pref7, -1); 
		permanentrate2 = prefs.getInt(pref8, -1);
		permanentrate3 = prefs.getInt(pref9, -1);
		permanentrate4 = prefs.getInt(pref10, -1);
		
		if (permanentrate == -1)
			prefs.edit().putInt(pref7, rate).commit();
		else if (permanentrate2 == -1)
			prefs.edit().putInt(pref8, rate).commit();
		else if (permanentrate3 == -1)
			prefs.edit().putInt(pref9, rate).commit();
		else if (permanentrate4 == -1)
			prefs.edit().putInt(pref10, rate).commit();
		else
			prefs.edit().putInt(pref7, rate).commit();
		//SkillsString = "";
		//((Editor) prefs).putInt(pref8, rate);
		
		 if (!sharedPreferences.getString(prefs_Skill, "").equals(""))
	       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill2, "").equals(""))
           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill2, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill3, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill3, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill4, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill4, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill5, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill5, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill6, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill6, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill7, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill7, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill8, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill8, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill9, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill9, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill10, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill10, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill11, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill11, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill12, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill12, "") + " ";
		 
		 if (!sharedPreferences.getString(prefs_Skill13, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill13, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill14, "").equals(""))
	           SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill14, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill15, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill15, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill16, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill16, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill17, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill17, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill18, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill18, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill19, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill19, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill20, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill20, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill21, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill21, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill22, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill22, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill23, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill23, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill24, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill24, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill25, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill25, "") + " ";
		 if (!sharedPreferences.getString(prefs_Skill26, "").equals(""))
		       SkillsString = SkillsString + sharedPreferences.getString(prefs_Skill24, "") + " ";
		 
		 if (!sharedPreferences.getString(how_Feeling, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling2, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling2, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling3, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling3, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling4, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling4, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling5, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling5, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling6, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling6, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling7, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling7, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling8, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling8, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling9, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling9, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling10, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling10, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling11, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling11, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling12, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling12, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling12, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling12, "") + " ";
		 if (!sharedPreferences.getString(how_Feeling13, "").equals(""))
		       FeelingString = FeelingString + sharedPreferences.getString(how_Feeling13, "") + " ";
        
	//   + " " + sharedPreferences.getString(coping_Skill, "")
	//   + " " + sharedPreferences.getString(how_Feeling, "");
		
		TextView abctext = (TextView) findViewById(R.id.summary2);
		TextView abctext2 = (TextView) findViewById(R.id.summary3);
		TextView abctext3 = (TextView) findViewById(R.id.summary4);
		TextView abctext4 = (TextView) findViewById(R.id.summary5);
		TextView abctext5 = (TextView) findViewById(R.id.summary6);
		TextView abctext6 = (TextView) findViewById(R.id.summary7);
		TextView abctext7 = (TextView) findViewById(R.id.summary8);
		TextView abctext8 = (TextView) findViewById(R.id.summary9);
		
		String abctext_;
		
		if (!sharedPreferences.getString(nottoday, "").equals(""))
		{
			abctext_ = "Date: " + sharedPreferences.getString(nottoday, "")
			  + " (" + sharedPreferences.getString(pref0, "") + ")";
		}
		else
			abctext_ = "Date: " + nowMMDDYYYY;
		
		String abctext2_ = "Intensity: " + rate + " out of 10";
		String abctext3_ = "What happened: " + whathappened;
		String abctext4_ = "Who you were with: " + whoyouwith;
		String abctext5_ = "Where: " + whereyou;
		String abctext6_ = "Used: " + used;
		String abctext7_ = "Skills: " + SkillsString;
		String abctext8_ = "How feeling: " + FeelingString;
		
		abctext.setText(abctext_);
		abctext2.setText(abctext2_);
		abctext3.setText(abctext3_);
		abctext4.setText(abctext4_);
		abctext5.setText(abctext5_);
		abctext6.setText(abctext6_);
		abctext7.setText(abctext7_);
		abctext8.setText(abctext8_);
		
	    // begin file output
		
		String data = abctext_ + "\n"
				    + abctext2_ + "\n"
				    + abctext3_ + "\n"
				    + abctext4_ + "\n"
				    + abctext5_ + "\n"
				    + abctext6_ + "\n"
				    + abctext7_ + "\n"
				    + abctext8_ + "\n";
		
		File folder=getCacheDir();
		File myFile=new File(folder, "mydata1.txt");
		File myFile2=new File(folder, "mydata2.txt");
		File myFile3=new File(folder, "mydata3.txt");
		
		if(myFile.length()!=0 && myFile2.length()!= 0 && myFile3.length()!= 0 && 
		  !myFile.isDirectory() && !myFile2.isDirectory() && !myFile3.isDirectory())
		{
			writeData(myFile3, readData(myFile2));
			writeData(myFile2, readData(myFile));
			myFile=new File(folder, "mydata1.txt");
			writeData(myFile, data);
		}
		
		else if (myFile.length()!=0 && myFile2.length()!=0
				 && !myFile.isDirectory() && !myFile2.isDirectory())
		    writeData(myFile3, data);
		
		else if (myFile.length()!=0 && !myFile.isDirectory())
			writeData(myFile2, data);
		
		else
			writeData(myFile, data);
		
		// FileOutputStream fileOutputStream=null;
		
		// prefs = getSharedPreferences("com.example.tryitfour", MODE_PRIVATE);
		editor.putInt("permanentcounter", prefs2.getInt("permanentcounter", 0) + sharedPreferences.getInt("putSkill1_counter", 0)).commit();
		editor.putInt("permanentcounter2", prefs2.getInt("permanentcounter2", 0) + sharedPreferences.getInt("putSkill2_counter", 0));
		editor.putInt("permanentcounter3", prefs2.getInt("permanentcounter3", 0) + sharedPreferences.getInt("putSkill3_counter", 0));
		editor.putInt("permanentcounter4", prefs2.getInt("permanentcounter4", 0) + sharedPreferences.getInt("putSkill4_counter", 0));
		editor.putInt("permanentcounter5", prefs2.getInt("permanentcounter5", 0) + sharedPreferences.getInt("putSkill5_counter", 0));
		editor.putInt("permanentcounter6", prefs2.getInt("permanentcounter6", 0) + sharedPreferences.getInt("putSkill6_counter", 0));
		editor.putInt("permanentcounter7", prefs2.getInt("permanentcounter7", 0) + sharedPreferences.getInt("putSkill7_counter", 0));
		editor.putInt("permanentcounter8", prefs2.getInt("permanentcounter8", 0) + sharedPreferences.getInt("putSkill8_counter", 0));
		editor.putInt("permanentcounter9", prefs2.getInt("permanentcounter9", 0) + sharedPreferences.getInt("putSkill9_counter", 0));
		editor.putInt("permanentcounter10", prefs2.getInt("permanentcounter10", 0) + sharedPreferences.getInt("putSkill10_counter", 0));
		editor.putInt("permanentcounter11", prefs2.getInt("permanentcounter11", 0) + sharedPreferences.getInt("putSkill11_counter", 0));
		editor.putInt("permanentcounter12", prefs2.getInt("permanentcounter12", 0) + sharedPreferences.getInt("putSkill12_counter", 0));
		editor.putInt("permanentcounter13", prefs2.getInt("permanentcounter13", 0) + sharedPreferences.getInt("putSkill13_counter", 0));
		editor.putInt("permanentcounter14", prefs2.getInt("permanentcounter14", 0) + sharedPreferences.getInt("putSkill14_counter", 0));
		editor.putInt("permanentcounter15", prefs2.getInt("permanentcounter15", 0) + sharedPreferences.getInt("putSkill15_counter", 0));
		editor.putInt("permanentcounter16", prefs2.getInt("permanentcounter16", 0) + sharedPreferences.getInt("putSkill16_counter", 0));
		editor.putInt("permanentcounter17", prefs2.getInt("permanentcounter17", 0) + sharedPreferences.getInt("putSkill17_counter", 0));
		editor.putInt("permanentcounter18", prefs2.getInt("permanentcounter18", 0) + sharedPreferences.getInt("putSkill18_counter", 0));
		editor.putInt("permanentcounter19", prefs2.getInt("permanentcounter19", 0) + sharedPreferences.getInt("putSkill19_counter", 0));
		editor.putInt("permanentcounter20", prefs2.getInt("permanentcounter20", 0) + sharedPreferences.getInt("putSkill20_counter", 0));
		editor.putInt("permanentcounter21", prefs2.getInt("permanentcounter21", 0) + sharedPreferences.getInt("putSkill21_counter", 0));
		editor.putInt("permanentcounter22", prefs2.getInt("permanentcounter22", 0) + sharedPreferences.getInt("putSkill22_counter", 0));
		editor.putInt("permanentcounter23", prefs2.getInt("permanentcounter23", 0) + sharedPreferences.getInt("putSkill23_counter", 0));
		editor.putInt("permanentcounter24", prefs2.getInt("permanentcounter24", 0) + sharedPreferences.getInt("putSkill24_counter", 0));
		editor.commit();
	}
	
	private void writeData(File myFile, String data)
	{
		FileOutputStream fileOutputStream=null;
		try {
			fileOutputStream=new FileOutputStream(myFile);
			fileOutputStream.write(data.getBytes());
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		finally{
			if(fileOutputStream!=null)
			{
				try {
					fileOutputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	private String readData(File myFile)
	{
		FileInputStream fileInputStream=null;
	    try {
	    	fileInputStream=new FileInputStream(myFile);
	    	int read=-1;
	    	StringBuffer stringBuffer=new StringBuffer();
	    	while((read=fileInputStream.read())!=-1)
	    	{
	    		stringBuffer.append((char)read);
	    	}
	    	return stringBuffer.toString();
	    } catch (FileNotFoundException e) {
	    	e.printStackTrace();
	} catch (IOException e) {
		e.printStackTrace();
	}
	finally{
		if(fileInputStream!=null)
		{
			try {
				fileInputStream.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	return null;
}
			
	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.view_summary, menu);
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
	public void backToStart(View view) {
		Intent intent = new Intent(this, MainActivity.class);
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
			View rootView = inflater.inflate(R.layout.fragment_view_summary,
					container, false);
			return rootView;
		}
	}

}
