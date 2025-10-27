package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
final class q7 {
    public static zzayv a(zzawy zzawyVar) throws GeneralSecurityException {
        int i8 = r7.f7073b[zzawyVar.ordinal()];
        if (i8 == 1) {
            return zzayv.NIST_P256;
        }
        if (i8 == 2) {
            return zzayv.NIST_P384;
        }
        if (i8 == 3) {
            return zzayv.NIST_P521;
        }
        String strValueOf = String.valueOf(zzawyVar);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
        sb.append("unknown curve type: ");
        sb.append(strValueOf);
        throw new GeneralSecurityException(sb.toString());
    }

    public static zzayw b(zzawk zzawkVar) throws GeneralSecurityException {
        int i8 = r7.f7074c[zzawkVar.ordinal()];
        if (i8 == 1) {
            return zzayw.UNCOMPRESSED;
        }
        if (i8 == 2) {
            return zzayw.COMPRESSED;
        }
        String strValueOf = String.valueOf(zzawkVar);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
        sb.append("unknown point format: ");
        sb.append(strValueOf);
        throw new GeneralSecurityException(sb.toString());
    }

    public static String c(zzaxa zzaxaVar) throws NoSuchAlgorithmException {
        int i8 = r7.f7072a[zzaxaVar.ordinal()];
        if (i8 == 1) {
            return "HmacSha1";
        }
        if (i8 == 2) {
            return "HmacSha256";
        }
        if (i8 == 3) {
            return "HmacSha512";
        }
        String strValueOf = String.valueOf(zzaxaVar);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 27);
        sb.append("hash unsupported for HMAC: ");
        sb.append(strValueOf);
        throw new NoSuchAlgorithmException(sb.toString());
    }

    public static void d(zzawq zzawqVar) throws GeneralSecurityException {
        zzayt.d(a(zzawqVar.w().w()));
        c(zzawqVar.w().x());
        if (zzawqVar.y() == zzawk.UNKNOWN_FORMAT) {
            throw new GeneralSecurityException("unknown EC point format");
        }
        zzauo.b(zzawqVar.x().w());
    }
}
