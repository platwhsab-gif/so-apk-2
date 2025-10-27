package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new zao();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6214g;

    /* renamed from: h, reason: collision with root package name */
    private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> f6215h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6216i;

    @SafeParcelable.Constructor
    zan(@SafeParcelable.Param int i8, @SafeParcelable.Param ArrayList<zal> arrayList, @SafeParcelable.Param String str) {
        this.f6214g = i8;
        HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> map = new HashMap<>();
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            zal zalVar = arrayList.get(i9);
            String str2 = zalVar.f6209h;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) Preconditions.k(zalVar.f6210i)).size();
            for (int i10 = 0; i10 < size2; i10++) {
                zam zamVar = zalVar.f6210i.get(i10);
                map2.put(zamVar.f6212h, zamVar.f6213i);
            }
            map.put(str2, map2);
        }
        this.f6215h = map;
        this.f6216i = (String) Preconditions.k(str);
        u();
    }

    public final String r() {
        return this.f6216i;
    }

    public final Map<String, FastJsonResponse.Field<?, ?>> t(String str) {
        return this.f6215h.get(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f6215h.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f6215h.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    public final void u() {
        Iterator<String> it = this.f6215h.keySet().iterator();
        while (it.hasNext()) {
            Map<String, FastJsonResponse.Field<?, ?>> map = this.f6215h.get(it.next());
            Iterator<String> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                map.get(it2.next()).K(this);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6214g);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f6215h.keySet()) {
            arrayList.add(new zal(str, this.f6215h.get(str)));
        }
        SafeParcelWriter.t(parcel, 2, arrayList, false);
        SafeParcelWriter.p(parcel, 3, this.f6216i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
