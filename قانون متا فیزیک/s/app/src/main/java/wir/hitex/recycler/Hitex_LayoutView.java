package wir.hitex.recycler;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.CardView;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import com.balysv.materialripple.MaterialRippleLayout;
import com.cjj.CircleProgressBar;
import com.cjj.MaterialRefreshLayout;
import com.futuremind.recyclerviewfastscroll.FastScroller;
import com.lb.recyclerview_fast_scroller.RecyclerViewFastScroller;
import com.recyclerview.header.RecyclerViewHeader;
import com.simplecityapps.recyclerview_fastscroll.views.FastScrollRecyclerView;
import info.androidhive.recyclerview.adapters.AlphaInAnimationAdapter;
import info.androidhive.recyclerview.adapters.AnimationAdapter;
import info.androidhive.recyclerview.adapters.ScaleInAnimationAdapter;
import info.androidhive.recyclerview.adapters.SlideInBottomAnimationAdapter;
import info.androidhive.recyclerview.adapters.SlideInLeftAnimationAdapter;
import info.androidhive.recyclerview.adapters.SlideInRightAnimationAdapter;
import ir.CardView.Hitex_CardInLayoutView;
import ir.FastScroll.Hitex_FastScroll;
import ir.ItemAnimator.Hi_ItemAnimator;
import ir.ItemDecoration.Hi_ItemDecoration;
import ir.Ripple.Hitex_Ripple;
import ir.Type.Hitex_TypeRequest;
import ir.Type2.Hitex_ShowRequest;
import layout.b4a.view.R;
import layout.b4a.view.RecyclerAdapter;
import layout.b4a.view.RecyclerCardAdapter;

@BA.ActivityObject
@BA.DesignerName("Hitex_LayoutView")
@TargetApi(11)
@BA.ShortName("Hitex_LayoutView")
/* loaded from: classes.dex */
public class Hitex_LayoutView extends ViewWrapper<RelativeLayout> implements Common.DesignerCustomView {
    static final /* synthetic */ boolean $assertionsDisabled;

    @BA.Hide
    public static int Animation_Duration;

    @BA.Hide
    public static boolean Animation_FirstOnly;

    @BA.Hide
    public static int Animation_Type;

    @BA.Hide
    public static int AutoHideDelay;

    @BA.Hide
    public static int BubbleColor;

    @BA.Hide
    public static boolean Builded;

    @BA.Hide
    public static int FASTSCROLLTYPE;

    @BA.Hide
    public static int HEIGHT;

    @BA.Hide
    public static int HandleColor;

    @BA.Hide
    public static boolean Header;

    @BA.Hide
    public static boolean RTL;

    @BA.Hide
    public static String RecyclerType;

    @BA.Hide
    public static boolean RefreshLayout;

    @BA.Hide
    public static int Show_Count;

    @BA.Hide
    public static int SpanCounts;

    @BA.Hide
    public static int TextColor;

    @BA.Hide
    public static int TrackColor;

    @BA.Hide
    public static boolean Vertical;

    @BA.Hide
    public static int WIDTH;
    private boolean DesignerFastScrollEnabled;
    private String EventName;
    public int SCROLL_STATE_DRAGGING;
    public int SCROLL_STATE_IDLE;
    public int SCROLL_STATE_SETTLING;

    @BA.Hide
    public BA ba;
    private RecyclerAdapter ca;
    private RecyclerCardAdapter cardAdapter;
    private FastScroller fastScroller;
    private RecyclerViewFastScroller fastScroller2;
    private FastScrollRecyclerView fastrecyclerView;
    private RecyclerViewHeader recyclerHeader;

    @BA.Hide
    public RecyclerView recyclerView;
    private MaterialRefreshLayout refreshlayout;
    private RelativeLayout relative;
    private boolean useCardView;
    private PanelWrapper Panel = new PanelWrapper();
    private boolean IsFirstTime = true;
    private float TextSize = 40.0f;
    public int MATCH_PARENT = -1;
    public int WRAP_CONTENT = -2;

    static {
        $assertionsDisabled = !Hitex_LayoutView.class.desiredAssertionStatus();
        Vertical = true;
        BubbleColor = -14580517;
        HandleColor = -9365329;
        TextColor = CircleProgressBar.DEFAULT_CIRCLE_BG_LIGHT;
        AutoHideDelay = 1000;
        Animation_Type = 0;
        Animation_Duration = 500;
    }

