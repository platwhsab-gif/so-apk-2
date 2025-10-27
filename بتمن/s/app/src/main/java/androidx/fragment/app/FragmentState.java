package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    final String f2073g;

    /* renamed from: h, reason: collision with root package name */
    final String f2074h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f2075i;

    /* renamed from: j, reason: collision with root package name */
    final int f2076j;

    /* renamed from: k, reason: collision with root package name */
    final int f2077k;

    /* renamed from: l, reason: collision with root package name */
    final String f2078l;

    /* renamed from: m, reason: collision with root package name */
    final boolean f2079m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f2080n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f2081o;

    /* renamed from: p, reason: collision with root package name */
    final Bundle f2082p;

    /* renamed from: q, reason: collision with root package name */
    final boolean f2083q;

    /* renamed from: r, reason: collision with root package name */
    final int f2084r;

    /* renamed from: s, reason: collision with root package name */
    Bundle f2085s;

    class a implements Parcelable.Creator<FragmentState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i8) {
            return new FragmentState[i8];
        }
    }

    FragmentState(Parcel parcel) {
        this.f2073g = parcel.readString();
        this.f2074h = parcel.readString();
        this.f2075i = parcel.readInt() != 0;
        this.f2076j = parcel.readInt();
        this.f2077k = parcel.readInt();
        this.f2078l = parcel.readString();
        this.f2079m = parcel.readInt() != 0;
        this.f2080n = parcel.readInt() != 0;
        this.f2081o = parcel.readInt() != 0;
        this.f2082p = parcel.readBundle();
        this.f2083q = parcel.readInt() != 0;
        this.f2085s = parcel.readBundle();
        this.f2084r = parcel.readInt();
    }

    FragmentState(Fragment fragment) {
        this.f2073g = fragment.getClass().getName();
        this.f2074h = fragment.f1966l;
        this.f2075i = fragment.f1974t;
        this.f2076j = fragment.C;
        this.f2077k = fragment.D;
        this.f2078l = fragment.E;
        this.f2079m = fragment.H;
        this.f2080n = fragment.f1973s;
        this.f2081o = fragment.G;
        this.f2082p = fragment.f1967m;
        this.f2083q = fragment.F;
        this.f2084r = fragment.X.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f2073g);
        sb.append(" (");
        sb.append(this.f2074h);
        sb.append(")}:");
        if (this.f2075i) {
            sb.append(" fromLayout");
        }
        if (this.f2077k != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f2077k));
        }
        String str = this.f2078l;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f2078l);
        }
        if (this.f2079m) {
            sb.append(" retainInstance");
        }
        if (this.f2080n) {
            sb.append(" removing");
        }
        if (this.f2081o) {
            sb.append(" detached");
        }
        if (this.f2083q) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f2073g);
        parcel.writeString(this.f2074h);
        parcel.writeInt(this.f2075i ? 1 : 0);
        parcel.writeInt(this.f2076j);
        parcel.writeInt(this.f2077k);
        parcel.writeString(this.f2078l);
        parcel.writeInt(this.f2079m ? 1 : 0);
        parcel.writeInt(this.f2080n ? 1 : 0);
        parcel.writeInt(this.f2081o ? 1 : 0);
        parcel.writeBundle(this.f2082p);
        parcel.writeInt(this.f2083q ? 1 : 0);
        parcel.writeBundle(this.f2085s);
        parcel.writeInt(this.f2084r);
    }
}
