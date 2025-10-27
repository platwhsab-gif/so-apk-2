package de.amberhome.viewpager;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import anywheresoftware.b4a.BA;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FixedTabsView extends LinearLayout implements ViewPager.OnPageChangeListener {
    private static final String TAG = "com.astuetz.viewpager.extensions";
    protected BA mBa;
    private Context mContext;
    private int mDividerColor;
    private Drawable mDividerDrawable;
    private int mDividerMarginBottom;
    private int mDividerMarginTop;
    private String mEventName;
    private int mLineColor;
    private int mLineColorSelected;
    private int mLineHeight;
    private int mLineHeightSelected;
    private ViewPager mPager;
    private int mTabPaddingBottom;
    private int mTabPaddingLeft;
    private int mTabPaddingRight;
    private int mTabPaddingTop;
    private ArrayList<View> mTabs;
    private int mTextColor;
    private float mTextSize;
    private Typeface mTextTypeface;
    private boolean mUpperCaseTitle;

    public FixedTabsView(BA ba) {
        this(ba, null);
    }

    public FixedTabsView(BA ba, AttributeSet attrs) {
        this(ba, attrs, 0);
    }

    public FixedTabsView(BA ba, AttributeSet attrs, int defStyle) {
        super(ba.context, attrs);
        this.mTabs = new ArrayList<>();
        this.mDividerColor = -10263709;
        this.mDividerMarginTop = 12;
        this.mDividerMarginBottom = 21;
        this.mLineColor = -9465913;
        this.mLineColorSelected = -9465913;
        this.mLineHeight = 2;
        this.mLineHeightSelected = 6;
        this.mTabPaddingLeft = 0;
        this.mTabPaddingTop = 0;
        this.mTabPaddingRight = 0;
        this.mTabPaddingBottom = 0;
        this.mTextColor = -1;
        this.mTextSize = 14.0f;
        this.mTextTypeface = Typeface.create((String) null, 1);
        this.mUpperCaseTitle = false;
        this.mContext = ba.context;
        this.mBa = ba;
        setOrientation(0);
    }

    public void setViewPager(ViewPager pager, String eventName) {
        if (!(pager.getAdapter() instanceof ViewPagerTabProvider)) {
            throw new IllegalStateException("The pager's adapter has to implement ViewPagerTabProvider.");
        }
        this.mPager = pager;
        this.mPager.setOnPageChangeListener(this);
        this.mEventName = eventName.toLowerCase();
        if (this.mPager != null) {
            notifyDatasetChanged();
        }
    }

    public void notifyDatasetChanged() {
        removeAllViews();
        this.mTabs.clear();
        for (int i = 0; i < this.mPager.getAdapter().getCount(); i++) {
            final int index = i;
            ViewPagerTabButton tab = new ViewPagerTabButton(this.mContext);
            if (this.mUpperCaseTitle) {
                tab.setText(((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(i).toUpperCase());
            } else {
                tab.setText(((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(i));
            }
            tab.setGravity(17);
            tab.setPadding(this.mTabPaddingLeft, this.mTabPaddingTop, this.mTabPaddingRight, this.mTabPaddingBottom);
            tab.setTextSize(this.mTextSize);
            tab.setTextColor(this.mTextColor);
            tab.setTypeface(this.mTextTypeface);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -1, 1.0f);
            tab.setLayoutParams(params);
            addView(tab);
            this.mTabs.add(tab);
            if (i != this.mPager.getAdapter().getCount() - 1) {
                addView(getSeparator());
            }
            tab.setOnClickListener(new View.OnClickListener() { // from class: de.amberhome.viewpager.FixedTabsView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    FixedTabsView.this.mPager.setCurrentItem(index);
                }
            });
        }
        applyStyles();
        selectTab(this.mPager.getCurrentItem());
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        selectTab(position);
        if (this.mBa.subExists(String.valueOf(this.mEventName) + "_pagechanged")) {
            this.mBa.raiseEvent(this.mPager, String.valueOf(this.mEventName) + "_pagechanged", Integer.valueOf(position));
        }
    }

    private View getSeparator() {
        View v = new View(this.mContext);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(1, -1);
        params.setMargins(0, this.mDividerMarginTop, 0, this.mDividerMarginBottom);
        v.setLayoutParams(params);
        v.setTag("SEP");
        if (this.mDividerDrawable != null) {
            v.setBackgroundDrawable(this.mDividerDrawable);
        } else {
            v.setBackgroundColor(this.mDividerColor);
        }
        return v;
    }

    private void applyStyles() {
        int count = getChildCount();
        for (int i = 0; i < count; i++) {
            View v = getChildAt(i);
            if (v.getTag() != null && v.getTag() == "SEP") {
                if (this.mDividerDrawable != null) {
                    v.setBackgroundDrawable(this.mDividerDrawable);
                } else {
                    v.setBackgroundColor(this.mDividerColor);
                }
                LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) v.getLayoutParams();
                params.topMargin = this.mDividerMarginTop;
                params.bottomMargin = this.mDividerMarginBottom;
                v.setLayoutParams(params);
            } else {
                ViewPagerTabButton tab = (ViewPagerTabButton) getChildAt(i);
                tab.setLineColor(this.mLineColor);
                tab.setLineColorSelected(this.mLineColorSelected);
                tab.setLineHeight(this.mLineHeight);
                tab.setLineHeightSelected(this.mLineHeightSelected);
                tab.setPadding(this.mTabPaddingLeft, this.mTabPaddingTop, this.mTabPaddingRight, this.mTabPaddingBottom);
                tab.setTextColor(this.mTextColor);
                tab.setTextSize(this.mTextSize);
                tab.setTypeface(this.mTextTypeface);
            }
        }
        requestLayout();
    }

    public void refreshTitles() {
        int count = getChildCount();
        int pos = 0;
        for (int i = 0; i < count; i++) {
            View v = getChildAt(i);
            if (v.getTag() == null) {
                ViewPagerTabButton tab = (ViewPagerTabButton) getChildAt(i);
                if (this.mUpperCaseTitle) {
                    tab.setText(((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(pos).toUpperCase());
                } else {
                    tab.setText(((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(pos));
                }
                pos++;
            }
        }
        requestLayout();
    }

    private void selectTab(int position) {
        int pos = 0;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof ViewPagerTabButton) {
                getChildAt(i).setSelected(pos == position);
                pos++;
            }
        }
    }

    public int getDividerColor() {
        return this.mDividerColor;
    }

    public void setDividerColor(int mDividerColor) {
        this.mDividerColor = mDividerColor;
        applyStyles();
    }

    public int getDividerMarginTop() {
        return this.mDividerMarginTop;
    }

    public void setDividerMarginTop(int mDividerMarginTop) {
        this.mDividerMarginTop = mDividerMarginTop;
        applyStyles();
    }

    public int getDividerMarginBottom() {
        return this.mDividerMarginBottom;
    }

    public void setDividerMarginBottom(int mDividerMarginBottom) {
        this.mDividerMarginBottom = mDividerMarginBottom;
        applyStyles();
    }

    public int getLineColor() {
        return this.mLineColor;
    }

    public void setLineColor(int mLineColor) {
        this.mLineColor = mLineColor;
        applyStyles();
    }

    public int getLineColorSelected() {
        return this.mLineColorSelected;
    }

    public void setLineColorSelected(int mLineColorSelected) {
        this.mLineColorSelected = mLineColorSelected;
        applyStyles();
    }

    public int getLineHeight() {
        return this.mLineHeight;
    }

    public void setLineHeight(int mLineHeight) {
        this.mLineHeight = mLineHeight;
        applyStyles();
    }

    public int getLineHeightSelected() {
        return this.mLineHeightSelected;
    }

    public void setLineHeightSelected(int mLineHeightSelected) {
        this.mLineHeightSelected = mLineHeightSelected;
        applyStyles();
    }

    public int getTabPaddingLeft() {
        return this.mTabPaddingLeft;
    }

    public void setTabPaddingLeft(int mTabPaddingLeft) {
        this.mTabPaddingLeft = mTabPaddingLeft;
        applyStyles();
    }

    public int getTabPaddingTop() {
        return this.mTabPaddingTop;
    }

    public void setTabPaddingTop(int mTabPaddingTop) {
        this.mTabPaddingTop = mTabPaddingTop;
        applyStyles();
    }

    public int getTabPaddingRight() {
        return this.mTabPaddingRight;
    }

    public void setTabPaddingRight(int mTabPaddingRight) {
        this.mTabPaddingRight = mTabPaddingRight;
        applyStyles();
    }

    public int getTabPaddingBottom() {
        return this.mTabPaddingBottom;
    }

    public void setTabPaddingBottom(int mTabPaddingBottom) {
        this.mTabPaddingBottom = mTabPaddingBottom;
        applyStyles();
    }

    public void setTabPadding(int left, int top, int right, int bottom) {
        this.mTabPaddingLeft = left;
        this.mTabPaddingTop = top;
        this.mTabPaddingRight = right;
        this.mTabPaddingBottom = bottom;
        applyStyles();
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public void setTextColor(int mTextColor) {
        this.mTextColor = mTextColor;
        applyStyles();
    }

    public float getTextSize() {
        return this.mTextSize;
    }

    public void setTextSize(float mTextSize) {
        this.mTextSize = mTextSize;
        applyStyles();
    }

    public Typeface getTextTypeface() {
        return this.mTextTypeface;
    }

    public void setTextTypeface(Typeface mTextTypeface) {
        this.mTextTypeface = mTextTypeface;
        applyStyles();
    }

    public boolean getUpperCaseTitle() {
        return this.mUpperCaseTitle;
    }

    public void setUpperCaseTitle(boolean mUpperCaseTitle) {
        this.mUpperCaseTitle = mUpperCaseTitle;
        refreshTitles();
    }
}
