package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzaiq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaiq> CREATOR = new zzair();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7906g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7907h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7908i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7909j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7910k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7911l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7912m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7913n;

    @SafeParcelable.Constructor
    public zzaiq(@SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param List<String> list, @SafeParcelable.Param boolean z10, @SafeParcelable.Param boolean z11, @SafeParcelable.Param List<String> list2) {
        this.f7906g = str;
        this.f7907h = str2;
        this.f7908i = z8;
        this.f7909j = z9;
        this.f7910k = list;
        this.f7911l = z10;
        this.f7912m = z11;
        this.f7913n = list2 == null ? new ArrayList<>() : list2;
    }

    public static zzaiq r(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        return new zzaiq(jSONObject.optString("click_string", ""), jSONObject.optString("report_url", ""), jSONObject.optBoolean("rendered_ad_enabled", false), jSONObject.optBoolean("non_malicious_reporting_enabled", false), zzamd.a(jSONObject.optJSONArray("allowed_headers"), null), jSONObject.optBoolean("protection_enabled", false), jSONObject.optBoolean("malicious_reporting_enabled", false), zzamd.a(jSONObject.optJSONArray("webview_permissions"), null));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 2, this.f7906g, false);
        SafeParcelWriter.p(parcel, 3, this.f7907h, false);
        SafeParcelWriter.c(parcel, 4, this.f7908i);
        SafeParcelWriter.c(parcel, 5, this.f7909j);
        SafeParcelWriter.r(parcel, 6, this.f7910k, false);
        SafeParcelWriter.c(parcel, 7, this.f7911l);
        SafeParcelWriter.c(parcel, 8, this.f7912m);
        SafeParcelWriter.r(parcel, 9, this.f7913n, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
