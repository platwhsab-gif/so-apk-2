package com.adapter;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.ViewHolder;
import android.view.View;

/* loaded from: classes.dex */
public interface OnRecyclerViewItemClickListener<VH extends RecyclerView.ViewHolder> {
    void onItemClick(View view, int i, VH vh);
}
