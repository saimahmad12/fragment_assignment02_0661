package com.example.assignment2_0661_mad;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class profile_fragment extends Fragment {

    TextView textView;
    Button showinfo;

    public profile_fragment() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Toast.makeText(getActivity(), "Profile Fragment!", Toast.LENGTH_SHORT).show();

        View view = inflater.inflate(R.layout.fragment_profile_fragment, container, false);

        textView = view.findViewById(R.id.data);
        showinfo=view.findViewById(R.id.showinfo);

        showinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
            }
        });



        return view;
    }

    private void loadData() {
        SharedPreferences sp = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String username= sp.getString("username","Not Set");
        String email=sp.getString("email","Not Set");
        String password=sp.getString("password","Not Set");
        Boolean notification=sp.getBoolean("notifications",false);

        StringBuilder builder=new StringBuilder();
        builder.append("UserName: "+ username +"\n");
        builder.append("Email: "+ email +"\n");
        builder.append("Password: "+ password +"\n");
        builder.append("Notifications: "+ String.valueOf(notification) +"\n");
        textView.setText(builder.toString());

        Toast.makeText(getActivity(), "Preference Loaded!", Toast.LENGTH_SHORT).show();





    }
}
