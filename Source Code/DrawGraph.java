package com.example.tryitfour;

import java.net.Proxy.Type;

import org.achartengine.ChartFactory;
import org.achartengine.model.CategorySeries;
import org.achartengine.model.XYMultipleSeriesDataset;
import org.achartengine.renderer.XYMultipleSeriesRenderer;
import org.achartengine.renderer.XYSeriesRenderer;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.preference.PreferenceManager;

    public class DrawGraph {
    	
    	String pref7 = "Intensity1";
    	String pref8 = "Intensity2";
    	String pref9 = "Intensity3";
    	String pref10 = "Intensity4";
  
        public Intent getIntent(Context context){
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        int y[]={prefs.getInt(pref7, 0),prefs.getInt(pref8, 0),prefs.getInt(pref9, 0),prefs.getInt(pref10, 0)};
        CategorySeries series= new CategorySeries("INTENSITY");
        for (int i = 0; i < y.length; i++) {
            series.add("Bar"+(i+1),y[i]);
        }
        
        XYMultipleSeriesDataset dataset= new XYMultipleSeriesDataset();
        dataset.addSeries(series.toXYSeries());
        XYSeriesRenderer renderer = new XYSeriesRenderer();
        renderer.setColor(Color.GREEN);
        renderer.setDisplayChartValues(true);
        renderer.setChartValuesSpacing((float) 5.5d);
        renderer.setLineWidth((float) 10.5d);


        XYMultipleSeriesRenderer mRenderer= new XYMultipleSeriesRenderer();
        mRenderer.addSeriesRenderer(renderer);
        mRenderer.setChartTitle("Cravings");
        mRenderer.setYTitle("Intensity");
        mRenderer.setZoomButtonsVisible(true);
        mRenderer.setShowGrid(true);
        mRenderer.setBarSpacing(.5);
        mRenderer.setApplyBackgroundColor(true);
        mRenderer.setBackgroundColor(Color.BLACK);
        mRenderer.setXAxisMin(0);
        mRenderer.setXAxisMax(5);
        mRenderer.setYAxisMax(10);
        mRenderer.setXLabels(0);
        mRenderer.addXTextLabel(1,"");
        mRenderer.addXTextLabel(2,"");
        mRenderer.addXTextLabel(3,"");
        mRenderer.addXTextLabel(4,"");
        mRenderer.setPanEnabled(true,true);
        Intent intent = ChartFactory.getBarChartIntent(context, dataset, mRenderer,org.achartengine.chart.BarChart.Type.DEFAULT);

        return intent;

       }    
    }