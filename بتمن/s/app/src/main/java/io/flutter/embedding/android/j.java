package io.flutter.embedding.android;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import h5.a;
import io.flutter.embedding.android.g;
import io.flutter.embedding.engine.systemchannels.l;
import io.flutter.view.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k5.a;

/* loaded from: classes.dex */
public class j extends FrameLayout implements a.c {
    private final w.a<WindowLayoutInfo> A;

    /* renamed from: g, reason: collision with root package name */
    private h f12394g;

    /* renamed from: h, reason: collision with root package name */
    private i f12395h;

    /* renamed from: i, reason: collision with root package name */
    private io.flutter.embedding.android.g f12396i;

    /* renamed from: j, reason: collision with root package name */
    h5.c f12397j;

    /* renamed from: k, reason: collision with root package name */
    private h5.c f12398k;

    /* renamed from: l, reason: collision with root package name */
    private final Set<h5.b> f12399l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f12400m;

    /* renamed from: n, reason: collision with root package name */
    private io.flutter.embedding.engine.a f12401n;

    /* renamed from: o, reason: collision with root package name */
    private final Set<f> f12402o;

    /* renamed from: p, reason: collision with root package name */
    private k5.a f12403p;

    /* renamed from: q, reason: collision with root package name */
    private io.flutter.plugin.editing.e f12404q;

    /* renamed from: r, reason: collision with root package name */
    private j5.a f12405r;

    /* renamed from: s, reason: collision with root package name */
    private m f12406s;

    /* renamed from: t, reason: collision with root package name */
    private io.flutter.embedding.android.a f12407t;

    /* renamed from: u, reason: collision with root package name */
    private io.flutter.view.c f12408u;

    /* renamed from: v, reason: collision with root package name */
    private s f12409v;

    /* renamed from: w, reason: collision with root package name */
    private final a.g f12410w;

    /* renamed from: x, reason: collision with root package name */
    private final c.k f12411x;

    /* renamed from: y, reason: collision with root package name */
    private final ContentObserver f12412y;

    /* renamed from: z, reason: collision with root package name */
    private final h5.b f12413z;

    class a implements c.k {
        a() {
        }

        @Override // io.flutter.view.c.k
        public void a(boolean z8, boolean z9) {
            j.this.w(z8, z9);
        }
    }

