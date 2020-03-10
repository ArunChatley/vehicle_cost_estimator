package com.vehiclecost.vehiclecost;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.toptoche.searchablespinnerlibrary.SearchableSpinner;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    SearchableSpinner spinnerSegment,spinnerModel;
    Button btnCalculate;
    List<String> modelArray=new ArrayList<String>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerSegment =findViewById(R.id.spinner_segment);
        spinnerModel =findViewById(R.id.spinner_Model);
        btnCalculate =findViewById(R.id.btn_calculate);

        final String segment_array[] = getResources().getStringArray(R.array.segment_array);
//        String model_array[] = getResources().getStringArray(R.array.model_array);
        segmentCall(segment_array);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Calculating Vehicle Cost", Toast.LENGTH_SHORT).show();
            }
        });





    }

    private List<String> modelArrayCall() {
        modelArray.add("Select the model");
        modelArray.add("android");
        modelArray.add("apple");
        modelArray.add("android");
        modelArray.add("alegebra");
        modelArray.add("baskitball");
        modelArray.add("balley");
        modelArray.add("balley dance");
        modelArray.add("cat");
        modelArray.add("category");
        modelArray.add("Dog");
        modelArray.add("Donkey");
        modelArray.add("Elephant");
        modelArray.add("Elbow");
        modelArray.add("Fish");
        modelArray.add("Farmar");
        modelArray.add("Foolish");
        modelArray.add("Goat");
        modelArray.add("Ghost");
        modelArray.add("Germany");
        modelArray.add("Horse");
        modelArray.add("House-Full");

        return modelArray;
    }

    private void modelCall(List<String> string_array) {

        ArrayAdapter<String> adapterModel = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, string_array);
        spinnerModel.setAdapter(adapterModel);
        spinnerModel.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> adapter, View v, int position, long id) {
                // On selecting a spinner item
                ((TextView) adapter.getChildAt(0)).setTextColor(Color.BLACK);


            }

            @Override
            public void onNothingSelected(AdapterView<?> arg0) {
                // TODO Auto-generated method stub
            }
        });

    }

    private void segmentCall(String[] string_array) {
        ArrayAdapter<String> adapterSegment = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, string_array);

        spinnerSegment.setAdapter(adapterSegment);
        spinnerSegment.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapter, View v, int position, long id) {
                // On selecting a spinner item
                ((TextView) adapter.getChildAt(0)).setTextColor(Color.BLACK);
                if (position!=0){
                    modelArray.clear();
                    modelCall(modelArrayCall());
                }else {

                    modelArray.clear();
                    modelArray.add("Select the model");
                    modelCall(modelArray);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> arg0) {
                // TODO Auto-generated method stub

            }
        });

    }

}