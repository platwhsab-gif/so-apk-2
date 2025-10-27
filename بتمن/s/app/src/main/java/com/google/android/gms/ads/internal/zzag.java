package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaki;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzce;
import com.google.android.gms.internal.ads.zzch;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

@zzadh
/* loaded from: classes.dex */
public final class zzag implements zzce, Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final List<Object[]> f5203g;

    /* renamed from: h, reason: collision with root package name */
    private final AtomicReference<zzce> f5204h;

    /* renamed from: i, reason: collision with root package name */
    private Context f5205i;

    /* renamed from: j, reason: collision with root package name */
    private zzang f5206j;

    /* renamed from: k, reason: collision with root package name */
    private CountDownLatch f5207k;

    private zzag(Context context, zzang zzangVar) {
        this.f5203g = new Vector();
        this.f5204h = new AtomicReference<>();
        this.f5207k = new CountDownLatch(1);
        this.f5205i = context;
        this.f5206j = zzangVar;
        zzkb.b();
        if (zzamu.y()) {
            zzaki.b(this);
        } else {
            run();
        }
    }

    public zzag(zzbw zzbwVar) {
        this(zzbwVar.f5313i, zzbwVar.f5315k);
    }

    private static Context g(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    private final boolean h() {
        try {
            this.f5207k.await();
            return true;
        } catch (InterruptedException e8) {
            zzane.e("Interrupted during GADSignals creation.", e8);
            return false;
        }
    }

    private final void i() {
        if (this.f5203g.isEmpty()) {
            return;
        }
        for (Object[] objArr : this.f5203g) {
            if (objArr.length == 1) {
                this.f5204h.get().e((MotionEvent) objArr[0]);
            } else if (objArr.length == 3) {
                this.f5204h.get().d(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        this.f5203g.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final String a(Context context, String str, View view) {
        return f(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final String b(Context context) {
        zzce zzceVar;
        if (!h() || (zzceVar = this.f5204h.get()) == null) {
            return "";
        }
        i();
        return zzceVar.b(g(context));
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final void c(View view) {
        zzce zzceVar = this.f5204h.get();
        if (zzceVar != null) {
            zzceVar.c(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final void d(int i8, int i9, int i10) {
        zzce zzceVar = this.f5204h.get();
        if (zzceVar == null) {
            this.f5203g.add(new Object[]{Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10)});
        } else {
            i();
            zzceVar.d(i8, i9, i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final void e(MotionEvent motionEvent) {
        zzce zzceVar = this.f5204h.get();
        if (zzceVar == null) {
            this.f5203g.add(new Object[]{motionEvent});
        } else {
            i();
            zzceVar.e(motionEvent);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final String f(Context context, String str, View view, Activity activity) {
        zzce zzceVar;
        if (!h() || (zzceVar = this.f5204h.get()) == null) {
            return "";
        }
        i();
        return zzceVar.f(g(context), str, view, activity);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z8 = false;
        try {
            boolean z9 = this.f5206j.f8155j;
            if (!((Boolean) zzkb.g().c(zznk.f9510l1)).booleanValue() && z9) {
                z8 = true;
            }
            this.f5204h.set(zzch.q(this.f5206j.f8152g, g(this.f5205i), z8));
        } finally {
            this.f5207k.countDown();
            this.f5205i = null;
            this.f5206j = null;
        }
    }
}
