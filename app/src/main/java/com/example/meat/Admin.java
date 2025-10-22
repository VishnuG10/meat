package com.example.meat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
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
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class Admin extends AppCompatActivity {
    FirebaseAuth auth;
    FirebaseFirestore db;
    ArrayList<adminuser> list;
    String mail;
    String name;
    String number;
    RecyclerView rv;
    SearchView searchView;
    adminuseradapter ua;
    FirebaseUser user;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);
        this.searchView = (SearchView) findViewById(R.id.searchView);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Meat"); // This could override XML title
        this.auth = firebaseAuth;
        this.user = firebaseAuth.getCurrentUser();
        this.rv = (RecyclerView) findViewById(R.id.appliedlist);
        this.db = FirebaseFirestore.getInstance();
        this.rv.setHasFixedSize(true);
        this.rv.setLayoutManager(new LinearLayoutManager(this));
        this.mail = this.user.getEmail();
        this.list = new ArrayList<>();
        adminuseradapter adminuseradapterVar = new adminuseradapter(this, this.list);
        this.ua = adminuseradapterVar;
        this.rv.setAdapter(adminuseradapterVar);
        if (this.user == null) {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) Login.class);
            startActivity(intent);
            finish();
        }
        this.db.collectionGroup("order").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() { // from class: com.example.meat.Admin.1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    Iterator<QueryDocumentSnapshot> it = task.getResult().iterator();
                    while (it.hasNext()) {
                        QueryDocumentSnapshot document = it.next();
                        adminuser u = (adminuser) document.toObject(adminuser.class);
                        Admin.this.list.add(u);
                        Admin.this.ua.notifyDataSetChanged();
                    }
                }
            }
        });
        this.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.example.meat.Admin.2
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String newText) {
                Admin.this.filterList(newText);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterList(String text) {
        List<adminuser> filteredList = new ArrayList<>();
        Iterator<adminuser> it = this.list.iterator();
        while (it.hasNext()) {
            adminuser user = it.next();
            if (user.getEmail().toLowerCase(Locale.ROOT).contains(text.toLowerCase())) {
                filteredList.add(user);
            }
        }
        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No Order Found", Toast.LENGTH_SHORT).show();
        } else {
            this.ua.setFilteredList(filteredList);
        }
    }


    private void createMenu(Menu menu) {
        menu.add(0, 0, 0, "Settings");
        menu.add(0, 1, 1, "Logout");
        menu.setQwertyMode(true);
    }

    private boolean MenuChoice(MenuItem item) {
        switch (item.getItemId()) {
            case 0:
                Toast.makeText(this, "Settings", Toast.LENGTH_SHORT).show();
                return true;
            case 1:
                FirebaseAuth.getInstance().signOut();
                Intent i = new Intent(getBaseContext(), (Class<?>) Login.class);
                startActivity(i);
                finish();
                Toast.makeText(this, "logged out successfully", Toast.LENGTH_SHORT).show();
                return true;
            default:
                return false;
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        createMenu(menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        return MenuChoice(item);
    }



    @SuppressLint("MissingSuperCall")
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent i = new Intent(getApplicationContext(), (Class<?>) Admin.class);
        startActivity(i);
        finish();
    }
}
