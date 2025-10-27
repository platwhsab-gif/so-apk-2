package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.HashMap;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzarl extends zzlp {

    /* renamed from: g, reason: collision with root package name */
    private final zzapw f8304g;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f8306i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f8307j;

    /* renamed from: k, reason: collision with root package name */
    private final float f8308k;

    /* renamed from: l, reason: collision with root package name */
    private int f8309l;

    /* renamed from: m, reason: collision with root package name */
    private zzlr f8310m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f8311n;

    /* renamed from: p, reason: collision with root package name */
    private float f8313p;

    /* renamed from: q, reason: collision with root package name */
    private float f8314q;

    /* renamed from: s, reason: collision with root package name */
    private boolean f8316s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8317t;

    /* renamed from: h, reason: collision with root package name */
    private final Object f8305h = new Object();

    /* renamed from: o, reason: collision with root package name */
    private boolean f8312o = true;

    /* renamed from: r, reason: collision with root package name */
    private boolean f8315r = true;

    public zzarl(zzapw zzapwVar, float f8, boolean z8, boolean z9) {
        this.f8304g = zzapwVar;
        this.f8308k = f8;
        this.f8306i = z8;
        this.f8307j = z9;
    }

    private final void q7(String str, Map<String, String> map) {
        final HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put("action", str);
        zzaoe.f8157a.execute(new Runnable(this, map2) { // from class: com.google.android.gms.internal.ads.m6

            /* renamed from: g, reason: collision with root package name */
            private final zzarl f6902g;

            /* renamed from: h, reason: collision with root package name */
            private final Map f6903h;

            {
                this.f6902g = this;
                this.f6903h = map2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6902g.r7(this.f6903h);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final zzlr A1() throws RemoteException {
        zzlr zzlrVar;
        synchronized (this.f8305h) {
            zzlrVar = this.f8310m;
        }
        return zzlrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final boolean I5() {
        boolean z8;
        synchronized (this.f8305h) {
            z8 = this.f8306i && this.f8316s;
        }
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void S() {
        q7("play", null);
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void V2(boolean z8) {
        q7(z8 ? "mute" : "unmute", null);
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final float Z3() {
        float f8;
        synchronized (this.f8305h) {
            f8 = this.f8313p;
        }
        return f8;
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void b7(zzlr zzlrVar) {
        synchronized (this.f8305h) {
            this.f8310m = zzlrVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final boolean j2() {
        boolean z8;
        synchronized (this.f8305h) {
            z8 = this.f8312o;
        }
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final float l3() {
        return this.f8308k;
    }

    public final void n7(float f8, final int i8, final boolean z8, float f9) {
        final boolean z9;
        final int i9;
        synchronized (this.f8305h) {
            this.f8313p = f8;
            z9 = this.f8312o;
            this.f8312o = z8;
            i9 = this.f8309l;
            this.f8309l = i8;
            float f10 = this.f8314q;
            this.f8314q = f9;
            if (Math.abs(f9 - f10) > 1.0E-4f) {
                this.f8304g.getView().invalidate();
            }
        }
        zzaoe.f8157a.execute(new Runnable(this, i9, i8, z9, z8) { // from class: com.google.android.gms.internal.ads.n6

            /* renamed from: g, reason: collision with root package name */
            private final zzarl f6933g;

            /* renamed from: h, reason: collision with root package name */
            private final int f6934h;

            /* renamed from: i, reason: collision with root package name */
            private final int f6935i;

            /* renamed from: j, reason: collision with root package name */
            private final boolean f6936j;

            /* renamed from: k, reason: collision with root package name */
            private final boolean f6937k;

            {
                this.f6933g = this;
                this.f6934h = i9;
                this.f6935i = i8;
                this.f6936j = z9;
                this.f6937k = z8;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6933g.o7(this.f6934h, this.f6935i, this.f6936j, this.f6937k);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ void o7(int r8, int r9, boolean r10, boolean r11) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f8305h
            monitor-enter(r0)
            r1 = 0
            r2 = 1
            if (r8 == r9) goto L9
            r8 = 1
            goto La
        L9:
            r8 = 0
        La:
            boolean r3 = r7.f8311n     // Catch: java.lang.Throwable -> L82
            if (r3 != 0) goto L12
            if (r9 != r2) goto L12
            r4 = 1
            goto L13
        L12:
            r4 = 0
        L13:
            if (r8 == 0) goto L19
            if (r9 != r2) goto L19
            r5 = 1
            goto L1a
        L19:
            r5 = 0
        L1a:
            if (r8 == 0) goto L21
            r6 = 2
            if (r9 != r6) goto L21
            r6 = 1
            goto L22
        L21:
            r6 = 0
        L22:
            if (r8 == 0) goto L29
            r8 = 3
            if (r9 != r8) goto L29
            r8 = 1
            goto L2a
        L29:
            r8 = 0
        L2a:
            if (r10 == r11) goto L2e
            r9 = 1
            goto L2f
        L2e:
            r9 = 0
        L2f:
            if (r3 != 0) goto L33
            if (r4 == 0) goto L34
        L33:
            r1 = 1
        L34:
            r7.f8311n = r1     // Catch: java.lang.Throwable -> L82
            com.google.android.gms.internal.ads.zzlr r10 = r7.f8310m     // Catch: java.lang.Throwable -> L82
            if (r10 != 0) goto L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L82
            return
        L3c:
            if (r4 == 0) goto L48
            r10.b5()     // Catch: android.os.RemoteException -> L42 java.lang.Throwable -> L82
            goto L48
        L42:
            r10 = move-exception
            java.lang.String r1 = "Unable to call onVideoStart()"
            com.google.android.gms.internal.ads.zzane.e(r1, r10)     // Catch: java.lang.Throwable -> L82
        L48:
            if (r5 == 0) goto L56
            com.google.android.gms.internal.ads.zzlr r10 = r7.f8310m     // Catch: android.os.RemoteException -> L50 java.lang.Throwable -> L82
            r10.n5()     // Catch: android.os.RemoteException -> L50 java.lang.Throwable -> L82
            goto L56
        L50:
            r10 = move-exception
            java.lang.String r1 = "Unable to call onVideoPlay()"
            com.google.android.gms.internal.ads.zzane.e(r1, r10)     // Catch: java.lang.Throwable -> L82
        L56:
            if (r6 == 0) goto L64
            com.google.android.gms.internal.ads.zzlr r10 = r7.f8310m     // Catch: android.os.RemoteException -> L5e java.lang.Throwable -> L82
            r10.c2()     // Catch: android.os.RemoteException -> L5e java.lang.Throwable -> L82
            goto L64
        L5e:
            r10 = move-exception
            java.lang.String r1 = "Unable to call onVideoPause()"
            com.google.android.gms.internal.ads.zzane.e(r1, r10)     // Catch: java.lang.Throwable -> L82
        L64:
            if (r8 == 0) goto L72
            com.google.android.gms.internal.ads.zzlr r8 = r7.f8310m     // Catch: android.os.RemoteException -> L6c java.lang.Throwable -> L82
            r8.s0()     // Catch: android.os.RemoteException -> L6c java.lang.Throwable -> L82
            goto L72
        L6c:
            r8 = move-exception
            java.lang.String r10 = "Unable to call onVideoEnd()"
            com.google.android.gms.internal.ads.zzane.e(r10, r8)     // Catch: java.lang.Throwable -> L82
        L72:
            if (r9 == 0) goto L80
            com.google.android.gms.internal.ads.zzlr r8 = r7.f8310m     // Catch: android.os.RemoteException -> L7a java.lang.Throwable -> L82
            r8.g1(r11)     // Catch: android.os.RemoteException -> L7a java.lang.Throwable -> L82
            goto L80
        L7a:
            r8 = move-exception
            java.lang.String r9 = "Unable to call onVideoMute()"
            com.google.android.gms.internal.ads.zzane.e(r9, r8)     // Catch: java.lang.Throwable -> L82
        L80:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L82
            return
        L82:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L82
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzarl.o7(int, int, boolean, boolean):void");
    }

    public final void p7(zzmu zzmuVar) {
        boolean z8;
        boolean z9;
        boolean z10;
        synchronized (this.f8305h) {
            z8 = zzmuVar.f9422g;
            this.f8315r = z8;
            z9 = zzmuVar.f9423h;
            this.f8316s = z9;
            z10 = zzmuVar.f9424i;
            this.f8317t = z10;
        }
        q7("initialState", CollectionUtils.b("muteStart", z8 ? "1" : "0", "customControlsRequested", z9 ? "1" : "0", "clickToExpandRequested", z10 ? "1" : "0"));
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void pause() {
        q7("pause", null);
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final int q() {
        int i8;
        synchronized (this.f8305h) {
            i8 = this.f8309l;
        }
        return i8;
    }

    final /* synthetic */ void r7(Map map) {
        this.f8304g.d("pubVideoCmd", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    @Override // com.google.android.gms.internal.ads.zzlo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t1() {
        /*
            r2 = this;
            boolean r0 = r2.I5()
            java.lang.Object r1 = r2.f8305h
            monitor-enter(r1)
            if (r0 != 0) goto L15
            boolean r0 = r2.f8317t     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            boolean r0 = r2.f8307j     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L13:
            r0 = move-exception
            goto L18
        L15:
            r0 = 0
        L16:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            return r0
        L18:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzarl.t1():boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final float u1() {
        float f8;
        synchronized (this.f8305h) {
            f8 = this.f8314q;
        }
        return f8;
    }
}