    class b extends ContentObserver {
        b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z8) {
            super.onChange(z8);
            if (j.this.f12401n == null) {
                return;
            }
            u4.b.e("FlutterView", "System settings changed. Sending user settings to Flutter.");
            j.this.y();
        }
    }

    class c implements h5.b {
        c() {
        }

        @Override // h5.b
        public void b() {
            j.this.f12400m = false;
            Iterator it = j.this.f12399l.iterator();
            while (it.hasNext()) {
                ((h5.b) it.next()).b();
            }
        }

        @Override // h5.b
        public void d() {
            j.this.f12400m = true;
            Iterator it = j.this.f12399l.iterator();
            while (it.hasNext()) {
                ((h5.b) it.next()).d();
            }
        }
    }

    class d implements w.a<WindowLayoutInfo> {
        d() {
        }

        @Override // w.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo windowLayoutInfo) {
            j.this.setWindowInfoListenerDisplayFeatures(windowLayoutInfo);
        }
    }

    class e implements h5.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h5.a f12418a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f12419b;

        e(h5.a aVar, Runnable runnable) {
            this.f12418a = aVar;
            this.f12419b = runnable;
        }

        @Override // h5.b
        public void b() {
        }

        @Override // h5.b
        public void d() {
            this.f12418a.q(this);
            this.f12419b.run();
            j jVar = j.this;
            if (jVar.f12397j instanceof io.flutter.embedding.android.g) {
                return;
            }
            jVar.f12396i.b();
        }
    }

    public interface f {
        void a();

        void b(io.flutter.embedding.engine.a aVar);
    }

    private enum g {
        NONE,
        LEFT,
        RIGHT,
        BOTH
    }

    private j(Context context, AttributeSet attributeSet, h hVar) {
        super(context, attributeSet);
        this.f12399l = new HashSet();
        this.f12402o = new HashSet();
        this.f12410w = new a.g();
        this.f12411x = new a();
        this.f12412y = new b(new Handler(Looper.getMainLooper()));
        this.f12413z = new c();
        this.A = new d();
        this.f12394g = hVar;
        this.f12397j = hVar;
        s();
    }

    private j(Context context, AttributeSet attributeSet, i iVar) {
        super(context, attributeSet);
        this.f12399l = new HashSet();
        this.f12402o = new HashSet();
        this.f12410w = new a.g();
        this.f12411x = new a();
        this.f12412y = new b(new Handler(Looper.getMainLooper()));
        this.f12413z = new c();
        this.A = new d();
        this.f12395h = iVar;
        this.f12397j = iVar;
        s();
    }

    public j(Context context, h hVar) {
        this(context, (AttributeSet) null, hVar);
    }

    public j(Context context, i iVar) {
        this(context, (AttributeSet) null, iVar);
    }

    private g l() {
        Context context = getContext();
        int i8 = context.getResources().getConfiguration().orientation;
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i8 == 2) {
            if (rotation == 1) {
                return g.RIGHT;
            }
            if (rotation == 3) {
                return Build.VERSION.SDK_INT >= 23 ? g.LEFT : g.RIGHT;
            }
            if (rotation == 0 || rotation == 2) {
                return g.BOTH;
            }
        }
        return g.NONE;
    }

    @TargetApi(20)
    private int q(WindowInsets windowInsets) {
        int height = getRootView().getHeight();
        double systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        double d8 = height;
        Double.isNaN(d8);
        if (systemWindowInsetBottom < d8 * 0.18d) {
            return 0;
        }
        return windowInsets.getSystemWindowInsetBottom();
    }

    private void s() {
        View view;
        u4.b.e("FlutterView", "Initializing FlutterView");
        if (this.f12394g != null) {
            u4.b.e("FlutterView", "Internally using a FlutterSurfaceView.");
            view = this.f12394g;
        } else if (this.f12395h != null) {
            u4.b.e("FlutterView", "Internally using a FlutterTextureView.");
            view = this.f12395h;
        } else {
            u4.b.e("FlutterView", "Internally using a FlutterImageView.");
            view = this.f12396i;
        }
        addView(view);
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z8, boolean z9) {
        boolean z10 = false;
        if (!this.f12401n.r().l() && !z8 && !z9) {
            z10 = true;
        }
        setWillNotDraw(z10);
    }

    private void z() {
        if (!t()) {
            u4.b.f("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        this.f12410w.f12004a = getResources().getDisplayMetrics().density;
        this.f12410w.f12019p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f12401n.r().t(this.f12410w);
    }

    @Override // k5.a.c
    @TargetApi(24)
    public PointerIcon a(int i8) {
        return PointerIcon.getSystemIcon(getContext(), i8);
    }

    @Override // android.view.View
    public void autofill(SparseArray<AutofillValue> sparseArray) {
        this.f12404q.j(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (t() && this.f12406s.c(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT > 19) {
            return super.fitSystemWindows(rect);
        }
        a.g gVar = this.f12410w;
        gVar.f12007d = rect.top;
        gVar.f12008e = rect.right;
        gVar.f12009f = 0;
        gVar.f12010g = rect.left;
        gVar.f12011h = 0;
        gVar.f12012i = 0;
        gVar.f12013j = rect.bottom;
        gVar.f12014k = 0;
        u4.b.e("FlutterView", "Updating window insets (fitSystemWindows()):\nStatus bar insets: Top: " + this.f12410w.f12007d + ", Left: " + this.f12410w.f12010g + ", Right: " + this.f12410w.f12008e + "\nKeyboard insets: Bottom: " + this.f12410w.f12013j + ", Left: " + this.f12410w.f12014k + ", Right: " + this.f12410w.f12012i);
        z();
        return true;
    }

    public boolean g() {
        io.flutter.embedding.android.g gVar = this.f12396i;
        if (gVar != null) {
            return gVar.c();
        }
        return false;
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.c cVar = this.f12408u;
        if (cVar == null || !cVar.B()) {
            return null;
        }
        return this.f12408u;
    }

    public io.flutter.embedding.engine.a getAttachedFlutterEngine() {
        return this.f12401n;
    }

    public void h(f fVar) {
        this.f12402o.add(fVar);
    }

    public void i(h5.b bVar) {
        this.f12399l.add(bVar);
    }

    public void j(io.flutter.embedding.android.g gVar) {
        io.flutter.embedding.engine.a aVar = this.f12401n;
        if (aVar != null) {
            gVar.a(aVar.r());
        }
    }

    public void k(io.flutter.embedding.engine.a aVar) {
        u4.b.e("FlutterView", "Attaching to a FlutterEngine: " + aVar);
        if (t()) {
            if (aVar == this.f12401n) {
                u4.b.e("FlutterView", "Already attached to this engine. Doing nothing.");
                return;
            } else {
                u4.b.e("FlutterView", "Currently attached to a different engine. Detaching and then attaching to new engine.");
                p();
            }
        }
        this.f12401n = aVar;
        h5.a aVarR = aVar.r();
        this.f12400m = aVarR.k();
        this.f12397j.a(aVarR);
        aVarR.g(this.f12413z);
        if (Build.VERSION.SDK_INT >= 24) {
            this.f12403p = new k5.a(this, this.f12401n.m());
        }
        this.f12404q = new io.flutter.plugin.editing.e(this, this.f12401n.v(), this.f12401n.p());
        this.f12405r = this.f12401n.l();
        this.f12406s = new m(this, this.f12404q, new l[]{new l(aVar.j())});
        this.f12407t = new io.flutter.embedding.android.a(this.f12401n.r(), false);
        io.flutter.view.c cVar = new io.flutter.view.c(this, aVar.g(), (AccessibilityManager) getContext().getSystemService("accessibility"), getContext().getContentResolver(), this.f12401n.p());
        this.f12408u = cVar;
        cVar.T(this.f12411x);
        w(this.f12408u.B(), this.f12408u.C());
        this.f12401n.p().a(this.f12408u);
        this.f12401n.p().w(this.f12401n.r());
        this.f12404q.q().restartInput(this);
        y();
        getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, this.f12412y);
        this.f12405r.d(getResources().getConfiguration());
        z();
        aVar.p().x(this);
        Iterator<f> it = this.f12402o.iterator();
        while (it.hasNext()) {
            it.next().b(aVar);
        }
        if (this.f12400m) {
            this.f12413z.d();
        }
    }

    public void m() {
        this.f12397j.pause();
        io.flutter.embedding.android.g gVar = this.f12396i;
        if (gVar == null) {
            io.flutter.embedding.android.g gVarN = n();
            this.f12396i = gVarN;
            addView(gVarN);
        } else {
            gVar.i(getWidth(), getHeight());
        }
        this.f12398k = this.f12397j;
        io.flutter.embedding.android.g gVar2 = this.f12396i;
        this.f12397j = gVar2;
        io.flutter.embedding.engine.a aVar = this.f12401n;
        if (aVar != null) {
            gVar2.a(aVar.r());
        }
    }

    public io.flutter.embedding.android.g n() {
        return new io.flutter.embedding.android.g(getContext(), getWidth(), getHeight(), g.b.background);
    }

    protected s o() {
        try {
            return new s(new WindowInfoTrackerCallbackAdapter(WindowInfoTracker.Companion.getOrCreate(getContext())));
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }

    @Override // android.view.View
    @SuppressLint({"InlinedApi", "NewApi"})
    @TargetApi(20)
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 == 29) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            a.g gVar = this.f12410w;
            gVar.f12015l = systemGestureInsets.top;
            gVar.f12016m = systemGestureInsets.right;
            gVar.f12017n = systemGestureInsets.bottom;
            gVar.f12018o = systemGestureInsets.left;
        }
        boolean z8 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z9 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i8 >= 30) {
            int iNavigationBars = z9 ? 0 | WindowInsets.Type.navigationBars() : 0;
            if (z8) {
                iNavigationBars |= WindowInsets.Type.statusBars();
            }
            Insets insets = windowInsets.getInsets(iNavigationBars);
            a.g gVar2 = this.f12410w;
            gVar2.f12007d = insets.top;
            gVar2.f12008e = insets.right;
            gVar2.f12009f = insets.bottom;
            gVar2.f12010g = insets.left;
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
            a.g gVar3 = this.f12410w;
            gVar3.f12011h = insets2.top;
            gVar3.f12012i = insets2.right;
            gVar3.f12013j = insets2.bottom;
            gVar3.f12014k = insets2.left;
            Insets insets3 = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            a.g gVar4 = this.f12410w;
            gVar4.f12015l = insets3.top;
            gVar4.f12016m = insets3.right;
            gVar4.f12017n = insets3.bottom;
            gVar4.f12018o = insets3.left;
            DisplayCutout displayCutout = windowInsets.getDisplayCutout();
            if (displayCutout != null) {
                Insets waterfallInsets = displayCutout.getWaterfallInsets();
                a.g gVar5 = this.f12410w;
                gVar5.f12007d = Math.max(Math.max(gVar5.f12007d, waterfallInsets.top), displayCutout.getSafeInsetTop());
                a.g gVar6 = this.f12410w;
                gVar6.f12008e = Math.max(Math.max(gVar6.f12008e, waterfallInsets.right), displayCutout.getSafeInsetRight());
                a.g gVar7 = this.f12410w;
                gVar7.f12009f = Math.max(Math.max(gVar7.f12009f, waterfallInsets.bottom), displayCutout.getSafeInsetBottom());
                a.g gVar8 = this.f12410w;
                gVar8.f12010g = Math.max(Math.max(gVar8.f12010g, waterfallInsets.left), displayCutout.getSafeInsetLeft());
            }
        } else {
            g gVarL = g.NONE;
            if (!z9) {
                gVarL = l();
            }
            this.f12410w.f12007d = z8 ? windowInsets.getSystemWindowInsetTop() : 0;
            this.f12410w.f12008e = (gVarL == g.RIGHT || gVarL == g.BOTH) ? 0 : windowInsets.getSystemWindowInsetRight();
            this.f12410w.f12009f = (z9 && q(windowInsets) == 0) ? windowInsets.getSystemWindowInsetBottom() : 0;
            this.f12410w.f12010g = (gVarL == g.LEFT || gVarL == g.BOTH) ? 0 : windowInsets.getSystemWindowInsetLeft();
            a.g gVar9 = this.f12410w;
            gVar9.f12011h = 0;
            gVar9.f12012i = 0;
            gVar9.f12013j = q(windowInsets);
            this.f12410w.f12014k = 0;
        }
        u4.b.e("FlutterView", "Updating window insets (onApplyWindowInsets()):\nStatus bar insets: Top: " + this.f12410w.f12007d + ", Left: " + this.f12410w.f12010g + ", Right: " + this.f12410w.f12008e + "\nKeyboard insets: Bottom: " + this.f12410w.f12013j + ", Left: " + this.f12410w.f12014k + ", Right: " + this.f12410w.f12012i + "System Gesture Insets - Left: " + this.f12410w.f12018o + ", Top: " + this.f12410w.f12015l + ", Right: " + this.f12410w.f12016m + ", Bottom: " + this.f12410w.f12013j);
        z();
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f12409v = o();
        Activity activityC = u5.e.c(getContext());
        s sVar = this.f12409v;
        if (sVar == null || activityC == null) {
            return;
        }
        sVar.a(activityC, androidx.core.content.a.h(getContext()), this.A);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f12401n != null) {
            u4.b.e("FlutterView", "Configuration changed. Sending locales and user settings to Flutter.");
            this.f12405r.d(configuration);
            y();
        }
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return !t() ? super.onCreateInputConnection(editorInfo) : this.f12404q.o(this, this.f12406s, editorInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        s sVar = this.f12409v;
        if (sVar != null) {
            sVar.b(this.A);
        }
        this.f12409v = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (t() && this.f12407t.d(motionEvent)) {
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        return !t() ? super.onHoverEvent(motionEvent) : this.f12408u.H(motionEvent);
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i8) {
        super.onProvideAutofillVirtualStructure(viewStructure, i8);
        this.f12404q.y(viewStructure, i8);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        u4.b.e("FlutterView", "Size changed. Sending Flutter new viewport metrics. FlutterView was " + i10 + " x " + i11 + ", it is now " + i8 + " x " + i9);
        a.g gVar = this.f12410w;
        gVar.f12005b = i8;
        gVar.f12006c = i9;
        z();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!t()) {
            return super.onTouchEvent(motionEvent);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            requestUnbufferedDispatch(motionEvent);
        }
        return this.f12407t.e(motionEvent);
    }

    public void p() {
        u4.b.e("FlutterView", "Detaching from a FlutterEngine: " + this.f12401n);
        if (!t()) {
            u4.b.e("FlutterView", "FlutterView not attached to an engine. Not detaching.");
            return;
        }
        Iterator<f> it = this.f12402o.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        getContext().getContentResolver().unregisterContentObserver(this.f12412y);
        this.f12401n.p().C();
        this.f12401n.p().c();
        this.f12408u.N();
        this.f12408u = null;
        this.f12404q.q().restartInput(this);
        this.f12404q.p();
        this.f12406s.b();
        k5.a aVar = this.f12403p;
        if (aVar != null) {
            aVar.c();
        }
        h5.a aVarR = this.f12401n.r();
        this.f12400m = false;
        aVarR.q(this.f12413z);
        aVarR.v();
        aVarR.s(false);
        h5.c cVar = this.f12398k;
        if (cVar != null && this.f12397j == this.f12396i) {
            this.f12397j = cVar;
        }
        this.f12397j.b();
        io.flutter.embedding.android.g gVar = this.f12396i;
        if (gVar != null) {
            gVar.e();
            removeView(this.f12396i);
            this.f12396i = null;
        }
        this.f12398k = null;
        this.f12401n = null;
    }

    public boolean r() {
        return this.f12400m;
    }

    @TargetApi(28)
    protected void setWindowInfoListenerDisplayFeatures(WindowLayoutInfo windowLayoutInfo) {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        List<DisplayFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        ArrayList arrayList = new ArrayList();
        for (DisplayFeature displayFeature : displayFeatures) {
            u4.b.e("FlutterView", "WindowInfoTracker Display Feature reported with bounds = " + displayFeature.getBounds().toString() + " and type = " + displayFeature.getClass().getSimpleName());
            if (displayFeature instanceof FoldingFeature) {
                FoldingFeature foldingFeature = (FoldingFeature) displayFeature;
                arrayList.add(new a.b(displayFeature.getBounds(), foldingFeature.getOcclusionType() == FoldingFeature.OcclusionType.FULL ? a.d.HINGE : a.d.FOLD, foldingFeature.getState() == FoldingFeature.State.FLAT ? a.c.POSTURE_FLAT : foldingFeature.getState() == FoldingFeature.State.HALF_OPENED ? a.c.POSTURE_HALF_OPENED : a.c.UNKNOWN));
            } else {
                arrayList.add(new a.b(displayFeature.getBounds(), a.d.UNKNOWN, a.c.UNKNOWN));
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && (rootWindowInsets = getRootWindowInsets()) != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null) {
            for (Rect rect : displayCutout.getBoundingRects()) {
                u4.b.e("FlutterView", "DisplayCutout area reported with bounds = " + rect.toString());
                arrayList.add(new a.b(rect, a.d.CUTOUT));
            }
        }
        this.f12410w.f12020q = arrayList;
        z();
    }

    public boolean t() {
        io.flutter.embedding.engine.a aVar = this.f12401n;
        return aVar != null && aVar.r() == this.f12397j.getAttachedRenderer();
    }

    public void u(f fVar) {
        this.f12402o.remove(fVar);
    }

    public void v(h5.b bVar) {
        this.f12399l.remove(bVar);
    }

    public void x(Runnable runnable) {
        io.flutter.embedding.android.g gVar = this.f12396i;
        if (gVar == null) {
            u4.b.e("FlutterView", "Tried to revert the image view, but no image view is used.");
            return;
        }
        h5.c cVar = this.f12398k;
        if (cVar == null) {
            u4.b.e("FlutterView", "Tried to revert the image view, but no previous surface was used.");
            return;
        }
        this.f12397j = cVar;
        this.f12398k = null;
        io.flutter.embedding.engine.a aVar = this.f12401n;
        if (aVar == null) {
            gVar.b();
            runnable.run();
            return;
        }
        h5.a aVarR = aVar.r();
        if (aVarR == null) {
            this.f12396i.b();
            runnable.run();
        } else {
            this.f12397j.a(aVarR);
            aVarR.g(new e(aVarR, runnable));
        }
    }

    void y() {
        this.f12401n.t().a().d(getResources().getConfiguration().fontScale).b(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1).e(DateFormat.is24HourFormat(getContext())).c((getResources().getConfiguration().uiMode & 48) == 32 ? l.b.dark : l.b.light).a();
    }
}
