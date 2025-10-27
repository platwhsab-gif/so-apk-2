package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.common.collect.k;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p2.m0;
import s2.i;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final List<Segment> f4627g;

    public static final class Segment implements Parcelable {

        /* renamed from: g, reason: collision with root package name */
        public final long f4629g;

        /* renamed from: h, reason: collision with root package name */
        public final long f4630h;

        /* renamed from: i, reason: collision with root package name */
        public final int f4631i;

        /* renamed from: j, reason: collision with root package name */
        public static final Comparator<Segment> f4628j = new Comparator() { // from class: s1.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SlowMotionData.Segment.b((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
            }
        };
        public static final Parcelable.Creator<Segment> CREATOR = new a();

        class a implements Parcelable.Creator<Segment> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Segment createFromParcel(Parcel parcel) {
                return new Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Segment[] newArray(int i8) {
                return new Segment[i8];
            }
        }

        public Segment(long j8, long j9, int i8) {
            p2.a.a(j8 < j9);
            this.f4629g = j8;
            this.f4630h = j9;
            this.f4631i = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int b(Segment segment, Segment segment2) {
            return k.j().e(segment.f4629g, segment2.f4629g).e(segment.f4630h, segment2.f4630h).d(segment.f4631i, segment2.f4631i).i();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Segment.class != obj.getClass()) {
                return false;
            }
            Segment segment = (Segment) obj;
            return this.f4629g == segment.f4629g && this.f4630h == segment.f4630h && this.f4631i == segment.f4631i;
        }

        public int hashCode() {
            return i.b(Long.valueOf(this.f4629g), Long.valueOf(this.f4630h), Integer.valueOf(this.f4631i));
        }

        public String toString() {
            return m0.C("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f4629g), Long.valueOf(this.f4630h), Integer.valueOf(this.f4631i));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeLong(this.f4629g);
            parcel.writeLong(this.f4630h);
            parcel.writeInt(this.f4631i);
        }
    }

    class a implements Parcelable.Creator<SlowMotionData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SlowMotionData[] newArray(int i8) {
            return new SlowMotionData[i8];
        }
    }

    public SlowMotionData(List<Segment> list) {
        this.f4627g = list;
        p2.a.a(!a(list));
    }

    private static boolean a(List<Segment> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j8 = list.get(0).f4630h;
        for (int i8 = 1; i8 < list.size(); i8++) {
            if (list.get(i8).f4629g < j8) {
                return true;
            }
            j8 = list.get(i8).f4630h;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f4627g.equals(((SlowMotionData) obj).f4627g);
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
        return this.f4627g.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f4627g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeList(this.f4627g);
    }
}
