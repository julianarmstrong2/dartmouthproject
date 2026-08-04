package com.example.tryitfour;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import android.app.Activity;
import android.app.ActionBar;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.os.Build;

public class CopingData extends Activity {
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fragment_coping_data);
		
		TextView textView=(TextView) findViewById(R.id.cdatatextview);
		TextView textView2=(TextView) findViewById(R.id.cdatatextview2);
		TextView textView3=(TextView) findViewById(R.id.cdatatextview3);
		
		boolean zerofiles = true;
		boolean onefile = false;
		boolean twofiles = false;
		boolean threefiles = false;

		File folder=getCacheDir();
		
		File myFile=new File(folder, "mydata1.txt");
		File myFile2=new File(folder, "mydata2.txt");
		File myFile3=new File(folder, "mydata3.txt");
		
		if(myFile3.length()!=0 && !myFile3.isDirectory() && !myFile2.isDirectory() && !myFile.isDirectory()
		   && myFile2.length() !=0 && myFile3.length() != 0)
		{
			myFile=new File(folder, "mydata1.txt");
			myFile2=new File(folder, "mydata2.txt");
			myFile3=new File(folder, "mydata3.txt");
			
			zerofiles = false;
			onefile = false;
			twofiles = false;
			threefiles = true;
		}
		else if(myFile3.length()==0 && !myFile3.isDirectory() && myFile2.length()!=0 && !myFile2.isDirectory()
			  && myFile.length() != 0 && !myFile.isDirectory())
		{
			myFile=new File(folder, "mydata1.txt");
			myFile2=new File(folder, "mydata2.txt");
			
			zerofiles = false;
			onefile = false;
			twofiles = true;
			threefiles = false;
		}
		else if(myFile.length()!=0 && !myFile.isDirectory() && myFile2.length() == 0 && !myFile2.isDirectory()
				&& myFile3.length() == 0 && !myFile3.isDirectory())
		{
			myFile=new File(folder, "mydata1.txt");
			
			zerofiles = false;
			onefile = true;
		}
		else if(myFile.length()==0)
		  zerofiles = true;
		
		String data=readData(myFile);
		String data2=readData(myFile2);
		String data3=readData(myFile3);
		
		if(data!=null && data2 != null && data3 != null && threefiles == true)
		{
			textView.setText(data);
			textView2.setText(data2);
			textView3.setText(data3);
		}
		else if(data!=null && data2 != null && twofiles == true)
		{
			textView.setText(data2);
			textView2.setText(data);
		}
		else if(data!=null && onefile == true)
		{
			textView.setText(data);
		}
		else if(zerofiles == true || data == null)
		{
			textView.setText("No data available");
		}
		
		// FileOutputStream fileOutputStream=null;
		// writeData(myFile, data);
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
	
	public void backToStart(View view) {
		Intent intent = new Intent(this, MainActivity.class);
    	startActivity(intent);
    }
	
	@Override
	public boolean onCreateOptionsMenu(Menu menu) {

		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.coping_data, menu);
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
			View rootView = inflater.inflate(R.layout.fragment_coping_data,
					container, false);
			return rootView;
		}
	}

}
