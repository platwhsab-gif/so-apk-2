package wir.hitex.recycler;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.LinearSmoothScroller;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.Map;
import com.recyclerviewpager.RecyclerViewPager;
import com.recyclerviewpager.SpacesItemDecoration;

@BA.ActivityObject
@TargetApi(10)
@BA.ShortName("Hitex_RecyclerViewPager")
/* loaded from: classes.dex */
public class Hitex_RecyclerViewPager extends ViewWrapper<RecyclerViewPager> implements Common.DesignerCustomView {
    private String EventName;
    private RecyclerAdapter adapter;

    @BA.Hide
    public BA ba;
    private RecyclerViewPager mRecyclerView;

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String str) {
        _initialize(ba, null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper panelWrapper, LabelWrapper labelWrapper, Map map) {
        CustomViewWrapper.replaceBaseWithView2(panelWrapper, (View) getObject());
    }

    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object obj, String str) {
        this.ba = ba;
        this.EventName = str.toLowerCase(BA.cul);
        this.mRecyclerView = new RecyclerViewPager(ba.context);
        setObject(this.mRecyclerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Listener() {
        if (this.ba.subExists(this.EventName + "_onscrolled")) {
            ((RecyclerViewPager) getObject()).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: wir.hitex.recycler.Hitex_RecyclerViewPager.1
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    super.onScrolled(recyclerView, i, i2);
                    Hitex_RecyclerViewPager.this.ba.raiseEvent(Hitex_RecyclerViewPager.this.getObject(), Hitex_RecyclerViewPager.this.EventName + "_onscrolled", Integer.valueOf(i), Integer.valueOf(i2));
                }
            });
        }
        if (this.ba.subExists(this.EventName + "_onpagechanged")) {
            ((RecyclerViewPager) getObject()).addOnPageChangedListener(new RecyclerViewPager.OnPageChangedListener() { // from class: wir.hitex.recycler.Hitex_RecyclerViewPager.2
                @Override // com.recyclerviewpager.RecyclerViewPager.OnPageChangedListener
                public void OnPageChanged(int i, int i2) {
                    Hitex_RecyclerViewPager.this.ba.raiseEvent(Hitex_RecyclerViewPager.this.getObject(), Hitex_RecyclerViewPager.this.EventName + "_onpagechanged", Integer.valueOf(i), Integer.valueOf(i2));
                }
            });
        }
    }

    public PanelWrapper GetParentByPosition(int i) {
        PanelWrapper panelWrapper = new PanelWrapper();
        if (this.mRecyclerView.findViewHolderForAdapterPosition(i) != null) {
            panelWrapper.setObject((ViewGroup) ((RelativeLayout) this.mRecyclerView.findViewHolderForAdapterPosition(i).itemView).getChildAt(0));
        }
        return panelWrapper;
    }

    public void Show(int i, String str) {
        int i2;
        i2 = 1;
        switch (str.toLowerCase()) {
            case "horizontal":
                i2 = 0;
                break;
            case "vertical":
                break;
            default:
                i2 = 0;
                break;
        }
        this.mRecyclerView.setLayoutManager(new SpeedyLinearLayoutManager(this.ba.context, i2, false));
        this.adapter = new RecyclerAdapter(this.ba, this.EventName, i);
        this.mRecyclerView.setAdapter(this.adapter);
        Listener();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetPadding(int i, int i2, int i3, int i4) {
        ((RecyclerViewPager) getObject()).setPadding(i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTriggerOffset(int i) {
        ((RecyclerViewPager) getObject()).setTriggerOffset(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSinglePageFling(boolean z) {
        ((RecyclerViewPager) getObject()).setSinglePageFling(z);
        ((RecyclerViewPager) getObject()).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setClipToPadding(boolean z) {
        ((RecyclerViewPager) getObject()).setClipToPadding(z);
        ((RecyclerViewPager) getObject()).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void GotoPage(int i, boolean z) {
        if (!z) {
            ((RecyclerViewPager) getObject()).scrollToPosition(i);
        } else {
            ((RecyclerViewPager) getObject()).smoothScrollToPosition(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void AddItemDecoration(int i, int i2) {
        ((RecyclerViewPager) getObject()).addItemDecoration(new SpacesItemDecoration(i, i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setHasFixedSize(boolean z) {
        ((RecyclerViewPager) getObject()).setHasFixedSize(z);
        ((RecyclerViewPager) getObject()).invalidate();
    }

    public void notifyItemRemoved(int i, int i2) {
        this.adapter.notifyItemRemoved(i);
        this.adapter.setUpdateCount(i2);
    }

    public void notifyDataSetChanged() {
        this.adapter.notifyDataSetChanged();
    }

    public void notifyItemInserted(int i, int i2) {
        this.adapter.notifyItemInserted(i);
        this.adapter.setUpdateCount(i2);
    }

    public void notifyItemMoved(int i, int i2) {
        this.adapter.notifyItemMoved(i, i2);
    }

    public void notifyItemAdded(int i) {
        this.adapter.notifyItemInserted(i);
        this.adapter.setUpdateCount(i);
    }

    public void notifyItemChanged(int i) {
        this.adapter.notifyItemChanged(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getCurrentPosition() {
        return ((RecyclerViewPager) getObject()).getCurrentPosition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFlingFactor(float f) {
        ((RecyclerViewPager) getObject()).setFlingFactor(f);
    }

    @BA.ActivityObject
    private class RecyclerAdapter extends RecyclerView.Adapter<ViewHolder> {
        private int Count;
        private String EventName;
        private BA ba;
        ViewHolder viewholder;

        RecyclerAdapter(BA ba, String str, int i) {
            this.Count = i;
            this.ba = ba;
            this.EventName = str.toLowerCase(BA.cul);
        }

        void setUpdateCount(int i) {
            this.Count = i;
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            RelativeLayout relativeLayout;

            public ViewHolder(View view) {
                super(view);
                this.relativeLayout = (RelativeLayout) view;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.v7.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext());
            PanelWrapper panelWrapper = new PanelWrapper();
            panelWrapper.Initialize(this.ba, "");
            relativeLayout.addView((View) panelWrapper.getObject());
            this.ba.raiseEventFromUI(Hitex_RecyclerViewPager.this.getObject(), this.EventName + "_oncreateviewholder", panelWrapper, Integer.valueOf(i));
            return new ViewHolder(relativeLayout);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(final ViewHolder viewHolder, int i) {
            final PanelWrapper panelWrapper = new PanelWrapper();
            panelWrapper.setObject((ViewGroup) viewHolder.relativeLayout.getChildAt(0));
            this.ba.raiseEventFromUI(Hitex_RecyclerViewPager.this.getObject(), this.EventName + "_onbindviewholder", panelWrapper, Integer.valueOf(viewHolder.getAdapterPosition()));
            viewHolder.relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: wir.hitex.recycler.Hitex_RecyclerViewPager.RecyclerAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    RecyclerAdapter.this.ba.raiseEventFromDifferentThread(Hitex_RecyclerViewPager.this.getObject(), null, 0, RecyclerAdapter.this.EventName + "_click", false, new Object[]{panelWrapper, Integer.valueOf(viewHolder.getAdapterPosition())});
                }
            });
            viewHolder.relativeLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: wir.hitex.recycler.Hitex_RecyclerViewPager.RecyclerAdapter.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (RecyclerAdapter.this.ba.subExists(RecyclerAdapter.this.EventName + "_longclick")) {
                        return ((Boolean) RecyclerAdapter.this.ba.raiseEvent(Hitex_RecyclerViewPager.this.getObject(), RecyclerAdapter.this.EventName + "_longclick", panelWrapper, Integer.valueOf(viewHolder.getAdapterPosition()))).booleanValue();
                    }
                    return false;
                }
            });
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        @BA.RaisesSynchronousEvents
        public int getItemViewType(int i) {
            if (!this.ba.subExists(this.EventName + "_getitemviewtype")) {
                return super.getItemViewType(i);
            }
            if (this.ba.raiseEvent2(this, true, this.EventName + "_getitemviewtype", false, Integer.valueOf(i)) != null) {
                return ((Integer) this.ba.raiseEvent2(Hitex_RecyclerViewPager.this.getObject(), true, this.EventName + "_getitemviewtype", false, Integer.valueOf(i))).intValue();
            }
            return 0;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.Count;
        }
    }

    private class SpeedyLinearLayoutManager extends LinearLayoutManager {
        private static final float MILLISECONDS_PER_INCH = 3000.0f;

        public SpeedyLinearLayoutManager(Context context) {
            super(context);
        }

        SpeedyLinearLayoutManager(Context context, int i, boolean z) {
            super(context, i, z);
        }

        public SpeedyLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
        }

        @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext()) { // from class: wir.hitex.recycler.Hitex_RecyclerViewPager.SpeedyLinearLayoutManager.1
                @Override // android.support.v7.widget.LinearSmoothScroller
                public PointF computeScrollVectorForPosition(int i2) {
                    return SpeedyLinearLayoutManager.this.computeScrollVectorForPosition(i2);
                }

                @Override // android.support.v7.widget.LinearSmoothScroller
                protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return SpeedyLinearLayoutManager.MILLISECONDS_PER_INCH / displayMetrics.densityDpi;
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            startSmoothScroll(linearSmoothScroller);
        }
    }

    @BA.Hide
    public void Invalidate2() {
    }

    @BA.Hide
    public void Invalidate3() {
    }

    @BA.Hide
    public void SetLayout() {
    }

    @BA.Hide
    public void SetLayoutAnimated() {
    }

    @BA.Hide
    public void SetColorAnimated() {
    }

    @BA.Hide
    public void SetVisibleAnimated() {
    }

    @BA.Hide
    public void SetBackgroundImage() {
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void setBackground(Drawable drawable) {
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public Drawable getBackground() {
        return null;
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public boolean RequestFocus() {
        return false;
    }
}
