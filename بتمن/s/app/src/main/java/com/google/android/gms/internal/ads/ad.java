package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class ad extends IllegalArgumentException {
    ad(int i8, int i9) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unpaired surrogate at index ");
        sb.append(i8);
        sb.append(" of ");
        sb.append(i9);
        super(sb.toString());
    }
}
