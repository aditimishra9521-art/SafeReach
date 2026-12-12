
package com.safereach.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        Button getStarted = findViewById(R.id.btnGetStarted);
        Button login = findViewById(R.id.btnLogin);

        getStarted.setOnClickListener(v ->
                Toast.makeText(this, "Registration screen coming soon!",
                        Toast.LENGTH_SHORT).show());

        login.setOnClickListener(v ->
                Toast.makeText(this, "Login screen coming soon!",
                        Toast.LENGTH_SHORT).show());
    }
}

