package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

@KeepForSdk
@KeepName
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @KeepForSdk
    public static final Parcelable.Creator<DataHolder> CREATOR = new zaf();

    /* renamed from: q, reason: collision with root package name */
    private static final Builder f5906q = new a(new String[0], null);

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5907g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String[] f5908h;

    /* renamed from: i, reason: collision with root package name */
    Bundle f5909i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final CursorWindow[] f5910j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f5911k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final Bundle f5912l;

    /* renamed from: m, reason: collision with root package name */
    int[] f5913m;

    /* renamed from: n, reason: collision with root package name */
    int f5914n;

    /* renamed from: o, reason: collision with root package name */
    boolean f5915o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f5916p = true;

    @KeepForSdk
    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final String[] f5917a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<HashMap<String, Object>> f5918b = new ArrayList<>();

        /* renamed from: c, reason: collision with root package name */
        private final HashMap<Object, Integer> f5919c = new HashMap<>();
    }

    @SafeParcelable.Constructor
    DataHolder(@SafeParcelable.Param int i8, @SafeParcelable.Param String[] strArr, @SafeParcelable.Param CursorWindow[] cursorWindowArr, @SafeParcelable.Param int i9, @SafeParcelable.Param Bundle bundle) {
        this.f5907g = i8;
        this.f5908h = strArr;
        this.f5910j = cursorWindowArr;
        this.f5911k = i9;
        this.f5912l = bundle;
    }

    private final void K(String str, int i8) {
        Bundle bundle = this.f5909i;
        if (bundle == null || !bundle.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "No such column: ".concat(strValueOf) : new String("No such column: "));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i8 < 0 || i8 >= this.f5914n) {
            throw new CursorIndexOutOfBoundsException(i8, this.f5914n);
        }
    }

    @KeepForSdk
    public int C(int i8) {
        int length;
        int i9 = 0;
        Preconditions.m(i8 >= 0 && i8 < this.f5914n);
        while (true) {
            int[] iArr = this.f5913m;
            length = iArr.length;
            if (i9 >= length) {
                break;
            }
            if (i8 < iArr[i9]) {
                i9--;
                break;
            }
            i9++;
        }
        return i9 == length ? i9 - 1 : i9;
    }

    public final void F() {
        this.f5909i = new Bundle();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            String[] strArr = this.f5908h;
            if (i9 >= strArr.length) {
                break;
            }
            this.f5909i.putInt(strArr[i9], i9);
            i9++;
        }
        this.f5913m = new int[this.f5910j.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f5910j;
            if (i8 >= cursorWindowArr.length) {
                this.f5914n = numRows;
                return;
            }
            this.f5913m[i8] = numRows;
            numRows += this.f5910j[i8].getNumRows() - (numRows - cursorWindowArr[i8].getStartPosition());
            i8++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    public void close() {
        synchronized (this) {
            if (!this.f5915o) {
                this.f5915o = true;
                int i8 = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.f5910j;
                    if (i8 >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i8].close();
                    i8++;
                }
            }
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.f5916p && this.f5910j.length > 0 && !isClosed()) {
                close();
                String string = toString();
                StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 178);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(string);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    @KeepForSdk
    public int getCount() {
        return this.f5914n;
    }

    @KeepForSdk
    public boolean isClosed() {
        boolean z8;
        synchronized (this) {
            z8 = this.f5915o;
        }
        return z8;
    }

    @KeepForSdk
    public byte[] r(String str, int i8, int i9) {
        K(str, i8);
        return this.f5910j[i9].getBlob(i8, this.f5909i.getInt(str));
    }

    @KeepForSdk
    public Bundle t() {
        return this.f5912l;
    }

    @KeepForSdk
    public int u() {
        return this.f5911k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.q(parcel, 1, this.f5908h, false);
        SafeParcelWriter.s(parcel, 2, this.f5910j, i8, false);
        SafeParcelWriter.i(parcel, 3, u());
        SafeParcelWriter.d(parcel, 4, t(), false);
        SafeParcelWriter.i(parcel, 1000, this.f5907g);
        SafeParcelWriter.b(parcel, iA);
        if ((i8 & 1) != 0) {
            close();
        }
    }

    @KeepForSdk
    public String y(String str, int i8, int i9) {
        K(str, i8);
        return this.f5910j[i9].getString(i8, this.f5909i.getInt(str));
    }
}
