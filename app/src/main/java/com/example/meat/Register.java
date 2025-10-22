package com.example.meat;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class Register extends AppCompatActivity {
    Button buttonReg;
    FirebaseFirestore db;
    TextInputEditText editTextConfirmPassword;
    TextInputEditText editTextEmail;
    TextInputEditText editTextPassword;
    TextInputEditText editname;
    TextInputEditText editnumber;
    FirebaseAuth mAuth;
    ProgressBar progressBar;
    TextView textView;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        FirebaseUser currentUser = this.mAuth.getCurrentUser();
        if (currentUser != null) {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
            startActivity(intent);
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        this.mAuth = FirebaseAuth.getInstance();
        this.editTextEmail = (TextInputEditText) findViewById(R.id.price);
        this.editname = (TextInputEditText) findViewById(R.id.name);
        this.editnumber = (TextInputEditText) findViewById(R.id.number);
        this.editTextPassword = (TextInputEditText) findViewById(R.id.password);
        this.editTextConfirmPassword = (TextInputEditText) findViewById(R.id.confirmpassword);
        this.buttonReg = (Button) findViewById(R.id.btn_Register);
        this.progressBar = (ProgressBar) findViewById(R.id.progressbar);
        this.textView = (TextView) findViewById(R.id.loginNow);
        this.db = FirebaseFirestore.getInstance();
        this.textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.Register.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Intent intent = new Intent(Register.this.getApplicationContext(), (Class<?>) Login.class);
                Register.this.startActivity(intent);
                Register.this.finish();
            }
        });
        this.buttonReg.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.Register.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Register.this.progressBar.setVisibility(View.VISIBLE);
                final String name = String.valueOf(Register.this.editname.getText());
                final String number = String.valueOf(Register.this.editnumber.getText());
                final String email = String.valueOf(Register.this.editTextEmail.getText());
                String password = String.valueOf(Register.this.editTextPassword.getText());
                String confirmpassword = String.valueOf(Register.this.editTextConfirmPassword.getText());
                if (TextUtils.isEmpty(name)) {
                    Register.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Register.this, "Enter Name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(number)) {
                    Register.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Register.this, "Enter Phone number", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (number.length() != 10) {
                    Register.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Register.this, "Enter 10 digit Phone number", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(email)) {
                    Register.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Register.this, "Enter Email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    Register.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Register.this, "Enter Password", Toast.LENGTH_SHORT).show();
                } else if (TextUtils.isEmpty(confirmpassword)) {
                    Register.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Register.this, "Enter ConfirmPassword", Toast.LENGTH_SHORT).show();
                } else if (password.equals(confirmpassword)) {
                    Register.this.mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() { // from class: com.example.meat.Register.2.1
                        @Override // com.google.android.gms.tasks.OnCompleteListener
                        public void onComplete(Task<AuthResult> task) {
                            Register.this.progressBar.setVisibility(View.GONE);
                            if (task.isSuccessful()) {
                                Map<String, Object> order = new HashMap<>();
                                order.put("Category", "category");
                                order.put("Email", "mail");
                                Toast.makeText(Register.this, "Account Created", Toast.LENGTH_SHORT).show();
                                Map<String, Object> user = new HashMap<>();
                                user.put("Number", number);
                                user.put("Name", name);
                                Register.this.db.collection("users").document(email).set(user);
                                Intent i = new Intent(Register.this.getApplicationContext(), (Class<?>) Login.class);
                                Register.this.startActivity(i);
                                Register.this.finish();
                                return;
                            }
                            Toast.makeText(Register.this, "Authentication failed.", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    Toast.makeText(Register.this, "Passwords Dosen't Match", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
