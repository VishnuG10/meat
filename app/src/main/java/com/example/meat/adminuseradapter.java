package com.example.meat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class adminuseradapter extends RecyclerView.Adapter<adminuseradapter.adminviewholder> {
    Context context;
    ArrayList<adminuser> list;

    public adminuseradapter(Context context, ArrayList<adminuser> list) {
        this.context = context;
        this.list = list;
    }

    public void setFilteredList(List<adminuser> filteredList) {
        this.list = (ArrayList) filteredList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public adminviewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(this.context).inflate(R.layout.adminitem, parent, false);
        return new adminviewholder(v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(adminviewholder holder, int position) {
        holder.name.setText(this.list.get(position).getName());
        holder.number.setText(this.list.get(position).getNumber());
        holder.email.setText(this.list.get(position).getEmail());
        holder.price.setText(this.list.get(position).getPrice());
        holder.mQuantityText.setText(this.list.get(position).getQuantity());
        holder.category.setText(this.list.get(position).getCategory());
        holder.address.setText(this.list.get(position).getAddress());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    public class adminviewholder extends RecyclerView.ViewHolder {
        TextView address;
        TextView category;
        TextView email;
        TextView mQuantityText;
        TextView name;
        TextView number;
        TextView price;

        public adminviewholder(View itemView) {
            super(itemView);
            this.name = (TextView) itemView.findViewById(R.id.name);
            this.number = (TextView) itemView.findViewById(R.id.number);
            this.email = (TextView) itemView.findViewById(R.id.email);
            this.price = (TextView) itemView.findViewById(R.id.price);
            this.mQuantityText = (TextView) itemView.findViewById(R.id.quantity_text);
            this.category = (TextView) itemView.findViewById(R.id.category);
            this.address = (TextView) itemView.findViewById(R.id.address);
        }
    }
}
