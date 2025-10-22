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
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/* loaded from: classes3.dex */
public class Login extends AppCompatActivity {
    Button buttonLogin;
    FirebaseUser currentUser;
    String curruser;
    TextInputEditText editTextEmail;
    TextInputEditText editTextPassword;
    FirebaseAuth mAuth = FirebaseAuth.getInstance();
    String mail = "namith@gmail.com";
    ProgressBar progressBar;
    TextView textView;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        FirebaseUser currentUser = this.mAuth.getCurrentUser();
        this.currentUser = currentUser;
        if (currentUser != null) {
            this.curruser = String.valueOf(currentUser.getEmail());
        } else {
            this.curruser = "0";
        }
        if (!this.curruser.equals(this.mail)) {
            if (this.curruser != "0") {
                Intent intent = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
                startActivity(intent);
                finish();
                return;
            }
            return;
        }
        Intent intent2 = new Intent(getApplicationContext(), (Class<?>) Admin.class);
        startActivity(intent2);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        this.editTextEmail = (TextInputEditText) findViewById(R.id.email);
        this.editTextPassword = (TextInputEditText) findViewById(R.id.password);
        this.buttonLogin = (Button) findViewById(R.id.btn_Login);
        this.progressBar = (ProgressBar) findViewById(R.id.progressbar);
        TextView textView = (TextView) findViewById(R.id.registerNow);
        this.textView = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.Login.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Intent intent = new Intent(Login.this.getApplicationContext(), (Class<?>) Register.class);
                Login.this.startActivity(intent);
                Login.this.finish();
            }
        });
        this.buttonLogin.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.Login.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Login.this.progressBar.setVisibility(View.VISIBLE);
                String email = String.valueOf(Login.this.editTextEmail.getText());
                String password = String.valueOf(Login.this.editTextPassword.getText());
                if (TextUtils.isEmpty(email)) {
                    Login.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Login.this, "Enter Email", Toast.LENGTH_SHORT).show();
                } else if (TextUtils.isEmpty(password)) {
                    Login.this.progressBar.setVisibility(View.GONE);
                    Toast.makeText(Login.this, "Enter Password", Toast.LENGTH_SHORT).show();
                } else {
                    Login.this.mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() { // from class: com.example.meat.Login.2.1
                        String mailid;

                        {
                            this.mailid = String.valueOf(Login.this.editTextEmail.getText());
                        }

                        @Override // com.google.android.gms.tasks.OnCompleteListener
                        public void onComplete(Task<AuthResult> task) {
                            Login.this.progressBar.setVisibility(View.GONE);
                            if (task.isSuccessful()) {
                                if (Login.this.mail.equals(this.mailid)) {
                                    Toast.makeText(Login.this.getApplicationContext(), "Login Successful", Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(Login.this.getApplicationContext(), (Class<?>) Admin.class);
                                    Login.this.startActivity(intent);
                                    Login.this.finish();
                                    return;
                                }
                                Toast.makeText(Login.this.getApplicationContext(), "Login Successful", Toast.LENGTH_SHORT).show();
                                Intent intent2 = new Intent(Login.this.getApplicationContext(), (Class<?>) MainActivity.class);
                                Login.this.startActivity(intent2);
                                Login.this.finish();
                                return;
                            }
                            Toast.makeText(Login.this, "Authentication failed.", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }
}
