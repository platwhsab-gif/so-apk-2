package com.recyclerviewpager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@TargetApi(12)
/* loaded from: classes.dex */
public abstract class FragmentStatePagerAdapter extends RecyclerView.Adapter<FragmentViewHolder> {
    private static final boolean DEBUG = false;
    private static final String TAG = "FragmentStatePagerAdapter";
    private final FragmentManager mFragmentManager;
    private FragmentTransaction mCurTransaction = null;
    private SparseArray<Fragment.SavedState> mStates = new SparseArray<>();
    private Set<Integer> mIds = new HashSet();
    private IContainerIdGenerator mContainerIdGenerator = new IContainerIdGenerator() { // from class: com.recyclerviewpager.FragmentStatePagerAdapter.1
        private Random mRandom = new Random();

        @Override // com.recyclerviewpager.FragmentStatePagerAdapter.IContainerIdGenerator
        public int genId(Set<Integer> set) {
            return Math.abs(this.mRandom.nextInt());
        }
    };

    public interface IContainerIdGenerator {
        int genId(Set<Integer> set);
    }

    public abstract Fragment getItem(int i, Fragment.SavedState savedState);

    public abstract void onDestroyItem(int i, Fragment fragment);

    public FragmentStatePagerAdapter(FragmentManager fragmentManager) {
        this.mFragmentManager = fragmentManager;
    }

    public void setContainerIdGenerator(@NonNull IContainerIdGenerator iContainerIdGenerator) {
        this.mContainerIdGenerator = iContainerIdGenerator;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(FragmentViewHolder fragmentViewHolder) {
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.beginTransaction();
        }
        int iGenTagId = genTagId(fragmentViewHolder.getAdapterPosition());
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(iGenTagId + "");
        if (fragmentFindFragmentByTag != null) {
            this.mStates.put(iGenTagId, this.mFragmentManager.saveFragmentInstanceState(fragmentFindFragmentByTag));
            this.mCurTransaction.remove(fragmentFindFragmentByTag);
            this.mCurTransaction.commitAllowingStateLoss();
            this.mCurTransaction = null;
            this.mFragmentManager.executePendingTransactions();
        }
        if (fragmentViewHolder.itemView instanceof ViewGroup) {
            ((ViewGroup) fragmentViewHolder.itemView).removeAllViews();
        }
        super.onViewRecycled((FragmentStatePagerAdapter) fragmentViewHolder);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final FragmentViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.rvp_fragment_container, viewGroup, false);
        int iGenId = this.mContainerIdGenerator.genId(this.mIds);
        if (viewGroup.getContext() instanceof Activity) {
            while (true) {
                i2 = iGenId;
                if (((Activity) viewGroup.getContext()).getWindow().getDecorView().findViewById(i2) == null) {
                    break;
                }
                iGenId = this.mContainerIdGenerator.genId(this.mIds);
            }
        } else {
            i2 = iGenId;
        }
        viewInflate.findViewById(R.id.rvp_fragment_container).setId(i2);
        this.mIds.add(Integer.valueOf(i2));
        return new FragmentViewHolder(viewInflate);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final void onBindViewHolder(FragmentViewHolder fragmentViewHolder, int i) {
    }

    protected int genTagId(int i) {
        long itemId = getItemId(i);
        return itemId == -1 ? i + 1 : (int) itemId;
    }

    public class FragmentViewHolder extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
        public FragmentViewHolder(View view) {
            super(view);
            view.addOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (FragmentStatePagerAdapter.this.mCurTransaction == null) {
                FragmentStatePagerAdapter.this.mCurTransaction = FragmentStatePagerAdapter.this.mFragmentManager.beginTransaction();
            }
            int iGenTagId = FragmentStatePagerAdapter.this.genTagId(getLayoutPosition());
            Fragment item = FragmentStatePagerAdapter.this.getItem(getLayoutPosition(), (Fragment.SavedState) FragmentStatePagerAdapter.this.mStates.get(iGenTagId));
            if (item != null) {
                FragmentStatePagerAdapter.this.mCurTransaction.replace(this.itemView.getId(), item, iGenTagId + "");
                FragmentStatePagerAdapter.this.mCurTransaction.commitAllowingStateLoss();
                FragmentStatePagerAdapter.this.mCurTransaction = null;
                FragmentStatePagerAdapter.this.mFragmentManager.executePendingTransactions();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            int iGenTagId = FragmentStatePagerAdapter.this.genTagId(getLayoutPosition());
            Fragment fragmentFindFragmentByTag = FragmentStatePagerAdapter.this.mFragmentManager.findFragmentByTag(iGenTagId + "");
            if (fragmentFindFragmentByTag != null) {
                if (FragmentStatePagerAdapter.this.mCurTransaction == null) {
                    FragmentStatePagerAdapter.this.mCurTransaction = FragmentStatePagerAdapter.this.mFragmentManager.beginTransaction();
                }
                FragmentStatePagerAdapter.this.mStates.put(iGenTagId, FragmentStatePagerAdapter.this.mFragmentManager.saveFragmentInstanceState(fragmentFindFragmentByTag));
                FragmentStatePagerAdapter.this.mCurTransaction.remove(fragmentFindFragmentByTag);
                FragmentStatePagerAdapter.this.mCurTransaction.commitAllowingStateLoss();
                FragmentStatePagerAdapter.this.mCurTransaction = null;
                FragmentStatePagerAdapter.this.mFragmentManager.executePendingTransactions();
                FragmentStatePagerAdapter.this.onDestroyItem(getLayoutPosition(), fragmentFindFragmentByTag);
            }
        }
    }
}
