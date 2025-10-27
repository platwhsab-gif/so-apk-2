package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class zal {

    /* renamed from: a, reason: collision with root package name */
    private final SparseIntArray f6093a;

    /* renamed from: b, reason: collision with root package name */
    private GoogleApiAvailabilityLight f6094b;

    public zal() {
        this(GoogleApiAvailability.p());
    }

    public zal(GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        this.f6093a = new SparseIntArray();
        Preconditions.k(googleApiAvailabilityLight);
        this.f6094b = googleApiAvailabilityLight;
    }

    public final int a(Context context, int i8) {
        return this.f6093a.get(i8, -1);
    }

    public final int b(Context context, Api.Client client) {
        Preconditions.k(context);
        Preconditions.k(client);
        int i8 = 0;
        if (!client.l()) {
            return 0;
        }
        int iN = client.n();
        int iA = a(context, iN);
        if (iA == -1) {
            int i9 = 0;
            while (true) {
                if (i9 >= this.f6093a.size()) {
                    i8 = -1;
                    break;
                }
                int iKeyAt = this.f6093a.keyAt(i9);
                if (iKeyAt > iN && this.f6093a.get(iKeyAt) == 0) {
                    break;
                }
                i9++;
            }
            iA = i8 == -1 ? this.f6094b.j(context, iN) : i8;
            this.f6093a.put(iN, iA);
        }
        return iA;
    }

    public final void c() {
        this.f6093a.clear();
    }
}
