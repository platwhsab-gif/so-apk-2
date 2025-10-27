package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import p2.m0;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final Entry[] f4543g;

    public interface Entry extends Parcelable {
        r1 f();

        void h(e2.b bVar);

        byte[] o();
    }

    class a implements Parcelable.Creator<Metadata> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Metadata[] newArray(int i8) {
            return new Metadata[i8];
        }
    }

    Metadata(Parcel parcel) {
        this.f4543g = new Entry[parcel.readInt()];
        int i8 = 0;
        while (true) {
            Entry[] entryArr = this.f4543g;
            if (i8 >= entryArr.length) {
                return;
            }
            entryArr[i8] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
            i8++;
        }
    }

    public Metadata(List<? extends Entry> list) {
        this.f4543g = (Entry[]) list.toArray(new Entry[0]);
    }

    public Metadata(Entry... entryArr) {
        this.f4543g = entryArr;
    }

    public Metadata a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata((Entry[]) m0.F0(this.f4543g, entryArr));
    }

    public Metadata b(Metadata metadata) {
        return metadata == null ? this : a(metadata.f4543g);
    }

    public Entry c(int i8) {
        return this.f4543g[i8];
    }

    public int d() {
        return this.f4543g.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f4543g, ((Metadata) obj).f4543g);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f4543g);
    }

    public String toString() {
        return "entries=" + Arrays.toString(this.f4543g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f4543g.length);
        for (Entry entry : this.f4543g) {
            parcel.writeParcelable(entry, 0);
        }
    }
}
