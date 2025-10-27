package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5471g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f5472h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final PendingIntent f5473i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5474j;

    /* renamed from: k, reason: collision with root package name */
    @ShowFirstParty
    @KeepForSdk
    public static final ConnectionResult f5470k = new ConnectionResult(0);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new zzb();

    public ConnectionResult(int i8) {
        this(i8, null, null);
    }

    @SafeParcelable.Constructor
    ConnectionResult(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param PendingIntent pendingIntent, @SafeParcelable.Param String str) {
        this.f5471g = i8;
        this.f5472h = i9;
        this.f5473i = pendingIntent;
        this.f5474j = str;
    }

    public ConnectionResult(int i8, PendingIntent pendingIntent) {
        this(i8, pendingIntent, null);
    }

    public ConnectionResult(int i8, PendingIntent pendingIntent, String str) {
        this(1, i8, pendingIntent, str);
    }

    static String F(int i8) {
        if (i8 == 99) {
            return "UNFINISHED";
        }
        if (i8 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i8) {
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i8) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        StringBuilder sb = new StringBuilder(31);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i8);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public boolean C() {
        return this.f5472h == 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f5472h == connectionResult.f5472h && Objects.a(this.f5473i, connectionResult.f5473i) && Objects.a(this.f5474j, connectionResult.f5474j);
    }

    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f5472h), this.f5473i, this.f5474j);
    }

    public int r() {
        return this.f5472h;
    }

    public String t() {
        return this.f5474j;
    }

    public String toString() {
        Objects.ToStringHelper toStringHelperC = Objects.c(this);
        toStringHelperC.a("statusCode", F(this.f5472h));
        toStringHelperC.a("resolution", this.f5473i);
        toStringHelperC.a("message", this.f5474j);
        return toStringHelperC.toString();
    }

    public PendingIntent u() {
        return this.f5473i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5471g);
        SafeParcelWriter.i(parcel, 2, r());
        SafeParcelWriter.n(parcel, 3, u(), i8, false);
        SafeParcelWriter.p(parcel, 4, t(), false);
        SafeParcelWriter.b(parcel, iA);
    }

    public boolean y() {
        return (this.f5472h == 0 || this.f5473i == null) ? false : true;
    }
}
