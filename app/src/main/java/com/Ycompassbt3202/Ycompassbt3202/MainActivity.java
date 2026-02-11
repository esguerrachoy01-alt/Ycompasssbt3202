package com.Ycompassbt3202.Ycompassbt3202;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextPrelim, editTextMidterm, editTextPrefinals, editTextFinals;
    Button buttonCalculate, buttonClear;
    TextView averageTextView, gwaTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        editTextPrelim = findViewById(R.id.etPrelim);
        editTextMidterm = findViewById(R.id.etMidterm);
        editTextPrefinals = findViewById(R.id.etPrefinals);
        editTextFinals = findViewById(R.id.etFinals);

        buttonCalculate = findViewById(R.id.btnCompute);
        buttonClear = findViewById(R.id.btnClear);

        averageTextView = findViewById(R.id.tvResult);
        gwaTextView = findViewById(R.id.tvStatus);


        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (editTextPrelim.getText().toString().isEmpty() ||
                        editTextMidterm.getText().toString().isEmpty() ||
                        editTextPrefinals.getText().toString().isEmpty() ||
                        editTextFinals.getText().toString().isEmpty()) {

                    averageTextView.setText("0.0");
                    gwaTextView.setText("Please enter all grades");
                    return;
                }

                double prelim = Double.parseDouble(editTextPrelim.getText().toString());
                double midterm = Double.parseDouble(editTextMidterm.getText().toString());
                double prefinals = Double.parseDouble(editTextPrefinals.getText().toString());
                double finals = Double.parseDouble(editTextFinals.getText().toString());

                double finalGrade = (prelim + midterm + prefinals + finals) / 4;


                averageTextView.setText(String.format("%.2f", finalGrade));


                if (finalGrade >= 75) {
                    gwaTextView.setText("PASSED");
                } else {
                    gwaTextView.setText("FAILED");
                }
            }
        });


        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextPrelim.setText("");
                editTextMidterm.setText("");
                editTextPrefinals.setText("");
                editTextFinals.setText("");

                averageTextView.setText("0.0");
                gwaTextView.setText("Status");
            }
        });
    }
}
