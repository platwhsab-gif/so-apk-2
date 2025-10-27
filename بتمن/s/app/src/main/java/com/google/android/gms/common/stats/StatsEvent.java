package com.google.android.gms.common.stats;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
@Deprecated
/* loaded from: classes.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    public interface Types {
    }

    public abstract int r();

    public abstract long t();

    public final String toString() {
        long jU = u();
        int iR = r();
        long jT = t();
        String strY = y();
        StringBuilder sb = new StringBuilder(strY.length() + 53);
        sb.append(jU);
        sb.append("\t");
        sb.append(iR);
        sb.append("\t");
        sb.append(jT);
        sb.append(strY);
        return sb.toString();
    }

    public abstract long u();

    public abstract String y();
}
