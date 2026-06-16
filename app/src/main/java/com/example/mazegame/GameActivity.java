package com.example.mazegame;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    // Maze from assignment
    // Start room is (1,0) because 28 = 16 + 8 + 4
    private final int[][] maze = {
            {10, 8, 10, 9},
            {28, 0, 1, 12},
            {12, 10, 9, 13},
            {6, 5, 6, 5}
    };

    private int currentRow = 1;
    private int currentCol = 0;

    private TextView txtRoom;

    private Button btnUp;
    private Button btnDown;
    private Button btnLeft;
    private Button btnRight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        txtRoom = findViewById(R.id.txtRoom);

        btnUp = findViewById(R.id.btnUp);
        btnDown = findViewById(R.id.btnDown);
        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);

        btnUp.setOnClickListener(v -> moveUp());
        btnDown.setOnClickListener(v -> moveDown());
        btnLeft.setOnClickListener(v -> moveLeft());
        btnRight.setOnClickListener(v -> moveRight());

        updateRoomDisplay();
        updateButtons();
    }

    private void updateRoomDisplay() {
        int roomValue = maze[currentRow][currentCol];

        txtRoom.setText(
                "Room: (" + currentRow + ", " + currentCol + ")" +
                        "\nValue: " + roomValue
        );

        // Win condition
        if (roomValue == 0) {
            Intent intent = new Intent(GameActivity.this, ResultActivity.class);
            startActivity(intent);
            finish();
        }
    }

    private void updateButtons() {
        int roomValue = maze[currentRow][currentCol];

        boolean canLeft =
                (roomValue & 1) != 0 &&
                        currentCol > 0;

        boolean canRight =
                (roomValue & 2) != 0 &&
                        currentCol < maze[0].length - 1;

        boolean canUp =
                (roomValue & 4) != 0 &&
                        currentRow > 0;

        boolean canDown =
                (roomValue & 8) != 0 &&
                        currentRow < maze.length - 1;

        setButtonState(btnLeft, canLeft);
        setButtonState(btnRight, canRight);
        setButtonState(btnUp, canUp);
        setButtonState(btnDown, canDown);
    }

    private void setButtonState(Button button, boolean enabled) {
        button.setEnabled(enabled);

        if (enabled) {
            button.setBackgroundColor(Color.GREEN);
        } else {
            button.setBackgroundColor(Color.LTGRAY);
        }
    }

    private void moveUp() {
        int roomValue = maze[currentRow][currentCol];

        if ((roomValue & 4) != 0 && currentRow > 0) {
            currentRow--;
            updateRoomDisplay();
            updateButtons();
        }
    }

    private void moveDown() {
        int roomValue = maze[currentRow][currentCol];

        if ((roomValue & 8) != 0 &&
                currentRow < maze.length - 1) {

            currentRow++;
            updateRoomDisplay();
            updateButtons();
        }
    }

    private void moveLeft() {
        int roomValue = maze[currentRow][currentCol];

        if ((roomValue & 1) != 0 &&
                currentCol > 0) {

            currentCol--;
            updateRoomDisplay();
            updateButtons();
        }
    }

    private void moveRight() {
        int roomValue = maze[currentRow][currentCol];

        if ((roomValue & 2) != 0 &&
                currentCol < maze[0].length - 1) {

            currentCol++;
            updateRoomDisplay();
            updateButtons();
        }
    }
}