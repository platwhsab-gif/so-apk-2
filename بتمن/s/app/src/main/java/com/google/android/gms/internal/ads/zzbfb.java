package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfb extends IOException {
    zzbfb(int i8, int i9) {
        StringBuilder sb = new StringBuilder(108);
        sb.append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ");
        sb.append(i8);
        sb.append(" limit ");
        sb.append(i9);
        sb.append(").");
        super(sb.toString());
    }
}
