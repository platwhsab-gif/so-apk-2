package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzqn extends NativeAppInstallAd {

    /* renamed from: a, reason: collision with root package name */
    private final zzqk f9779a;

    /* renamed from: c, reason: collision with root package name */
    private final zzpz f9781c;

    /* renamed from: e, reason: collision with root package name */
    private final NativeAd.AdChoicesInfo f9783e;

    /* renamed from: b, reason: collision with root package name */
    private final List<NativeAd.Image> f9780b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final VideoController f9782d = new VideoController();

    public zzqn(zzqk zzqkVar) {
        zzpw zzpwVarM;
        zzpw zzpyVar;
        IBinder iBinder;
        this.f9779a = zzqkVar;
        zzpv zzpvVar = null;
        try {
            List listA = zzqkVar.a();
            if (listA != null) {
                for (Object obj : listA) {
                    if (!(obj instanceof IBinder) || (iBinder = (IBinder) obj) == null) {
                        zzpyVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        zzpyVar = iInterfaceQueryLocalInterface instanceof zzpw ? (zzpw) iInterfaceQueryLocalInterface : new zzpy(iBinder);
                    }
                    if (zzpyVar != null) {
                        this.f9780b.add(new zzpz(zzpyVar));
                    }
                }
            }
        } catch (RemoteException e8) {
            zzane.d("", e8);
        }
        try {
            zzpwVarM = this.f9779a.m();
        } catch (RemoteException e9) {
            zzane.d("", e9);
        }
        zzpz zzpzVar = zzpwVarM != null ? new zzpz(zzpwVarM) : null;
        this.f9781c = zzpzVar;
        try {
            if (this.f9779a.h() != null) {
                zzpvVar = new zzpv(this.f9779a.h());
            }
        } catch (RemoteException e10) {
            zzane.d("", e10);
        }
        this.f9783e = zzpvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.ads.formats.NativeAd
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final IObjectWrapper a() {
        try {
            return this.f9779a.r();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final CharSequence b() {
        try {
            return this.f9779a.f();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final CharSequence c() {
        try {
            return this.f9779a.d();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final CharSequence d() {
        try {
            return this.f9779a.b();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final NativeAd.Image e() {
        return this.f9781c;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final List<NativeAd.Image> f() {
        return this.f9780b;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final CharSequence g() {
        try {
            return this.f9779a.k();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final Double h() {
        try {
            double dO = this.f9779a.o();
            if (dO == -1.0d) {
                return null;
            }
            return Double.valueOf(dO);
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final CharSequence i() {
        try {
            return this.f9779a.u();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public final VideoController j() {
        try {
            if (this.f9779a.getVideoController() != null) {
                this.f9782d.b(this.f9779a.getVideoController());
            }
        } catch (RemoteException e8) {
            zzane.d("Exception occurred while getting video controller", e8);
        }
        return this.f9782d;
    }
}
