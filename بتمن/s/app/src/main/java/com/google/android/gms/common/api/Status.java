package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5562g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f5563h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5564i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final PendingIntent f5565j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final ConnectionResult f5566k;

    /* renamed from: l, reason: collision with root package name */
    @ShowFirstParty
    @VisibleForTesting
    @KeepForSdk
    public static final Status f5555l = new Status(0);

    /* renamed from: m, reason: collision with root package name */
    @ShowFirstParty
    @KeepForSdk
    public static final Status f5556m = new Status(14);

    /* renamed from: n, reason: collision with root package name */
    @ShowFirstParty
    @KeepForSdk
    public static final Status f5557n = new Status(8);

    /* renamed from: o, reason: collision with root package name */
    @ShowFirstParty
    @KeepForSdk
    public static final Status f5558o = new Status(15);

    /* renamed from: p, reason: collision with root package name */
    @ShowFirstParty
    @KeepForSdk
    public static final Status f5559p = new Status(16);

    /* renamed from: r, reason: collision with root package name */
    @ShowFirstParty
    public static final Status f5561r = new Status(17);

    /* renamed from: q, reason: collision with root package name */
    @KeepForSdk
    public static final Status f5560q = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new zzb();

    @KeepForSdk
    public Status(int i8) {
        this(i8, (String) null);
    }

    @KeepForSdk
    Status(int i8, int i9, String str, PendingIntent pendingIntent) {
        this(i8, i9, str, pendingIntent, null);
    }

    @SafeParcelable.Constructor
    @KeepForSdk
    Status(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param String str, @SafeParcelable.Param PendingIntent pendingIntent, @SafeParcelable.Param ConnectionResult connectionResult) {
        this.f5562g = i8;
        this.f5563h = i9;
        this.f5564i = str;
        this.f5565j = pendingIntent;
        this.f5566k = connectionResult;
    }

    @KeepForSdk
    public Status(int i8, String str) {
        this(1, i8, str, null);
    }

    @KeepForSdk
    public Status(int i8, String str, PendingIntent pendingIntent) {
        this(1, i8, str, pendingIntent);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    @KeepForSdk
    @Deprecated
    public Status(ConnectionResult connectionResult, String str, int i8) {
        this(1, i8, str, connectionResult.u(), connectionResult);
    }

    public boolean C() {
        return this.f5563h <= 0;
    }

    public void F(Activity activity, int i8) throws IntentSender.SendIntentException {
        if (y()) {
            PendingIntent pendingIntent = this.f5565j;
            Preconditions.k(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i8, null, 0, 0, 0);
        }
    }

    public final String K() {
        String str = this.f5564i;
        return str != null ? str : CommonStatusCodes.a(this.f5563h);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f5562g == status.f5562g && this.f5563h == status.f5563h && Objects.a(this.f5564i, status.f5564i) && Objects.a(this.f5565j, status.f5565j) && Objects.a(this.f5566k, status.f5566k);
    }

    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f5562g), Integer.valueOf(this.f5563h), this.f5564i, this.f5565j, this.f5566k);
    }

    @Override // com.google.android.gms.common.api.Result
    @KeepForSdk
    public Status l() {
        return this;
    }

    public ConnectionResult r() {
        return this.f5566k;
    }

    public int t() {
        return this.f5563h;
    }

    public String toString() {
        Objects.ToStringHelper toStringHelperC = Objects.c(this);
        toStringHelperC.a("statusCode", K());
        toStringHelperC.a("resolution", this.f5565j);
        return toStringHelperC.toString();
    }

    public String u() {
        return this.f5564i;
    }

    @Override // android.os.Parcelable
    @KeepForSdk
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, t());
        SafeParcelWriter.p(parcel, 2, u(), false);
        SafeParcelWriter.n(parcel, 3, this.f5565j, i8, false);
        SafeParcelWriter.n(parcel, 4, r(), i8, false);
        SafeParcelWriter.i(parcel, 1000, this.f5562g);
        SafeParcelWriter.b(parcel, iA);
    }

    @VisibleForTesting
    public boolean y() {
        return this.f5565j != null;
    }
}
