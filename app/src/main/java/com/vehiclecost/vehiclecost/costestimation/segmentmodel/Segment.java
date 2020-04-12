
package com.vehiclecost.vehiclecost.costestimation.segmentmodel;

import java.util.List;
import com.google.gson.annotations.SerializedName;

@SuppressWarnings("unused")
public class Segment {

    @SerializedName("message")
    private String mMessage;
    @SerializedName("obj")
    private List<Obj> mObj;

    public String getMessage() {
        return mMessage;
    }

    public void setMessage(String message) {
        mMessage = message;
    }

    public List<Obj> getObj() {
        return mObj;
    }

    public void setObj(List<Obj> obj) {
        mObj = obj;
    }

}
