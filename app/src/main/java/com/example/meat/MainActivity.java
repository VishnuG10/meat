package com.example.meat;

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
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class MainActivity extends AppCompatActivity {
    searchuser a;
    FirebaseAuth auth;
    ImageView image1,image2,image3,image4,image5,image6,image7,image8,image9,image10,image11,image12,image13,image14,image15,image16,image17,image18,image19,image20;
    ArrayList<searchuser> list;
    RecyclerView rv;
    SearchView searchView;
    searchuseradapter ua;
    FirebaseUser user;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        loadImagesFromFirestore();
        setContentView(R.layout.activity_main);
        FirebaseApp.initializeApp(this);// Initialize Firebase
        this.searchView = (SearchView) findViewById(R.id.searchView);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.appliedlist);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Meat"); // This could override XML title
        this.rv = recyclerView;
        recyclerView.setVisibility(View.GONE);
        this.rv.setHasFixedSize(true);
        this.rv.setLayoutManager(new LinearLayoutManager(this));

        this.image1 = (ImageView) findViewById(R.id.img01);
        this.image2 = (ImageView) findViewById(R.id.img02);
        this.image3 = (ImageView) findViewById(R.id.img03);
        this.image4 = (ImageView) findViewById(R.id.img04);
        this.image5 = (ImageView) findViewById(R.id.img05);
        this.image6 = (ImageView) findViewById(R.id.img06);
        this.image7 = (ImageView) findViewById(R.id.img07);
        this.image8 = (ImageView) findViewById(R.id.img08);
        this.image9 = (ImageView) findViewById(R.id.img09);
        this.image10 = (ImageView) findViewById(R.id.img10);
        this.image11 = (ImageView) findViewById(R.id.img11);
        this.image12 = (ImageView) findViewById(R.id.img12);
        this.image13 = (ImageView) findViewById(R.id.img13);
        this.image14 = (ImageView) findViewById(R.id.img14);
        this.image15 = (ImageView) findViewById(R.id.img15);
        this.image16 = (ImageView) findViewById(R.id.img16);
        this.image17 = (ImageView) findViewById(R.id.img17);
        this.image18 = (ImageView) findViewById(R.id.img18);
        this.image19 = (ImageView) findViewById(R.id.img19);
        this.image20 = (ImageView) findViewById(R.id.img20);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        this.auth = firebaseAuth;
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        this.user = currentUser;
        if (currentUser == null) {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) Login.class);
            startActivity(intent);
            finish();
        }

        this.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.example.meat.MainActivity.21
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String newText) {
                if (!newText.isEmpty()) {
                    MainActivity.this.filterList(newText);
                    MainActivity.this.rv.setVisibility(View.VISIBLE);
                    return true;
                }
                MainActivity.this.rv.setVisibility(View.GONE);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterList(String text) {
        List<searchuser> filteredList = new ArrayList<>();
        Iterator<searchuser> it = this.list.iterator();
        while (it.hasNext()) {
            searchuser user = it.next();
            if (user.getCategory().toLowerCase(Locale.ROOT).contains(text.toLowerCase())) {
                filteredList.add(user);
            }
        }
        if (filteredList.isEmpty()) {
            this.ua.setFilteredList(filteredList);
        } else {
            this.ua.setFilteredList(filteredList);
        }
    }

    private void createMenu(Menu menu) {
        menu.add(0, 0, 2, "Settings");
        menu.add(0, 1, 3, "Logout");
        menu.add(0, 2, 4, "Cart");
        menu.add(0, 3, 5, "Order History");
        menu.add(0, 4, 1, "Profile");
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
            case 4:
                Intent l = new Intent(getBaseContext(), (Class<?>) Profile.class);
                startActivity(l);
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

    private void loadImagesFromFirestore() {
        // Reference to the Firestore collection
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        CollectionReference productsCollection = db.collection("items");

        // Fetch all documents from the "products" collection
        productsCollection.get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // QuerySnapshot contains all the documents
                        QuerySnapshot querySnapshot = task.getResult();
                        if (querySnapshot != null && querySnapshot.size() > 0) {
                            // Dynamically add ImageViews to the layout based on the number of products
                            this.list=new ArrayList<>();
//                            for (DocumentSnapshot document : querySnapshot) {
//                                String imageUrl = document.getString("imageUrl"), name=document.getString("name");
//                                this.a = new searchuser(name, imageUrl);
//                                this.list.add(this.a);
//                                Bitmap bitmap = decodeBase64ToBitmap(imageUrl);
//                                getImageViewForProduct(name).setImageBitmap(bitmap);
//                                this.getImageViewForProduct(name).setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.MainActivity.18
//                                    @Override // android.view.View.OnClickListener
//                                    public void onClick(View v) {
//                                        Intent i = new Intent(MainActivity.this.getApplicationContext(), (Class<?>) ChickenOrder.class);
//                                        i.putExtra("category", name);
//                                        i.putExtra("image", bitmap);
//                                        MainActivity.this.startActivity(i);
//                                        MainActivity.this.finish();
//                                    }
//                                });
//                            }
                            for (DocumentSnapshot document : querySnapshot) {
                                String imageUrl = document.getString("imageUrl"), name=document.getString("name");
                                this.a = new searchuser(name, imageUrl);
                                this.list.add(this.a);
//                                String imageUrl = "https://cdn.licious.in/catalog/OMS-ProductMerchantdising/df5b6e61-5de5-c32a-93ad-d780ec0ae8ed/original/PDP_2._Classic_Eggs_-_Pack_of_12_(1).jpg";
                                System.out.println(name+"urllllllllllllllllllllllllllllll"+imageUrl);
                                //Bitmap bitmap = getBitmapFromURL(imageUrl);
                                Glide.with(this).load(imageUrl).into(getImageViewForProduct(name));
                                //getImageViewForProduct(name).setImageBitmap(bitmap);
                                this.getImageViewForProduct(name).setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.MainActivity.18
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View v) {
                                        System.out.println(imageUrl);
                                        Intent i = new Intent(MainActivity.this.getApplicationContext(), (Class<?>) ChickenOrder.class);
                                        i.putExtra("category", name);
                                        i.putExtra("image", imageUrl);
                                        MainActivity.this.startActivity(i);
                                        MainActivity.this.finish();
                                    }
                                });
                            }
                            searchuseradapter searchuseradapterVar = new searchuseradapter(getBaseContext(), this.list);
                            this.ua = searchuseradapterVar;
                            this.rv.setAdapter(searchuseradapterVar);
                        }
                    } else {
                        // Handle any errors that occurred during the query
                        System.out.println("Error getting documents: " + task.getException());
                    }
                });
    }
    public static Bitmap getBitmapFromURL(String src) {
        try {
            URL url = new URL(src);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            Bitmap myBitmap = BitmapFactory.decodeStream(input);
            System.out.println("=============================="+myBitmap);
            return myBitmap;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    public Bitmap decodeBase64ToBitmap(String base64String) {
            String base64Image = base64String.split(",")[1];
            byte[] decodedString = Base64.decode(base64Image, Base64.DEFAULT);
            Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
            return decodedByte;
    }
    private ImageView getImageViewForProduct(String productName) {
        switch (productName) {
            case "Chicken Curry Cut - Small Pieces (Large Pack)":
                return image1;
            case "Chicken Leg Curry Cut - Large Pieces":
                return image2;
            case "Chicken Keema - 250 gms (Mini Pack)":
                return image3;
            case "Chicken 65 Fry Cut":
                return image4;
            case "Chicken Breast - Boneless":
                return image5;
            case "Catla Kendai Medium - Bengali Cut, No Head":
                return image6;
            case "Butterfish Pabda - Whole Cleaned & Gutted With Head":
                return image7;
            case "White Prawns (Seegadi) Large - Cleaned & Deveined":
                return image8;
            case "Premium Mackerel (Bangda) Medium - Whole, Cleaned":
                return image9;
            case "Blue Crab (Aedi) Medium - Whole, Cleaned":
                return image10;
            case "Goat Ribs & Chops":
                return image11;
            case "Goat Mince (Keema)":
                return image12;
            case "Goat Boneless":
                return image13;
            case "Rich Lamb Curry Cut - Small Pieces":
                return image14;
            case "Mutton Soup Bones":
                return image15;
            case "Classic Eggs - Pack Of 12":
                return image16;
            case "Brown Eggs - Pack of 12":
                return image17;
            case "Classic Eggs - Pack Of 30":
                return image18;
            case "Brown Eggs - Pack of 6":
                return image19;
            case "Vitamin D Eggs - Pack Of 6":
                return image20;
            default:
                return null;
        }
    }
}
