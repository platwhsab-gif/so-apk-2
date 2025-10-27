package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Comparator;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class DetectedActivity extends AbstractSafeParcelable {

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10208g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10209h;

    /* renamed from: i, reason: collision with root package name */
    private static final Comparator<DetectedActivity> f10204i = new d();

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f10205j = {9, 10};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f10206k = {0, 1, 2, 4, 5, 6, 7, 8, 10, 11, 12, 13, 14, 16, 17, 18, 19};

    /* renamed from: l, reason: collision with root package name */
    private static final int[] f10207l = {0, 1, 2, 3, 7, 8, 16, 17};
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new zzi();

    @SafeParcelable.Constructor
    public DetectedActivity(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9) {
        this.f10208g = i8;
        this.f10209h = i9;
    }

    public static void u(int i8) {
        boolean z8 = false;
        for (int i9 : f10207l) {
            if (i9 == i8) {
                z8 = true;
            }
        }
        if (z8) {
            return;
        }
        StringBuilder sb = new StringBuilder(81);
        sb.append(i8);
        sb.append(" is not a valid DetectedActivity supported by Activity Transition API.");
        Log.w("DetectedActivity", sb.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f10208g == detectedActivity.f10208g && this.f10209h == detectedActivity.f10209h) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f10208g), Integer.valueOf(this.f10209h));
    }

    public int r() {
        return this.f10209h;
    }

    public int t() {
        int i8 = this.f10208g;
        if (i8 > 19 || i8 < 0) {
            return 4;
        }
        return i8;
    }

    public String toString() {
        String string;
        int iT = t();
        if (iT == 0) {
            string = "IN_VEHICLE";
        } else if (iT == 1) {
            string = "ON_BICYCLE";
        } else if (iT == 2) {
            string = "ON_FOOT";
        } else if (iT == 3) {
            string = "STILL";
        } else if (iT == 4) {
            string = "UNKNOWN";
        } else if (iT == 5) {
            string = "TILTING";
        } else if (iT == 7) {
            string = "WALKING";
        } else if (iT != 8) {
            switch (iT) {
                case 16:
                    string = "IN_ROAD_VEHICLE";
                    break;
                case 17:
                    string = "IN_RAIL_VEHICLE";
                    break;
                case 18:
                    string = "IN_TWO_WHEELER_VEHICLE";
                    break;
                case 19:
                    string = "IN_FOUR_WHEELER_VEHICLE";
                    break;
                default:
                    string = Integer.toString(iT);
                    break;
            }
        } else {
            string = "RUNNING";
        }
        int i8 = this.f10209h;
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 48);
        sb.append("DetectedActivity [type=");
        sb.append(string);
        sb.append(", confidence=");
        sb.append(i8);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10208g);
        SafeParcelWriter.i(parcel, 2, this.f10209h);
        SafeParcelWriter.b(parcel, iA);
    }
}
