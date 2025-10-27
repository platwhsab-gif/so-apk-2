package de.amberhome.viewpager;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import anywheresoftware.b4a.BA;

/* loaded from: classes.dex */
public class ViewPagerTabs extends ViewGroup implements ViewPager.OnPageChangeListener {
    private static final int SHADOW_WIDTH = 35;
    private static final String TAG = "ViewPagerTabs";
    private boolean isFirstMeasurement;
    protected BA mBa;
    private int mBackgroundColorPressed;
    private Context mContext;
    private String mEventName;
    private int mLineColor;
    private int mLineColorCenter;
    private int mLineHeight;
    private int mOutsideOffset;
    private ViewPager mPager;
    private int mPosition;
    private int mTabPaddingBottom;
    private int mTabPaddingLeft;
    private int mTabPaddingRight;
    private int mTabPaddingTop;
    private int mTextColor;
    private int mTextColorCenter;
    private float mTextSize;
    private boolean mUpperCaseTitle;

    private enum Direction {
        Left,
        Right,
        Center;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static Direction[] valuesCustom() {
            Direction[] directionArrValuesCustom = values();
            int length = directionArrValuesCustom.length;
            Direction[] directionArr = new Direction[length];
            System.arraycopy(directionArrValuesCustom, 0, directionArr, 0, length);
            return directionArr;
        }
    }

    public ViewPagerTabs(BA ba) {
        this(ba, null);
    }

    public ViewPagerTabs(BA ba, AttributeSet attrs) {
        this(ba, attrs, 0);
    }

