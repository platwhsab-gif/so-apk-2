package layout.b4a.view;

import android.annotation.TargetApi;
import android.support.annotation.NonNull;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.PanelWrapper;
import com.cjj.CircleProgressBar;
import com.futuremind.recyclerviewfastscroll.SectionTitleProvider;
import com.lb.recyclerview_fast_scroller.RecyclerViewFastScroller;
import com.simplecityapps.recyclerview_fastscroll.views.FastScrollRecyclerView;
import wir.hitex.recycler.Hitex_LayoutView;

@TargetApi(7)
@BA.ActivityObject
/* loaded from: classes.dex */
public class RecyclerCardAdapter extends RecyclerView.Adapter<ViewHolder> implements SectionTitleProvider, RecyclerViewFastScroller.BubbleTextGetter, FastScrollRecyclerView.SectionedAdapter {
    public static int BackgroundColor;
    public static float CardElevation;
    public static float MaxElevation;
    public static boolean PreventCornerOverlap;
    public static float Radius;
    public static boolean UseCompatPadding;
    public static int bottom;
    public static int left;
    public static int right;
    public static int top;
    private int Count;
    private String EventName;
    private int Height;
    private Hitex_LayoutView LV;
    private int Width;
    private BA ba;

    public RecyclerCardAdapter(Hitex_LayoutView hitex_LayoutView, BA ba, String str, int i, int i2, int i3) {
        this.Count = i;
        this.ba = ba;
        this.EventName = str.toLowerCase(BA.cul);
        this.Width = i2;
        this.Height = i3;
        this.LV = hitex_LayoutView;
        if (Radius == 0.0f) {
            Radius = Common.DipToCurrent(10);
        }
        if (CardElevation == 0.0f) {
            CardElevation = Common.DipToCurrent(4);
        }
        if (MaxElevation == 0.0f) {
            MaxElevation = Common.DipToCurrent(8);
        }
        if (BackgroundColor == 0) {
            BackgroundColor = CircleProgressBar.DEFAULT_CIRCLE_BG_LIGHT;
        }
        if (left == 0 && top == 0 && right == 0 && bottom == 0) {
            left = Common.DipToCurrent(10);
            top = Common.DipToCurrent(5);
            right = Common.DipToCurrent(5);
            bottom = Common.DipToCurrent(5);
        }
    }

    public void setUpdateCount(int i) {
        this.Count = i;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;

        public ViewHolder(View view) {
            super(view);
            this.cardView = (CardView) view;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        CardView cardView = new CardView(viewGroup.getContext());
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.Initialize(this.ba, "");
        cardView.addView((View) panelWrapper.getObject());
        this.ba.raiseEventFromUI(this.LV, this.EventName + "_oncreateviewholder", panelWrapper, Integer.valueOf(i));
        return new ViewHolder(cardView);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(final ViewHolder viewHolder, int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Width, this.Height);
        layoutParams.setMargins(left, top, right, bottom);
        viewHolder.cardView.setLayoutParams(layoutParams);
        viewHolder.cardView.setCardBackgroundColor(BackgroundColor);
        viewHolder.cardView.setRadius(Radius);
        viewHolder.cardView.setCardElevation(CardElevation);
        viewHolder.cardView.setMaxCardElevation(MaxElevation);
        viewHolder.cardView.setUseCompatPadding(UseCompatPadding);
        viewHolder.cardView.setPreventCornerOverlap(PreventCornerOverlap);
        final PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) viewHolder.cardView.getChildAt(0));
        this.ba.raiseEventFromUI(this.LV, this.EventName + "_onbindviewholder", panelWrapper, Integer.valueOf(viewHolder.getAdapterPosition()));
        viewHolder.cardView.setOnClickListener(new View.OnClickListener() { // from class: layout.b4a.view.RecyclerCardAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecyclerCardAdapter.this.ba.raiseEvent2(RecyclerCardAdapter.this.LV, true, RecyclerCardAdapter.this.EventName + "_itemclick", false, panelWrapper, Integer.valueOf(viewHolder.getAdapterPosition()));
            }
        });
        viewHolder.cardView.setOnLongClickListener(new View.OnLongClickListener() { // from class: layout.b4a.view.RecyclerCardAdapter.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (RecyclerCardAdapter.this.ba.subExists(RecyclerCardAdapter.this.EventName + "_itemlongclick")) {
                    return ((Boolean) RecyclerCardAdapter.this.ba.raiseEvent(RecyclerCardAdapter.this.LV, RecyclerCardAdapter.this.EventName + "_itemlongclick", panelWrapper, Integer.valueOf(viewHolder.getAdapterPosition()))).booleanValue();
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
        if (this.ba.raiseEvent2(this.LV, true, this.EventName + "_getitemviewtype", false, Integer.valueOf(i)) != null) {
            return ((Integer) this.ba.raiseEvent2(this.LV, true, this.EventName + "_getitemviewtype", false, Integer.valueOf(i))).intValue();
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.Count;
    }

    @Override // com.futuremind.recyclerviewfastscroll.SectionTitleProvider
    public String getSectionTitle(int i) {
        return (String) this.ba.raiseEvent2(this.LV, true, this.EventName + "_getfastscrollsectiontitle", false, Integer.valueOf(i));
    }

    @Override // com.lb.recyclerview_fast_scroller.RecyclerViewFastScroller.BubbleTextGetter
    public String getTextToShowInBubble(int i) {
        return (String) this.ba.raiseEvent2(this.LV, true, this.EventName + "_getfastscrollsectiontitle", false, Integer.valueOf(i));
    }

    @Override // com.simplecityapps.recyclerview_fastscroll.views.FastScrollRecyclerView.SectionedAdapter
    @NonNull
    public String getSectionName(int i) {
        return (String) this.ba.raiseEvent2(this.LV, true, this.EventName + "_getfastscrollsectiontitle", false, Integer.valueOf(i));
    }
}
