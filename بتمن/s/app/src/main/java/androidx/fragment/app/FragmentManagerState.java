package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    ArrayList<FragmentState> f2065g;

    /* renamed from: h, reason: collision with root package name */
    ArrayList<String> f2066h;

    /* renamed from: i, reason: collision with root package name */
    BackStackState[] f2067i;

    /* renamed from: j, reason: collision with root package name */
    int f2068j;

    /* renamed from: k, reason: collision with root package name */
    String f2069k;

    /* renamed from: l, reason: collision with root package name */
    ArrayList<String> f2070l;

    /* renamed from: m, reason: collision with root package name */
    ArrayList<Bundle> f2071m;

    /* renamed from: n, reason: collision with root package name */
    ArrayList<FragmentManager.LaunchedFragmentInfo> f2072n;

    class a implements Parcelable.Creator<FragmentManagerState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i8) {
            return new FragmentManagerState[i8];
        }
    }

    public FragmentManagerState() {
        this.f2069k = null;
        this.f2070l = new ArrayList<>();
        this.f2071m = new ArrayList<>();
    }

    public FragmentManagerState(Parcel parcel) {
        this.f2069k = null;
        this.f2070l = new ArrayList<>();
        this.f2071m = new ArrayList<>();
        this.f2065g = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.f2066h = parcel.createStringArrayList();
        this.f2067i = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.f2068j = parcel.readInt();
        this.f2069k = parcel.readString();
        this.f2070l = parcel.createStringArrayList();
        this.f2071m = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f2072n = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeTypedList(this.f2065g);
        parcel.writeStringList(this.f2066h);
        parcel.writeTypedArray(this.f2067i, i8);
        parcel.writeInt(this.f2068j);
        parcel.writeString(this.f2069k);
        parcel.writeStringList(this.f2070l);
        parcel.writeTypedList(this.f2071m);
        parcel.writeTypedList(this.f2072n);
    }
}
