package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@zzadh
/* loaded from: classes.dex */
public final class zzxh implements zzww {

    /* renamed from: a, reason: collision with root package name */
    private final zzaef f9972a;

    /* renamed from: b, reason: collision with root package name */
    private final zzxn f9973b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f9974c;

    /* renamed from: d, reason: collision with root package name */
    private final zzwy f9975d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f9976e;

    /* renamed from: f, reason: collision with root package name */
    private final long f9977f;

    /* renamed from: g, reason: collision with root package name */
    private final long f9978g;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f9983l;

    /* renamed from: m, reason: collision with root package name */
    private final String f9984m;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f9986o;

    /* renamed from: i, reason: collision with root package name */
    private final Object f9980i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private boolean f9981j = false;

    /* renamed from: k, reason: collision with root package name */
    private final Map<zzanz<zzxe>, zzxb> f9982k = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    private List<zzxe> f9985n = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final int f9979h = 2;

    public zzxh(Context context, zzaef zzaefVar, zzxn zzxnVar, zzwy zzwyVar, boolean z8, boolean z9, String str, long j8, long j9, int i8, boolean z10) {
        this.f9974c = context;
        this.f9972a = zzaefVar;
        this.f9973b = zzxnVar;
        this.f9975d = zzwyVar;
        this.f9976e = z8;
        this.f9983l = z9;
        this.f9984m = str;
        this.f9977f = j8;
        this.f9978g = j9;
        this.f9986o = z10;
    }

    private final void d(zzanz<zzxe> zzanzVar) {
        zzakk.f8052h.post(new dl(this, zzanzVar));
    }

    private final zzxe i(List<zzanz<zzxe>> list) {
        zzxe zzxeVar;
        synchronized (this.f9980i) {
            if (this.f9981j) {
                return new zzxe(-1);
            }
            for (zzanz<zzxe> zzanzVar : list) {
                try {
                    zzxeVar = zzanzVar.get();
                    this.f9985n.add(zzxeVar);
                } catch (InterruptedException | ExecutionException e8) {
                    zzane.e("Exception while processing an adapter; continuing with other adapters", e8);
                }
                if (zzxeVar != null && zzxeVar.f9965a == 0) {
                    d(zzanzVar);
                    return zzxeVar;
                }
            }
            d(null);
            return new zzxe(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: all -> 0x006d, TimeoutException -> 0x006f, RemoteException | InterruptedException | ExecutionException | TimeoutException -> 0x0071, ExecutionException -> 0x0073, InterruptedException -> 0x0075, TryCatch #4 {all -> 0x006d, blocks: (B:19:0x003d, B:21:0x0043, B:22:0x0047, B:24:0x0051, B:26:0x0058, B:28:0x005c, B:30:0x0060, B:32:0x0066, B:23:0x004a, B:43:0x0076), top: B:58:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.android.gms.internal.ads.zzxe j(java.util.List<com.google.android.gms.internal.ads.zzanz<com.google.android.gms.internal.ads.zzxe>> r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f9980i
            monitor-enter(r0)
            boolean r1 = r13.f9981j     // Catch: java.lang.Throwable -> La5
            r2 = -1
            if (r1 == 0) goto Lf
            com.google.android.gms.internal.ads.zzxe r14 = new com.google.android.gms.internal.ads.zzxe     // Catch: java.lang.Throwable -> La5
            r14.<init>(r2)     // Catch: java.lang.Throwable -> La5
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La5
            return r14
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La5
            com.google.android.gms.internal.ads.zzwy r0 = r13.f9975d
            long r0 = r0.f9931n
            r3 = -1
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 == 0) goto L1b
            goto L1d
        L1b:
            r0 = 10000(0x2710, double:4.9407E-320)
        L1d:
            java.util.Iterator r14 = r14.iterator()
            r3 = 0
            r4 = r3
        L23:
            boolean r5 = r14.hasNext()
            if (r5 == 0) goto L98
            java.lang.Object r5 = r14.next()
            com.google.android.gms.internal.ads.zzanz r5 = (com.google.android.gms.internal.ads.zzanz) r5
            com.google.android.gms.common.util.Clock r6 = com.google.android.gms.ads.internal.zzbv.m()
            long r6 = r6.b()
            r8 = 0
            int r10 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r10 != 0) goto L4a
            boolean r10 = r5.isDone()     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            if (r10 == 0) goto L4a
            java.lang.Object r10 = r5.get()     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
        L47:
            com.google.android.gms.internal.ads.zzxe r10 = (com.google.android.gms.internal.ads.zzxe) r10     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            goto L51
        L4a:
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            java.lang.Object r10 = r5.get(r0, r10)     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            goto L47
        L51:
            java.util.List<com.google.android.gms.internal.ads.zzxe> r11 = r13.f9985n     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            r11.add(r10)     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            if (r10 == 0) goto L7b
            int r11 = r10.f9965a     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            if (r11 != 0) goto L7b
            com.google.android.gms.internal.ads.zzxw r11 = r10.f9970f     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            if (r11 == 0) goto L7b
            int r12 = r11.Z5()     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            if (r12 <= r2) goto L7b
            int r2 = r11.Z5()     // Catch: java.lang.Throwable -> L6d java.util.concurrent.TimeoutException -> L6f android.os.RemoteException -> L71 java.util.concurrent.ExecutionException -> L73 java.lang.InterruptedException -> L75
            r3 = r5
            r4 = r10
            goto L7b
        L6d:
            r14 = move-exception
            goto L8a
        L6f:
            r5 = move-exception
            goto L76
        L71:
            r5 = move-exception
            goto L76
        L73:
            r5 = move-exception
            goto L76
        L75:
            r5 = move-exception
        L76:
            java.lang.String r10 = "Exception while processing an adapter; continuing with other adapters"
            com.google.android.gms.internal.ads.zzane.e(r10, r5)     // Catch: java.lang.Throwable -> L6d
        L7b:
            com.google.android.gms.common.util.Clock r5 = com.google.android.gms.ads.internal.zzbv.m()
            long r10 = r5.b()
            long r10 = r10 - r6
            long r0 = r0 - r10
            long r0 = java.lang.Math.max(r0, r8)
            goto L23
        L8a:
            com.google.android.gms.common.util.Clock r2 = com.google.android.gms.ads.internal.zzbv.m()
            long r2 = r2.b()
            long r2 = r2 - r6
            long r0 = r0 - r2
            java.lang.Math.max(r0, r8)
            throw r14
        L98:
            r13.d(r3)
            if (r4 != 0) goto La4
            com.google.android.gms.internal.ads.zzxe r14 = new com.google.android.gms.internal.ads.zzxe
            r0 = 1
            r14.<init>(r0)
            return r14
        La4:
            return r4
        La5:
            r14 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La5
            goto La9
        La8:
            throw r14
        La9:
            goto La8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxh.j(java.util.List):com.google.android.gms.internal.ads.zzxe");
    }

