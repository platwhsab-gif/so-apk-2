package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
final class q0 implements zabz {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f5726a;

    /* synthetic */ q0(a aVar, zaw zawVar) {
        this.f5726a = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void a(Bundle bundle) {
        this.f5726a.f5665s.lock();
        try {
            a.t(this.f5726a, bundle);
            this.f5726a.f5662p = ConnectionResult.f5470k;
            a.u(this.f5726a);
        } finally {
            this.f5726a.f5665s.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void b(int i8, boolean z8) {
        this.f5726a.f5665s.lock();
        try {
            a aVar = this.f5726a;
            if (aVar.f5664r || aVar.f5663q == null || !aVar.f5663q.C()) {
                this.f5726a.f5664r = false;
                a.s(this.f5726a, i8, z8);
            } else {
                this.f5726a.f5664r = true;
                this.f5726a.f5657k.C(i8);
            }
        } finally {
            this.f5726a.f5665s.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void c(ConnectionResult connectionResult) {
        this.f5726a.f5665s.lock();
        try {
            this.f5726a.f5662p = connectionResult;
            a.u(this.f5726a);
        } finally {
            this.f5726a.f5665s.unlock();
        }
    }
}
