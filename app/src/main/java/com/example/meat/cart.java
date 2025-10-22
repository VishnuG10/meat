package com.example.meat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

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
public class cart extends AppCompatActivity {
    FirebaseAuth auth;
    Button btn_order;
    FirebaseFirestore db;
    ArrayList<User> list;
    String mail;
    Button more;
    RecyclerView rv;
    TextView tot;
    Long total = 0L;
    UserAdapter ua;
    FirebaseUser user;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        this.tot = (TextView) findViewById(R.id.tot);
        this.btn_order = findViewById(R.id.btn_order);
        this.more = findViewById(R.id.more);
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
        more.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.cart.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                    Log.d("CartActivity", "'More' button clicked");
                    try { Intent i = new Intent(cart.this, MainActivity.class);
                        startActivity(i);
                    }
                    catch (Exception e) {
                        Log.e("CartActivity", "Error starting MainActivity: " + e.getMessage());
                    }
                }
        });
        this.db.collection("orders").document(this.mail).collection("cart").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() { // from class: com.example.meat.cart.2
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    if (!task.getResult().isEmpty()) {
                        Iterator<QueryDocumentSnapshot> it = task.getResult().iterator();
                        while (it.hasNext()) {
                            QueryDocumentSnapshot document = it.next();
                            cart cartVar = cart.this;
                            cartVar.total = Long.valueOf(cartVar.total.longValue() + ((Long) document.get("Price")).longValue());
                            cart.this.tot.setText("Total Rs. " + cart.this.total);
                        }
                        cart.this.btn_order.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.cart.2.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View v) {
                                Intent i = new Intent(cart.this.getApplicationContext(), (Class<?>) address.class);
                                i.putExtra("Total", String.valueOf(cart.this.total));
                                cart.this.startActivity(i);
                            }
                        });
                    } else {
                        cart.this.tot.setText("Add items to cart");
                    }
                    Iterator<QueryDocumentSnapshot> it2 = task.getResult().iterator();
                    while (it2.hasNext()) {
                        QueryDocumentSnapshot document2 = it2.next();
                        User u = (User) document2.toObject(User.class);
                        cart.this.list.add(u);
                        cart.this.ua.notifyDataSetChanged();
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
