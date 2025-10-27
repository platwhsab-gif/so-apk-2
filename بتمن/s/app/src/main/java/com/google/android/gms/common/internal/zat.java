package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new zau();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6095g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final Account f6096h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6097i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final GoogleSignInAccount f6098j;

    @SafeParcelable.Constructor
    zat(@SafeParcelable.Param int i8, @SafeParcelable.Param Account account, @SafeParcelable.Param int i9, @SafeParcelable.Param GoogleSignInAccount googleSignInAccount) {
        this.f6095g = i8;
        this.f6096h = account;
        this.f6097i = i9;
        this.f6098j = googleSignInAccount;
    }

    public zat(Account account, int i8, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i8, googleSignInAccount);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6095g);
        SafeParcelWriter.n(parcel, 2, this.f6096h, i8, false);
        SafeParcelWriter.i(parcel, 3, this.f6097i);
        SafeParcelWriter.n(parcel, 4, this.f6098j, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
