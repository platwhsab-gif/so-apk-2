package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

@zzadh
/* loaded from: classes.dex */
public final class zzhx {

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    zzen f9136a;

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    boolean f9137b;

    public zzhx() {
    }

    public zzhx(Context context) {
        zznk.a(context);
        if (((Boolean) zzkb.g().c(zznk.f9531o4)).booleanValue()) {
            try {
                this.f9136a = zzeo.m7(DynamiteModule.e(context, DynamiteModule.f6301b, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.ads.clearcut.DynamiteClearcutLogger"));
                ObjectWrapper.Z(context);
                this.f9136a.i2(ObjectWrapper.Z(context), "GMA_SDK");
                this.f9137b = true;
            } catch (RemoteException | DynamiteModule.LoadingException | NullPointerException unused) {
                zzane.f("Cannot dynamite load clearcut");
            }
        }
    }

    public zzhx(Context context, String str, String str2) {
        zznk.a(context);
        try {
            this.f9136a = zzeo.m7(DynamiteModule.e(context, DynamiteModule.f6301b, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.ads.clearcut.DynamiteClearcutLogger"));
            ObjectWrapper.Z(context);
            this.f9136a.m4(ObjectWrapper.Z(context), str, null);
            this.f9137b = true;
        } catch (RemoteException | DynamiteModule.LoadingException | NullPointerException unused) {
            zzane.f("Cannot dynamite load clearcut");
        }
    }

    public final zzhz a(byte[] bArr) {
        return new zzhz(this, bArr);
    }
}
