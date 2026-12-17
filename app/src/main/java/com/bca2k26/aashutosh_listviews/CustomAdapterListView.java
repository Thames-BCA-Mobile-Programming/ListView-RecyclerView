package com.bca2k26.aashutosh_listviews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomAdapterListView extends BaseAdapter {
    Context context;
    String[] subjs;
    int[] imgs;

    public CustomAdapterListView(Context c, String[] s, int[] i) {
        this.context = c;
        this.subjs = s;
        this.imgs = i;
    }

    @Override
    public int getCount() {
        return subjs.length;
    }

    @Override
    public Object getItem(int i) {
        return subjs[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {

        view = LayoutInflater.from(context).inflate(R.layout.list_view_items, viewGroup, false);
        ImageView ig = view.findViewById(R.id.img_view);
        TextView tv = view.findViewById(R.id.tv_list);
        ig.setImageResource(imgs[i]);
        tv.setText(subjs[i]);
        return view;
    }
}
