package com.example.examination;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etAge;
    CheckBox cbFever, cbCough, cbHeadache, cbStomach;
    RadioGroup radioGroup;
    Spinner spinnerDoctor;
    Button btnSubmit;
    TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);


        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbStomach = findViewById(R.id.cbStomach);
        radioGroup = findViewById(R.id.radioGroupSeverity);
        spinnerDoctor = findViewById(R.id.spinnerDoctor);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvSummary = findViewById(R.id.tvSummary);

        String[] doctors = {"Dr. Smith", "Dr. John", "Dr. Tracy"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                doctors
        );
        spinnerDoctor.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> submitData());
    }

    private void submitData() {

        String name = etName.getText().toString().trim();
        String age = etAge.getText().toString().trim();


        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(age)) {
            Toast.makeText(this, "Please fill in the fields", Toast.LENGTH_SHORT).show();
            return;
        }


        StringBuilder symptoms = new StringBuilder();

        if (cbFever.isChecked()) symptoms.append("Fever, ");
        if (cbCough.isChecked()) symptoms.append("Cough, ");
        if (cbHeadache.isChecked()) symptoms.append("Headache, ");
        if (cbStomach.isChecked()) symptoms.append("Stomach pain, ");

        if (symptoms.length() == 0) {
            symptoms.append("None");
        }


        int selectedId = radioGroup.getCheckedRadioButtonId();
        String severity = "Not selected";

        if (selectedId != -1) {
            RadioButton selectedRadio = findViewById(selectedId);
            severity = selectedRadio.getText().toString();
        }


        String doctor = spinnerDoctor.getSelectedItem().toString();

        String summary =
                "------ Patient Summary ------\n" +
                        "Name: " + name + "\n" +
                        "Age: " + age + "\n\n" +
                        "Symptoms: " + symptoms + "\n" +
                        "Severity: " + severity + "\n" +
                        "Doctor: " + doctor;

        tvSummary.setText(summary);
    }
}