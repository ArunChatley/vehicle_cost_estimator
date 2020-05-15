package com.vehiclecost.vehiclecost.costestimation;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;

import com.vehiclecost.vehiclecost.R;

import java.util.HashMap;
import java.util.List;


public class ExpandableListViewAdapter extends BaseExpandableListAdapter {

    private Context context;

    // group titles
    private List<String> listDataGroup;

    // child data in format of header title, child title
    private HashMap<String, List<String>> listDataChild;

    public ExpandableListViewAdapter(Context context, List<String> listDataGroup, HashMap<String, List<String>> listChildData) {
        this.context = context;
        this.listDataGroup = listDataGroup;
        this.listDataChild = listChildData;
    }

    @Override
    public Object getChild(int groupPosition, int childPosititon) {
        return this.listDataChild.get(this.listDataGroup.get(groupPosition)).get(childPosititon);
    }

    @Override
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
    }

    @Override
    public View getChildView(int groupPosition, final int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {

        final String childText = (String) getChild(groupPosition, childPosition);
        if (convertView == null) {
            LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.list_row_child, null);
        }
        TextView textViewChild = convertView.findViewById(R.id.textViewChild);
        TextView textViewChild2 = convertView.findViewById(R.id.textViewChild2);

        Log.i("child text",childText.length()+"");



        if (childText.length()==0){
            textViewChild.setText(childText);
            textViewChild2.setText(childText);
        }
        else {


            String[] spilt1=childText.split(":");

            if (spilt1.length>1){
                String gapText = spilt1[0].replaceAll("\\d+", "")
                        .replaceAll("(.)([A-Z])", "$1 $2");

                String headingText=  convert(gapText);
                Log.e("headingText",headingText);
                textViewChild.setText(headingText);

                if (spilt1[1].length()>=1){
                    textViewChild2.setText(spilt1[1]);
                }else {
                    textViewChild2.setText("");
                }
            }
            else{
                String gapText = spilt1[0].replaceAll("\\d+", "")
                        .replaceAll("(.)([A-Z])", "$1 $2");

                String headingText=  convert(gapText);
                Log.e("headingText",headingText);
                textViewChild.setText(headingText);
                textViewChild2.setText("");
            }

        /*    String gapText = spilt1[0].replaceAll("\\d+", "")
                    .replaceAll("(.)([A-Z])", "$1 $2");


            String headingText=  convert(gapText);
            Log.e("headingText",headingText);

            textViewChild.setText(headingText);

            textViewChild2.setText(spilt1[1]);*/
        }

      return convertView;
    }

    @Override
    public int getChildrenCount(int groupPosition) {

        if (this.listDataChild.get(this.listDataGroup.get(groupPosition))!=null){
            return this.listDataChild.get(this.listDataGroup.get(groupPosition)).size();
        }
        return 0;

    }

    @Override
    public Object getGroup(int groupPosition) {
        return this.listDataGroup.get(groupPosition);
    }

    @Override
    public int getGroupCount() {
        if (this.listDataGroup!=null){
            return this.listDataGroup.size();
        }
        return 0;
    }

    @Override
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        String headerTitle = (String) getGroup(groupPosition);
        if (convertView == null) {
            LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.list_row_group, null);
        }

        TextView textViewGroup = convertView.findViewById(R.id.textViewGroup);
//        textViewGroup.setTypeface(null, Typeface.BOLD);
        textViewGroup.setText(headerTitle);

        return convertView;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    // For creating first letter capital of string
    public String convert(String str) {

        // Create a char array of given String
        char ch[] = str.toCharArray();
        for (int i = 0; i < str.length(); i++) {

            // If first character of a word is found
            if (i == 0 && ch[i] != ' ' ||
                    ch[i] != ' ' && ch[i - 1] == ' ') {

                // If it is in lower-case
                if (ch[i] >= 'a' && ch[i] <= 'z') {

                    // Convert into Upper-case
                    ch[i] = (char)(ch[i] - 'a' + 'A');
                }
            }

            // If apart from first character
            // Any one is in Upper-case
            else if (ch[i] >= 'A' && ch[i] <= 'Z')

                // Convert into Lower-Case
                ch[i] = (char)(ch[i] + 'a' - 'A');
        }

        // Convert the char array to equivalent String
        String st = new String(ch);
        return st;
    }

    // Function to amend the sentence
    public void amendSentence(String sstr) {
        char[] str=sstr.toCharArray();

        // Traverse the string
        for (int i=0; i < str.length; i++)
        {
            // Convert to lowercase if its
            // an uppercase character
            if (str[i]>='A' && str[i]<='Z')
            {
                str[i] = (char)(str[i]+32);

                // Print space before it
                // if its an uppercase character
                if (i != 0)
                    System.out.print(" ");

                // Print the character
                System.out.print(str[i]);
            }

            // if lowercase character
            // then just print
            else
                System.out.print(str[i]);
        }
    }
}
