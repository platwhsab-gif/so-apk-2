package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzael extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzael> CREATOR = new zzaem();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7657g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7658h;

    public zzael() {
        this(false, Collections.emptyList());
    }

    @SafeParcelable.Constructor
    public zzael(@SafeParcelable.Param boolean z8, @SafeParcelable.Param List<String> list) {
        this.f7657g = z8;
        this.f7658h = list;
    }

    public static zzael r(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new zzael();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reporting_urls");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i8 = 0; i8 < jSONArrayOptJSONArray.length(); i8++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray.getString(i8));
                } catch (JSONException e8) {
                    zzane.e("Error grabbing url from json.", e8);
                }
            }
        }
        return new zzael(jSONObject.optBoolean("enable_protection"), arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 2, this.f7657g);
        SafeParcelWriter.r(parcel, 3, this.f7658h, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
