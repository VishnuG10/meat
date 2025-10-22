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
public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {
    Context context;
    ArrayList<User> list;

    public UserAdapter(Context context, ArrayList<User> list) {
        this.context = context;
        this.list = list;
    }

    public void setFilteredList(List<User> filteredList) {
        this.list = (ArrayList) filteredList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public UserViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(this.context).inflate(R.layout.item, parent, false);
        return new UserViewHolder(v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(UserViewHolder holder, int position) {
        holder.price.setText(this.list.get(position).getPrice());
        holder.mQuantityText.setText(this.list.get(position).getQuantity());
        holder.category.setText(this.list.get(position).getCategory());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    public class UserViewHolder extends RecyclerView.ViewHolder {
        TextView category;
        TextView mQuantityText;
        TextView price;

        public UserViewHolder(View itemView) {
            super(itemView);
            this.price = (TextView) itemView.findViewById(R.id.price);
            this.mQuantityText = (TextView) itemView.findViewById(R.id.quantity_text);
            this.category = (TextView) itemView.findViewById(R.id.category);
        }
    }
}
