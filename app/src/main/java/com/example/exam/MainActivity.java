package com.example.exam;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText edtFirstName, edtLastName, edtAge, edtEmail, edtComment, edtCaptchaAnswer;
    TextView txtCaptcha;
    Button btnSubmit;

    int num1, num2, correctAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        generateCaptcha();

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateForm();
            }
        });
    }

    private void initViews() {
        edtFirstName = findViewById(R.id.edtFirstName);
        edtLastName = findViewById(R.id.edtLastName);
        edtAge = findViewById(R.id.edtAge);
        edtEmail = findViewById(R.id.edtEmail);
        edtComment = findViewById(R.id.edtComment);
        edtCaptchaAnswer = findViewById(R.id.edtCaptchaAnswer);
        txtCaptcha = findViewById(R.id.txtCaptcha);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    private void generateCaptcha() {
        Random random = new Random();
        num1 = random.nextInt(10) + 1;
        num2 = random.nextInt(10) + 1;
        correctAnswer = num1 + num2;
        txtCaptcha.setText("لطفاً حاصل جمع را وارد کنید:  " + num1 + " + " + num2);
    }

    private void validateForm() {

        String firstName = edtFirstName.getText().toString().trim();
        String lastName = edtLastName.getText().toString().trim();
        String age = edtAge.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String comment = edtComment.getText().toString().trim();
        String captcha = edtCaptchaAnswer.getText().toString().trim();

        if (firstName.isEmpty()) {
            edtFirstName.setError("نام را وارد کنید");
            return;
        }

        if (lastName.isEmpty()) {
            edtLastName.setError("نام خانوادگی را وارد کنید");
            return;
        }

        if (age.isEmpty()) {
            edtAge.setError("سن را وارد کنید");
            return;
        }

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError("ایمیل معتبر وارد کنید");
            return;
        }

        if (comment.isEmpty()) {
            edtComment.setError("نظر خود را وارد کنید");
            return;
        }

        if (captcha.isEmpty()) {
            edtCaptchaAnswer.setError("پاسخ اعتبارسنجی را وارد کنید");
            return;
        }

        if (Integer.parseInt(captcha) != correctAnswer) {
            edtCaptchaAnswer.setError("پاسخ اشتباه است");
            generateCaptcha();
            return;
        }

        // Success
        Toast.makeText(this, "ثبت نظر موفقیت آمیز بود", Toast.LENGTH_LONG).show();
        clearForm();
        generateCaptcha();
    }

    private void clearForm() {
        edtFirstName.setText("");
        edtLastName.setText("");
        edtAge.setText("");
        edtEmail.setText("");
        edtComment.setText("");
        edtCaptchaAnswer.setText("");
    }
}
