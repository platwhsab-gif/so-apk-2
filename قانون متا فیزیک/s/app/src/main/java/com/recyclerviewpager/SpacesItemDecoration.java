package com.recyclerviewpager;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

@TargetApi(10)
/* loaded from: classes.dex */
public class SpacesItemDecoration extends RecyclerView.ItemDecoration {
    private final int mColumnCount;
    private final int mSpace;

    public SpacesItemDecoration(int i, int i2) {
        this.mSpace = i;
        this.mColumnCount = i2;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.bottom = this.mSpace;
        if (recyclerView.getChildLayoutPosition(view) == this.mColumnCount - 1) {
            rect.right = 0;
        } else {
            rect.right = this.mSpace / 2;
        }
        if (recyclerView.getChildLayoutPosition(view) == 0) {
            rect.left = 0;
        } else {
            rect.left = this.mSpace / 2;
        }
    }
}
