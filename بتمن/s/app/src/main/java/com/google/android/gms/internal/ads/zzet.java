package com.google.android.gms.internal.ads;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzet implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {
    private final Rect B;
    private final ve C;
    private float D;

    /* renamed from: h, reason: collision with root package name */
    private final WeakReference<zzajh> f8982h;

    /* renamed from: i, reason: collision with root package name */
    private WeakReference<ViewTreeObserver> f8983i;

    /* renamed from: j, reason: collision with root package name */
    private final zzgd f8984j;

    /* renamed from: k, reason: collision with root package name */
    protected final zzer f8985k;

    /* renamed from: l, reason: collision with root package name */
    private final Context f8986l;

    /* renamed from: m, reason: collision with root package name */
    private final WindowManager f8987m;

    /* renamed from: n, reason: collision with root package name */
    private final PowerManager f8988n;

    /* renamed from: o, reason: collision with root package name */
    private final KeyguardManager f8989o;

    /* renamed from: p, reason: collision with root package name */
    private final DisplayMetrics f8990p;

    /* renamed from: q, reason: collision with root package name */
    private zzfa f8991q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f8992r;

    /* renamed from: u, reason: collision with root package name */
    private boolean f8995u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f8996v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f8997w;

    /* renamed from: x, reason: collision with root package name */
    @VisibleForTesting
    private BroadcastReceiver f8998x;

    /* renamed from: z, reason: collision with root package name */
    private zzamj f9000z;

    /* renamed from: g, reason: collision with root package name */
    private final Object f8981g = new Object();

    /* renamed from: s, reason: collision with root package name */
    private boolean f8993s = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8994t = false;

    /* renamed from: y, reason: collision with root package name */
    private final HashSet<zzeq> f8999y = new HashSet<>();
    private final HashSet<zzfo> A = new HashSet<>();

    public zzet(Context context, zzjn zzjnVar, zzajh zzajhVar, zzang zzangVar, zzgd zzgdVar) {
        Rect rect = new Rect();
        this.B = rect;
        this.f8982h = new WeakReference<>(zzajhVar);
        this.f8984j = zzgdVar;
        this.f8983i = new WeakReference<>(null);
        this.f8995u = true;
        this.f8997w = false;
        this.f9000z = new zzamj(200L);
        this.f8985k = new zzer(UUID.randomUUID().toString(), zzangVar, zzjnVar.f9315g, zzajhVar.f7940k, zzajhVar.a(), zzjnVar.f9322n);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f8987m = windowManager;
        this.f8988n = (PowerManager) context.getApplicationContext().getSystemService("power");
        this.f8989o = (KeyguardManager) context.getSystemService("keyguard");
        this.f8986l = context;
        ve veVar = new ve(this, new Handler());
        this.C = veVar;
        context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, veVar);
        this.f8990p = context.getResources().getDisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        rect.right = defaultDisplay.getWidth();
        rect.bottom = defaultDisplay.getHeight();
        p();
    }

    @VisibleForTesting
    private final boolean a() {
        return Build.VERSION.SDK_INT >= 20 ? this.f8988n.isInteractive() : this.f8988n.isScreenOn();
    }

    private static int e(int i8, DisplayMetrics displayMetrics) {
        return (int) (i8 / displayMetrics.density);
    }

    private final JSONObject f(View view, Boolean bool) throws JSONException {
        if (view == null) {
            return u().put("isAttachedToWindow", false).put("isScreenOn", a()).put("isVisible", false);
        }
        boolean zB = zzbv.h().b(view);
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        try {
            view.getLocationOnScreen(iArr);
            view.getLocationInWindow(iArr2);
        } catch (Exception e8) {
            zzane.d("Failure getting view location.", e8);
        }
        Rect rect = new Rect();
        int i8 = iArr[0];
        rect.left = i8;
        rect.top = iArr[1];
        rect.right = i8 + view.getWidth();
        rect.bottom = rect.top + view.getHeight();
        Rect rect2 = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect2, null);
        Rect rect3 = new Rect();
        boolean localVisibleRect = view.getLocalVisibleRect(rect3);
        Rect rect4 = new Rect();
        view.getHitRect(rect4);
        JSONObject jSONObjectU = u();
        jSONObjectU.put("windowVisibility", view.getWindowVisibility()).put("isAttachedToWindow", zB).put("viewBox", new JSONObject().put("top", e(this.B.top, this.f8990p)).put("bottom", e(this.B.bottom, this.f8990p)).put("left", e(this.B.left, this.f8990p)).put("right", e(this.B.right, this.f8990p))).put("adBox", new JSONObject().put("top", e(rect.top, this.f8990p)).put("bottom", e(rect.bottom, this.f8990p)).put("left", e(rect.left, this.f8990p)).put("right", e(rect.right, this.f8990p))).put("globalVisibleBox", new JSONObject().put("top", e(rect2.top, this.f8990p)).put("bottom", e(rect2.bottom, this.f8990p)).put("left", e(rect2.left, this.f8990p)).put("right", e(rect2.right, this.f8990p))).put("globalVisibleBoxVisible", globalVisibleRect).put("localVisibleBox", new JSONObject().put("top", e(rect3.top, this.f8990p)).put("bottom", e(rect3.bottom, this.f8990p)).put("left", e(rect3.left, this.f8990p)).put("right", e(rect3.right, this.f8990p))).put("localVisibleBoxVisible", localVisibleRect).put("hitBox", new JSONObject().put("top", e(rect4.top, this.f8990p)).put("bottom", e(rect4.bottom, this.f8990p)).put("left", e(rect4.left, this.f8990p)).put("right", e(rect4.right, this.f8990p))).put("screenDensity", this.f8990p.density);
        jSONObjectU.put("isVisible", (bool == null ? Boolean.valueOf(zzbv.f().v(view, this.f8988n, this.f8989o)) : bool).booleanValue());
        return jSONObjectU;
    }

    private static JSONObject g(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }

    private final void k(JSONObject jSONObject, boolean z8) {
        try {
            JSONObject jSONObjectG = g(jSONObject);
            ArrayList arrayList = new ArrayList(this.A);
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((zzfo) obj).a(jSONObjectG, z8);
            }
        } catch (Throwable th) {
            zzane.d("Skipping active view message.", th);
        }
    }

    private final void r() {
        zzfa zzfaVar = this.f8991q;
        if (zzfaVar != null) {
            zzfaVar.a(this);
        }
    }

    private final void t() {
        ViewTreeObserver viewTreeObserver = this.f8983i.get();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(this);
        viewTreeObserver.removeGlobalOnLayoutListener(this);
    }

    private final JSONObject u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("afmaVersion", this.f8985k.b()).put("activeViewJSON", this.f8985k.c()).put("timestamp", zzbv.m().a()).put("adFormat", this.f8985k.a()).put("hashCode", this.f8985k.d()).put("isMraid", this.f8985k.e()).put("isStopped", this.f8994t).put("isPaused", this.f8993s).put("isNative", this.f8985k.f()).put("isScreenOn", a()).put("appMuted", zzbv.E().e()).put("appVolume", zzbv.E().d()).put("deviceVolume", this.D);
        return jSONObject;
    }

    public final void b() {
        synchronized (this.f8981g) {
            this.f8993s = true;
            v(3);
        }
    }

    public final void c() {
        synchronized (this.f8981g) {
            this.f8993s = false;
            v(3);
        }
    }

    public final void d() {
        synchronized (this.f8981g) {
            this.f8994t = true;
            v(3);
        }
    }

    public final void h(zzfa zzfaVar) {
        synchronized (this.f8981g) {
            this.f8991q = zzfaVar;
        }
    }

    public final void i(zzfo zzfoVar) {
        if (this.A.isEmpty()) {
            synchronized (this.f8981g) {
                if (this.f8998x == null) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    this.f8998x = new ue(this);
                    zzbv.F().c(this.f8986l, this.f8998x, intentFilter);
                }
            }
            v(3);
        }
        this.A.add(zzfoVar);
        try {
            zzfoVar.a(g(f(this.f8984j.c(), null)), false);
        } catch (JSONException e8) {
            zzane.d("Skipping measurement update for new client.", e8);
        }
    }

    final void j(zzfo zzfoVar, Map<String, String> map) {
        String strValueOf = String.valueOf(this.f8985k.d());
        zzane.f(strValueOf.length() != 0 ? "Received request to untrack: ".concat(strValueOf) : new String("Received request to untrack: "));
        l(zzfoVar);
    }

    public final void l(zzfo zzfoVar) {
        this.A.remove(zzfoVar);
        zzfoVar.c();
        if (this.A.isEmpty()) {
            synchronized (this.f8981g) {
                t();
                synchronized (this.f8981g) {
                    if (this.f8998x != null) {
                        try {
                            zzbv.F().b(this.f8986l, this.f8998x);
                        } catch (IllegalStateException e8) {
                            zzane.d("Failed trying to unregister the receiver", e8);
                        } catch (Exception e9) {
                            zzbv.j().g(e9, "ActiveViewUnit.stopScreenStatusMonitoring");
                        }
                        this.f8998x = null;
                    }
                }
                this.f8986l.getContentResolver().unregisterContentObserver(this.C);
                int i8 = 0;
                this.f8995u = false;
                r();
                ArrayList arrayList = new ArrayList(this.A);
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    l((zzfo) obj);
                }
            }
        }
    }

    final boolean m(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        String str = map.get("hashCode");
        return !TextUtils.isEmpty(str) && str.equals(this.f8985k.d());
    }

    final void n(Map<String, String> map) {
        v(3);
    }

    final void o(Map<String, String> map) {
        if (map.containsKey("isVisible")) {
            boolean z8 = "1".equals(map.get("isVisible")) || "true".equals(map.get("isVisible"));
            Iterator<zzeq> it = this.f8999y.iterator();
            while (it.hasNext()) {
                it.next().a(this, z8);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        v(2);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        v(1);
    }

    public final void p() {
        this.D = zzalb.c(this.f8986l);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: all -> 0x0046, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000a, B:14:0x0024, B:16:0x0036, B:18:0x0041, B:17:0x003b, B:11:0x001c, B:19:0x0044), top: B:26:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b A[Catch: all -> 0x0046, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000a, B:14:0x0024, B:16:0x0036, B:18:0x0041, B:17:0x003b, B:11:0x001c, B:19:0x0044), top: B:26:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f8981g
            monitor-enter(r0)
            boolean r1 = r5.f8995u     // Catch: java.lang.Throwable -> L46
            if (r1 == 0) goto L44
            r1 = 1
            r5.f8996v = r1     // Catch: java.lang.Throwable -> L46
            org.json.JSONObject r2 = r5.u()     // Catch: java.lang.RuntimeException -> L19 org.json.JSONException -> L20 java.lang.Throwable -> L46
            java.lang.String r3 = "doneReasonCode"
            java.lang.String r4 = "u"
            r2.put(r3, r4)     // Catch: java.lang.RuntimeException -> L19 org.json.JSONException -> L20 java.lang.Throwable -> L46
            r5.k(r2, r1)     // Catch: java.lang.RuntimeException -> L19 org.json.JSONException -> L20 java.lang.Throwable -> L46
            goto L24
        L19:
            r1 = move-exception
            java.lang.String r2 = "Failure while processing active view data."
        L1c:
            com.google.android.gms.internal.ads.zzane.d(r2, r1)     // Catch: java.lang.Throwable -> L46
            goto L24
        L20:
            r1 = move-exception
            java.lang.String r2 = "JSON failure while processing active view data."
            goto L1c
        L24:
            java.lang.String r1 = "Untracking ad unit: "
            com.google.android.gms.internal.ads.zzer r2 = r5.f8985k     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = r2.d()     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L46
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L3b
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> L46
            goto L41
        L3b:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L46
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L46
            r1 = r2
        L41:
            com.google.android.gms.internal.ads.zzane.f(r1)     // Catch: java.lang.Throwable -> L46
        L44:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L46
            return
        L46:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L46
            goto L4a
        L49:
            throw r1
        L4a:
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzet.q():void");
    }

    public final boolean s() {
        boolean z8;
        synchronized (this.f8981g) {
            z8 = this.f8995u;
        }
        return z8;
    }

    protected final void v(int i8) {
        boolean z8;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        synchronized (this.f8981g) {
            Iterator<zzfo> it = this.A.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z8 = false;
                    break;
                } else if (it.next().b()) {
                    z8 = true;
                    break;
                }
            }
            if (z8 && this.f8995u) {
                View viewC = this.f8984j.c();
                boolean z9 = viewC != null && zzbv.f().v(viewC, this.f8988n, this.f8989o);
                boolean z10 = viewC != null && z9 && viewC.getGlobalVisibleRect(new Rect(), null);
                if (this.f8984j.a()) {
                    q();
                    return;
                }
                if (i8 == 1 && !this.f9000z.a() && z10 == this.f8997w) {
                    return;
                }
                if (z10 || this.f8997w || i8 != 1) {
                    try {
                        k(f(viewC, Boolean.valueOf(z9)), false);
                        this.f8997w = z10;
                    } catch (RuntimeException | JSONException e8) {
                        zzane.c("Active view update failed.", e8);
                    }
                    View viewC2 = this.f8984j.b().c();
                    if (viewC2 != null && (viewTreeObserver2 = viewC2.getViewTreeObserver()) != (viewTreeObserver = this.f8983i.get())) {
                        t();
                        if (!this.f8992r || (viewTreeObserver != null && viewTreeObserver.isAlive())) {
                            this.f8992r = true;
                            viewTreeObserver2.addOnScrollChangedListener(this);
                            viewTreeObserver2.addOnGlobalLayoutListener(this);
                        }
                        this.f8983i = new WeakReference<>(viewTreeObserver2);
                    }
                    r();
                }
            }
        }
    }
}
