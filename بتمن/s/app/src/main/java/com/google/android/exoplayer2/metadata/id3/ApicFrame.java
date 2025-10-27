package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p2.m0;
import v0.e2;

/* loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final String f4580h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4581i;

    /* renamed from: j, reason: collision with root package name */
    public final int f4582j;

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f4583k;

    class a implements Parcelable.Creator<ApicFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i8) {
            return new ApicFrame[i8];
        }
    }

    ApicFrame(Parcel parcel) {
        super("APIC");
        this.f4580h = (String) m0.j(parcel.readString());
        this.f4581i = parcel.readString();
        this.f4582j = parcel.readInt();
        this.f4583k = (byte[]) m0.j(parcel.createByteArray());
    }

    public ApicFrame(String str, String str2, int i8, byte[] bArr) {
        super("APIC");
        this.f4580h = str;
        this.f4581i = str2;
        this.f4582j = i8;
        this.f4583k = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f4582j == apicFrame.f4582j && m0.c(this.f4580h, apicFrame.f4580h) && m0.c(this.f4581i, apicFrame.f4581i) && Arrays.equals(this.f4583k, apicFrame.f4583k);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public void h(e2.b bVar) {
        bVar.G(this.f4583k, this.f4582j);
    }

    public int hashCode() {
        int i8 = (527 + this.f4582j) * 31;
        String str = this.f4580h;
        int iHashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4581i;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f4583k);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f4603g + ": mimeType=" + this.f4580h + ", description=" + this.f4581i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4580h);
        parcel.writeString(this.f4581i);
        parcel.writeInt(this.f4582j);
        parcel.writeByteArray(this.f4583k);
    }
}
