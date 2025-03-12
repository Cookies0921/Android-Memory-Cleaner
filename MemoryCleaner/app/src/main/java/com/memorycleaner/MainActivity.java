package com.memorycleaner;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import android.widget.Toast;

import com.memorycleaner.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    // Used to load the 'memorycleaner' library on application startup.
    static {
        System.loadLibrary("memorycleaner");
    }

    private ActivityMainBinding binding;
    private ActivityManager.MemoryInfo memoryInfo=new ActivityManager.MemoryInfo();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Example of a call to a native method
        TextView tv = binding.sampleText;
        tv.setText(stringFromJNI());
        tv.setText("Memory Cleaner");

        ActivityManager activityManager=(ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        activityManager.getMemoryInfo(memoryInfo);

        View rootView=findViewById(android.R.id.content);
        rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                Toast.makeText(getApplicationContext(),"Memory Cleaning·Please Wait·No Exiting\nBefore Available Memory:"+memoryInfo.availMem+"K",Toast.LENGTH_LONG).show();
                JNIMemoryCleaner(memoryInfo.totalMem);
                Toast.makeText(getApplicationContext(),"Memory Cleaned Successfully!\nAfter Available Memory:"+memoryInfo.availMem+"K",Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }

    /**
     * A native method that is implemented by the 'memorycleaner' native library,
     * which is packaged with this application.
     */
    public native String stringFromJNI();
    public native void JNIMemoryCleaner(long TotalMemory);
}