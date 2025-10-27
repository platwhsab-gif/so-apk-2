package de.amberhome.viewpager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.Button;

/* loaded from: classes.dex */
public class ViewPagerTabButton extends Button {
    private static final String TAG = "com.astuetz.viewpager.extensions";
    private int mLineColor;
    private int mLineColorSelected;
    private int mLineHeight;
    private int mLineHeightSelected;
    private Paint mLinePaint;

    public ViewPagerTabButton(Context context) {
        this(context, null);
    }

    public ViewPagerTabButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ViewPagerTabButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mLineColor = -9465913;
        this.mLineColorSelected = -9465913;
        this.mLineHeight = 2;
        this.mLineHeightSelected = 6;
        this.mLinePaint = new Paint();
        this.mLineHeight = (int) TypedValue.applyDimension(1, this.mLineHeight, context.getResources().getDisplayMetrics());
        this.mLineHeightSelected = (int) TypedValue.applyDimension(1, this.mLineHeightSelected, context.getResources().getDisplayMetrics());
    }

    @Override // android.widget.TextView, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint linePaint = this.mLinePaint;
        linePaint.setColor(isSelected() ? this.mLineColorSelected : this.mLineColor);
        int height = isSelected() ? this.mLineHeightSelected : this.mLineHeight;
        canvas.drawRect(0.0f, getMeasuredHeight() - height, getMeasuredWidth(), getMeasuredHeight(), linePaint);
    }

    public void setLineColorSelected(int color) {
        this.mLineColorSelected = color;
        invalidate();
    }

    public int getLineColorSelected() {
        return this.mLineColorSelected;
    }

    public void setLineColor(int color) {
        this.mLineColor = color;
        invalidate();
    }

    public int getLineColor() {
        return this.mLineColor;
    }

    @Override // android.widget.TextView
    public void setLineHeight(int height) {
        this.mLineHeight = height;
        invalidate();
    }

    @Override // android.widget.TextView
    public int getLineHeight() {
        return this.mLineHeight;
    }

    public void setLineHeightSelected(int height) {
        this.mLineHeightSelected = height;
        invalidate();
    }

    public int getLineHeightSelected() {
        return this.mLineHeightSelected;
    }
}
