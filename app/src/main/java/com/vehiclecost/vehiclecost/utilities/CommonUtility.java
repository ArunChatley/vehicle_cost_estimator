package com.vehiclecost.vehiclecost.utilities;

import android.app.ProgressDialog;
import android.content.Context;
import android.widget.Toast;

import com.vehiclecost.vehiclecost.R;

public class CommonUtility {

    public CommonUtility() {
        throw new IllegalStateException("CommonUtility Class");
    }


    public static void showToast(Context context,String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }


    public static ProgressDialog custom_loader(Context context) {
        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("LOADING....");
        return dialog;
    }


}
