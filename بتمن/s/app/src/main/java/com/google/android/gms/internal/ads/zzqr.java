package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzqr extends NativeContentAd {

    /* renamed from: a, reason: collision with root package name */
    private final zzqo f9784a;

    /* renamed from: c, reason: collision with root package name */
    private final zzpz f9786c;

    /* renamed from: e, reason: collision with root package name */
    private final NativeAd.AdChoicesInfo f9788e;

    /* renamed from: b, reason: collision with root package name */
    private final List<NativeAd.Image> f9785b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final VideoController f9787d = new VideoController();

    public zzqr(zzqo zzqoVar) {
        zzpw zzpwVarW0;
        zzpw zzpyVar;
        IBinder iBinder;
        this.f9784a = zzqoVar;
        zzpv zzpvVar = null;
        try {
            List listA = zzqoVar.a();
            if (listA != null) {
                for (Object obj : listA) {
                    if (!(obj instanceof IBinder) || (iBinder = (IBinder) obj) == null) {
                        zzpyVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        zzpyVar = iInterfaceQueryLocalInterface instanceof zzpw ? (zzpw) iInterfaceQueryLocalInterface : new zzpy(iBinder);
                    }
                    if (zzpyVar != null) {
                        this.f9785b.add(new zzpz(zzpyVar));
                    }
                }
            }
        } catch (RemoteException e8) {
            zzane.d("", e8);
        }
        try {
            zzpwVarW0 = this.f9784a.W0();
        } catch (RemoteException e9) {
            zzane.d("", e9);
        }
        zzpz zzpzVar = zzpwVarW0 != null ? new zzpz(zzpwVarW0) : null;
        this.f9786c = zzpzVar;
        try {
            if (this.f9784a.h() != null) {
                zzpvVar = new zzpv(this.f9784a.h());
            }
        } catch (RemoteException e10) {
            zzane.d("", e10);
        }
        this.f9788e = zzpvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.ads.formats.NativeAd
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final IObjectWrapper a() {
        try {
            return this.f9784a.r();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public final CharSequence b() {
        try {
            return this.f9784a.t();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public final CharSequence c() {
        try {
            return this.f9784a.f();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public final CharSequence d() {
        try {
            return this.f9784a.d();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public final CharSequence e() {
        try {
            return this.f9784a.b();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public final List<NativeAd.Image> f() {
        return this.f9785b;
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public final NativeAd.Image g() {
        return this.f9786c;
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public final VideoController h() {
        try {
            if (this.f9784a.getVideoController() != null) {
                this.f9787d.b(this.f9784a.getVideoController());
            }
        } catch (RemoteException e8) {
            zzane.d("Exception occurred while getting video controller", e8);
        }
        return this.f9787d;
    }
}
