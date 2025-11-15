package com.geeks.homeworkapp3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class BaseActivity extends AppCompatActivity {

    private static List<BaseActivity> activities = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        activities.add(this);
    }

    protected void onDestroy(){
        super.onDestroy();
        activities.remove(this);
    }

    public static void finishAllActivities(){
        for (BaseActivity activity : new ArrayList<>(activities)){
            activity.finish();
        }
    }
}