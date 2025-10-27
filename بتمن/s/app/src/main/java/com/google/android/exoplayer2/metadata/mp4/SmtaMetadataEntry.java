package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import u2.b;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class SmtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final float f4632g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4633h;

    class a implements Parcelable.Creator<SmtaMetadataEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry createFromParcel(Parcel parcel) {
            return new SmtaMetadataEntry(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry[] newArray(int i8) {
            return new SmtaMetadataEntry[i8];
        }
    }

    public SmtaMetadataEntry(float f8, int i8) {
        this.f4632g = f8;
        this.f4633h = i8;
    }

    private SmtaMetadataEntry(Parcel parcel) {
        this.f4632g = parcel.readFloat();
        this.f4633h = parcel.readInt();
    }

    /* synthetic */ SmtaMetadataEntry(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SmtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) obj;
        return this.f4632g == smtaMetadataEntry.f4632g && this.f4633h == smtaMetadataEntry.f4633h;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ r1 f() {
        return n1.a.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ void h(e2.b bVar) {
        n1.a.c(this, bVar);
    }

    public int hashCode() {
        return ((527 + b.a(this.f4632g)) * 31) + this.f4633h;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f4632g + ", svcTemporalLayerCount=" + this.f4633h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeFloat(this.f4632g);
        parcel.writeInt(this.f4633h);
    }
}
