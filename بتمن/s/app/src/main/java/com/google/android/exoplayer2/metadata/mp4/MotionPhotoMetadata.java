package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import u2.f;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final long f4622g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4623h;

    /* renamed from: i, reason: collision with root package name */
    public final long f4624i;

    /* renamed from: j, reason: collision with root package name */
    public final long f4625j;

    /* renamed from: k, reason: collision with root package name */
    public final long f4626k;

    class a implements Parcelable.Creator<MotionPhotoMetadata> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i8) {
            return new MotionPhotoMetadata[i8];
        }
    }

    public MotionPhotoMetadata(long j8, long j9, long j10, long j11, long j12) {
        this.f4622g = j8;
        this.f4623h = j9;
        this.f4624i = j10;
        this.f4625j = j11;
        this.f4626k = j12;
    }

    private MotionPhotoMetadata(Parcel parcel) {
        this.f4622g = parcel.readLong();
        this.f4623h = parcel.readLong();
        this.f4624i = parcel.readLong();
        this.f4625j = parcel.readLong();
        this.f4626k = parcel.readLong();
    }

    /* synthetic */ MotionPhotoMetadata(Parcel parcel, a aVar) {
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
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f4622g == motionPhotoMetadata.f4622g && this.f4623h == motionPhotoMetadata.f4623h && this.f4624i == motionPhotoMetadata.f4624i && this.f4625j == motionPhotoMetadata.f4625j && this.f4626k == motionPhotoMetadata.f4626k;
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
        return ((((((((527 + f.b(this.f4622g)) * 31) + f.b(this.f4623h)) * 31) + f.b(this.f4624i)) * 31) + f.b(this.f4625j)) * 31) + f.b(this.f4626k);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f4622g + ", photoSize=" + this.f4623h + ", photoPresentationTimestampUs=" + this.f4624i + ", videoStartPosition=" + this.f4625j + ", videoSize=" + this.f4626k;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f4622g);
        parcel.writeLong(this.f4623h);
        parcel.writeLong(this.f4624i);
        parcel.writeLong(this.f4625j);
        parcel.writeLong(this.f4626k);
    }
}
