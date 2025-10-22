package com.example.meat;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class address extends AppCompatActivity {
    private static final int REQUEST_LOCATION = 1;
    TextInputEditText add;
    String addr;
    String address;
    FirebaseAuth auth;
    Button btn;
    String category;
    FirebaseFirestore db;
    String doc;
    Geocoder geocoder;
    Double latitude;
    LocationManager locationManager;
    LocationResult locationResult;
    Double longitude;
    private FusedLocationProviderClient mFusedLocationClient;
    private LocationCallback mLocationCallback;
    private LocationRequest mLocationRequest;
    String mail;
    String name;
    String number;
    Button payment;
    String price;
    String quantity;
    TextView tv;
    FirebaseUser user;
    Integer i = 0;
    final int UPI_PAYMENT = 0;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1);
        Intent j = getIntent();
        final String tot = j.getStringExtra("Total");
        this.mFusedLocationClient = LocationServices.getFusedLocationProviderClient((Activity) this);
        LocationRequest create = LocationRequest.create();
        this.mLocationRequest = create;
        create.setInterval(10000L);
        this.mLocationRequest.setFastestInterval(5000L);
        this.mLocationRequest.setPriority(100);
        this.mLocationCallback = new LocationCallback() { // from class: com.example.meat.address.1
            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationResult(LocationResult locationResult) {
                if (locationResult == null) {
                    address.this.OnGPS();
                    return;
                }
                for (Location location : locationResult.getLocations()) {
                    address.this.latitude = Double.valueOf(location.getLatitude());
                    address.this.longitude = Double.valueOf(location.getLongitude());
                    address.this.getAddress();
                    address.this.tv.setText(address.this.addr);
                }
            }
        };
        this.payment = (Button) findViewById(R.id.pay);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        this.auth = firebaseAuth;
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        this.user = currentUser;
        this.mail = currentUser.getEmail();
        this.db = FirebaseFirestore.getInstance();
        this.add = (TextInputEditText) findViewById(R.id.address);
        this.btn = (Button) findViewById(R.id.loc);
        this.tv = (TextView) findViewById(R.id.textView5);
        this.btn.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.address.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(address.this, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    address.this.mFusedLocationClient.requestLocationUpdates(address.this.mLocationRequest, address.this.mLocationCallback, (Looper) null);
                    address.this.i = 1;
                } else {
                    ActivityCompat.requestPermissions(address.this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1);
                }
                address addressVar = address.this;
                addressVar.locationManager = (LocationManager) addressVar.getSystemService(Context.LOCATION_SERVICE);
                if (!address.this.locationManager.isProviderEnabled("gps")) {
                    address.this.OnGPS();
                }
            }
        });
        this.db.collection("users").document(this.mail).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() { // from class: com.example.meat.address.3
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<DocumentSnapshot> task) {
                DocumentSnapshot pri = task.getResult();
                if (task.isSuccessful()) {
                    address.this.name = (String) pri.get("Name");
                    address.this.number = (String) pri.get("Number");
                }
            }
        });
        this.payment.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.address.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                address addressVar = address.this;
                addressVar.address = String.valueOf(addressVar.add.getText());
                if (TextUtils.isEmpty(address.this.address) && address.this.i.intValue() == 0) {
                    Toast.makeText(address.this, "Enter address", Toast.LENGTH_SHORT).show();
                } else {
                    address.this.payUsingUpi(tot, "vishnugupadhya-1@okicici", "Vishnu G", "Make Payment!");
                }
            }
        });
    }

    void payUsingUpi(String amount, String upiId, String name, String note) {
        Uri uri = Uri.parse("upi://pay").buildUpon().appendQueryParameter("pa", upiId).appendQueryParameter("pn", name).appendQueryParameter("tn", note).appendQueryParameter("am", amount).appendQueryParameter("cu", "INR").build();
        Intent upiPayIntent = new Intent("android.intent.action.VIEW");
        upiPayIntent.setData(uri);
        Intent chooser = Intent.createChooser(upiPayIntent, "Pay with");
        if (chooser.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(chooser, 0);
        } else {
            Toast.makeText(this, "No UPI app found, please install one to continue", Toast.LENGTH_SHORT).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 0:
                if (-1 == resultCode || resultCode == 11) {
                    if (data != null) {
                        String trxt = data.getStringExtra("response");
                        Log.d("UPI", "onActivityResult: " + trxt);
                        ArrayList<String> dataList = new ArrayList<>();
                        dataList.add(trxt);
                        upiPaymentDataOperation(dataList);
                        break;
                    } else {
                        Log.d("UPI", "onActivityResult: Return data is null");
                        ArrayList<String> dataList2 = new ArrayList<>();
                        dataList2.add("nothing");
                        upiPaymentDataOperation(dataList2);
                        break;
                    }
                } else {
                    Log.d("UPI", "onActivityResult: Return data is null");
                    ArrayList<String> dataList3 = new ArrayList<>();
                    dataList3.add("nothing");
                    upiPaymentDataOperation(dataList3);
                    break;
                }
        }
    }

    private void upiPaymentDataOperation(ArrayList<String> data) {
        if (isConnectionAvailable(this)) {
            String str = data.get(0);
            Log.d("UPIPAY", "upiPaymentDataOperation: " + str);
            String paymentCancel = "";
            if (str == null) {
                str = "discard";
            }
            String status = "";
            String approvalRefNo = "";
            String[] response = str.split("&");
            for (String str2 : response) {
                String[] equalStr = str2.split("=");
                if (equalStr.length >= 2) {
                    if (equalStr[0].toLowerCase().equals("Status".toLowerCase())) {
                        status = equalStr[1].toLowerCase();
                    } else if (equalStr[0].toLowerCase().equals("ApprovalRefNo".toLowerCase()) || equalStr[0].toLowerCase().equals("txnRef".toLowerCase())) {
                        approvalRefNo = equalStr[1];
                    }
                } else {
                    paymentCancel = "Payment cancelled by user.";
                }
            }
            if (status.equals("success")) {
                Toast.makeText(this, "Transaction successful.", Toast.LENGTH_SHORT).show();
                Log.d("UPI", "responseStr: " + approvalRefNo);
                this.db.collection("orders").document(this.mail).collection("cart").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() { // from class: com.example.meat.address.5
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public void onComplete(Task<QuerySnapshot> task) {
                        Iterator<QueryDocumentSnapshot> it = task.getResult().iterator();
                        while (it.hasNext()) {
                            QueryDocumentSnapshot document = it.next();
                            address.this.doc = document.getId();
                            address.this.category = String.valueOf(document.get("Category"));
                            address.this.price = String.valueOf(document.get("Price"));
                            address.this.quantity = String.valueOf(document.get("Quantity"));
                            Map<String, Object> order = new HashMap<>();
                            order.put("Name", address.this.name);
                            order.put("Number", address.this.number);
                            order.put("Email", address.this.mail);
                            order.put("Category", address.this.category);
                            order.put("Price", Long.valueOf(address.this.price));
                            order.put("Quantity", Long.valueOf(address.this.quantity));
                            Map<String, Object> hist = new HashMap<>();
                            hist.put("Name", address.this.name);
                            hist.put("Number", address.this.number);
                            hist.put("Email", address.this.mail);
                            hist.put("Category", address.this.category);
                            hist.put("Price", Long.valueOf(address.this.price));
                            hist.put("Quantity", Long.valueOf(address.this.quantity));
                            if (TextUtils.isEmpty(String.valueOf(address.this.longitude))) {
                                order.put("Address", address.this.address);
                                hist.put("Address", address.this.address);
                            } else {
                                order.put("Address", address.this.addr);
                                hist.put("Address", address.this.address);
                            }
                            address.this.db.collection("orders").document(address.this.mail).collection("order").document(address.this.doc).set(order).addOnSuccessListener(new OnSuccessListener<Void>() { // from class: com.example.meat.address.5.1
                                @Override // com.google.android.gms.tasks.OnSuccessListener
                                public void onSuccess(Void aVoid) {
                                    Toast.makeText(address.this, "Order Placed Successfully", Toast.LENGTH_SHORT).show();
                                }
                            });
                            address.this.db.collection("orders").document(address.this.mail).collection("history").document().set(hist).addOnSuccessListener(new OnSuccessListener<Void>() { // from class: com.example.meat.address.5.2
                                @Override // com.google.android.gms.tasks.OnSuccessListener
                                public void onSuccess(Void aVoid) {
                                }
                            });
                            address.this.db.collection("orders").document(address.this.mail).collection("cart").document(address.this.doc).delete();
                        }
                    }
                });
                return;
            }
            if ("Payment cancelled by user.".equals(paymentCancel)) {
                Toast.makeText(this, "Payment cancelled by user.", Toast.LENGTH_SHORT).show();
                return;
            } else {
                Toast.makeText(this, "Transaction failed.Please try again", Toast.LENGTH_SHORT).show();
                return;
            }
        }
        Toast.makeText(this, "Internet connection is not available. Please check and try again", Toast.LENGTH_SHORT).show();
    }

    public static boolean isConnectionAvailable(Context context) {
        NetworkInfo netInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null && (netInfo = connectivityManager.getActiveNetworkInfo()) != null && netInfo.isConnected() && netInfo.isConnectedOrConnecting() && netInfo.isAvailable()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAddress() {
        this.geocoder = new Geocoder(this, Locale.getDefault());
        try {
            double d = new Double(this.latitude.doubleValue()).doubleValue();
            double e = new Double(this.longitude.doubleValue()).doubleValue();
            List<Address> addresses = this.geocoder.getFromLocation(d, e, 1);
            String addressLine = addresses.get(0).getAddressLine(0);
            this.addr = addressLine;
            this.tv.setText(addressLine);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1 && grantResults.length > 0 && grantResults[0] == 0) {
            if (ActivityCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 && ActivityCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                return;
            }
            this.mFusedLocationClient.requestLocationUpdates(this.mLocationRequest, this.mLocationCallback, (Looper) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnGPS() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Enable GPS").setCancelable(false).setPositiveButton("YES", new DialogInterface.OnClickListener() { // from class: com.example.meat.address.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                address.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            }
        }).setNegativeButton("NO", new DialogInterface.OnClickListener() { // from class: com.example.meat.address.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mFusedLocationClient.removeLocationUpdates(this.mLocationCallback);
    }
}
