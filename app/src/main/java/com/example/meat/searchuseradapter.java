package com.example.meat;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class searchuseradapter extends RecyclerView.Adapter<searchuseradapter.searchviewholder> {
    Context Context;
    String cat;
    String image;
    ArrayList<searchuser> list;

    public searchuseradapter(Context context, ArrayList<searchuser> list) {
        this.Context = context;
        this.list = list;
    }

    public void setFilteredList(List<searchuser> filteredList) {
        this.list = (ArrayList) filteredList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public searchviewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.searchitem, parent, false);
        return new searchviewholder(v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(searchviewholder holder, int position) {
        holder.category.setText(this.list.get(position).getCategory());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    public class searchviewholder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView category;

        public searchviewholder(View itemView) {
            super(itemView);
            this.category = (TextView) itemView.findViewById(R.id.category);
            itemView.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int pos = getAdapterPosition();
            searchuseradapter searchuseradapterVar = searchuseradapter.this;
            searchuseradapterVar.cat = searchuseradapterVar.list.get(pos).getCategory();
            searchuseradapter searchuseradapterVar2 = searchuseradapter.this;
            searchuseradapterVar2.image = searchuseradapterVar2.list.get(pos).getImage();
            Intent i = new Intent(searchuseradapter.this.Context, (Class<?>) ChickenOrder.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            i.putExtra("category", searchuseradapter.this.cat);
            i.putExtra("image", searchuseradapter.this.image);
            searchuseradapter.this.Context.startActivity(i);
        }
    }
}
