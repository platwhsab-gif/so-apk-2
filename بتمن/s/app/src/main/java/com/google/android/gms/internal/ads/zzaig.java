package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.ads.reward.RewardItem;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONArray;
import org.json.JSONException;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzaig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaig> CREATOR = new zzaih();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7887g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7888h;

    public zzaig(RewardItem rewardItem) {
        this(rewardItem.x(), rewardItem.o0());
    }

    @SafeParcelable.Constructor
    public zzaig(@SafeParcelable.Param String str, @SafeParcelable.Param int i8) {
        this.f7887g = str;
        this.f7888h = i8;
    }

    public static zzaig r(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new zzaig(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public static zzaig t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return r(new JSONArray(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzaig)) {
            zzaig zzaigVar = (zzaig) obj;
            if (Objects.a(this.f7887g, zzaigVar.f7887g) && Objects.a(Integer.valueOf(this.f7888h), Integer.valueOf(zzaigVar.f7888h))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.b(this.f7887g, Integer.valueOf(this.f7888h));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 2, this.f7887g, false);
        SafeParcelWriter.i(parcel, 3, this.f7888h);
        SafeParcelWriter.b(parcel, iA);
    }
}
