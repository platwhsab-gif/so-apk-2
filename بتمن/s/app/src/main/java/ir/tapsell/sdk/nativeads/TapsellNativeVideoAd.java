package ir.tapsell.sdk.nativeads;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.models.tapsellModel.TapsellNativeVideoAdModel;
import ir.tapsell.sdk.models.wrappers.NativeVideoCreativeWrapper;
import ir.tapsell.sdk.nativeads.TapsellNativeVideoAdLoader;
import ir.tapsell.sdk.nativeads.views.RateStarView;
import ir.tapsell.sdk.nativeads.views.videoplayer.VideoContainer;
import ir.tapsell.sdk.utils.GsonHelper;
import ir.tapsell.sdk.utils.i;

/* loaded from: classes.dex */
public class TapsellNativeVideoAd implements NoProguard {
    private TapsellNativeVideoAdModel adWrapper;
    private TapsellNativeVideoAdCompletionListener completionListener;
    private Context context;
    private ir.tapsell.sdk.nativeads.d nativeVideoAdHelper;
    private View.OnClickListener onClickListener;
    private TapsellNativeVideoAdProgressListener progressListener;
    private TapsellNativeVideoIconSet videoIconSet;
    private TapsellNativeVideoAdLoader.b viewIds;
    private View adView = null;
    private Handler handler = new Handler(Looper.getMainLooper());
    private int screenW = 0;
    private int screenH = 0;

    class a implements View.OnClickListener {

