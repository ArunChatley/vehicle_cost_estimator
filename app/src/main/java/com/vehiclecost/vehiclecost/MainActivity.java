package com.vehiclecost.vehiclecost;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.ProgressDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.toptoche.searchablespinnerlibrary.SearchableSpinner;
import com.vehiclecost.vehiclecost.costestimation.ExpandableListViewAdapter;
import com.vehiclecost.vehiclecost.costestimation.segmentmodel.Brand;
import com.vehiclecost.vehiclecost.costestimation.segmentmodel.Model;
import com.vehiclecost.vehiclecost.costestimation.segmentmodel.Obj;
import com.vehiclecost.vehiclecost.costestimation.segmentmodel.Segment;
import com.vehiclecost.vehiclecost.retrofit_clients.ApiClient;
import com.vehiclecost.vehiclecost.retrofit_clients.ApiInterface;
import com.vehiclecost.vehiclecost.utilities.CommonUtility;
import com.vehiclecost.vehiclecost.utilities.ConfigUtility;
import com.vehiclecost.vehiclecost.utilities.ConstantUtility;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ExpandableListView expandableListView;

    private ExpandableListViewAdapter expandableListViewAdapter;

    private List<String> listDataGroup;

    private HashMap<String, List<String>> listDataChild;


    private static final String SELECT_SEGMENT ="Select the Segment" ;
    private static final String SELECT_BRAND ="Select the Brand" ;
    private static final String SELECT_MODEL ="Select the Model" ;
    SearchableSpinner spinnerbrand,spinnerSegment,spinnerModel;
    Button btnCalculate;
    TextView tvVehicleCost;
    CardView cardVehicleCost,cardExpandableView;
    List<String> brandList=new ArrayList<>();
    List<Long> brandIdList=new ArrayList<>();
    List<String> segmentList =new ArrayList<>();
    List<Long> segmentId=new ArrayList<>();
    List<String> modelArray=new ArrayList<String>();
    List<Long> modelIdList=new ArrayList<Long>();
    List<Long> vehicleCostList=new ArrayList<>();

    private ProgressDialog progressDialog;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initViews();
        initObjects();

        brandCall();

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (spinnerbrand.getSelectedItem().equals(SELECT_BRAND)){
                    CommonUtility.showToast(MainActivity.this,ConstantUtility.CHOOSE_BRAND);
                }
                else if (spinnerSegment.getSelectedItem().equals(SELECT_SEGMENT)){
                    CommonUtility.showToast(MainActivity.this,ConstantUtility.CHOOSE_SEGMENT);
                }
                else if (spinnerModel.getSelectedItem().equals(SELECT_MODEL)){
                    CommonUtility.showToast(MainActivity.this,ConstantUtility.CHOOSE_MODEL);
                }
                else {
                    CommonUtility.showToast(MainActivity.this,ConstantUtility.CALCULATE_COST);
                    cardVehicleCost.setVisibility(View.VISIBLE);
                    tvVehicleCost.setVisibility(View.VISIBLE);
                    cardExpandableView.setVisibility(View.VISIBLE);

                }
            }
        });

    }

    private void initViews() {
        spinnerbrand =findViewById(R.id.spinner_brand);
        spinnerSegment =findViewById(R.id.spinner_segment);
        spinnerModel =findViewById(R.id.spinner_Model);
        btnCalculate =findViewById(R.id.btn_calculate);
        tvVehicleCost =findViewById(R.id.text_vehicle_cost);
        expandableListView = findViewById(R.id.expandableListView);
        cardVehicleCost = findViewById(R.id.card_vehicle_cost);
        cardExpandableView = findViewById(R.id.card_expandableView);
        progressDialog= CommonUtility.custom_loader(MainActivity.this);
    }

    private void initObjects() {

        // initializing the list of groups
        listDataGroup = new ArrayList<>();

        // initializing the list of child
        listDataChild = new HashMap<>();

        // initializing the adapter object
        expandableListViewAdapter = new ExpandableListViewAdapter(MainActivity.this, listDataGroup, listDataChild);

        // setting list adapter
        expandableListView.setAdapter(expandableListViewAdapter);

    }

    private void getData(long modelId) {
        listDataGroup.clear();
        listDataChild.clear();

        String combinedUrl=ConfigUtility.DETAILS_URL+modelId;
        AndroidNetworking.get(combinedUrl)
                .setPriority(Priority.HIGH)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.e("DataResponse",response+"");

                        JSONObject obj=response.optJSONObject("obj");
                        try {

                            Iterator<?> iterator1 = obj.keys();
                            while (iterator1.hasNext()) {
                                String groupKey = (String) iterator1.next();
//                                String groupValue = obj.getString(groupKey);
                                JSONArray groupValueArr = obj.optJSONArray(groupKey);
                                listDataGroup.add(groupKey);
                                Log.e("iterator1", groupKey+"  ggggg  "+ groupValueArr);

                                for (int i=0;i<groupValueArr.length();i++){
                                    JSONObject jsonObject=groupValueArr.optJSONObject(i);
                                    try {
                                        List<String> childList = new ArrayList<>();


                                        Iterator<?> iterator = jsonObject.keys();
                                        while (iterator.hasNext()) {
                                            String key = (String) iterator.next();
                                            String value = jsonObject.getString(key);
                                            Log.e("iterator", key+"  ccccc  "+ value);
                                            childList.add(key+":"+value);

                                            listDataChild.put(groupKey, childList);
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        Log.e("ChildEx", e+"");
                                    }

                                }

                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            Log.e("GroupEx", e+"");
                        }

                     // notify the adapter
                        expandableListViewAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onError(ANError anError) {
                        Log.e("responseError ",anError.getErrorBody());
                    }
                });
    }


    private void brandCall() {
        progressDialog.show();
        brandList.clear();
        brandList.add(SELECT_BRAND);
        brandIdList.clear();
        brandIdList.add(Long.valueOf(0));
        tvVehicleCost.setVisibility(View.INVISIBLE);
        cardVehicleCost.setVisibility(View.INVISIBLE);
        cardExpandableView.setVisibility(View.INVISIBLE);
        ApiInterface apiInterface=ApiClient.getClient().create(ApiInterface.class);
        Call<Brand> call=apiInterface.getBrand();
        call.enqueue(new Callback<Brand>() {
            @Override
            public void onResponse(Call<Brand> call, Response<Brand> response) {
                Log.e("rsBrand " ,response.body().getObj()+"");
                if (response.body()!=null && response.body().getMessage().equals("Success")){

                    List<Obj> objList = response.body().getObj();

                    for (int i=0;i<objList.size();i++){
                        brandList.add(objList.get(i).getName());
                        brandIdList.add(objList.get(i).getId());
                    }

                }else {
                    Toast.makeText(MainActivity.this, ConstantUtility.SERVER_ERROR, Toast.LENGTH_SHORT).show();
                }

                setBrandSpinner(brandList,brandIdList);
                progressDialog.dismiss();
            }

            @Override
            public void onFailure(Call<Brand> call, Throwable t) {
                Log.e( "responseFail: ",t.getLocalizedMessage());
                progressDialog.dismiss();
            }
        });



    }

    private void modelCall(long segmentId) {
        progressDialog.show();
        modelArray.clear();
        modelArray.add(SELECT_MODEL);
        modelIdList.clear();
        modelIdList.add(Long.valueOf(0));
        ApiInterface apiInterface=ApiClient.getClient().create(ApiInterface.class);
        Call<Model> call=apiInterface.getModel(segmentId);
        call.enqueue(new Callback<Model>() {
            @Override
            public void onResponse(Call<Model> call, Response<Model> response) {
                if (response.body()!=null && response.body().getMessage().equals("Success")){

                    List<Obj> objList = response.body().getObj();
                    for (int i=0;i<objList.size();i++){

                        modelArray.add(objList.get(i).getModelName());
                        vehicleCostList.add(objList.get(i).getCost());
                        modelIdList.add(objList.get(i).getId());
                    }

                    setModelSpinner(modelArray,vehicleCostList);

                }else {
       Toast.makeText(MainActivity.this, ConstantUtility.SERVER_ERROR, Toast.LENGTH_SHORT).show();
                }
                progressDialog.dismiss();
            }

            @Override
            public void onFailure(Call<Model> call, Throwable t) {
                progressDialog.dismiss();

            }
        });



    }

    private void segmentCall(long brandId) {
        progressDialog.show();
        segmentList.clear();
        segmentId.clear();
        segmentList.add(SELECT_SEGMENT);
        segmentId.add((long) 0);
        ApiInterface apiInterface= ApiClient.getClient().create(ApiInterface.class);
        Call<Segment> call=apiInterface.getSegment(brandId);
        call.enqueue(new Callback<Segment>() {
            @Override
            public void onResponse(Call<Segment> call, Response<Segment> response) {
                Log.e("rsSegment " ,response.body().getObj()+"");
                
                if (response.body()!=null && response.body().getMessage().equals("Success")){
                    List<Obj> objList = response.body().getObj();

                    for (int i=0;i<objList.size();i++){
                        segmentList.add(objList.get(i).getName());
                        segmentId.add(objList.get(i).getId());
                    }
                    
                }else {
                    Toast.makeText(MainActivity.this, ConstantUtility.SERVER_ERROR, Toast.LENGTH_SHORT).show();
                }

                setSegmentSpinner(segmentList,segmentId);
                progressDialog.dismiss();
            }

            @Override
            public void onFailure(Call<Segment> call, Throwable t) {
                Log.e( "responseFail: ",t.getLocalizedMessage());
                progressDialog.dismiss();
            }
        });



    }

    private void setBrandSpinner(List<String> arrayList, final List<Long> brandIdList) {
        ArrayAdapter<String> adapterModel = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, arrayList);
        spinnerbrand.setAdapter(adapterModel);
        spinnerbrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> adapter, View v, int position, long id) {
                // On selecting a spinner item
                ((TextView) adapter.getChildAt(0)).setTextColor(Color.BLACK);


                if (position!=0){
                    Log.e("brand_Id ",brandIdList.get(position)+"");
                    Log.e("positionBrand ",position+"");
                    segmentCall(brandIdList.get(position));
                } else {

                    segmentList.clear();
                    segmentList.add(SELECT_SEGMENT);
                    vehicleCostList.clear();
                    vehicleCostList.add((long) 0);
                    tvVehicleCost.setVisibility(View.INVISIBLE);
                    cardVehicleCost.setVisibility(View.INVISIBLE);
                    cardExpandableView.setVisibility(View.INVISIBLE);
                    setSegmentSpinner(segmentList,vehicleCostList);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> arg0) {
                // TODO Auto-generated method stub
            }
        });
    }

    private void setSegmentSpinner(List<String> arrayList, final List<Long> segmentIdList) {
        ArrayAdapter<String> adapterSegment = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, arrayList);
        spinnerSegment.setAdapter(adapterSegment);
        spinnerSegment.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapter, View v, int position, long id) {
                // On selecting a spinner item
                ((TextView) adapter.getChildAt(0)).setTextColor(Color.BLACK);

                if (position!=0){
                    Log.e("positionSegment ",position+"");
                    Log.e("segment_Id ",segmentIdList.get(position)+"");
                    modelCall(segmentIdList.get(position));
                } else {

                    modelArray.clear();
                    modelArray.add(SELECT_MODEL);
                    vehicleCostList.clear();
                    vehicleCostList.add((long) 0);
                    setModelSpinner(modelArray,vehicleCostList);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> arg0) {
                // TODO Auto-generated method stub

            }
        });

    }

    private void setModelSpinner(List<String> arrayList, final List<Long> costList) {
        ArrayAdapter<String> adapterModel = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, arrayList);
        spinnerModel.setAdapter(adapterModel);
        spinnerModel.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> adapter, View v, int position, long id) {
                // On selecting a spinner item
                ((TextView) adapter.getChildAt(0)).setTextColor(Color.BLACK);

                Log.e("test costList ",costList.get(position)+"");
                if (position!=0){
//                    Toast.makeText(MainActivity.this, "position" +position, Toast.LENGTH_SHORT).show();
                    tvVehicleCost.setText("Vehicle cost\n\n"+"₹"+costList.get(position)+" /-");
                    Log.e("modelID ",modelIdList.get(position)+"");
                    Log.e("positionModel ",position+"");
                    getData(modelIdList.get(position));

                }
                else {
//                    Log.e("modelID2 ",modelIdList.get(position)+"");
                    tvVehicleCost.setVisibility(View.INVISIBLE);
                    cardVehicleCost.setVisibility(View.INVISIBLE);
                    cardExpandableView.setVisibility(View.INVISIBLE);

                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> arg0) {
                // TODO Auto-generated method stub
            }
        });
    }



}