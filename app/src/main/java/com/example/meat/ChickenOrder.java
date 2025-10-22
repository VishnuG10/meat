package com.example.meat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class ChickenOrder extends AppCompatActivity {
    Long a;
    Long amount;
    TextView amt;
    FirebaseAuth auth;
    Button btn_add;
    TextView cat;
    String category;
    TextView cost;
    FirebaseFirestore db;
    String des;
    TextView description;
    ImageView img;
    private int mQuantity = 0;
    private TextView mQuantityText;
    String mail;
    String name;
    String number;
    Long price;
    String q;
    Button rate;
    RatingBar ratingbar;
    FirebaseUser user;
    String wei;
    TextView weight;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chickenorder);
        addListenerOnButtonClick();
        Intent intent = getIntent();
        this.img = (ImageView) findViewById(R.id.itemimg);
        this.category = intent.getStringExtra("category");
        String imageUrl=intent.getStringExtra("image");
        System.out.println(imageUrl);
        Glide.with(this).load(imageUrl).into(img);
        //this.img.setImageBitmap(decodeBase64ToBitmap(imageUrl));
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        this.auth = firebaseAuth;
        this.user = firebaseAuth.getCurrentUser();
        this.description = (TextView) findViewById(R.id.txtdes);
        this.cat = (TextView) findViewById(R.id.txtcat);
        this.amt = (TextView) findViewById(R.id.amt);
        this.cost = (TextView) findViewById(R.id.cost);
        this.weight = (TextView) findViewById(R.id.weight);
        this.mQuantityText = (TextView) findViewById(R.id.quantity_text);
        Button minusButton = (Button) findViewById(R.id.minus_button);
        Button plusButton = (Button) findViewById(R.id.plus_button);
        this.btn_add = (Button) findViewById(R.id.btn_add);
        this.db = FirebaseFirestore.getInstance();
        this.mail = this.user.getEmail();
        this.db.collection("items").document(this.category).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() { // from class: com.example.meat.ChickenOrder.1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<DocumentSnapshot> task) {
                DocumentSnapshot pri = task.getResult();
                if (task.isSuccessful()) {
                    ChickenOrder.this.price = Long.valueOf(((Long) pri.get("price")).longValue());
                    ChickenOrder.this.cost.setText("Rs. " + ChickenOrder.this.price);
                    if (ChickenOrder.this.mQuantity > 0) {
                        ChickenOrder chickenOrder = ChickenOrder.this;
                        chickenOrder.amount = Long.valueOf(chickenOrder.price.longValue() * ChickenOrder.this.mQuantity);
                        ChickenOrder.this.amt.setText("Rs. " + ChickenOrder.this.amount);
                    } else {
                        ChickenOrder.this.amt.setText(" ");
                    }
                    ChickenOrder.this.des = (String) pri.get("description");
                    ChickenOrder.this.wei = (String) pri.get("weight");
                    ChickenOrder.this.description.setText(ChickenOrder.this.des);
                    ChickenOrder.this.cat.setText(ChickenOrder.this.category);
                    ChickenOrder.this.weight.setText(ChickenOrder.this.wei);
                }
            }
        });
        this.db.collection("users").document(this.mail).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() { // from class: com.example.meat.ChickenOrder.2
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<DocumentSnapshot> task) {
                DocumentSnapshot pri = task.getResult();
                if (task.isSuccessful()) {
                    ChickenOrder.this.name = (String) pri.get("Name");
                    ChickenOrder.this.number = (String) pri.get("Number");
                }
            }
        });
        this.db.collection("orders").document(this.mail).collection("cart").document(this.category).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() { // from class: com.example.meat.ChickenOrder.3
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<DocumentSnapshot> task) {
                DocumentSnapshot qua = task.getResult();
                if (qua.exists()) {
                    ChickenOrder.this.a = (Long) qua.get("Quantity");
                    ChickenOrder.this.mQuantityText.setText(String.valueOf(ChickenOrder.this.a));
                    ChickenOrder chickenOrder = ChickenOrder.this;
                    chickenOrder.mQuantity = ChickenOrder$3$$ExternalSyntheticBackport0.m(chickenOrder.a.longValue());
                    return;
                }
                ChickenOrder.this.a = 0L;
            }
        });
        minusButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.ChickenOrder.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ChickenOrder.this.decrementQuantity();
            }
        });
        plusButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.ChickenOrder.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ChickenOrder.this.incrementQuantity();
            }
        });
        this.btn_add.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.ChickenOrder.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ChickenOrder chickenOrder = ChickenOrder.this;
                chickenOrder.mail = chickenOrder.user.getEmail();
                ChickenOrder chickenOrder2 = ChickenOrder.this;
                chickenOrder2.q = String.valueOf(chickenOrder2.mQuantityText.getText());
                int quantity_text = Integer.parseInt(ChickenOrder.this.q);
                ChickenOrder chickenOrder3 = ChickenOrder.this;
                chickenOrder3.amount = Long.valueOf(chickenOrder3.price.longValue() * quantity_text);
                if (quantity_text != 0) {
                    Map<String, Object> order = new HashMap<>();
                    order.put("Name", ChickenOrder.this.name);
                    order.put("Number", ChickenOrder.this.number);
                    order.put("Category", ChickenOrder.this.category);
                    order.put("Price", ChickenOrder.this.amount);
                    order.put("Quantity", Integer.valueOf(quantity_text));
                    ChickenOrder.this.db.collection("orders").document(ChickenOrder.this.mail).collection("cart").document(ChickenOrder.this.category).set(order).addOnSuccessListener(new OnSuccessListener<Void>() { // from class: com.example.meat.ChickenOrder.6.2
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public void onSuccess(Void aVoid) {
                            Toast.makeText(ChickenOrder.this, "Added to cart", Toast.LENGTH_SHORT).show();
                            Intent i = new Intent(ChickenOrder.this.getApplicationContext(), (Class<?>) MainActivity.class);
                            ChickenOrder.this.startActivity(i);
                        }
                    }).addOnFailureListener(new OnFailureListener() { // from class: com.example.meat.ChickenOrder.6.1
                        @Override // com.google.android.gms.tasks.OnFailureListener
                        public void onFailure(Exception e) {
                            Toast.makeText(ChickenOrder.this, "Order not Placed Successfully", Toast.LENGTH_SHORT).show();
                        }
                    });
                    return;
                }
                ChickenOrder.this.db.collection("orders").document(ChickenOrder.this.mail).collection("cart").document(ChickenOrder.this.category).delete().addOnSuccessListener(new OnSuccessListener<Void>() { // from class: com.example.meat.ChickenOrder.6.3
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public void onSuccess(Void aVoid) {
                        Toast.makeText(ChickenOrder.this, ChickenOrder.this.category + " removed from cart", android.widget.Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
    private Bitmap decodeBase64ToBitmap(String base64String) {
        String base64Image = base64String.split(",")[1];
        byte[] decodedString = Base64.decode(base64Image, Base64.DEFAULT);
        Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
        return decodedByte;
    }
    public void addListenerOnButtonClick() {
        this.ratingbar = (RatingBar) findViewById(R.id.ratingBar);
        Button button = (Button) findViewById(R.id.rate);
        this.rate = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.ChickenOrder.7
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                ChickenOrder.this.db.collection("items").document(ChickenOrder.this.category).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() { // from class: com.example.meat.ChickenOrder.7.1
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public void onComplete(Task<DocumentSnapshot> task) {
                        if (task.isSuccessful()) {
                            Float rating = Float.valueOf(ChickenOrder.this.ratingbar.getRating());
                            Map<String, Object> new_map = new HashMap<>();
                            DocumentSnapshot map = task.getResult();
                            long r = ((Long) map.get("count")).longValue();
                            if (r == 0) {
                                new_map.put("rating", String.valueOf(rating));
                                new_map.put("count", Long.valueOf(1 + r));
                                ChickenOrder.this.db.collection("items").document(ChickenOrder.this.category).update(new_map);
                                Toast.makeText(ChickenOrder.this, "Thank you for rating", Toast.LENGTH_LONG).show();
                                return;
                            }
                            String a = (String) map.get("rating");
                            float avg = Float.parseFloat(a);
                            float sum = r * avg;
                            float new_avg = (sum + rating.floatValue()) / (r + 1);
                            new_map.put("rating", String.valueOf(new_avg));
                            new_map.put("count", Long.valueOf(1 + r));
                            ChickenOrder.this.db.collection("items").document(ChickenOrder.this.category).update(new_map);
                            Toast.makeText(ChickenOrder.this, "Thank you for rating", Toast.LENGTH_LONG).show();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void incrementQuantity() {
        int i = this.mQuantity + 1;
        this.mQuantity = i;
        this.mQuantityText.setText(String.valueOf(i));
        this.amount = Long.valueOf(this.price.longValue() * this.mQuantity);
        this.amt.setText("Rs. " + this.amount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decrementQuantity() {
        int i = this.mQuantity;
        if (i > 0) {
            int i2 = i - 1;
            this.mQuantity = i2;
            this.mQuantityText.setText(String.valueOf(i2));
            if (this.mQuantity > 0) {
                this.amount = Long.valueOf(this.price.longValue() * this.mQuantity);
                this.amt.setText("Rs. " + this.amount);
                return;
            }
            this.amt.setText(" ");
        }
    }

    private void createMenu(Menu menu) {
        menu.add(0, 0, 0, "Settings");
        menu.add(0, 1, 1, "Logout");
        menu.add(0, 2, 2, "Cart");
        menu.add(0, 3, 3, "Order History");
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
            case 2:
                Intent j = new Intent(getBaseContext(), (Class<?>) cart.class);
                startActivity(j);
                finish();
                return true;
            case 3:
                Intent k = new Intent(getBaseContext(), (Class<?>) history.class);
                startActivity(k);
                finish();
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

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View view, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, view, menuInfo);
        createMenu(menu);
    }

    @SuppressLint("MissingSuperCall")
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent i = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
        startActivity(i);
        finish();
    }
}
