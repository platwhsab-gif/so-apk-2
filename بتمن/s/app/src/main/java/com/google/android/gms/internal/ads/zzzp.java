package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzzp extends zzzk {

    /* renamed from: g, reason: collision with root package name */
    private final zzatg f10035g;

    public zzzp(zzatg zzatgVar) {
        this.f10035g = zzatgVar;
    }

    private static Bundle m7(String str) throws RemoteException {
        String strValueOf = String.valueOf(str);
        zzane.i(strValueOf.length() != 0 ? "Server parameters: ".concat(strValueOf) : new String("Server parameters: "));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e8) {
            zzane.d("", e8);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzj
    public final void J2(byte[] bArr, String str, Bundle bundle, IObjectWrapper iObjectWrapper, zzzh zzzhVar, zzxt zzxtVar) throws RemoteException {
        try {
            jl jlVar = new jl(this, zzzhVar, zzxtVar);
            zzatg zzatgVar = this.f10035g;
            new zzatf((Context) ObjectWrapper.T(iObjectWrapper), bArr, m7(str), bundle);
            jlVar.a(zzatgVar.getClass().getSimpleName().concat(" does not support interstitial."));
        } catch (Throwable th) {
            zzane.d("Adapter failed to render interstitial ad.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzj
    public final void T2(byte[] bArr, String str, Bundle bundle, IObjectWrapper iObjectWrapper, zzzf zzzfVar, zzxt zzxtVar, zzjn zzjnVar) throws RemoteException {
        try {
            il ilVar = new il(this, zzzfVar, zzxtVar);
            zzatg zzatgVar = this.f10035g;
            new zzatf((Context) ObjectWrapper.T(iObjectWrapper), bArr, m7(str), bundle);
            com.google.android.gms.ads.zzb.a(zzjnVar.f9319k, zzjnVar.f9316h, zzjnVar.f9315g);
            ilVar.a(zzatgVar.getClass().getSimpleName().concat(" does not support banner."));
        } catch (Throwable th) {
            zzane.d("Adapter failed to render banner ad.", th);
            throw new RemoteException();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.kl, com.google.android.gms.internal.ads.zzatj] */
    @Override // com.google.android.gms.internal.ads.zzzj
    public final void X4(IObjectWrapper iObjectWrapper, String str, Bundle bundle, zzzm zzzmVar) throws RemoteException {
        int i8;
        try {
            ?? klVar = new kl(this, zzzmVar);
            zzatg zzatgVar = this.f10035g;
            Context context = (Context) ObjectWrapper.T(iObjectWrapper);
            char c8 = 65535;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case -1052618729:
                    if (str.equals("native")) {
                        c8 = 3;
                        break;
                    }
                    break;
                case -239580146:
                    if (str.equals("rewarded")) {
                        c8 = 2;
                        break;
                    }
                    break;
                case 604727084:
                    if (str.equals("interstitial")) {
                        c8 = 1;
                        break;
                    }
                    break;
            }
            if (c8 == 0) {
                i8 = zzath.f8365a;
            } else if (c8 == 1) {
                i8 = zzath.f8366b;
            } else if (c8 == 2) {
                i8 = zzath.f8367c;
            } else {
                if (c8 != 3) {
                    throw new IllegalArgumentException("Internal Error");
                }
                i8 = zzath.f8368d;
            }
            zzatgVar.a(new zzati(context, i8, bundle), klVar);
        } catch (Throwable th) {
            zzane.d("Error generating signals for RTB", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzj
    public final zzzt b4() throws RemoteException {
        return zzzt.r(this.f10035g.c());
    }

    @Override // com.google.android.gms.internal.ads.zzzj
    public final zzlo getVideoController() {
        Object obj = this.f10035g;
        if (!(obj instanceof com.google.android.gms.ads.mediation.zza)) {
            return null;
        }
        try {
            return ((com.google.android.gms.ads.mediation.zza) obj).getVideoController();
        } catch (Throwable th) {
            zzane.d("", th);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzj
    public final zzzt o3() throws RemoteException {
        return zzzt.r(this.f10035g.b());
    }

    @Override // com.google.android.gms.internal.ads.zzzj
    public final void showInterstitial() throws RemoteException {
        try {
            throw null;
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }
}
