package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@VisibleForTesting
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new zaq();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    private final int f6201g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final Parcel f6202h;

    /* renamed from: i, reason: collision with root package name */
    private final int f6203i = 2;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final zan f6204j;

    /* renamed from: k, reason: collision with root package name */
    private final String f6205k;

    /* renamed from: l, reason: collision with root package name */
    private int f6206l;

    /* renamed from: m, reason: collision with root package name */
    private int f6207m;

    @SafeParcelable.Constructor
    SafeParcelResponse(@SafeParcelable.Param int i8, @SafeParcelable.Param Parcel parcel, @SafeParcelable.Param zan zanVar) {
        this.f6201g = i8;
        this.f6202h = (Parcel) Preconditions.k(parcel);
        this.f6204j = zanVar;
        this.f6205k = zanVar == null ? null : zanVar.r();
        this.f6206l = 2;
    }

    private final void k(StringBuilder sb, Map<String, FastJsonResponse.Field<?, ?>> map, Parcel parcel) {
        Object objC;
        String strA;
        String str;
        Object objValueOf;
        Object objG;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, FastJsonResponse.Field<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().r(), entry);
        }
        sb.append('{');
        int iG = SafeParcelReader.G(parcel);
        boolean z8 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.v(iZ));
            if (entry2 != null) {
                if (z8) {
                    sb.append(",");
                }
                String str2 = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str2);
                sb.append("\":");
                if (field.L()) {
                    int i8 = field.f6173j;
                    switch (i8) {
                        case 0:
                            objValueOf = Integer.valueOf(SafeParcelReader.B(parcel, iZ));
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 1:
                            objValueOf = SafeParcelReader.c(parcel, iZ);
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 2:
                            objValueOf = Long.valueOf(SafeParcelReader.C(parcel, iZ));
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 3:
                            objValueOf = Float.valueOf(SafeParcelReader.y(parcel, iZ));
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 4:
                            objValueOf = Double.valueOf(SafeParcelReader.x(parcel, iZ));
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 5:
                            objValueOf = SafeParcelReader.a(parcel, iZ);
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 6:
                            objValueOf = Boolean.valueOf(SafeParcelReader.w(parcel, iZ));
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 7:
                            objValueOf = SafeParcelReader.p(parcel, iZ);
                            objG = FastJsonResponse.g(field, objValueOf);
                            m(sb, field, objG);
                            break;
                        case 8:
                        case 9:
                            objG = FastJsonResponse.g(field, SafeParcelReader.g(parcel, iZ));
                            m(sb, field, objG);
                            break;
                        case 10:
                            Bundle bundleF = SafeParcelReader.f(parcel, iZ);
                            HashMap map2 = new HashMap();
                            for (String str3 : bundleF.keySet()) {
                                map2.put(str3, (String) Preconditions.k(bundleF.getString(str3)));
                            }
                            objG = FastJsonResponse.g(field, map2);
                            m(sb, field, objG);
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i8);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                } else {
                    if (field.f6174k) {
                        sb.append("[");
                        switch (field.f6173j) {
                            case 0:
                                ArrayUtils.e(sb, SafeParcelReader.j(parcel, iZ));
                                break;
                            case 1:
                                ArrayUtils.g(sb, SafeParcelReader.d(parcel, iZ));
                                break;
                            case 2:
                                ArrayUtils.f(sb, SafeParcelReader.l(parcel, iZ));
                                break;
                            case 3:
                                ArrayUtils.d(sb, SafeParcelReader.i(parcel, iZ));
                                break;
                            case 4:
                                ArrayUtils.c(sb, SafeParcelReader.h(parcel, iZ));
                                break;
                            case 5:
                                ArrayUtils.g(sb, SafeParcelReader.b(parcel, iZ));
                                break;
                            case 6:
                                ArrayUtils.h(sb, SafeParcelReader.e(parcel, iZ));
                                break;
                            case 7:
                                ArrayUtils.i(sb, SafeParcelReader.q(parcel, iZ));
                                break;
                            case 8:
                            case 9:
                            case 10:
                                throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            case 11:
                                Parcel[] parcelArrN = SafeParcelReader.n(parcel, iZ);
                                int length = parcelArrN.length;
                                for (int i9 = 0; i9 < length; i9++) {
                                    if (i9 > 0) {
                                        sb.append(",");
                                    }
                                    parcelArrN[i9].setDataPosition(0);
                                    k(sb, field.F(), parcelArrN[i9]);
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out.");
                        }
                        str = "]";
                    } else {
                        switch (field.f6173j) {
                            case 0:
                                sb.append(SafeParcelReader.B(parcel, iZ));
                                break;
                            case 1:
                                objC = SafeParcelReader.c(parcel, iZ);
                                sb.append(objC);
                                break;
                            case 2:
                                sb.append(SafeParcelReader.C(parcel, iZ));
                                break;
                            case 3:
                                sb.append(SafeParcelReader.y(parcel, iZ));
                                break;
                            case 4:
                                sb.append(SafeParcelReader.x(parcel, iZ));
                                break;
                            case 5:
                                objC = SafeParcelReader.a(parcel, iZ);
                                sb.append(objC);
                                break;
                            case 6:
                                sb.append(SafeParcelReader.w(parcel, iZ));
                                break;
                            case 7:
                                String strP = SafeParcelReader.p(parcel, iZ);
                                sb.append("\"");
                                strA = JsonUtils.a(strP);
                                sb.append(strA);
                                sb.append("\"");
                                break;
                            case 8:
                                byte[] bArrG = SafeParcelReader.g(parcel, iZ);
                                sb.append("\"");
                                strA = Base64Utils.a(bArrG);
                                sb.append(strA);
                                sb.append("\"");
                                break;
                            case 9:
                                byte[] bArrG2 = SafeParcelReader.g(parcel, iZ);
                                sb.append("\"");
                                strA = Base64Utils.b(bArrG2);
                                sb.append(strA);
                                sb.append("\"");
                                break;
                            case 10:
                                Bundle bundleF2 = SafeParcelReader.f(parcel, iZ);
                                Set<String> setKeySet = bundleF2.keySet();
                                sb.append("{");
                                boolean z9 = true;
                                for (String str4 : setKeySet) {
                                    if (!z9) {
                                        sb.append(",");
                                    }
                                    sb.append("\"");
                                    sb.append(str4);
                                    sb.append("\":\"");
                                    sb.append(JsonUtils.a(bundleF2.getString(str4)));
                                    sb.append("\"");
                                    z9 = false;
                                }
                                str = "}";
                                break;
                            case 11:
                                Parcel parcelM = SafeParcelReader.m(parcel, iZ);
                                parcelM.setDataPosition(0);
                                k(sb, field.F(), parcelM);
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out");
                        }
                    }
                    sb.append(str);
                }
                z8 = true;
            }
        }
        if (parcel.dataPosition() == iG) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(iG);
        throw new SafeParcelReader.ParseException(sb3.toString(), parcel);
    }

    private static final void l(StringBuilder sb, int i8, Object obj) {
        switch (i8) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(JsonUtils.a(Preconditions.k(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(Base64Utils.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(Base64Utils.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                MapUtils.a(sb, (HashMap) Preconditions.k(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown type = ");
                sb2.append(i8);
                throw new IllegalArgumentException(sb2.toString());
        }
    }

    private static final void m(StringBuilder sb, FastJsonResponse.Field<?, ?> field, Object obj) {
        if (!field.f6172i) {
            l(sb, field.f6171h, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (i8 != 0) {
                sb.append(",");
            }
            l(sb, field.f6171h, arrayList.get(i8));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map<String, FastJsonResponse.Field<?, ?>> a() {
        zan zanVar = this.f6204j;
        if (zanVar == null) {
            return null;
        }
        return zanVar.t((String) Preconditions.k(this.f6205k));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object c(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean e(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel j() {
        int i8 = this.f6206l;
        if (i8 != 0) {
            if (i8 == 1) {
                SafeParcelWriter.b(this.f6202h, this.f6207m);
            }
            return this.f6202h;
        }
        int iA = SafeParcelWriter.a(this.f6202h);
        this.f6207m = iA;
        SafeParcelWriter.b(this.f6202h, iA);
        this.f6206l = 2;
        return this.f6202h;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        Preconditions.l(this.f6204j, "Cannot convert to JSON on client side.");
        Parcel parcelJ = j();
        parcelJ.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        k(sb, (Map) Preconditions.k(this.f6204j.t((String) Preconditions.k(this.f6205k))), parcelJ);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6201g);
        SafeParcelWriter.m(parcel, 2, j(), false);
        SafeParcelWriter.n(parcel, 3, this.f6203i != 0 ? this.f6204j : null, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
