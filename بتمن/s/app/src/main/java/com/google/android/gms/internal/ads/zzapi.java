package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.internal.Asserts;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

@zzadh
/* loaded from: classes.dex */
public final class zzapi extends FrameLayout implements zzapf {

    /* renamed from: g, reason: collision with root package name */
    private final zzapw f8190g;

    /* renamed from: h, reason: collision with root package name */
    private final FrameLayout f8191h;

    /* renamed from: i, reason: collision with root package name */
    private final zznx f8192i;

    /* renamed from: j, reason: collision with root package name */
    private final p5 f8193j;

    /* renamed from: k, reason: collision with root package name */
    private final long f8194k;

    /* renamed from: l, reason: collision with root package name */
    private zzapg f8195l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f8196m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f8197n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f8198o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f8199p;

    /* renamed from: q, reason: collision with root package name */
    private long f8200q;

    /* renamed from: r, reason: collision with root package name */
    private long f8201r;

    /* renamed from: s, reason: collision with root package name */
    private String f8202s;

    /* renamed from: t, reason: collision with root package name */
    private Bitmap f8203t;

    /* renamed from: u, reason: collision with root package name */
    private ImageView f8204u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f8205v;

    public zzapi(Context context, zzapw zzapwVar, int i8, boolean z8, zznx zznxVar, zzapv zzapvVar) {
        super(context);
        this.f8190g = zzapwVar;
        this.f8192i = zznxVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f8191h = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        Asserts.a(zzapwVar.u0());
        zzapg zzapgVarA = zzapwVar.u0().f5341b.a(context, zzapwVar, i8, z8, zznxVar, zzapvVar);
        this.f8195l = zzapgVarA;
        if (zzapgVarA != null) {
            frameLayout.addView(zzapgVarA, new FrameLayout.LayoutParams(-1, -1, 17));
            if (((Boolean) zzkb.g().c(zznk.G)).booleanValue()) {
                z();
            }
        }
        this.f8204u = new ImageView(context);
        this.f8194k = ((Long) zzkb.g().c(zznk.K)).longValue();
        boolean zBooleanValue = ((Boolean) zzkb.g().c(zznk.I)).booleanValue();
        this.f8199p = zBooleanValue;
        if (zznxVar != null) {
            zznxVar.f("spinner_used", zBooleanValue ? "1" : "0");
        }
        this.f8193j = new p5(this);
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar != null) {
            zzapgVar.g(this);
        }
        if (this.f8195l == null) {
            d("AdVideoUnderlay Error", "Allocating player failed.");
        }
    }

    private final boolean B() {
        return this.f8204u.getParent() != null;
    }

    private final void C() {
        if (this.f8190g.C() == null || !this.f8197n || this.f8198o) {
            return;
        }
        this.f8190g.C().getWindow().clearFlags(128);
        this.f8197n = false;
    }

    public static void p(zzapw zzapwVar) {
        HashMap map = new HashMap();
        map.put("event", "no_video_view");
        zzapwVar.d("onVideoEvent", map);
    }

    public static void q(zzapw zzapwVar, String str) {
        HashMap map = new HashMap();
        map.put("event", "decoderProps");
        map.put("error", str);
        zzapwVar.d("onVideoEvent", map);
    }

    public static void r(zzapw zzapwVar, Map<String, List<Map<String, Object>>> map) {
        HashMap map2 = new HashMap();
        map2.put("event", "decoderProps");
        map2.put("mimeTypes", map);
        zzapwVar.d("onVideoEvent", map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(String str, String... strArr) {
        HashMap map = new HashMap();
        map.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.f8190g.d("onVideoEvent", map);
    }

    final void A() {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        long currentPosition = zzapgVar.getCurrentPosition();
        if (this.f8200q == currentPosition || currentPosition <= 0) {
            return;
        }
        s("timeupdate", "time", String.valueOf(currentPosition / 1000.0f));
        this.f8200q = currentPosition;
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void a() {
        if (this.f8195l != null && this.f8201r == 0) {
            s("canplaythrough", "duration", String.valueOf(r0.getDuration() / 1000.0f), "videoWidth", String.valueOf(this.f8195l.getVideoWidth()), "videoHeight", String.valueOf(this.f8195l.getVideoHeight()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void b() {
        this.f8193j.b();
        zzakk.f8052h.post(new i5(this));
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void c() {
        s("pause", new String[0]);
        C();
        this.f8196m = false;
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void d(String str, String str2) {
        s("error", "what", str, "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void e() {
        if (this.f8196m && B()) {
            this.f8191h.removeView(this.f8204u);
        }
        if (this.f8203t != null) {
            long jA = zzbv.m().a();
            if (this.f8195l.getBitmap(this.f8203t) != null) {
                this.f8205v = true;
            }
            long jA2 = zzbv.m().a() - jA;
            if (zzakb.m()) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Spinner frame grab took ");
                sb.append(jA2);
                sb.append("ms");
                zzakb.l(sb.toString());
            }
            if (jA2 > this.f8194k) {
                zzane.i("Spinner frame grab crossed jank threshold! Suspending spinner.");
                this.f8199p = false;
                this.f8203t = null;
                zznx zznxVar = this.f8192i;
                if (zznxVar != null) {
                    zznxVar.f("spinner_jank", Long.toString(jA2));
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void f(int i8, int i9) {
        if (this.f8199p) {
            zzna<Integer> zznaVar = zznk.J;
            int iMax = Math.max(i8 / ((Integer) zzkb.g().c(zznaVar)).intValue(), 1);
            int iMax2 = Math.max(i9 / ((Integer) zzkb.g().c(zznaVar)).intValue(), 1);
            Bitmap bitmap = this.f8203t;
            if (bitmap != null && bitmap.getWidth() == iMax && this.f8203t.getHeight() == iMax2) {
                return;
            }
            this.f8203t = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.f8205v = false;
        }
    }

    public final void finalize() throws Throwable {
        try {
            this.f8193j.a();
            zzapg zzapgVar = this.f8195l;
            if (zzapgVar != null) {
                Executor executor = zzaoe.f8157a;
                zzapgVar.getClass();
                executor.execute(h5.a(zzapgVar));
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void g() {
        if (this.f8205v && this.f8203t != null && !B()) {
            this.f8204u.setImageBitmap(this.f8203t);
            this.f8204u.invalidate();
            this.f8191h.addView(this.f8204u, new FrameLayout.LayoutParams(-1, -1));
            this.f8191h.bringChildToFront(this.f8204u);
        }
        this.f8193j.a();
        this.f8201r = this.f8200q;
        zzakk.f8052h.post(new j5(this));
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void h() {
        s("ended", new String[0]);
        C();
    }

    @Override // com.google.android.gms.internal.ads.zzapf
    public final void i() {
        if (this.f8190g.C() != null && !this.f8197n) {
            boolean z8 = (this.f8190g.C().getWindow().getAttributes().flags & 128) != 0;
            this.f8198o = z8;
            if (!z8) {
                this.f8190g.C().getWindow().addFlags(128);
                this.f8197n = true;
            }
        }
        this.f8196m = true;
    }

    public final void j() {
        this.f8193j.a();
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar != null) {
            zzapgVar.e();
        }
        C();
    }

    public final void k() {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        zzapgVar.b();
    }

    public final void l() {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        zzapgVar.c();
    }

    public final void m(int i8) {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        zzapgVar.d(i8);
    }

    public final void n(float f8, float f9) {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar != null) {
            zzapgVar.f(f8, f9);
        }
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzapf
    public final void onWindowVisibilityChanged(int i8) {
        boolean z8;
        if (i8 == 0) {
            this.f8193j.b();
            z8 = true;
        } else {
            this.f8193j.a();
            this.f8201r = this.f8200q;
            z8 = false;
        }
        zzakk.f8052h.post(new k5(this, z8));
    }

    public final void setVolume(float f8) {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        zzapgVar.f8189h.c(f8);
        zzapgVar.a();
    }

    public final void t(int i8, int i9, int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i10, i11);
        layoutParams.setMargins(i8, i9, 0, 0);
        this.f8191h.setLayoutParams(layoutParams);
        requestLayout();
    }

    public final void u(String str) {
        this.f8202s = str;
    }

    @TargetApi(14)
    public final void v(MotionEvent motionEvent) {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        zzapgVar.dispatchTouchEvent(motionEvent);
    }

    public final void w() {
        if (this.f8195l == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f8202s)) {
            s("no_src", new String[0]);
        } else {
            this.f8195l.setVideoPath(this.f8202s);
        }
    }

    public final void x() {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        zzapgVar.f8189h.b(true);
        zzapgVar.a();
    }

    public final void y() {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        zzapgVar.f8189h.b(false);
        zzapgVar.a();
    }

    @TargetApi(14)
    public final void z() {
        zzapg zzapgVar = this.f8195l;
        if (zzapgVar == null) {
            return;
        }
        TextView textView = new TextView(zzapgVar.getContext());
        String strValueOf = String.valueOf(this.f8195l.h());
        textView.setText(strValueOf.length() != 0 ? "AdMob - ".concat(strValueOf) : new String("AdMob - "));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        this.f8191h.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        this.f8191h.bringChildToFront(textView);
    }
}
