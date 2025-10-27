package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SafeParcelable.Class
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new zab();

    /* renamed from: t, reason: collision with root package name */
    @VisibleForTesting
    public static Clock f5415t = DefaultClock.d();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5416g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5417h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5418i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5419j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5420k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private Uri f5421l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5422m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private long f5423n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5424o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    List<Scope> f5425p;

    /* renamed from: q, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5426q;

    /* renamed from: r, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5427r;

    /* renamed from: s, reason: collision with root package name */
    private Set<Scope> f5428s = new HashSet();

    @SafeParcelable.Constructor
    GoogleSignInAccount(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param String str3, @SafeParcelable.Param String str4, @SafeParcelable.Param Uri uri, @SafeParcelable.Param String str5, @SafeParcelable.Param long j8, @SafeParcelable.Param String str6, @SafeParcelable.Param List<Scope> list, @SafeParcelable.Param String str7, @SafeParcelable.Param String str8) {
        this.f5416g = i8;
        this.f5417h = str;
        this.f5418i = str2;
        this.f5419j = str3;
        this.f5420k = str4;
        this.f5421l = uri;
        this.f5422m = str5;
        this.f5423n = j8;
        this.f5424o = str6;
        this.f5425p = list;
        this.f5426q = str7;
        this.f5427r = str8;
    }

    public static GoogleSignInAccount N(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l8, String str7, Set<Scope> set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l8.longValue(), Preconditions.g(str7), new ArrayList((Collection) Preconditions.k(set)), str5, str6);
    }

    public static GoogleSignInAccount U(String str) throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j8 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i8 = 0; i8 < length; i8++) {
            hashSet.add(new Scope(jSONArray.getString(i8)));
        }
        GoogleSignInAccount googleSignInAccountN = N(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j8), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountN.f5422m = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountN;
    }

    public String C() {
        return this.f5417h;
    }

    public String F() {
        return this.f5418i;
    }

    public Uri K() {
        return this.f5421l;
    }

    @KeepForSdk
    public Set<Scope> L() {
        HashSet hashSet = new HashSet(this.f5425p);
        hashSet.addAll(this.f5428s);
        return hashSet;
    }

    public String M() {
        return this.f5422m;
    }

    public Account e() {
        String str = this.f5419j;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f5424o.equals(this.f5424o) && googleSignInAccount.L().equals(L());
    }

    public int hashCode() {
        return ((this.f5424o.hashCode() + 527) * 31) + L().hashCode();
    }

    public String r() {
        return this.f5420k;
    }

    public String t() {
        return this.f5419j;
    }

    public String u() {
        return this.f5427r;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5416g);
        SafeParcelWriter.p(parcel, 2, C(), false);
        SafeParcelWriter.p(parcel, 3, F(), false);
        SafeParcelWriter.p(parcel, 4, t(), false);
        SafeParcelWriter.p(parcel, 5, r(), false);
        SafeParcelWriter.n(parcel, 6, K(), i8, false);
        SafeParcelWriter.p(parcel, 7, M(), false);
        SafeParcelWriter.l(parcel, 8, this.f5423n);
        SafeParcelWriter.p(parcel, 9, this.f5424o, false);
        SafeParcelWriter.t(parcel, 10, this.f5425p, false);
        SafeParcelWriter.p(parcel, 11, y(), false);
        SafeParcelWriter.p(parcel, 12, u(), false);
        SafeParcelWriter.b(parcel, iA);
    }

    public String y() {
        return this.f5426q;
    }
}
