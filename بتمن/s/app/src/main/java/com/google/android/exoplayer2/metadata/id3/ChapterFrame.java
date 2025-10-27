package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p2.m0;

/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final String f4585h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4586i;

    /* renamed from: j, reason: collision with root package name */
    public final int f4587j;

    /* renamed from: k, reason: collision with root package name */
    public final long f4588k;

    /* renamed from: l, reason: collision with root package name */
    public final long f4589l;

    /* renamed from: m, reason: collision with root package name */
    private final Id3Frame[] f4590m;

    class a implements Parcelable.Creator<ChapterFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int i8) {
            return new ChapterFrame[i8];
        }
    }

    ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.f4585h = (String) m0.j(parcel.readString());
        this.f4586i = parcel.readInt();
        this.f4587j = parcel.readInt();
        this.f4588k = parcel.readLong();
        this.f4589l = parcel.readLong();
        int i8 = parcel.readInt();
        this.f4590m = new Id3Frame[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            this.f4590m[i9] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterFrame(String str, int i8, int i9, long j8, long j9, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f4585h = str;
        this.f4586i = i8;
        this.f4587j = i9;
        this.f4588k = j8;
        this.f4589l = j9;
        this.f4590m = id3FrameArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f4586i == chapterFrame.f4586i && this.f4587j == chapterFrame.f4587j && this.f4588k == chapterFrame.f4588k && this.f4589l == chapterFrame.f4589l && m0.c(this.f4585h, chapterFrame.f4585h) && Arrays.equals(this.f4590m, chapterFrame.f4590m);
    }

    public int hashCode() {
        int i8 = (((((((527 + this.f4586i) * 31) + this.f4587j) * 31) + ((int) this.f4588k)) * 31) + ((int) this.f4589l)) * 31;
        String str = this.f4585h;
        return i8 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4585h);
        parcel.writeInt(this.f4586i);
        parcel.writeInt(this.f4587j);
        parcel.writeLong(this.f4588k);
        parcel.writeLong(this.f4589l);
        parcel.writeInt(this.f4590m.length);
        for (Id3Frame id3Frame : this.f4590m) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