    public Hitex_TypeRequest Initializer(BA ba, String str) {
        RTL = false;
        Vertical = true;
        RecyclerType = "listview";
        FASTSCROLLTYPE = 1;
        Header = false;
        Builded = false;
        _initialize(ba, null, str);
        return new Hitex_TypeRequest(this);
    }

    @BA.Hide
    public void Initialize() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:4:0x005a  */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void DesignerCreateView(anywheresoftware.b4a.objects.PanelWrapper r7, anywheresoftware.b4a.objects.LabelWrapper r8, anywheresoftware.b4a.objects.collections.Map r9) {
        /*
            r6 = this;
            r3 = 2
            r2 = 1
            java.lang.String r0 = "Refresh"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            wir.hitex.recycler.Hitex_LayoutView.RefreshLayout = r0
            java.lang.String r0 = "RecyclerType"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.util.Locale r1 = anywheresoftware.b4a.BA.cul
            java.lang.String r0 = r0.toLowerCase(r1)
            wir.hitex.recycler.Hitex_LayoutView.RecyclerType = r0
            java.lang.String r0 = "Orientation"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.util.Locale r1 = anywheresoftware.b4a.BA.cul
            java.lang.String r4 = r0.toLowerCase(r1)
            java.lang.String r0 = "Header"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            wir.hitex.recycler.Hitex_LayoutView.Header = r0
            java.lang.String r0 = "SpanCount"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            wir.hitex.recycler.Hitex_LayoutView.SpanCounts = r0
            java.lang.String r0 = "FastScrollerType"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1 = -1
            int r5 = r0.hashCode()
            switch(r5) {
                case -540617713: goto Lc9;
                case -540617712: goto Ld3;
                case -540617711: goto Lde;
                default: goto L5a;
            }
        L5a:
            r0 = r1
        L5b:
            switch(r0) {
                case 0: goto Le9;
                case 1: goto Led;
                case 2: goto Lf1;
                default: goto L5e;
            }
        L5e:
            wir.hitex.recycler.Hitex_LayoutView.Builded = r2
            java.lang.String r0 = "FastScrollEnabled"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6.DesignerFastScrollEnabled = r0
            java.lang.String r0 = "FastScrollBubbleColor"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            wir.hitex.recycler.Hitex_LayoutView.BubbleColor = r0
            java.lang.String r0 = "FastScrollBubbleHandlerColor"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            wir.hitex.recycler.Hitex_LayoutView.HandleColor = r0
            java.lang.String r0 = "FastScrollBubbleTextColor"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            wir.hitex.recycler.Hitex_LayoutView.TextColor = r0
            java.lang.String r0 = "FastScrollBubbleTextSize"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r6.TextSize = r0
            java.lang.String r0 = "RTL"
            java.lang.Object r0 = r9.Get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            wir.hitex.recycler.Hitex_LayoutView.RTL = r0
            java.lang.String r0 = "vertical"
            boolean r0 = r4.equals(r0)
            wir.hitex.recycler.Hitex_LayoutView.Vertical = r0
            r6.InnerInitialize()
            java.lang.Object r0 = r6.getObject()
            android.view.View r0 = (android.view.View) r0
            anywheresoftware.b4a.objects.CustomViewWrapper.replaceBaseWithView2(r7, r0)
            return
        Lc9:
            java.lang.String r5 = "Fast Scroller 1"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L5a
            r0 = 0
            goto L5b
        Ld3:
            java.lang.String r5 = "Fast Scroller 2"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L5a
            r0 = r2
            goto L5b
        Lde:
            java.lang.String r5 = "Fast Scroller 3"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L5a
            r0 = r3
            goto L5b
        Le9:
            wir.hitex.recycler.Hitex_LayoutView.FASTSCROLLTYPE = r2
            goto L5e
        Led:
            wir.hitex.recycler.Hitex_LayoutView.FASTSCROLLTYPE = r3
            goto L5e
        Lf1:
            r0 = 3
            wir.hitex.recycler.Hitex_LayoutView.FASTSCROLLTYPE = r0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: wir.hitex.recycler.Hitex_LayoutView.DesignerCreateView(anywheresoftware.b4a.objects.PanelWrapper, anywheresoftware.b4a.objects.LabelWrapper, anywheresoftware.b4a.objects.collections.Map):void");
    }

    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object obj, String str) {
        this.ba = ba;
        this.EventName = str.toLowerCase(BA.cul);
        this.relative = new RelativeLayout(ba.context);
        setObject(this.relative);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BA.Hide
    public void InnerInitialize() {
        int i;
        int i2;
        boolean z = false;
        switch (FASTSCROLLTYPE) {
            case 1:
                i = R.layout.refreshlayout_and_recycler;
                i2 = R.layout.recyclerandfastscroll1;
                break;
            case 2:
                i = R.layout.refreshlayout_and_recycler2;
                i2 = R.layout.recyclerandfastscroll2;
                break;
            case 3:
                i = R.layout.refreshlayout_and_recycler_newfast1;
                i2 = R.layout.recyclerandfastscroll_newfast1;
                break;
            default:
                i2 = 0;
                i = 0;
                break;
        }
        if (RefreshLayout) {
            this.relative = (RelativeLayout) LayoutInflater.from(this.ba.context).inflate(i, (ViewGroup) null);
            this.refreshlayout = (MaterialRefreshLayout) this.relative.findViewById(R.id.refresh);
        } else {
            this.relative = (RelativeLayout) LayoutInflater.from(this.ba.context).inflate(i2, (ViewGroup) null);
        }
        switch (FASTSCROLLTYPE) {
            case 1:
                this.recyclerView = (RecyclerView) this.relative.findViewById(R.id.recyclerview);
                this.fastScroller = (FastScroller) this.relative.findViewById(R.id.fastscroll);
                break;
            case 2:
                this.recyclerView = (RecyclerView) this.relative.findViewById(R.id.recyclerview);
                this.fastScroller2 = (RecyclerViewFastScroller) this.relative.findViewById(R.id.fastscroller);
                break;
            case 3:
                this.fastrecyclerView = (FastScrollRecyclerView) this.relative.findViewById(R.id.recyclerview);
                break;
        }
        this.recyclerHeader = (RecyclerViewHeader) this.relative.findViewById(R.id.recyclerHeader);
        this.recyclerHeader.setVisibility(Header);
        this.Panel.Initialize(this.ba, "");
        this.recyclerHeader.addView((View) this.Panel.getObject());
        getRecyclerView().setHasFixedSize(true);
        setObject(this.relative);
        int i3 = Vertical ? 1 : 0;
        if (RecyclerType.equals("gridview")) {
            if (RTL) {
                getRecyclerView().setLayoutManager(new RtlGridLayoutManager(this.ba.context, SpanCounts, i3, z));
            } else {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(this.ba.context, SpanCounts);
                gridLayoutManager.setOrientation(i3);
                getRecyclerView().setLayoutManager(gridLayoutManager);
            }
        } else if (RecyclerType.equals("listview")) {
            if (RTL) {
                RTLLinerLayoutManager rTLLinerLayoutManager = new RTLLinerLayoutManager(this.ba.context);
                rTLLinerLayoutManager.setOrientation(i3);
                getRecyclerView().setLayoutManager(rTLLinerLayoutManager);
            } else {
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.ba.context);
                linearLayoutManager.setOrientation(i3);
                getRecyclerView().setLayoutManager(linearLayoutManager);
            }
        }
        if (this.ba.subExists(this.EventName + "_onscrollstatechanged")) {
            getRecyclerView().addOnScrollListener(new CustomScrollListener());
        }
        this.SCROLL_STATE_IDLE = 0;
        this.SCROLL_STATE_DRAGGING = 1;
        this.SCROLL_STATE_SETTLING = 2;
        if (this.ba.subExists(this.EventName + "_onscrolllistener")) {
            addOnScrollListener();
        }
    }

    public Hi_ItemDecoration Divider() {
        return new Hi_ItemDecoration(this.ba.context, getRecyclerView(), getOrientation());
    }

    public int getItemCount() {
        return getAdapter().getItemCount();
    }

    public String DetectScrollDirection(int i, int i2) {
        if (i > 0) {
            return "Scrolled Right";
        }
        if (i < 0) {
            return "Scrolled Left";
        }
        if (i == 0) {
            return "No Horizontal Scrolled";
        }
        if (i2 > 0) {
            return "Scrolled Downwards";
        }
        if (i2 < 0) {
            return "Scrolled Upwards";
        }
        if (i2 == 0) {
            return "No Vertical Scrolled";
        }
        return null;
    }

    public PanelWrapper GetParentByPosition(int i) {
        PanelWrapper panelWrapper = new PanelWrapper();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = getRecyclerView().findViewHolderForAdapterPosition(i);
        if (this.useCardView) {
            panelWrapper.setObject((ViewGroup) ((CardView) viewHolderFindViewHolderForAdapterPosition.itemView).getChildAt(0));
        } else {
            panelWrapper.setObject((ViewGroup) ((FrameLayout) ((MaterialRippleLayout) viewHolderFindViewHolderForAdapterPosition.itemView).getChildAt(0)).getChildAt(0));
        }
        return panelWrapper;
    }

    public int getGetFirstVisibleItemPosition() {
        return RecyclerType.equals("listview") ? ((LinearLayoutManager) getRecyclerView().getLayoutManager()).findFirstVisibleItemPosition() : ((GridLayoutManager) getRecyclerView().getLayoutManager()).findFirstVisibleItemPosition();
    }

    public int getGetFirstCompletelyVisibleItemPosition() {
        return RecyclerType.equals("listview") ? ((LinearLayoutManager) getRecyclerView().getLayoutManager()).findFirstCompletelyVisibleItemPosition() : ((GridLayoutManager) getRecyclerView().getLayoutManager()).findFirstCompletelyVisibleItemPosition();
    }

    public int getGetLastVisibleItemPosition() {
        return RecyclerType.equals("listview") ? ((LinearLayoutManager) getRecyclerView().getLayoutManager()).findLastVisibleItemPosition() : ((GridLayoutManager) getRecyclerView().getLayoutManager()).findLastVisibleItemPosition();
    }

    public int getGetLastCompletelyVisibleItemPosition() {
        return RecyclerType.equals("listview") ? ((LinearLayoutManager) getRecyclerView().getLayoutManager()).findLastCompletelyVisibleItemPosition() : ((GridLayoutManager) getRecyclerView().getLayoutManager()).findLastCompletelyVisibleItemPosition();
    }

    public Hitex_ShowRequest Show(int i) {
        Show_Count = i;
        return new Hitex_ShowRequest(this);
    }

    @BA.Hide
    public void Shower() {
        if (!Builded) {
            BA.LogInfo("ERROR : ");
            BA.LogError("Dont forget to call 'Build' in Initializer");
        }
        if (WIDTH == 0 && HEIGHT == 0) {
            if (RecyclerType.equals("listview")) {
                WIDTH = this.MATCH_PARENT;
            } else {
                WIDTH = this.WRAP_CONTENT;
            }
            HEIGHT = this.WRAP_CONTENT;
        }
        if (this.useCardView) {
            this.cardAdapter = new RecyclerCardAdapter(this, this.ba, this.EventName, Show_Count, WIDTH, HEIGHT);
        } else {
            this.ca = new RecyclerAdapter(this, this.ba, this.EventName, Show_Count, WIDTH, HEIGHT);
        }
        AnimationAdapter animationAdapter = getAnimationAdapter(Animation_Type);
        if (Animation_Type != 0) {
            if (!$assertionsDisabled && animationAdapter == null) {
                throw new AssertionError();
            }
            animationAdapter.setDuration(Animation_Duration);
            animationAdapter.setFirstOnly(Animation_FirstOnly);
            getRecyclerView().setAdapter(animationAdapter);
        } else {
            getRecyclerView().setAdapter(getAdapter());
        }
        if (Header) {
            this.recyclerHeader.attachTo(getRecyclerView());
        }
        if (this.DesignerFastScrollEnabled) {
            FastScroller();
        }
        try {
            FastScrollerColors(BubbleColor, HandleColor, TextColor, this.TextSize, TrackColor, AutoHideDelay);
        } catch (Exception e) {
        }
    }

    private AnimationAdapter getAnimationAdapter(int i) {
        switch (i) {
            case 1:
                return new AlphaInAnimationAdapter(getAdapter());
            case 2:
                return new SlideInBottomAnimationAdapter(getAdapter());
            case 3:
                return new SlideInLeftAnimationAdapter(getAdapter());
            case 4:
                return new ScaleInAnimationAdapter(getAdapter());
            case 5:
                return new SlideInRightAnimationAdapter(getAdapter());
            default:
                return null;
        }
    }

    @BA.Hide
    public void FastScrollerColors(int i, int i2, int i3, float f, int i4, int i5) {
        switch (FASTSCROLLTYPE) {
            case 1:
                try {
                    this.fastScroller.setBubbleColor(i);
                    this.fastScroller.setHandleColor(i2);
                    this.fastScroller.setBubbleTextColor(i3);
                    this.fastScroller.setBubbleTextSize(f);
                    break;
                } catch (Exception e) {
                    BA.LogError(e.getMessage());
                    return;
                }
            case 2:
                try {
                    this.fastScroller2.setBubbleColor(i);
                    this.fastScroller2.setBubbleTextColor(i3);
                    this.fastScroller2.setBubbleTextSize(f);
                    break;
                } catch (Exception e2) {
                    BA.LogError(e2.getMessage());
                    return;
                }
            case 3:
                try {
                    this.fastrecyclerView.setPopupTextColor(i3);
                    this.fastrecyclerView.setThumbColor(i2);
                    this.fastrecyclerView.setPopupBgColor(i);
                    if (i4 != 0) {
                        this.fastrecyclerView.setTrackColor(i4);
                    }
                    this.fastrecyclerView.setAutoHideDelay(i5);
                    this.fastrecyclerView.setPopupTextSize(Math.round(f) * 3);
                    break;
                } catch (Exception e3) {
                    BA.LogError(e3.getMessage());
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BA.Hide
    public void FastScrollPadding(int i, int i2, int i3, int i4) {
        switch (FASTSCROLLTYPE) {
            case 1:
                this.fastScroller.setPadding(i, i2, i3, i4);
                this.fastScroller.invalidate();
                break;
            case 2:
                this.fastScroller2.setPadding(i, i2, i3, i4);
                this.fastScroller2.invalidate();
                break;
        }
        ((RelativeLayout) getObject()).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BA.Hide
    public void FastScrollMargins(int i, int i2, int i3, int i4) {
        switch (FASTSCROLLTYPE) {
            case 1:
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.fastScroller.getLayoutParams();
                layoutParams.setMargins(i, i2, i3, i4);
                this.fastScroller.setLayoutParams(layoutParams);
                this.fastScroller.invalidate();
                break;
            case 2:
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.fastScroller2.getLayoutParams();
                layoutParams2.setMargins(i, i2, i3, i4);
                this.fastScroller2.setLayoutParams(layoutParams2);
                this.fastScroller2.invalidate();
                break;
        }
        ((RelativeLayout) getObject()).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Hitex_FastScroll FastScroller() {
        if (this.IsFirstTime) {
            switch (FASTSCROLLTYPE) {
                case 1:
                    this.fastScroller.setOrientation(Vertical);
                    if (Vertical) {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.fastScroller.getLayoutParams();
                        layoutParams.width = this.WRAP_CONTENT;
                        layoutParams.height = this.MATCH_PARENT;
                        layoutParams.addRule(11);
                        this.fastScroller.setLayoutParams(layoutParams);
                    } else {
                        FastScrollMargins(0, (int) (getWidth() / 0.9d), 0, 0);
                    }
                    this.fastScroller.setRecyclerView(this.recyclerView);
                    if (RefreshLayout) {
                        this.fastScroller.setPadding((int) (getWidth() / 1.36d), 0, 0, 0);
                        ((RelativeLayout) getObject()).invalidate();
                        break;
                    }
                    break;
                case 2:
                    this.fastScroller2.setRecyclerView(this.recyclerView);
                    this.fastScroller2.setViewsToUse(R.layout.recycler_view_fast_scroller, R.id.fastscroller_bubble, R.id.fastscroller_handle);
                    break;
            }
            this.IsFirstTime = false;
        }
        switch (FASTSCROLLTYPE) {
            case 1:
                this.fastScroller.SetVisible(true);
                break;
            case 2:
                this.fastScroller2.setVisibility(0);
                break;
        }
        try {
            FastScrollerColors(BubbleColor, HandleColor, TextColor, this.TextSize, TrackColor, AutoHideDelay);
        } catch (Exception e) {
            BA.LogInfo(e.getMessage());
        }
        return new Hitex_FastScroll(this);
    }

    public Hitex_CardInLayoutView CardView() {
        this.useCardView = true;
        return new Hitex_CardInLayoutView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PanelWrapper getHeaderPanel() {
        if (this.recyclerHeader.getChildCount() == 0) {
            this.Panel = new PanelWrapper();
            this.Panel.Initialize(this.ba, "");
            this.recyclerHeader.addView((View) this.Panel.getObject());
        }
        this.recyclerHeader.getLayoutParams().height = this.Panel.getHeight();
        this.Panel.Invalidate();
        return this.Panel;
    }

    public void HeaderRemoveView() {
        this.recyclerHeader.removeAllViews();
        this.recyclerHeader.invalidate();
    }

    public void notifyItemInserted(int i, int i2) {
        getAdapter().notifyItemInserted(i);
        UpdateCount(i2);
    }

    private void UpdateCount(int i) {
        if (!this.useCardView) {
            this.ca.setUpdateCount(i);
        } else {
            this.cardAdapter.setUpdateCount(i);
        }
    }

    public void notifyItemAdded(int i) {
        getAdapter().notifyItemInserted(i);
        UpdateCount(i);
    }

    public void notifyItemMoved(int i, int i2) {
        getAdapter().notifyItemMoved(i, i2);
    }

    public void notifyItemChanged(int i) {
        getAdapter().notifyItemChanged(i);
    }

    public void notifyItemRemoved(int i, int i2) {
        getAdapter().notifyItemRemoved(i);
        UpdateCount(i2);
    }

    public void notifyDataSetChanged(int i) {
        getAdapter().notifyDataSetChanged();
        UpdateCount(i);
    }

    public Hi_ItemAnimator ItemAnimator() {
        return new Hi_ItemAnimator(getRecyclerView());
    }

    public void SetDescendantFocusability(String str) {
        switch (str) {
            case "AFTER":
                getRecyclerView().setDescendantFocusability(262144);
                break;
            case "BEFORE":
                getRecyclerView().setDescendantFocusability(131072);
                break;
            case "BLOCK":
                getRecyclerView().setDescendantFocusability(393216);
                break;
        }
    }

    public void ScrollToPosition(int i) {
        getRecyclerView().scrollToPosition(i);
    }

    public void ScrollTo(int i, int i2) {
        getRecyclerView().scrollTo(i, i2);
    }

    public void ScrollBy(int i, int i2) {
        getRecyclerView().scrollBy(i, i2);
    }

    public void SmoothScrollToPosition(int i) {
        getRecyclerView().smoothScrollToPosition(i);
    }

    public void LayoutFrozen(boolean z) {
        getRecyclerView().setLayoutFrozen(z);
    }

    public void StopScroll() {
        getRecyclerView().stopScroll();
    }

    @BA.Hide
    public MaterialRefreshLayout getRefParent() {
        return this.refreshlayout;
    }

    private void addOnScrollListener() {
        getRecyclerView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: wir.hitex.recycler.Hitex_LayoutView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Hitex_LayoutView.this.ba.raiseEvent(Hitex_LayoutView.this.getObject(), Hitex_LayoutView.this.EventName + "_onscrolllistener", Integer.valueOf(i), Integer.valueOf(i2));
            }
        });
    }

    private class CustomScrollListener extends RecyclerView.OnScrollListener {
        CustomScrollListener() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            Hitex_LayoutView.this.ba.raiseEvent(Hitex_LayoutView.this.getObject(), Hitex_LayoutView.this.EventName + "_onscrollstatechanged", Integer.valueOf(i));
        }
    }

    public Hitex_Ripple Ripple() {
        return new Hitex_Ripple();
    }

    public void setMotionEventSplitting(boolean z) {
        getRecyclerView().setMotionEventSplittingEnabled(z);
    }

    public RecyclerView getRecyclerView() {
        return FASTSCROLLTYPE != 3 ? this.recyclerView : this.fastrecyclerView;
    }

    public RecyclerView.Adapter getAdapter() {
        return this.useCardView ? this.cardAdapter : this.ca;
    }

    @BA.Hide
    boolean getOrientation() {
        return Vertical;
    }

    private class RtlGridLayoutManager extends GridLayoutManager {
        public RtlGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
        }

        public RtlGridLayoutManager(Context context, int i) {
            super(context, i);
        }

        private RtlGridLayoutManager(Context context, int i, int i2, boolean z) {
            super(context, i, i2, z);
        }

        @Override // android.support.v7.widget.LinearLayoutManager
        protected boolean isLayoutRTL() {
            return true;
        }
    }

    private class RTLLinerLayoutManager extends LinearLayoutManager {
        RTLLinerLayoutManager(Context context) {
            super(context);
        }

        public RTLLinerLayoutManager(Context context, int i, boolean z) {
            super(context, i, z);
        }

        public RTLLinerLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
        }

        @Override // android.support.v7.widget.LinearLayoutManager
        protected boolean isLayoutRTL() {
            return true;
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
    public boolean RequestFocus() {
        getRecyclerView().requestFocus();
        return getRecyclerView().requestFocus();
    }
}