    @Override // com.google.android.gms.internal.ads.zzww
    public final zzxe a(List<zzwx> list) {
        zzane.f("Starting mediation.");
        ArrayList arrayList = new ArrayList();
        zzjn zzjnVar = this.f9972a.f7589j;
        int[] iArr = new int[2];
        if (zzjnVar.f9321m != null) {
            zzbv.y();
            if (zzxg.e(this.f9984m, iArr)) {
                int i8 = 0;
                int i9 = iArr[0];
                int i10 = iArr[1];
                zzjn[] zzjnVarArr = zzjnVar.f9321m;
                int length = zzjnVarArr.length;
                while (true) {
                    if (i8 >= length) {
                        break;
                    }
                    zzjn zzjnVar2 = zzjnVarArr[i8];
                    if (i9 == zzjnVar2.f9319k && i10 == zzjnVar2.f9316h) {
                        zzjnVar = zzjnVar2;
                        break;
                    }
                    i8++;
                }
            }
        }
        Iterator<zzwx> it = list.iterator();
        while (it.hasNext()) {
            zzwx next = it.next();
            String strValueOf = String.valueOf(next.f9898b);
            zzane.h(strValueOf.length() != 0 ? "Trying mediation network: ".concat(strValueOf) : new String("Trying mediation network: "));
            for (Iterator<String> it2 = next.f9899c.iterator(); it2.hasNext(); it2 = it2) {
                String next2 = it2.next();
                Context context = this.f9974c;
                zzxn zzxnVar = this.f9973b;
                zzwy zzwyVar = this.f9975d;
                zzaef zzaefVar = this.f9972a;
                ArrayList arrayList2 = arrayList;
                zzxb zzxbVar = new zzxb(context, next2, zzxnVar, zzwyVar, next, zzaefVar.f7587i, zzjnVar, zzaefVar.f7596q, this.f9976e, this.f9983l, zzaefVar.E, zzaefVar.f7599t, zzaefVar.F, zzaefVar.f7580d0, this.f9986o);
                zzanz<zzxe> zzanzVarA = zzaki.a(new cl(this, zzxbVar));
                this.f9982k.put(zzanzVarA, zzxbVar);
                arrayList2.add(zzanzVarA);
                it = it;
                arrayList = arrayList2;
            }
        }
        ArrayList arrayList3 = arrayList;
        return this.f9979h != 2 ? i(arrayList3) : j(arrayList3);
    }

    @Override // com.google.android.gms.internal.ads.zzww
    public final List<zzxe> b() {
        return this.f9985n;
    }

    @Override // com.google.android.gms.internal.ads.zzww
    public final void cancel() {
        synchronized (this.f9980i) {
            this.f9981j = true;
            Iterator<zzxb> it = this.f9982k.values().iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }
}