    public ViewPagerTabs(BA ba, AttributeSet attrs, int defStyle) {
        super(ba.context, attrs, defStyle);
        this.mPosition = 0;
        this.mOutsideOffset = -1;
        this.isFirstMeasurement = true;
        this.mBackgroundColorPressed = -1723631233;
        this.mTextColor = -6710887;
        this.mTextColorCenter = -7232456;
        this.mLineColor = 0;
        this.mLineColorCenter = -7232456;
        this.mLineHeight = 3;
        this.mTabPaddingLeft = 25;
        this.mTabPaddingTop = 5;
        this.mTabPaddingRight = 25;
        this.mTabPaddingBottom = 10;
        this.mTextSize = 14.0f;
        this.mUpperCaseTitle = false;
        this.mBa = ba;
        this.mContext = ba.context;
        setHorizontalFadingEdgeEnabled(true);
        setFadingEdgeLength((int) (getResources().getDisplayMetrics().density * 35.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.View
    protected float getLeftFadingEdgeStrength() {
        return 1.0f;
    }

    @Override // android.view.View
    protected float getRightFadingEdgeStrength() {
        return 1.0f;
    }

    public void notifyDatasetChanged() {
        removeAllViews();
        for (int i = 0; i < this.mPager.getAdapter().getCount(); i++) {
            if (this.mUpperCaseTitle) {
                addTab(i, ((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(i).toUpperCase());
            } else {
                addTab(i, ((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(i));
            }
        }
        applyStyles();
        calculateNewPositions(true);
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setViewPager(ViewPagerWrapper pager, String eventName) {
        if (!(((ViewPager) pager.getObject()).getAdapter() instanceof ViewPagerTabProvider)) {
            throw new IllegalStateException("The pager's adapter has to implement ViewPagerTabProvider.");
        }
        this.mPager = (ViewPager) pager.getObject();
        this.mPager.setCurrentItem(this.mPosition);
        this.mPager.setOnPageChangeListener(this);
        this.mEventName = eventName.toLowerCase();
        notifyDatasetChanged();
    }

    public void setViewPager(ViewPagerWrapper pager, String eventName, int position) {
        this.mPosition = position;
        setViewPager(pager, eventName);
    }

    public int getPosition() {
        return this.mPosition;
    }

    public void addTab(int index, String title) {
        ViewPagerTab tab = new ViewPagerTab(this.mContext);
        tab.setText(title);
        tab.setIndex(index);
        addView(tab);
        tab.setOnClickListener(new View.OnClickListener() { // from class: de.amberhome.viewpager.ViewPagerTabs.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ViewPagerTabs.this.mPager.setCurrentItem(((ViewPagerTab) v).getIndex());
            }
        });
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        View c = getChildAt(0);
        if (c != null) {
            TextView tab = (TextView) c;
            ViewGroup.LayoutParams layoutParams = tab.getLayoutParams();
            int widthSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
            int heightSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
            tab.measure(widthSpec, heightSpec);
            setMeasuredDimension(resolveSize(0, widthMeasureSpec), resolveSize(tab.getMeasuredHeight() + getPaddingTop() + getPaddingBottom(), heightMeasureSpec));
        } else {
            setMeasuredDimension(resolveSize(0, widthMeasureSpec), resolveSize(getPaddingTop() + getPaddingBottom(), heightMeasureSpec));
        }
        if (this.isFirstMeasurement) {
            this.isFirstMeasurement = false;
            if (this.mOutsideOffset < 0) {
                this.mOutsideOffset = getMeasuredWidth();
            }
            measureChildren();
            calculateNewPositions(true);
        }
    }

    private void measureChildren() {
        int count = getChildCount();
        for (int i = 0; i < count; i++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
            int widthSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
            int heightSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
            getChildAt(i).measure(widthSpec, heightSpec);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int count = getChildCount();
        int center = getMeasuredWidth() / 2;
        int highlightOffset = getMeasuredWidth() / 5;
        for (int i = 0; i < count; i++) {
            ViewPagerTab tab = (ViewPagerTab) getChildAt(i);
            int tabCenter = tab.layoutPos + (tab.getMeasuredWidth() / 2);
            int diff = Math.abs(center - tabCenter);
            if (diff <= highlightOffset) {
                int y = (diff * 100) / highlightOffset;
                tab.setCenterPercent(100 - y);
            } else {
                tab.setCenterPercent(0);
            }
            tab.layout(tab.layoutPos, getPaddingTop(), tab.layoutPos + tab.getMeasuredWidth(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            tab.invalidate();
        }
    }

    private void calculateNewPositions(boolean firstTime) {
        int pos = this.mPosition;
        int count = getChildCount();
        for (int i = 0; i < pos - 2; i++) {
            ViewPagerTab t = (ViewPagerTab) getChildAt(i);
            t.currentPos = leftOutside(t);
            t.prevPos = t.currentPos;
            t.nextPos = t.currentPos;
        }
        if (pos > 1) {
            ViewPagerTab t2 = (ViewPagerTab) getChildAt(pos - 2);
            t2.currentPos = leftOutside(t2);
            t2.prevPos = t2.currentPos;
            t2.nextPos = left(t2);
        }
        if (pos > 0) {
            ViewPagerTab t3 = (ViewPagerTab) getChildAt(pos - 1);
            t3.currentPos = left(t3);
            t3.prevPos = leftOutside(t3);
            t3.nextPos = center(t3);
        }
        if (count > 0) {
            ViewPagerTab t4 = (ViewPagerTab) getChildAt(pos);
            t4.currentPos = center(t4);
            t4.prevPos = left(t4);
            t4.nextPos = right(t4);
        }
        if (pos < count - 1) {
            ViewPagerTab t5 = (ViewPagerTab) getChildAt(pos + 1);
            t5.currentPos = right(t5);
            t5.prevPos = center(t5);
            t5.nextPos = rightOutside(t5);
        }
        if (pos < count - 2) {
            ViewPagerTab t6 = (ViewPagerTab) getChildAt(pos + 2);
            t6.currentPos = rightOutside(t6);
            t6.prevPos = right(t6);
            t6.nextPos = t6.currentPos;
        }
        for (int i2 = pos + 3; i2 < count; i2++) {
            ViewPagerTab t7 = (ViewPagerTab) getChildAt(i2);
            t7.currentPos = rightOutside(t7);
            t7.prevPos = t7.currentPos;
            t7.nextPos = t7.currentPos;
        }
        ViewPagerTab leftOutside = pos > 1 ? (ViewPagerTab) getChildAt(pos - 2) : null;
        ViewPagerTab left = pos > 0 ? (ViewPagerTab) getChildAt(pos - 1) : null;
        ViewPagerTab center = (ViewPagerTab) getChildAt(pos);
        ViewPagerTab right = pos < getChildCount() + (-1) ? (ViewPagerTab) getChildAt(pos + 1) : null;
        ViewPagerTab rightOutside = pos < getChildCount() + (-2) ? (ViewPagerTab) getChildAt(pos + 2) : null;
        if (leftOutside != null && leftOutside.nextPos + leftOutside.getMeasuredWidth() >= left.nextPos) {
            leftOutside.nextPos = left.nextPos - leftOutside.getMeasuredWidth();
        }
        if (left != null) {
            if (left.currentPos + left.getMeasuredWidth() >= center.currentPos) {
                left.currentPos = center.currentPos - left.getMeasuredWidth();
            }
            if (center.nextPos <= left.nextPos + left.getMeasuredWidth()) {
                center.nextPos = left.nextPos + left.getMeasuredWidth();
            }
        }
        if (right != null) {
            if (center.prevPos + center.getMeasuredWidth() >= right.prevPos) {
                center.prevPos = right.prevPos - center.getMeasuredWidth();
            }
            if (right.currentPos <= center.currentPos + center.getMeasuredWidth()) {
                right.currentPos = center.currentPos + center.getMeasuredWidth();
            }
        }
        if (rightOutside != null && rightOutside.prevPos <= right.prevPos + right.getMeasuredWidth()) {
            rightOutside.prevPos = right.prevPos + right.getMeasuredWidth();
        }
        if (firstTime) {
            for (int i3 = 0; i3 < count; i3++) {
                ViewPagerTab t8 = (ViewPagerTab) getChildAt(i3);
                t8.layoutPos = t8.currentPos;
            }
        }
    }

    private int leftOutside(ViewPagerTab tab) {
        int width = tab.getMeasuredWidth();
        return (width * (-1)) - this.mOutsideOffset;
    }

    private int left(ViewPagerTab tab) {
        return 0 - tab.getPaddingLeft();
    }

    private int center(ViewPagerTab tab) {
        int width = tab.getMeasuredWidth();
        return (getMeasuredWidth() / 2) - (width / 2);
    }

    private int right(ViewPagerTab tab) {
        int width = tab.getMeasuredWidth();
        return (getMeasuredWidth() - width) + tab.getPaddingRight();
    }

    private int rightOutside(ViewPagerTab tab) {
        return getMeasuredWidth() + this.mOutsideOffset;
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        int i;
        int count = getChildCount();
        int currentScrollX = this.mPosition * (this.mPager.getWidth() + this.mPager.getPageMargin());
        Direction dir = Direction.Center;
        float x = 0.0f;
        if (this.mPager.getScrollX() < currentScrollX) {
            dir = Direction.Left;
            x = 1.0f - positionOffset;
        } else if (this.mPager.getScrollX() > currentScrollX) {
            dir = Direction.Right;
            x = positionOffset;
        }
        for (int i2 = 0; i2 < count; i2++) {
            ViewPagerTab tab = (ViewPagerTab) getChildAt(i2);
            float y0 = tab.currentPos;
            if (dir == Direction.Left) {
                i = tab.nextPos;
            } else if (dir == Direction.Right) {
                i = tab.prevPos;
            } else {
                i = tab.currentPos;
            }
            float y1 = i;
            tab.layoutPos = (int) (((y1 * x) - (y0 * x)) + y0);
        }
        requestLayout();
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.mPosition = position;
        calculateNewPositions(false);
        requestLayout();
        if (this.mBa.subExists(String.valueOf(this.mEventName) + "_pagechanged")) {
            this.mBa.raiseEvent(this.mPager, String.valueOf(this.mEventName) + "_pagechanged", Integer.valueOf(position));
        }
    }

    public void setTabPaddingLeft(int padding) {
        this.mTabPaddingLeft = padding;
        applyStyles();
    }

    public void setTabPaddingTop(int padding) {
        this.mTabPaddingTop = padding;
        applyStyles();
    }

    public void setTabPaddingRight(int padding) {
        this.mTabPaddingRight = padding;
        applyStyles();
    }

    public void setTabPaddingBottom(int padding) {
        this.mTabPaddingBottom = padding;
        applyStyles();
    }

    public void setTabPadding(int left, int top, int right, int bottom) {
        this.mTabPaddingLeft = left;
        this.mTabPaddingTop = top;
        this.mTabPaddingRight = right;
        this.mTabPaddingBottom = bottom;
        applyStyles();
    }

    public void setBackgroundColorPressed(int color) {
        this.mBackgroundColorPressed = color;
        applyStyles();
    }

    public void setTextSize(float size) {
        this.mTextSize = size;
        applyStyles();
    }

    public void setTextColor(int color) {
        this.mTextColor = color;
        applyStyles();
    }

    public void setTextColorCenter(int color) {
        this.mTextColorCenter = color;
        applyStyles();
    }

    public void setLineColorCenter(int color) {
        this.mLineColorCenter = color;
        applyStyles();
    }

    public void setLineHeight(int height) {
        this.mLineHeight = height;
        applyStyles();
    }

    public void setOutsideOffset(int offset) {
        this.mOutsideOffset = offset;
        applyStyles();
    }

    public void setUpperCaseTitle(boolean flag) {
        this.mUpperCaseTitle = flag;
        refreshTitles();
    }

    public int getOutsideOffset() {
        return this.mOutsideOffset;
    }

    public int getBackgroundColorPressed() {
        return this.mBackgroundColorPressed;
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public int getTextColorCenter() {
        return this.mTextColorCenter;
    }

    public int getLineColor() {
        return this.mLineColor;
    }

    public int getLineColorCenter() {
        return this.mLineColorCenter;
    }

    public int getLineHeight() {
        return this.mLineHeight;
    }

    public int getTabPaddingLeft() {
        return this.mTabPaddingLeft;
    }

    public int getTabPaddingTop() {
        return this.mTabPaddingTop;
    }

    public int getTabPaddingRight() {
        return this.mTabPaddingRight;
    }

    public int getTabPaddingBottom() {
        return this.mTabPaddingBottom;
    }

    public float getTextSize() {
        return this.mTextSize;
    }

    public boolean getUpperCaseTitle() {
        return this.mUpperCaseTitle;
    }

    private void applyStyles() {
        int count = getChildCount();
        for (int i = 0; i < count; i++) {
            ViewPagerTab tab = (ViewPagerTab) getChildAt(i);
            tab.setPadding(this.mTabPaddingLeft, this.mTabPaddingTop, this.mTabPaddingRight, (this.mLineHeight + this.mTabPaddingBottom) - 4);
            tab.setTextColors(this.mTextColor, this.mTextColorCenter);
            tab.setLineColors(this.mLineColor, this.mLineColorCenter);
            tab.setLineHeight(this.mLineHeight);
            tab.setBackgroundColorPressed(this.mBackgroundColorPressed);
            tab.setTextSize(this.mTextSize);
        }
        measureChildren();
        calculateNewPositions(true);
        requestLayout();
    }

    public void refreshTitles() {
        int count = getChildCount();
        for (int i = 0; i < count; i++) {
            ViewPagerTab tab = (ViewPagerTab) getChildAt(i);
            if (this.mUpperCaseTitle) {
                tab.setText(((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(i).toUpperCase());
            } else {
                tab.setText(((ViewPagerTabProvider) this.mPager.getAdapter()).GetTitle(i));
            }
        }
        measureChildren();
        calculateNewPositions(true);
        requestLayout();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mPosition = savedState.position;
        this.mBackgroundColorPressed = savedState.backgroundColorPressed;
        this.mTextColor = savedState.textColor;
        this.mTextColorCenter = savedState.textColorCenter;
        this.mLineColorCenter = savedState.lineColorCenter;
        this.mLineHeight = savedState.lineHeight;
        this.mTabPaddingLeft = savedState.tabPaddingLeft;
        this.mTabPaddingTop = savedState.tabPaddingTop;
        this.mTabPaddingRight = savedState.tabPaddingRight;
        this.mTabPaddingBottom = savedState.tabPaddingBottom;
        this.mTextSize = savedState.textSize;
        applyStyles();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable superState = super.onSaveInstanceState();
        SavedState savedState = new SavedState(superState);
        savedState.position = this.mPosition;
        savedState.backgroundColorPressed = this.mBackgroundColorPressed;
        savedState.textColor = this.mTextColor;
        savedState.textColorCenter = this.mTextColorCenter;
        savedState.lineColorCenter = this.mLineColorCenter;
        savedState.lineHeight = this.mLineHeight;
        savedState.tabPaddingLeft = this.mTabPaddingLeft;
        savedState.tabPaddingTop = this.mTabPaddingTop;
        savedState.tabPaddingRight = this.mTabPaddingRight;
        savedState.tabPaddingBottom = this.mTabPaddingBottom;
        savedState.textSize = this.mTextSize;
        return savedState;
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: de.amberhome.viewpager.ViewPagerTabs.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        };
        int backgroundColorPressed;
        int lineColorCenter;
        int lineHeight;
        int position;
        int tabPaddingBottom;
        int tabPaddingLeft;
        int tabPaddingRight;
        int tabPaddingTop;
        int textColor;
        int textColorCenter;
        float textSize;

        public SavedState(Parcelable superState) {
            super(superState);
        }

        /* synthetic */ SavedState(Parcel parcel, SavedState savedState) {
            this(parcel);
        }

        private SavedState(Parcel in) {
            super(in);
            this.position = in.readInt();
            this.backgroundColorPressed = in.readInt();
            this.textColor = in.readInt();
            this.textColorCenter = in.readInt();
            this.lineColorCenter = in.readInt();
            this.lineHeight = in.readInt();
            this.tabPaddingLeft = in.readInt();
            this.tabPaddingTop = in.readInt();
            this.tabPaddingRight = in.readInt();
            this.tabPaddingBottom = in.readInt();
            this.textSize = in.readFloat();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeInt(this.position);
            dest.writeInt(this.backgroundColorPressed);
            dest.writeInt(this.textColor);
            dest.writeInt(this.textColorCenter);
            dest.writeInt(this.lineColorCenter);
            dest.writeInt(this.lineHeight);
            dest.writeInt(this.tabPaddingLeft);
            dest.writeInt(this.tabPaddingTop);
            dest.writeInt(this.tabPaddingRight);
            dest.writeInt(this.tabPaddingBottom);
            dest.writeFloat(this.textSize);
        }
    }
}
