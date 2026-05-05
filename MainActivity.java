package com.example.program10;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.*;

public class MainActivity extends AppCompatActivity {

    EditText f, d;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        f = findViewById(R.id.fname);
        d = findViewById(R.id.data);
    }

    // SAVE
    public void save(View v) {
        try {
            String fname = f.getText().toString();
            String data = d.getText().toString();

            FileOutputStream fos = openFileOutput(fname, MODE_PRIVATE);
            fos.write(data.getBytes());
            fos.close();

            // Toast 1 → file name
            Toast.makeText(this, fname, Toast.LENGTH_SHORT).show();

            // Toast 2 → data
            Toast.makeText(this, data, Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
        }
    }

    // READ
    public void read(View v) {
        try {
            String fname = f.getText().toString();

            FileInputStream fis = openFileInput(fname);
            byte[] b = new byte[fis.available()];
            fis.read(b);
            fis.close();

            String text = new String(b);
            d.setText(text);

            // Toast 1 → file name
            Toast.makeText(this, fname, Toast.LENGTH_SHORT).show();

            // Toast 2 → data
            Toast.makeText(this, text, Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show();
        }
    }
}