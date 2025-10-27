package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.s;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    final int[] f1940g;

    /* renamed from: h, reason: collision with root package name */
    final ArrayList<String> f1941h;

    /* renamed from: i, reason: collision with root package name */
    final int[] f1942i;

    /* renamed from: j, reason: collision with root package name */
    final int[] f1943j;

    /* renamed from: k, reason: collision with root package name */
    final int f1944k;

    /* renamed from: l, reason: collision with root package name */
    final String f1945l;

    /* renamed from: m, reason: collision with root package name */
    final int f1946m;

    /* renamed from: n, reason: collision with root package name */
    final int f1947n;

    /* renamed from: o, reason: collision with root package name */
    final CharSequence f1948o;

    /* renamed from: p, reason: collision with root package name */
    final int f1949p;

    /* renamed from: q, reason: collision with root package name */
    final CharSequence f1950q;

    /* renamed from: r, reason: collision with root package name */
    final ArrayList<String> f1951r;

    /* renamed from: s, reason: collision with root package name */
    final ArrayList<String> f1952s;

    /* renamed from: t, reason: collision with root package name */
    final boolean f1953t;

    class a implements Parcelable.Creator<BackStackState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i8) {
            return new BackStackState[i8];
        }
    }

    public BackStackState(Parcel parcel) {
        this.f1940g = parcel.createIntArray();
        this.f1941h = parcel.createStringArrayList();
        this.f1942i = parcel.createIntArray();
        this.f1943j = parcel.createIntArray();
        this.f1944k = parcel.readInt();
        this.f1945l = parcel.readString();
        this.f1946m = parcel.readInt();
        this.f1947n = parcel.readInt();
        this.f1948o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1949p = parcel.readInt();
        this.f1950q = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1951r = parcel.createStringArrayList();
        this.f1952s = parcel.createStringArrayList();
        this.f1953t = parcel.readInt() != 0;
    }

    public BackStackState(androidx.fragment.app.a aVar) {
        int size = aVar.f2218c.size();
        this.f1940g = new int[size * 5];
        if (!aVar.f2224i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1941h = new ArrayList<>(size);
        this.f1942i = new int[size];
        this.f1943j = new int[size];
        int i8 = 0;
        int i9 = 0;
        while (i8 < size) {
            s.a aVar2 = aVar.f2218c.get(i8);
            int i10 = i9 + 1;
            this.f1940g[i9] = aVar2.f2235a;
            ArrayList<String> arrayList = this.f1941h;
            Fragment fragment = aVar2.f2236b;
            arrayList.add(fragment != null ? fragment.f1966l : null);
            int[] iArr = this.f1940g;
            int i11 = i10 + 1;
            iArr[i10] = aVar2.f2237c;
            int i12 = i11 + 1;
            iArr[i11] = aVar2.f2238d;
            int i13 = i12 + 1;
            iArr[i12] = aVar2.f2239e;
            iArr[i13] = aVar2.f2240f;
            this.f1942i[i8] = aVar2.f2241g.ordinal();
            this.f1943j[i8] = aVar2.f2242h.ordinal();
            i8++;
            i9 = i13 + 1;
        }
        this.f1944k = aVar.f2223h;
        this.f1945l = aVar.f2226k;
        this.f1946m = aVar.f2088v;
        this.f1947n = aVar.f2227l;
        this.f1948o = aVar.f2228m;
        this.f1949p = aVar.f2229n;
        this.f1950q = aVar.f2230o;
        this.f1951r = aVar.f2231p;
        this.f1952s = aVar.f2232q;
        this.f1953t = aVar.f2233r;
    }

    public androidx.fragment.app.a a(FragmentManager fragmentManager) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        int i8 = 0;
        int i9 = 0;
        while (i8 < this.f1940g.length) {
            s.a aVar2 = new s.a();
            int i10 = i8 + 1;
            aVar2.f2235a = this.f1940g[i8];
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i9 + " base fragment #" + this.f1940g[i10]);
            }
            String str = this.f1941h.get(i9);
            aVar2.f2236b = str != null ? fragmentManager.g0(str) : null;
            aVar2.f2241g = Lifecycle.State.values()[this.f1942i[i9]];
            aVar2.f2242h = Lifecycle.State.values()[this.f1943j[i9]];
            int[] iArr = this.f1940g;
            int i11 = i10 + 1;
            int i12 = iArr[i10];
            aVar2.f2237c = i12;
            int i13 = i11 + 1;
            int i14 = iArr[i11];
            aVar2.f2238d = i14;
            int i15 = i13 + 1;
            int i16 = iArr[i13];
            aVar2.f2239e = i16;
            int i17 = iArr[i15];
            aVar2.f2240f = i17;
            aVar.f2219d = i12;
            aVar.f2220e = i14;
            aVar.f2221f = i16;
            aVar.f2222g = i17;
            aVar.e(aVar2);
            i9++;
            i8 = i15 + 1;
        }
        aVar.f2223h = this.f1944k;
        aVar.f2226k = this.f1945l;
        aVar.f2088v = this.f1946m;
        aVar.f2224i = true;
        aVar.f2227l = this.f1947n;
        aVar.f2228m = this.f1948o;
        aVar.f2229n = this.f1949p;
        aVar.f2230o = this.f1950q;
        aVar.f2231p = this.f1951r;
        aVar.f2232q = this.f1952s;
        aVar.f2233r = this.f1953t;
        aVar.m(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeIntArray(this.f1940g);
        parcel.writeStringList(this.f1941h);
        parcel.writeIntArray(this.f1942i);
        parcel.writeIntArray(this.f1943j);
        parcel.writeInt(this.f1944k);
        parcel.writeString(this.f1945l);
        parcel.writeInt(this.f1946m);
        parcel.writeInt(this.f1947n);
        TextUtils.writeToParcel(this.f1948o, parcel, 0);
        parcel.writeInt(this.f1949p);
        TextUtils.writeToParcel(this.f1950q, parcel, 0);
        parcel.writeStringList(this.f1951r);
        parcel.writeStringList(this.f1952s);
        parcel.writeInt(this.f1953t ? 1 : 0);
    }
}
