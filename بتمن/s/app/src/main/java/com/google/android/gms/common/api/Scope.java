package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new zza();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5553g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5554h;

    @SafeParcelable.Constructor
    Scope(@SafeParcelable.Param int i8, @SafeParcelable.Param String str) {
        Preconditions.h(str, "scopeUri must not be null or empty");
        this.f5553g = i8;
        this.f5554h = str;
    }

    public Scope(String str) {
        this(1, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f5554h.equals(((Scope) obj).f5554h);
        }
        return false;
    }

    public int hashCode() {
        return this.f5554h.hashCode();
    }

    @KeepForSdk
    public String r() {
        return this.f5554h;
    }

    public String toString() {
        return this.f5554h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5553g);
        SafeParcelWriter.p(parcel, 2, r(), false);
        SafeParcelWriter.b(parcel, iA);
    }
}
