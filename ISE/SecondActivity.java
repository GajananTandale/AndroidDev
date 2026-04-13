package com.example.gajanan_20_20;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView nameText, descText;
    ImageView labImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        nameText = findViewById(R.id.textView);
        descText = findViewById(R.id.textView1);
        labImage = findViewById(R.id.imageView);

        String name = getIntent().getStringExtra("name");
        String desc = getIntent().getStringExtra("desc");
        int image = getIntent().getIntExtra("image", 0);

        nameText.setText(name);
        descText.setText(desc);
        labImage.setImageResource(image);
    }
}