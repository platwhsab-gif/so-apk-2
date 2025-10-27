package de.amberhome.viewpager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
public class ViewPagerTab extends TextView {
    private static final String TAG = "ViewPagerTabs";
    public int currentPos;
    public int layoutPos;
    private int mBackgroundColorPressed;
    private int mCenterPercent;
    private int mIndex;
    private int mLineColorCenter;
    private int mLineColorNormal;
    private int mLineHeight;
    private Paint mLinePaint;
    private Paint mSelectedPaint;
    private int mTextColorCenter;
    private int mTextColorNormal;
    public int nextPos;
    public int prevPos;

    public ViewPagerTab(Context context) {
        this(context, null);
    }

    public ViewPagerTab(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ViewPagerTab(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mTextColorNormal = -6710887;
        this.mTextColorCenter = -7232456;
        this.mLineColorNormal = -12895429;
        this.mLineColorCenter = -7232456;
        this.mBackgroundColorPressed = -1723631233;
        this.mLineHeight = 4;
        this.mCenterPercent = 0;
        this.mIndex = -1;
        this.mLinePaint = new Paint();
        this.mSelectedPaint = new Paint();
        this.currentPos = 0;
        this.prevPos = 0;
        this.nextPos = 0;
        this.layoutPos = 0;
        setSingleLine(true);
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(0, 0, 0, 0);
        setFocusable(true);
    }

    public void setIndex(int i) {
        this.mIndex = i;
    }

    public int getIndex() {
        return this.mIndex;
    }

    public void setTextColors(int textColorNormal, int textColorCenter) {
        this.mTextColorNormal = textColorNormal;
        this.mTextColorCenter = textColorCenter;
    }

    public void setLineColors(int lineColorNormal, int lineColorCenter) {
        this.mLineColorNormal = lineColorNormal;
        this.mLineColorCenter = lineColorCenter;
    }

    @Override // android.widget.TextView
    public void setLineHeight(int lineHeight) {
        this.mLineHeight = lineHeight;
    }

    public void setBackgroundColorPressed(int backgroundColorPressed) {
        this.mBackgroundColorPressed = backgroundColorPressed;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        invalidate();
        super.drawableStateChanged();
    }

    public void setCenterPercent(int percent) {
        if (percent < 0) {
            percent = 0;
        }
        if (percent > 100) {
            percent = 100;
        }
        this.mCenterPercent = percent;
    }

    @Override // android.widget.TextView, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        Paint linePaint = this.mLinePaint;
        Paint selectedPaint = this.mSelectedPaint;
        selectedPaint.setColor(this.mBackgroundColorPressed);
        int[] textColors = {this.mTextColorNormal, this.mTextColorCenter};
        setTextColor(interpColor(textColors, this.mCenterPercent / 100.0f));
        int[] lineColors = {this.mLineColorNormal, this.mLineColorCenter};
        linePaint.setColor(interpColor(lineColors, this.mCenterPercent / 100.0f));
        canvas.drawRect(0.0f, getHeight() - this.mLineHeight, getWidth(), getHeight(), linePaint);
        if (isFocused() || isPressed()) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), selectedPaint);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getText()).append(": ");
        sb.append(this.prevPos);
        sb.append(" <- ").append(this.currentPos);
        sb.append(" -> ").append(this.nextPos);
        sb.append(" (").append(this.layoutPos).append(")");
        return sb.toString();
    }

    private int interpColor(int[] colors, float unit) {
        if (unit <= 0.0f) {
            return colors[0];
        }
        if (unit >= 1.0f) {
            return colors[colors.length - 1];
        }
        float p = unit * (colors.length - 1);
        int i = (int) p;
        float p2 = p - i;
        int c0 = colors[i];
        int c1 = colors[i + 1];
        int a = ave(Color.alpha(c0), Color.alpha(c1), p2);
        int r = ave(Color.red(c0), Color.red(c1), p2);
        int g = ave(Color.green(c0), Color.green(c1), p2);
        int b = ave(Color.blue(c0), Color.blue(c1), p2);
        return Color.argb(a, r, g, b);
    }

    private int ave(int s, int d, float p) {
        return Math.round((d - s) * p) + s;
    }
}
