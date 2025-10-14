package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class page2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button moveButton = (Button) findViewById(R.id.btMove);
        EditText dataText = (EditText) findViewById(R.id.editTextInput);

        moveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dataText.getText().toString() != null) {
                    Intent intentMove = new Intent(page2.this, page3.class);
                    intentMove.putExtra("data", dataText.getText().toString());
                    startActivity(intentMove);
                } else{
                    Toast.makeText(getApplicationContext(),"Isi Dulu Datanya..." + dataText.getText().toString(),Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}