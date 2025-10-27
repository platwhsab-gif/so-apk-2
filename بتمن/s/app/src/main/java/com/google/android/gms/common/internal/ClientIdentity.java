package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ClientIdentity extends AbstractSafeParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new zaa();

    /* renamed from: g, reason: collision with root package name */
    @KeepForSdk
    @SafeParcelable.Field
    public final int f5968g;

    /* renamed from: h, reason: collision with root package name */
    @KeepForSdk
    @SafeParcelable.Field
    public final String f5969h;

    @SafeParcelable.Constructor
    public ClientIdentity(@SafeParcelable.Param int i8, @SafeParcelable.Param String str) {
        this.f5968g = i8;
        this.f5969h = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f5968g == this.f5968g && Objects.a(clientIdentity.f5969h, this.f5969h);
    }

    public final int hashCode() {
        return this.f5968g;
    }

    public final String toString() {
        int i8 = this.f5968g;
        String str = this.f5969h;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(i8);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5968g);
        SafeParcelWriter.p(parcel, 2, this.f5969h, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
