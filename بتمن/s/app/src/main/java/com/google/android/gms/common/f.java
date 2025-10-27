package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzz;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* loaded from: classes.dex */
abstract class f extends com.google.android.gms.common.internal.zzy {

    /* renamed from: g, reason: collision with root package name */
    private final int f5923g;

    protected f(byte[] bArr) {
        Preconditions.a(bArr.length == 25);
        this.f5923g = Arrays.hashCode(bArr);
    }

    protected static byte[] T(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e8) {
            throw new AssertionError(e8);
        }
    }

    @Override // com.google.android.gms.common.internal.zzz
    public final IObjectWrapper P() {
        return ObjectWrapper.Z(Z());
    }

    abstract byte[] Z();

    public final boolean equals(Object obj) {
        IObjectWrapper iObjectWrapperP;
        if (obj != null && (obj instanceof zzz)) {
            try {
                zzz zzzVar = (zzz) obj;
                if (zzzVar.v() == this.f5923g && (iObjectWrapperP = zzzVar.P()) != null) {
                    return Arrays.equals(Z(), (byte[]) ObjectWrapper.T(iObjectWrapperP));
                }
                return false;
            } catch (RemoteException e8) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e8);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5923g;
    }

    @Override // com.google.android.gms.common.internal.zzz
    public final int v() {
        return this.f5923g;
    }
}
