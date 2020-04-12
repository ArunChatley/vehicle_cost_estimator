
package com.vehiclecost.vehiclecost.costestimation.segmentmodel;

import com.google.gson.annotations.SerializedName;

@SuppressWarnings("unused")
public class Obj {

    @SerializedName("brandId")
    private Long mBrandId;
    @SerializedName("cost")
    private Long mCost;
    @SerializedName("createdon")
    private String mCreatedon;
    @SerializedName("id")
    private Long mId;
    @SerializedName("modelName")
    private String mModelName;
    @SerializedName("name")
    private String mName;
    @SerializedName("modifiedon")
    private String mModifiedon;
    @SerializedName("segmentId")
    private Long mSegmentId;
    @SerializedName("vehicleType")
    private String mVehicleType;


    public String getName() {
        return mName;
    }

    public void setName(String mName) {
        this.mName = mName;
    }

    public Long getBrandId() {
        return mBrandId;
    }

    public void setBrandId(Long brandId) {
        mBrandId = brandId;
    }

    public Long getCost() {
        return mCost;
    }

    public void setCost(Long cost) {
        mCost = cost;
    }

    public String getCreatedon() {
        return mCreatedon;
    }

    public void setCreatedon(String createdon) {
        mCreatedon = createdon;
    }

    public Long getId() {
        return mId;
    }

    public void setId(Long id) {
        mId = id;
    }

    public String getModelName() {
        return mModelName;
    }

    public void setModelName(String modelName) {
        mModelName = modelName;
    }

    public String getModifiedon() {
        return mModifiedon;
    }

    public void setModifiedon(String modifiedon) {
        mModifiedon = modifiedon;
    }

    public Long getSegmentId() {
        return mSegmentId;
    }

    public void setSegmentId(Long segmentId) {
        mSegmentId = segmentId;
    }

    public String getVehicleType() {
        return mVehicleType;
    }

    public void setVehicleType(String vehicleType) {
        mVehicleType = vehicleType;
    }

}
