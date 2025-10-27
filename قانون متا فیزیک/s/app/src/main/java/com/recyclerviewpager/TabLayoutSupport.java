package com.recyclerviewpager;

import android.annotation.TargetApi;
import android.support.annotation.NonNull;
import android.support.design.widget.TabLayout;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import com.recyclerviewpager.RecyclerViewPager;
import java.lang.ref.WeakReference;
import java.util.List;
import wir.hitex.recycler.Hitex_TabLayout;

@TargetApi(9)
/* loaded from: classes.dex */
public class TabLayoutSupport {

    public interface ViewPagerTabLayoutAdapter {
        int getItemCount();

        String getPageTitle(int i);
    }

    public static void setupWithViewPager(@NonNull TabLayout tabLayout, @NonNull RecyclerViewPager recyclerViewPager, @NonNull List<Hitex_TabLayout.TextIcons> list) {
        tabLayout.removeAllTabs();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < list.size()) {
                Hitex_TabLayout.TextIcons textIcons = list.get(i2);
                if (textIcons.getText() != null && textIcons.getIcon() != null) {
                    tabLayout.addTab(tabLayout.newTab().setText(textIcons.getText()));
                    tabLayout.getTabAt(i2).setIcon(textIcons.getIcon().getObject());
                } else if (textIcons.getText() != null && textIcons.getIcon() == null) {
                    tabLayout.addTab(tabLayout.newTab().setText(textIcons.getText()));
                } else if (textIcons.getText() == null && textIcons.getIcon() != null) {
                    tabLayout.addTab(tabLayout.newTab().setIcon(textIcons.getIcon().getObject()));
                }
                i = i2 + 1;
            } else {
                TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = new TabLayoutOnPageChangeListener(tabLayout, recyclerViewPager);
                recyclerViewPager.addOnScrollListener(tabLayoutOnPageChangeListener);
                recyclerViewPager.addOnPageChangedListener(tabLayoutOnPageChangeListener);
                tabLayout.setOnTabSelectedListener(new ViewPagerOnTabSelectedListener(recyclerViewPager));
                return;
            }
        }
    }

    public static class ViewPagerOnTabSelectedListener implements TabLayout.OnTabSelectedListener {
        private final RecyclerViewPager mViewPager;

        public ViewPagerOnTabSelectedListener(RecyclerViewPager recyclerViewPager) {
            this.mViewPager = recyclerViewPager;
        }

        @Override // android.support.design.widget.TabLayout.OnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            this.mViewPager.smoothScrollToPosition(tab.getPosition());
        }

        @Override // android.support.design.widget.TabLayout.OnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }

        @Override // android.support.design.widget.TabLayout.OnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }
    }

    public static class TabLayoutOnPageChangeListener extends RecyclerView.OnScrollListener implements RecyclerViewPager.OnPageChangedListener {
        private int mPagerLeftBeforeScroll;
        private int mPositionBeforeScroll;
        private final WeakReference<TabLayout> mTabLayoutRef;
        private final WeakReference<RecyclerViewPager> mViewPagerRef;

        public TabLayoutOnPageChangeListener(TabLayout tabLayout, RecyclerViewPager recyclerViewPager) {
            this.mTabLayoutRef = new WeakReference<>(tabLayout);
            this.mViewPagerRef = new WeakReference<>(recyclerViewPager);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                this.mPositionBeforeScroll = -1;
                this.mPagerLeftBeforeScroll = 0;
            } else if (this.mPositionBeforeScroll < 0) {
                this.mPositionBeforeScroll = ((RecyclerViewPager) recyclerView).getCurrentPosition();
                this.mPagerLeftBeforeScroll = recyclerView.getPaddingLeft();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            TabLayout tabLayout = this.mTabLayoutRef.get();
            RecyclerViewPager recyclerViewPager = (RecyclerViewPager) recyclerView;
            int width = (recyclerView.getWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
            View centerXChild = ViewUtils.getCenterXChild(recyclerViewPager);
            if (centerXChild != null) {
                int childAdapterPosition = recyclerViewPager.getChildAdapterPosition(centerXChild);
                float left = ((((childAdapterPosition - this.mPositionBeforeScroll) * width) + (this.mPagerLeftBeforeScroll - centerXChild.getLeft())) * 1.0f) / width;
                if (tabLayout != null) {
                    if (left < 0.0f) {
                        try {
                            tabLayout.setScrollPosition(this.mPositionBeforeScroll + ((int) Math.floor(left)), left - ((int) Math.floor(left)), false);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } else {
                        tabLayout.setScrollPosition(this.mPositionBeforeScroll + ((int) left), left - ((int) left), false);
                    }
                }
                Log.d("test", "dx:" + left);
            }
        }

        @Override // com.recyclerviewpager.RecyclerViewPager.OnPageChangedListener
        public void OnPageChanged(int i, int i2) {
            if (this.mViewPagerRef.get() != null) {
                if (this.mViewPagerRef.get() instanceof LoopRecyclerViewPager) {
                    i2 = ((LoopRecyclerViewPager) this.mViewPagerRef.get()).transformToActualPosition(i2);
                }
                TabLayout tabLayout = this.mTabLayoutRef.get();
                if (tabLayout != null && tabLayout.getTabAt(i2) != null) {
                    tabLayout.getTabAt(i2).select();
                }
            }
        }
    }
}
