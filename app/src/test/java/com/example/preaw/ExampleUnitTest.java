package com.example.preaw;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import javax.security.auth.login.LoginException;

public class MainActivity extends AppCompatActivity {
    int numMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        numMessage = 10;
        Log.i("numMessage = ", "" + numMessage);

        numMessage++;
        numMessage = numMessage + 1;
        Log.i("numMassage", "" + numMessage);

        boolean isFriend = true;
        Log.i("inFriend ", "" + isFriend);

        String contact = "sawitree";
        String massage = "This is my first APP";

        Toast.makeText(this, "message from " + contact, Toast.LENGTH_SHORT).show();
        Toast.makeText(this, "message is", Toast.LENGTH_SHORT).show();

        String command = "go east";
        switch (command) {
            case "east":
                Log.i("message=", "Piayer go to east");
                break;
            case "go west":
                Log.i("message", "Player go to west");
                break;
            default:
                Log.i("message=", "Default massage");
                break;
        }
        Log.i("message:", "In countUp method");
        int x = 0;
        // Now an apparently infinite while loop
        while (true) {
            x++; //Add i to x each time
            Log.i("x =", "" + x); //print x
            if (x == 3) {
                break;// Get me out of here
            }

        }
        String mess = joinThese("Method", "are", "cool");
        Log.i("message=", mess);
        float area = getAreaCircle(5f);
        Log.i("area=", "" + area);
    }

    String joinThese(String a, String b, String c) {
        return a + b + c;
    }
    float getAreaCircle(float radius) {
        return 3.14f * radius * radius;
    }
}

