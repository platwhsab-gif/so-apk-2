package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.util.Base64;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

@zzadh
/* loaded from: classes.dex */
final class jj {

    /* renamed from: a, reason: collision with root package name */
    final zzjj f6790a;

    /* renamed from: b, reason: collision with root package name */
    final String f6791b;

    /* renamed from: c, reason: collision with root package name */
    final int f6792c;

    jj(hj hjVar) {
        this(hjVar.i(), hjVar.a(), hjVar.b());
    }

    @VisibleForTesting
    private jj(zzjj zzjjVar, String str, int i8) {
        this.f6790a = zzjjVar;
        this.f6791b = str;
        this.f6792c = i8;
    }

    static jj a(String str) throws IOException {
        String[] strArrSplit = str.split("\u0000");
        if (strArrSplit.length != 3) {
            throw new IOException("Incorrect field count for QueueSeed.");
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                String str2 = new String(Base64.decode(strArrSplit[0], 0), "UTF-8");
                int i8 = Integer.parseInt(strArrSplit[1]);
                byte[] bArrDecode = Base64.decode(strArrSplit[2], 0);
                parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
                parcelObtain.setDataPosition(0);
                return new jj(zzjj.CREATOR.createFromParcel(parcelObtain), str2, i8);
            } catch (SafeParcelReader.ParseException | IllegalArgumentException | IllegalStateException e8) {
                zzbv.j().g(e8, "QueueSeed.decode");
                throw new IOException("Malformed QueueSeed encoding.", e8);
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    final String b() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                String strEncodeToString = Base64.encodeToString(this.f6791b.getBytes("UTF-8"), 0);
                String string = Integer.toString(this.f6792c);
                this.f6790a.writeToParcel(parcelObtain, 0);
                String strEncodeToString2 = Base64.encodeToString(parcelObtain.marshall(), 0);
                StringBuilder sb = new StringBuilder(String.valueOf(strEncodeToString).length() + 2 + String.valueOf(string).length() + String.valueOf(strEncodeToString2).length());
                sb.append(strEncodeToString);
                sb.append("\u0000");
                sb.append(string);
                sb.append("\u0000");
                sb.append(strEncodeToString2);
                return sb.toString();
            } catch (UnsupportedEncodingException unused) {
                zzane.a("QueueSeed encode failed because UTF-8 is not available.");
                parcelObtain.recycle();
                return "";
            }
        } finally {
            parcelObtain.recycle();
        }
    }
}
