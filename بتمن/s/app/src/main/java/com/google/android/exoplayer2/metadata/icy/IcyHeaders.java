package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import p2.m0;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final int f4571g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4572h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4573i;

    /* renamed from: j, reason: collision with root package name */
    public final String f4574j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4575k;

    /* renamed from: l, reason: collision with root package name */
    public final int f4576l;

    class a implements Parcelable.Creator<IcyHeaders> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int i8) {
            return new IcyHeaders[i8];
        }
    }

    public IcyHeaders(int i8, String str, String str2, String str3, boolean z8, int i9) {
        p2.a.a(i9 == -1 || i9 > 0);
        this.f4571g = i8;
        this.f4572h = str;
        this.f4573i = str2;
        this.f4574j = str3;
        this.f4575k = z8;
        this.f4576l = i9;
    }

    IcyHeaders(Parcel parcel) {
        this.f4571g = parcel.readInt();
        this.f4572h = parcel.readString();
        this.f4573i = parcel.readString();
        this.f4574j = parcel.readString();
        this.f4575k = m0.L0(parcel);
        this.f4576l = parcel.readInt();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.icy.IcyHeaders a(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.icy.IcyHeaders.a(java.util.Map):com.google.android.exoplayer2.metadata.icy.IcyHeaders");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.f4571g == icyHeaders.f4571g && m0.c(this.f4572h, icyHeaders.f4572h) && m0.c(this.f4573i, icyHeaders.f4573i) && m0.c(this.f4574j, icyHeaders.f4574j) && this.f4575k == icyHeaders.f4575k && this.f4576l == icyHeaders.f4576l;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ r1 f() {
        return n1.a.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void h(e2.b bVar) {
        String str = this.f4573i;
        if (str != null) {
            bVar.g0(str);
        }
        String str2 = this.f4572h;
        if (str2 != null) {
            bVar.X(str2);
        }
    }

    public int hashCode() {
        int i8 = (527 + this.f4571g) * 31;
        String str = this.f4572h;
        int iHashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4573i;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4574j;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f4575k ? 1 : 0)) * 31) + this.f4576l;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f4573i + "\", genre=\"" + this.f4572h + "\", bitrate=" + this.f4571g + ", metadataInterval=" + this.f4576l;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f4571g);
        parcel.writeString(this.f4572h);
        parcel.writeString(this.f4573i);
        parcel.writeString(this.f4574j);
        m0.Z0(parcel, this.f4575k);
        parcel.writeInt(this.f4576l);
    }
}
