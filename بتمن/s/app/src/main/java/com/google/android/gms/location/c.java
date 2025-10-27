package com.google.android.gms.location;

import java.util.Comparator;

/* loaded from: classes.dex */
final class c implements Comparator<ActivityTransition> {
    c() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(ActivityTransition activityTransition, ActivityTransition activityTransition2) {
        ActivityTransition activityTransition3 = activityTransition;
        ActivityTransition activityTransition4 = activityTransition2;
        int iR = activityTransition3.r();
        int iR2 = activityTransition4.r();
        if (iR != iR2) {
            return iR < iR2 ? -1 : 1;
        }
        int iT = activityTransition3.t();
        int iT2 = activityTransition4.t();
        if (iT == iT2) {
            return 0;
        }
        return iT < iT2 ? -1 : 1;
    }
}
