package com.example.gajanan_20_20;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    int[] buttonIds = {
            R.id.img1, R.id.img2, R.id.img3,
            R.id.img4, R.id.img5, R.id.img6,
            R.id.img7, R.id.img8, R.id.img9,
            R.id.img10, R.id.img11, R.id.img12
    };

    String[] names = {
            "Lab 1", "Lab 2", "Lab 3", "Lab 4",
            "Lab 5", "Lab 6", "Lab 7", "Lab 8",
            "Lab 9", "Lab 10", "Lab 11", "Lab 12"
    };

    String[] descriptions = {
            "Mobile Development Lab: In this lab students learn to design and develop Android applications using Android Studio. It includes creating UI layouts, handling user interactions, and building basic mobile apps.",

            "C++ Lab: This lab focuses on learning C++ programming concepts such as variables, loops, functions, arrays, and object-oriented programming using practical coding examples.",

            "Java Lab: In this lab students practice Java programming including classes, objects, inheritance, polymorphism, exception handling, and file handling.",

            "Computer Networks Lab: This lab introduces networking concepts like network protocols, IP addressing, client-server communication, and network simulation.",

            "OOP Lab: This lab focuses on Object Oriented Programming concepts such as encapsulation, inheritance, polymorphism, and abstraction using programming examples.",

            "Scripting Concepts Lab: Students learn scripting languages and automation techniques including basic shell scripting and simple program automation.",

            "Animation Lab: This lab focuses on creating basic animations, motion graphics, and visual effects using animation tools and software.",

            "Data Science Lab: In this lab students learn how to analyze and visualize data using basic data science tools and techniques.",

            "Machine Learning Lab: This lab introduces machine learning concepts such as data preprocessing, training models, and simple prediction algorithms.",

            "Python Lab: Students practice Python programming including data structures, functions, modules, and simple application development.",

            "Game Development Lab: In this lab students learn the basics of creating simple games including game design, graphics, and user interaction.",

            "Algorithms Lab: This lab focuses on designing and analyzing algorithms such as sorting, searching, recursion, and problem-solving techniques."
    };

    int[] images = {
            R.drawable.one,
            R.drawable.two,
            R.drawable.three,
            R.drawable.four,
            R.drawable.five,
            R.drawable.six,
            R.drawable.seven,
            R.drawable.eight,
            R.drawable.nine,
            R.drawable.ten,
            R.drawable.eleven,
            R.drawable.twelve
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        for (int i = 0; i < buttonIds.length; i++) {

            ImageButton btn = findViewById(buttonIds[i]);
            int index = i;

            btn.setOnClickListener(v -> {

                Intent intent = new Intent(MainActivity2.this, SecondActivity.class);
                intent.putExtra("name", names[index]);
                intent.putExtra("desc", descriptions[index]);
                intent.putExtra("image", images[index]);

                startActivity(intent);
            });
        }
    }
}