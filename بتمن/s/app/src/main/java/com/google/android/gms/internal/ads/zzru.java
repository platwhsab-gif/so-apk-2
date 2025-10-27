package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzru extends UnifiedNativeAd {

    /* renamed from: a, reason: collision with root package name */
    private final zzrr f9808a;

    /* renamed from: c, reason: collision with root package name */
    private final zzpz f9810c;

    /* renamed from: e, reason: collision with root package name */
    private final NativeAd.AdChoicesInfo f9812e;

    /* renamed from: b, reason: collision with root package name */
    private final List<NativeAd.Image> f9809b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final VideoController f9811d = new VideoController();

    public zzru(zzrr zzrrVar) {
        zzpw zzpwVarM;
        zzpw zzpyVar;
        IBinder iBinder;
        this.f9808a = zzrrVar;
        zzpv zzpvVar = null;
        try {
            List listA = zzrrVar.a();
            if (listA != null) {
                for (Object obj : listA) {
                    if (!(obj instanceof IBinder) || (iBinder = (IBinder) obj) == null) {
                        zzpyVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        zzpyVar = iInterfaceQueryLocalInterface instanceof zzpw ? (zzpw) iInterfaceQueryLocalInterface : new zzpy(iBinder);
                    }
                    if (zzpyVar != null) {
                        this.f9809b.add(new zzpz(zzpyVar));
                    }
                }
            }
        } catch (RemoteException e8) {
            zzane.d("", e8);
        }
        try {
            zzpwVarM = this.f9808a.m();
        } catch (RemoteException e9) {
            zzane.d("", e9);
        }
        zzpz zzpzVar = zzpwVarM != null ? new zzpz(zzpwVarM) : null;
        this.f9810c = zzpzVar;
        try {
            if (this.f9808a.h() != null) {
                zzpvVar = new zzpv(this.f9808a.h());
            }
        } catch (RemoteException e10) {
            zzane.d("", e10);
        }
        this.f9812e = zzpvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final IObjectWrapper k() {
        try {
            return this.f9808a.r();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final String a() {
        try {
            return this.f9808a.t();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final String b() {
        try {
            return this.f9808a.f();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final String c() {
        try {
            return this.f9808a.d();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final String d() {
        try {
            return this.f9808a.b();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final NativeAd.Image e() {
        return this.f9810c;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final List<NativeAd.Image> f() {
        return this.f9809b;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final String g() {
        try {
            return this.f9808a.k();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final Double h() {
        try {
            double dO = this.f9808a.o();
            if (dO == -1.0d) {
                return null;
            }
            return Double.valueOf(dO);
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final String i() {
        try {
            return this.f9808a.u();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final VideoController j() {
        try {
            if (this.f9808a.getVideoController() != null) {
                this.f9811d.b(this.f9808a.getVideoController());
            }
        } catch (RemoteException e8) {
            zzane.d("Exception occurred while getting video controller", e8);
        }
        return this.f9811d;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final Object l() {
        try {
            IObjectWrapper iObjectWrapperC = this.f9808a.c();
            if (iObjectWrapperC != null) {
                return ObjectWrapper.T(iObjectWrapperC);
            }
            return null;
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }
}
