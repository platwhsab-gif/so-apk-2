package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new zzf();

    /* renamed from: j, reason: collision with root package name */
    public static final Comparator<ActivityTransition> f10199j = new c();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<ActivityTransition> f10200g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10201h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<ClientIdentity> f10202i;

    @SafeParcelable.Constructor
    public ActivityTransitionRequest(@SafeParcelable.Param List<ActivityTransition> list, @SafeParcelable.Param String str, @SafeParcelable.Param List<ClientIdentity> list2) {
        Preconditions.l(list, "transitions can't be null");
        Preconditions.b(list.size() > 0, "transitions can't be empty.");
        TreeSet treeSet = new TreeSet(f10199j);
        for (ActivityTransition activityTransition : list) {
            Preconditions.b(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f10200g = Collections.unmodifiableList(list);
        this.f10201h = str;
        this.f10202i = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (Objects.a(this.f10200g, activityTransitionRequest.f10200g) && Objects.a(this.f10201h, activityTransitionRequest.f10201h) && Objects.a(this.f10202i, activityTransitionRequest.f10202i)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f10200g.hashCode() * 31;
        String str = this.f10201h;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<ClientIdentity> list = this.f10202i;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f10200g);
        String str = this.f10201h;
        String strValueOf2 = String.valueOf(this.f10202i);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 61 + String.valueOf(str).length() + strValueOf2.length());
        sb.append("ActivityTransitionRequest [mTransitions=");
        sb.append(strValueOf);
        sb.append(", mTag='");
        sb.append(str);
        sb.append('\'');
        sb.append(", mClients=");
        sb.append(strValueOf2);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.t(parcel, 1, this.f10200g, false);
        SafeParcelWriter.p(parcel, 2, this.f10201h, false);
        SafeParcelWriter.t(parcel, 3, this.f10202i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
