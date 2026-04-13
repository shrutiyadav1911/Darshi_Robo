package com.amit.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.reeman.nerves.RobotActionProvider;

public class MainActivity extends AppCompatActivity {

    Button reset_button;
    Button btnLeft;
    Button btnRight;

    // NEW BUTTONS
    Button btnHandLeft;
    Button btnHandRight;

    RobotActionProvider robot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        robot = RobotActionProvider.getInstance();

        reset_button = findViewById(R.id.reset_button);
        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);

        // NEW BUTTONS (add in XML)
        btnHandLeft = findViewById(R.id.btnHandLeft);
        btnHandRight = findViewById(R.id.btnHandRight);

        // RESET
        reset_button.setOnClickListener(v -> {
            try {
                if (robot != null) {
                    robot.combinedActionTtyS4(14);
                    Toast.makeText(this, "Reset Success", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Robot not connected", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Error: Service not available", Toast.LENGTH_LONG).show();
            }
        });

        // HEAD LEFT
        btnLeft.setOnClickListener(v -> {
            try {
                if (robot != null) {
                    robot.headControlTtyS4(1, 2, -5, 30);
                    Toast.makeText(this, "Head Left Success", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // HEAD RIGHT
        btnRight.setOnClickListener(v -> {
            try {
                if (robot != null) {
                    robot.headControlTtyS4(1, 2, 15, 30);
                    Toast.makeText(this, "Head Right Success", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // 👉 LEFT HAND MOVE
        btnHandLeft.setOnClickListener(v -> {
            moveHand(false); // false = left
        });

        // 👉 RIGHT HAND MOVE
        btnHandRight.setOnClickListener(v -> {
            moveHand(true); // true = right
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // ✅ HAND MOVEMENT FUNCTION
    private void moveHand(boolean isRight) {
        try {
            if (robot == null) {
                Toast.makeText(this, "Robot not connected", Toast.LENGTH_SHORT).show();
                return;
            }

            byte[] cmd = new byte[]{
                    (byte) 0x0c,
                    (byte) (isRight ? 0x8d : 0x8e), // right : left

                    (byte) 2, // mode (2 = absolute)

                    // Joint values (example)
                    robot.getHight8((short) 90),
                    robot.getLow8((short) 90),

                    robot.getHight8((short) 40),
                    robot.getLow8((short) 40),

                    robot.getHight8((short) 0),
                    robot.getLow8((short) 0),

                    robot.getHight8((short) 10),
                    robot.getLow8((short) 10),

                    (byte) 50, // speed
                    (byte) 1   // time
            };

            robot.sendTtyS4(cmd);

            Toast.makeText(this,
                    isRight ? "Right Hand Moved" : "Left Hand Moved",
                    Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Hand Move Error", Toast.LENGTH_SHORT).show();
        }
    }
}
