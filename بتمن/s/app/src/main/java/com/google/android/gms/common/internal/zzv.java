package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zza;

/* loaded from: classes.dex */
public final class zzv extends zza implements IAccountAccessor {
    zzv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.IAccountAccessor
    public final Account O0() throws RemoteException {
        Parcel parcelC = C(2, T());
        Account account = (Account) com.google.android.gms.internal.common.zzc.a(parcelC, Account.CREATOR);
        parcelC.recycle();
        return account;
    }
}
