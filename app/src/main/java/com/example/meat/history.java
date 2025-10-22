package com.example.meat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class history extends AppCompatActivity {
    FirebaseAuth auth;
    FirebaseFirestore db;
    ArrayList<User> list;
    String mail;
    RecyclerView rv;
    TextView tot;
    Long total = 0L;
    UserAdapter ua;
    FirebaseUser user;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        this.tot = (TextView) findViewById(R.id.tot);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        this.auth = firebaseAuth;
        this.user = firebaseAuth.getCurrentUser();
        this.rv = (RecyclerView) findViewById(R.id.appliedlist);
        this.db = FirebaseFirestore.getInstance();
        this.rv.setHasFixedSize(true);
        this.rv.setLayoutManager(new LinearLayoutManager(this));
        this.mail = this.user.getEmail();
        this.list = new ArrayList<>();
        UserAdapter userAdapter = new UserAdapter(this, this.list);
        this.ua = userAdapter;
        this.rv.setAdapter(userAdapter);
        if (this.user == null) {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) Login.class);
            startActivity(intent);
            finish();
        }
        this.db.collection("orders").document(this.mail).collection("history").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() { // from class: com.example.meat.history.1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    if (!task.getResult().isEmpty()) {
                        Iterator<QueryDocumentSnapshot> it = task.getResult().iterator();
                        while (it.hasNext()) {
                            QueryDocumentSnapshot document = it.next();
                            history historyVar = history.this;
                            historyVar.total = Long.valueOf(historyVar.total.longValue() + ((Long) document.get("Price")).longValue());
                        }
                    } else {
                        history.this.tot.setText("Add items to cart");
                    }
                    Iterator<QueryDocumentSnapshot> it2 = task.getResult().iterator();
                    while (it2.hasNext()) {
                        QueryDocumentSnapshot document2 = it2.next();
                        User u = (User) document2.toObject(User.class);
                        history.this.list.add(u);
                        history.this.ua.notifyDataSetChanged();
                    }
                }
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent i = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
        startActivity(i);
        finish();
    }
}
