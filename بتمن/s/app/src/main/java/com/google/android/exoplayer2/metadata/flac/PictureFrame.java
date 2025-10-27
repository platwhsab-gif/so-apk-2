package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import p2.a0;
import p2.m0;
import s2.d;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final int f4561g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4562h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4563i;

    /* renamed from: j, reason: collision with root package name */
    public final int f4564j;

    /* renamed from: k, reason: collision with root package name */
    public final int f4565k;

    /* renamed from: l, reason: collision with root package name */
    public final int f4566l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4567m;

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f4568n;

    class a implements Parcelable.Creator<PictureFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i8) {
            return new PictureFrame[i8];
        }
    }

    public PictureFrame(int i8, String str, String str2, int i9, int i10, int i11, int i12, byte[] bArr) {
        this.f4561g = i8;
        this.f4562h = str;
        this.f4563i = str2;
        this.f4564j = i9;
        this.f4565k = i10;
        this.f4566l = i11;
        this.f4567m = i12;
        this.f4568n = bArr;
    }

    PictureFrame(Parcel parcel) {
        this.f4561g = parcel.readInt();
        this.f4562h = (String) m0.j(parcel.readString());
        this.f4563i = (String) m0.j(parcel.readString());
        this.f4564j = parcel.readInt();
        this.f4565k = parcel.readInt();
        this.f4566l = parcel.readInt();
        this.f4567m = parcel.readInt();
        this.f4568n = (byte[]) m0.j(parcel.createByteArray());
    }

    public static PictureFrame a(a0 a0Var) {
        int iM = a0Var.m();
        String strA = a0Var.A(a0Var.m(), d.f16428a);
        String strZ = a0Var.z(a0Var.m());
        int iM2 = a0Var.m();
        int iM3 = a0Var.m();
        int iM4 = a0Var.m();
        int iM5 = a0Var.m();
        int iM6 = a0Var.m();
        byte[] bArr = new byte[iM6];
        a0Var.j(bArr, 0, iM6);
        return new PictureFrame(iM, strA, strZ, iM2, iM3, iM4, iM5, bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f4561g == pictureFrame.f4561g && this.f4562h.equals(pictureFrame.f4562h) && this.f4563i.equals(pictureFrame.f4563i) && this.f4564j == pictureFrame.f4564j && this.f4565k == pictureFrame.f4565k && this.f4566l == pictureFrame.f4566l && this.f4567m == pictureFrame.f4567m && Arrays.equals(this.f4568n, pictureFrame.f4568n);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ r1 f() {
        return n1.a.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void h(e2.b bVar) {
        bVar.G(this.f4568n, this.f4561g);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f4561g) * 31) + this.f4562h.hashCode()) * 31) + this.f4563i.hashCode()) * 31) + this.f4564j) * 31) + this.f4565k) * 31) + this.f4566l) * 31) + this.f4567m) * 31) + Arrays.hashCode(this.f4568n);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f4562h + ", description=" + this.f4563i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f4561g);
        parcel.writeString(this.f4562h);
        parcel.writeString(this.f4563i);
        parcel.writeInt(this.f4564j);
        parcel.writeInt(this.f4565k);
        parcel.writeInt(this.f4566l);
        parcel.writeInt(this.f4567m);
        parcel.writeByteArray(this.f4568n);
    }
}
