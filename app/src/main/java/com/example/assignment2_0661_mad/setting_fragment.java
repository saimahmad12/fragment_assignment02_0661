package com.example.assignment2_0661_mad;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

public class setting_fragment extends Fragment {

    EditText name, email, password;
    Switch swNotification;
    MaterialButton saveinfo, resetinfo;
    SharedPreferences sharedPreferences;

    public setting_fragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Toast.makeText(getActivity(), "Setting Fragment!", Toast.LENGTH_SHORT).show();

        View view = inflater.inflate(R.layout.fragment_setting_fragment, container, false);

        name = view.findViewById(R.id.ename);
        email = view.findViewById(R.id.email);
        password = view.findViewById(R.id.epassword);
        swNotification = view.findViewById(R.id.swNotification);
        saveinfo = view.findViewById(R.id.saveSettings);
        resetinfo = view.findViewById(R.id.resetSettings);

        sharedPreferences=getActivity().getSharedPreferences("UserPrefs",Context.MODE_PRIVATE);
        
        loadPreference();
        saveinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savePreference();
            }
        });

        resetinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetPreference();
            }
        });

        return view;
    }

    private void savePreference()
    {
        String username=name.getText().toString().trim();
        String useremail=email.getText().toString().trim();
        String userpassword=password.getText().toString().trim();
        Boolean notification=swNotification.isChecked();

        if(TextUtils.isEmpty(username) || TextUtils.isEmpty(useremail) || TextUtils.isEmpty(userpassword))
        {
            Toast.makeText(getActivity(),"All Fields are Required!",Toast.LENGTH_SHORT).show();
            return;
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(useremail).matches())
        {
            Toast.makeText(getActivity(), "Enter a Valid Email", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor=sharedPreferences.edit();
        editor.putString("username",username);
        editor.putString("email",useremail);
        editor.putString("password",userpassword);
        editor.putBoolean("notifications",notification);
        editor.apply();

        Toast.makeText(getActivity(), "Preferences Saved!", Toast.LENGTH_SHORT).show();


    }

    private void resetPreference()
    {
        SharedPreferences.Editor editor=sharedPreferences.edit();
        editor.clear();
        editor.apply();

        name.setText("");
        email.setText("");
        password.setText("");
        swNotification.setChecked(false);

        Toast.makeText(getActivity(), "Preferences Reset!", Toast.LENGTH_SHORT).show();

    }


    private void loadPreference()
    {
        name.setText(sharedPreferences.getString("username",""));
        email.setText(sharedPreferences.getString("email",""));
        password.setText(sharedPreferences.getString("password",""));
        swNotification.setChecked(sharedPreferences.getBoolean("notifications",false));
    }


}
