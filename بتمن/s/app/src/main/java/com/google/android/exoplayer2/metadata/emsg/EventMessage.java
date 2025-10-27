package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import p2.m0;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {

    /* renamed from: g, reason: collision with root package name */
    public final String f4555g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4556h;

    /* renamed from: i, reason: collision with root package name */
    public final long f4557i;

    /* renamed from: j, reason: collision with root package name */
    public final long f4558j;

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f4559k;

    /* renamed from: l, reason: collision with root package name */
    private int f4560l;

    /* renamed from: m, reason: collision with root package name */
    private static final r1 f4553m = new r1.b().e0("application/id3").E();

    /* renamed from: n, reason: collision with root package name */
    private static final r1 f4554n = new r1.b().e0("application/x-scte35").E();
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();

    class a implements Parcelable.Creator<EventMessage> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i8) {
            return new EventMessage[i8];
        }
    }

    EventMessage(Parcel parcel) {
        this.f4555g = (String) m0.j(parcel.readString());
        this.f4556h = (String) m0.j(parcel.readString());
        this.f4557i = parcel.readLong();
        this.f4558j = parcel.readLong();
        this.f4559k = (byte[]) m0.j(parcel.createByteArray());
    }

    public EventMessage(String str, String str2, long j8, long j9, byte[] bArr) {
        this.f4555g = str;
        this.f4556h = str2;
        this.f4557i = j8;
        this.f4558j = j9;
        this.f4559k = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f4557i == eventMessage.f4557i && this.f4558j == eventMessage.f4558j && m0.c(this.f4555g, eventMessage.f4555g) && m0.c(this.f4556h, eventMessage.f4556h) && Arrays.equals(this.f4559k, eventMessage.f4559k);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public r1 f() {
        String str = this.f4555g;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f4554n;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f4553m;
            default:
                return null;
        }
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ void h(e2.b bVar) {
        n1.a.c(this, bVar);
    }

    public int hashCode() {
        if (this.f4560l == 0) {
            String str = this.f4555g;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f4556h;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j8 = this.f4557i;
            int i8 = (((iHashCode + iHashCode2) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f4558j;
            this.f4560l = ((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + Arrays.hashCode(this.f4559k);
        }
        return this.f4560l;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public byte[] o() {
        if (f() != null) {
            return this.f4559k;
        }
        return null;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f4555g + ", id=" + this.f4558j + ", durationMs=" + this.f4557i + ", value=" + this.f4556h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4555g);
        parcel.writeString(this.f4556h);
        parcel.writeLong(this.f4557i);
        parcel.writeLong(this.f4558j);
        parcel.writeByteArray(this.f4559k);
    }
}