        /* renamed from: ir.tapsell.sdk.nativeads.TapsellNativeVideoAd$a$a, reason: collision with other inner class name */
        class RunnableC0154a implements Runnable {
            RunnableC0154a() {
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalStateException {
                TapsellNativeVideoAd.this.startCheckingAdViewOnScreen();
            }
        }

        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TapsellNativeVideoAd.this.adWrapper != null && TapsellNativeVideoAd.this.adWrapper.getAdSuggestion() != null) {
                TapsellNativeVideoAd.this.adWrapper.getAdSuggestion().reportAdIsClick();
                TapsellNativeVideoAd.this.adWrapper.getAdSuggestion().reportAdIsDone();
                i.c(TapsellNativeVideoAd.this.context, ((NativeVideoCreativeWrapper) TapsellNativeVideoAd.this.adWrapper.getAdSuggestion().getCreative()).getCallToActionUrl());
            }
            if (TapsellNativeVideoAd.this.onClickListener != null) {
                TapsellNativeVideoAd.this.onClickListener.onClick(view);
            }
            TapsellNativeVideoAd.this.handler.postDelayed(new RunnableC0154a(), 1000L);
        }
    }

    class b implements ir.tapsell.sdk.nativeads.views.videoplayer.a {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalStateException {
                TapsellNativeVideoAd.this.startCheckingAdViewOnScreen();
            }
        }

        b() {
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.a
        public void a() throws IllegalStateException {
            TapsellNativeVideoAd.this.startCheckingAdViewOnScreen();
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.a
        public void b() {
            TapsellNativeVideoAd.this.handler.postDelayed(new a(), 100L);
        }
    }

    class c implements ViewTreeObserver.OnScrollChangedListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() throws IllegalStateException {
            TapsellNativeVideoAd.this.startCheckingAdViewOnScreen();
        }
    }

    class d implements ViewGroup.OnHierarchyChangeListener {
        d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) throws IllegalStateException {
            if (view2 == null || TapsellNativeVideoAd.this.adView == null || !view2.equals(TapsellNativeVideoAd.this.adView)) {
                return;
            }
            TapsellNativeVideoAd.this.startCheckingAdViewOnScreen();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view2 == null || TapsellNativeVideoAd.this.adView == null) {
                return;
            }
            view2.equals(TapsellNativeVideoAd.this.adView);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            TapsellNativeVideoAd.this.startCheckingAdViewOnScreen();
        }
    }

    public TapsellNativeVideoAd() {
    }

    TapsellNativeVideoAd(Context context, TapsellNativeVideoAdModel tapsellNativeVideoAdModel, TapsellNativeVideoAdLoader.b bVar, TapsellNativeVideoIconSet tapsellNativeVideoIconSet) {
        this.context = context;
        this.adWrapper = tapsellNativeVideoAdModel;
        this.viewIds = bVar;
        this.videoIconSet = tapsellNativeVideoIconSet;
        this.nativeVideoAdHelper = new ir.tapsell.sdk.nativeads.d(context, tapsellNativeVideoAdModel, tapsellNativeVideoIconSet);
    }

    public static TapsellNativeVideoAd createFromStateBundle(Context context, Bundle bundle, int i8, int i9) {
        TapsellNativeVideoIconSet tapsellNativeVideoIconSet;
        if (!bundle.containsKey("videoAdWrapper")) {
            throw new RuntimeException("Invalid state bundle, not containing ad data");
        }
        if (!bundle.containsKey("videoViewIds")) {
            throw new RuntimeException("Invalid state bundle, not containing view data");
        }
        TapsellNativeVideoAdModel tapsellNativeVideoAdModel = (TapsellNativeVideoAdModel) GsonHelper.getCustomGson().i(bundle.getString("videoAdWrapper"), TapsellNativeVideoAdModel.class);
        TapsellNativeVideoAdLoader.b bVarB = TapsellNativeVideoAdLoader.b.b(bundle.getBundle("videoViewIds"));
        try {
            tapsellNativeVideoIconSet = (TapsellNativeVideoIconSet) GsonHelper.getCustomGson().i(bundle.getString("videoIconSet"), TapsellNativeVideoIconSet.class);
        } catch (Exception unused) {
            tapsellNativeVideoIconSet = null;
        }
        TapsellNativeVideoAd tapsellNativeVideoAd = new TapsellNativeVideoAd(context, tapsellNativeVideoAdModel, bVarB, tapsellNativeVideoIconSet);
        tapsellNativeVideoAd.createView(LayoutInflater.from(context), i8, i9);
        return tapsellNativeVideoAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCheckingAdViewOnScreen() throws IllegalStateException {
        if (this.adWrapper == null || !i.d(this.adView, this.context)) {
            if (this.nativeVideoAdHelper.D()) {
                this.nativeVideoAdHelper.H();
                return;
            }
            return;
        }
        if (!this.nativeVideoAdHelper.v()) {
            this.nativeVideoAdHelper.x();
        }
        if (this.adWrapper.isAutoStartVideo() && this.nativeVideoAdHelper.F() && !this.nativeVideoAdHelper.D()) {
            this.nativeVideoAdHelper.I();
        }
    }

    public void addToParentView(ViewGroup viewGroup) {
        addToParentView(viewGroup, -1, null);
    }

    public void addToParentView(ViewGroup viewGroup, int i8) {
        addToParentView(viewGroup, i8, null);
    }

    public void addToParentView(ViewGroup viewGroup, int i8, ViewGroup.LayoutParams layoutParams) {
        View view = this.adView;
        if (view == null) {
            throw new RuntimeException("View of native ad is not created yet.");
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.adView.getParent()).removeView(this.adView);
        }
        if (viewGroup == null) {
            throw new RuntimeException("Null value passed for parent ViewGroup.");
        }
        viewGroup.getRootView().getViewTreeObserver().addOnScrollChangedListener(new c());
        viewGroup.setOnHierarchyChangeListener(new d());
        this.handler.postDelayed(new e(), 2000L);
        if (layoutParams != null) {
            viewGroup.addView(this.adView, i8, layoutParams);
        } else {
            viewGroup.addView(this.adView, i8);
        }
    }

    public void addToParentView(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        addToParentView(viewGroup, -1, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void createView(LayoutInflater layoutInflater, int i8, int i9) {
        int i10;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        if (this.adWrapper.getAdSuggestion().isAppInstallation() && i9 != 0) {
            i8 = i9;
        }
        View viewInflate = layoutInflater.inflate(i8, (ViewGroup) null, false);
        this.adView = viewInflate;
        View viewFindViewById4 = viewInflate.findViewById(this.viewIds.f13340g);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
        }
        a aVar = new a();
        View viewFindViewById5 = this.adView.findViewById(this.viewIds.f13338e);
        if (viewFindViewById5 == null) {
            int i11 = this.viewIds.f13341h;
            viewFindViewById5 = (i11 == 0 || this.adView.findViewById(i11) == null) ? this.adView : this.adView.findViewById(this.viewIds.f13341h);
        } else {
            if (!(viewFindViewById5 instanceof TextView)) {
                throw new IllegalArgumentException("Id passed for call-to-action button of native video ad points to a non-TextView view.");
            }
            ((TextView) viewFindViewById5).setText(((NativeVideoCreativeWrapper) this.adWrapper.getAdSuggestion().getCreative()).getCallToActionText());
        }
        viewFindViewById5.setOnClickListener(aVar);
        View viewFindViewById6 = this.adView.findViewById(this.viewIds.f13334a);
        if (viewFindViewById6 != null) {
            if (!(viewFindViewById6 instanceof TextView)) {
                throw new IllegalArgumentException("Id passed for title of native video ad points to a non-TextView view.");
            }
            ((TextView) viewFindViewById6).setText(this.adWrapper.getAdSuggestion().getTitle());
        }
        int i12 = this.viewIds.f13337d;
        if (i12 != 0 && (viewFindViewById3 = this.adView.findViewById(i12)) != null) {
            if (!(viewFindViewById3 instanceof ImageView)) {
                throw new IllegalArgumentException("Id passed for logo of native video ad points to a non-ImageView view.");
            }
            ir.tapsell.sdk.nativeads.a.h((ImageView) viewFindViewById3, this.adWrapper.getAdSuggestion().getIconUrl(), null, true);
        }
        int i13 = this.viewIds.f13336c;
        if (i13 == 0) {
            throw new IllegalArgumentException("Invalid video tag.");
        }
        View viewFindViewById7 = this.adView.findViewById(i13);
        if (viewFindViewById7 == null) {
            throw new IllegalArgumentException("Id for video container does not point to any specific view.");
        }
        if (!(viewFindViewById7 instanceof VideoContainer)) {
            throw new IllegalArgumentException("Id passed for video of native video ad points to a non-VideoContainer view.");
        }
        if (((NativeVideoCreativeWrapper) this.adWrapper.getAdSuggestion().getCreative()).getVideoUrl() == null) {
            throw new IllegalArgumentException("Invalid ad!");
        }
        VideoContainer videoContainer = (VideoContainer) viewFindViewById7;
        videoContainer.setListener(new b());
        this.nativeVideoAdHelper.p(videoContainer);
        b6.b.p("Setting video player url " + ((NativeVideoCreativeWrapper) this.adWrapper.getAdSuggestion().getCreative()).getVideoUrl());
        this.nativeVideoAdHelper.b(Uri.parse(((NativeVideoCreativeWrapper) this.adWrapper.getAdSuggestion().getCreative()).getVideoUrl()));
        this.nativeVideoAdHelper.c(new TapsellNativeVideoAdCompletionListener() { // from class: ir.tapsell.sdk.nativeads.TapsellNativeVideoAd.3
            @Override // ir.tapsell.sdk.nativeads.TapsellNativeVideoAdCompletionListener
            public void onAdShowFinished(String str) {
                if (TapsellNativeVideoAd.this.completionListener != null) {
                    TapsellNativeVideoAd.this.completionListener.onAdShowFinished(str);
                }
            }
        }, new TapsellNativeVideoAdProgressListener() { // from class: ir.tapsell.sdk.nativeads.TapsellNativeVideoAd.4
            @Override // ir.tapsell.sdk.nativeads.TapsellNativeVideoAdProgressListener
            public void onNativeAdProgress(String str, int i14) {
                if (TapsellNativeVideoAd.this.progressListener != null) {
                    TapsellNativeVideoAd.this.progressListener.onNativeAdProgress(str, i14);
                }
            }
        });
        if (i.d(this.adView, this.context) && this.adWrapper.isAutoStartVideo() && this.nativeVideoAdHelper.F()) {
            this.nativeVideoAdHelper.I();
        } else {
            this.adWrapper.setVideoStarted(false);
        }
        int i14 = this.viewIds.f13335b;
        if (i14 != 0 && (viewFindViewById2 = this.adView.findViewById(i14)) != null) {
            if (!(viewFindViewById2 instanceof TextView)) {
                throw new IllegalArgumentException("Id passed for description of native video ad points to a non-TextView view.");
            }
            ((TextView) viewFindViewById2).setText(Html.fromHtml(this.adWrapper.getAdSuggestion().getDescription()));
        }
        if (!this.adWrapper.getAdSuggestion().isAppInstallation() || ((NativeVideoCreativeWrapper) this.adWrapper.getAdSuggestion().getCreative()).getRate() == null || (i10 = this.viewIds.f13339f) == 0 || (viewFindViewById = this.adView.findViewById(i10)) == null) {
            return;
        }
        boolean z8 = viewFindViewById instanceof RatingBar;
        if (!z8 && !(viewFindViewById instanceof RateStarView)) {
            throw new IllegalArgumentException("Id passed for rate bar of native banner ad points to a non-RatingBar and non-RateStar view.");
        }
        if (!z8) {
            ((RateStarView) viewFindViewById).setRate(((NativeVideoCreativeWrapper) this.adWrapper.getAdSuggestion().getCreative()).getRate().floatValue());
            return;
        }
        RatingBar ratingBar = (RatingBar) viewFindViewById;
        ratingBar.setRating(((NativeVideoCreativeWrapper) this.adWrapper.getAdSuggestion().getCreative()).getRate().floatValue());
        ratingBar.setIsIndicator(true);
    }

    public View findViewById(int i8) {
        View view = this.adView;
        if (view == null) {
            return null;
        }
        return view.findViewById(i8);
    }

    public TapsellNativeVideoAdModel getAdWrapper() {
        return this.adWrapper;
    }

    public Bundle getStateBundle() {
        Bundle bundle = new Bundle();
        TapsellNativeVideoAdLoader.b bVar = this.viewIds;
        if (bVar != null) {
            bundle.putBundle("videoViewIds", bVar.a());
        }
        bundle.putString("videoAdWrapper", GsonHelper.getCustomGson().r(this.adWrapper));
        bundle.putString("videoIconSet", GsonHelper.getCustomGson().r(this.videoIconSet));
        return bundle;
    }

    public void setCompletionListener(TapsellNativeVideoAdCompletionListener tapsellNativeVideoAdCompletionListener) {
        this.completionListener = tapsellNativeVideoAdCompletionListener;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setProgressListener(TapsellNativeVideoAdProgressListener tapsellNativeVideoAdProgressListener) {
        this.progressListener = tapsellNativeVideoAdProgressListener;
    }
}
