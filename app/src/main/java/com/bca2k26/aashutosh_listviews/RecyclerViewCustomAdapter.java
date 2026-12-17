package com.bca2k26.aashutosh_listviews;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class RecyclerViewCustomAdapter  extends RecyclerView.Adapter<RecyclerViewCustomAdapter.MyHolder> {
    final String[] subjects;

    public RecyclerViewCustomAdapter(String[] subjects) {
        this.subjects = subjects;
    }

    @NonNull
    @Override
    public RecyclerViewCustomAdapter.MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recyler_view_item,parent,false);
        return  new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewCustomAdapter.MyHolder holder, int position) {
        holder.tv1.setText(subjects[position]);
        holder.tv2.setText(subjects[position]);

    }

    @Override
    public int getItemCount() {
        return subjects.length;
    }

    public class MyHolder extends RecyclerView.ViewHolder {
        TextView tv1,tv2;
        public MyHolder(@NonNull View itemView) {
            super(itemView);
            tv1 = itemView.findViewById(R.id.recyler_view_tv1);
            tv2 = itemView.findViewById(R.id.recyler_view_tv2);
        }
    }
}
