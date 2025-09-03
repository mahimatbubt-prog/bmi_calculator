package com.example.bmicalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edweight , edfeet, edinch ;
    Button button ;
    TextView show ;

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

        edweight = findViewById(R.id.edweight);
        edfeet = findViewById(R.id.edfeet);
        edinch = findViewById(R.id.edinch);
        button = findViewById(R.id.button);
        show = findViewById(R.id.show);

button.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {

        String sweight = edweight.getText().toString();
        String sfeet = edfeet.getText().toString();
        String sinch = edinch.getText().toString();

        float weight = Float.parseFloat(sweight);
        float feet = Float.parseFloat(sfeet);
        float inch = Float.parseFloat(sinch);

        float height = (float) (feet * 0.3048 + inch * 0.0254);
        float bmiIndex = weight/ (height * height );

        show.setText("Your BMI Index is " + bmiIndex);







    }
});





    }
}