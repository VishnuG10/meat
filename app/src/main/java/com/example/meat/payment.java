package com.example.meat;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class payment extends AppCompatActivity {
    final int UPI_PAYMENT;
    EditText amountEt;
    Intent j;
    EditText nameEt;
    EditText noteEt;
    Button send;
    String tot;
    EditText upiIdEt;

    public payment() {
        Intent intent = getIntent();
        this.j = intent;
        this.tot = intent.getStringExtra("Total");
        this.UPI_PAYMENT = 0;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initializeViews();
        this.send.setOnClickListener(new View.OnClickListener() { // from class: com.example.meat.payment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String amount = payment.this.amountEt.getText().toString();
                String note = payment.this.noteEt.getText().toString();
                String name = payment.this.nameEt.getText().toString();
                String upiId = payment.this.upiIdEt.getText().toString();
                payment.this.payUsingUpi(amount, upiId, name, note);
            }
        });
    }

    void initializeViews() {
        this.send = (Button) findViewById(R.id.send);
        this.amountEt = (EditText) findViewById(R.id.amount_et);
        this.noteEt = (EditText) findViewById(R.id.note);
        this.nameEt = (EditText) findViewById(R.id.name);
        this.upiIdEt = (EditText) findViewById(R.id.upi_id);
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
}
