package de.amberhome.viewpager;

import android.app.Activity;
import android.os.Parcelable;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.collections.List;

@BA.ActivityObject
@BA.ShortName("AHPageContainer")
/* loaded from: classes.dex */
public class PageContainerAdapter extends PagerAdapter implements ViewPagerTabProvider {
    protected boolean isInitialized;
    protected transient BA mBa;
    protected transient Activity mContext;
    protected String mEventName;
    protected List pages = new List();
    protected List titles = new List();

    @BA.Hide
    public int POSITION_NONE = -2;

    @BA.Hide
    public int POSITION_UNCHANGED = -1;

    public PageContainerAdapter() {
        this.isInitialized = false;
        this.isInitialized = false;
    }

    public void Initialize(BA ba) {
        this.mContext = ba.activity;
        this.mBa = ba;
        this.pages.Initialize();
        this.titles.Initialize();
        this.isInitialized = true;
    }

    public void Initialize2(BA ba, List Pages, List Titles) {
        this.mContext = ba.activity;
        this.mBa = ba;
        this.pages = Pages;
        this.titles = Titles;
    }

    public boolean getIsInitialized() {
        return this.isInitialized;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.pages.getSize();
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public Object instantiateItem(ViewGroup container, int position) {
        View v = (View) this.pages.Get(position);
        ViewPager.LayoutParams lp = new ViewPager.LayoutParams();
        lp.width = container.getLayoutParams().width;
        lp.height = container.getLayoutParams().height;
        ((ViewPager) container).addView(v, 0, lp);
        v.setLayoutParams(lp);
        if (this.mBa.subExists(String.valueOf(this.mEventName) + "_pagecreated")) {
            this.mBa.raiseEvent(container, String.valueOf(this.mEventName) + "_pagecreated", Integer.valueOf(position), v);
        }
        return v;
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public void destroyItem(ViewGroup container, int position, Object view) {
        ((ViewPager) container).removeView((View) view);
        if (this.mBa.subExists(String.valueOf(this.mEventName) + "_pagedestroyed")) {
            this.mBa.raiseEvent(container, String.valueOf(this.mEventName) + "_pagedestroyed", Integer.valueOf(position), view);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public boolean isViewFromObject(View view, Object object) {
        return view == ((View) object);
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public void finishUpdate(View container) {
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public void restoreState(Parcelable state, ClassLoader loader) {
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public Parcelable saveState() {
        return null;
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public void startUpdate(View container) {
    }

    @Override // de.amberhome.viewpager.ViewPagerTabProvider
    public String GetTitle(int Position) {
        return (String) this.titles.Get(Position);
    }

    public void SetTitle(String Title, int Position) {
        this.titles.Set(Position, Title);
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public CharSequence getPageTitle(int position) {
        return super.getPageTitle(position);
    }

    public void AddPage(View View, String Title) {
        this.pages.Add(View);
        this.titles.Add(Title);
        notifyDataSetChanged();
    }

    public void AddPageAt(View View, String Title, int Position) {
        this.pages.InsertAt(Position, View);
        this.titles.InsertAt(Position, Title);
        notifyDataSetChanged();
    }

    public void DeletePage(int Position) {
        this.pages.RemoveAt(Position);
        this.titles.RemoveAt(Position);
        notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public int getItemPosition(Object object) {
        return this.POSITION_NONE;
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    @BA.Hide
    public void setPrimaryItem(ViewGroup container, int position, Object object) {
        super.setPrimaryItem(container, position, object);
    }

    public Object GetPageObject(int Position) {
        return this.pages.Get(Position);
    }

    public void SetContent(List Pages, List Titles) {
        this.pages = Pages;
        this.titles = Titles;
        notifyDataSetChanged();
    }

    public List getPages() {
        return this.pages;
    }

    public List getTitles() {
        return this.titles;
    }
}
