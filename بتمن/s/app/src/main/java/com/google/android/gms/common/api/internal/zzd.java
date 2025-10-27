package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.google.android.gms.internal.common.zzi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zzd extends Fragment implements LifecycleFragment {

    /* renamed from: k0, reason: collision with root package name */
    private static final WeakHashMap<androidx.fragment.app.d, WeakReference<zzd>> f5885k0 = new WeakHashMap<>();

    /* renamed from: h0, reason: collision with root package name */
    private final Map<String, LifecycleCallback> f5886h0 = Collections.synchronizedMap(new m.a());

    /* renamed from: i0, reason: collision with root package name */
    private int f5887i0 = 0;

    /* renamed from: j0, reason: collision with root package name */
    private Bundle f5888j0;

    public static zzd Y1(androidx.fragment.app.d dVar) {
        zzd zzdVar;
        WeakHashMap<androidx.fragment.app.d, WeakReference<zzd>> weakHashMap = f5885k0;
        WeakReference<zzd> weakReference = weakHashMap.get(dVar);
        if (weakReference != null && (zzdVar = weakReference.get()) != null) {
            return zzdVar;
        }
        try {
            zzd zzdVar2 = (zzd) dVar.o().i0("SupportLifecycleFragmentImpl");
            if (zzdVar2 == null || zzdVar2.k0()) {
                zzdVar2 = new zzd();
                dVar.o().m().d(zzdVar2, "SupportLifecycleFragmentImpl").g();
            }
            weakHashMap.put(dVar, new WeakReference<>(zzdVar2));
            return zzdVar2;
        } catch (ClassCastException e8) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void B0() {
        super.B0();
        this.f5887i0 = 5;
        Iterator<LifecycleCallback> it = this.f5886h0.values().iterator();
        while (it.hasNext()) {
            it.next().g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void R0() {
        super.R0();
        this.f5887i0 = 3;
        Iterator<LifecycleCallback> it = this.f5886h0.values().iterator();
        while (it.hasNext()) {
            it.next().h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void S0(Bundle bundle) {
        super.S0(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, LifecycleCallback> entry : this.f5886h0.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().i(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void T0() {
        super.T0();
        this.f5887i0 = 2;
        Iterator<LifecycleCallback> it = this.f5886h0.values().iterator();
        while (it.hasNext()) {
            it.next().j();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void U0() {
        super.U0();
        this.f5887i0 = 4;
        Iterator<LifecycleCallback> it = this.f5886h0.values().iterator();
        while (it.hasNext()) {
            it.next().k();
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (this.f5886h0.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        this.f5886h0.put(str, lifecycleCallback);
        if (this.f5887i0 > 0) {
            new zzi(Looper.getMainLooper()).post(new t0(this, lifecycleCallback, str));
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final <T extends LifecycleCallback> T b(String str, Class<T> cls) {
        return cls.cast(this.f5886h0.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final /* synthetic */ Activity c() {
        return j();
    }

    @Override // androidx.fragment.app.Fragment
    public final void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.g(str, fileDescriptor, printWriter, strArr);
        Iterator<LifecycleCallback> it = this.f5886h0.values().iterator();
        while (it.hasNext()) {
            it.next().a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void r0(int i8, int i9, Intent intent) {
        super.r0(i8, i9, intent);
        Iterator<LifecycleCallback> it = this.f5886h0.values().iterator();
        while (it.hasNext()) {
            it.next().e(i8, i9, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        this.f5887i0 = 1;
        this.f5888j0 = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f5886h0.entrySet()) {
            entry.getValue().f(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }
}
