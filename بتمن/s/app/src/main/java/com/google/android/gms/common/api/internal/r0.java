package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
final class r0 implements zabz {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f5728a;

    /* synthetic */ r0(a aVar, zay zayVar) {
        this.f5728a = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void a(Bundle bundle) {
        this.f5728a.f5665s.lock();
        try {
            this.f5728a.f5663q = ConnectionResult.f5470k;
            a.u(this.f5728a);
        } finally {
            this.f5728a.f5665s.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void b(int i8, boolean z8) {
        this.f5728a.f5665s.lock();
        try {
            a aVar = this.f5728a;
            if (aVar.f5664r) {
                aVar.f5664r = false;
                a.s(this.f5728a, i8, z8);
            } else {
                aVar.f5664r = true;
                this.f5728a.f5656j.C(i8);
            }
        } finally {
            this.f5728a.f5665s.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void c(ConnectionResult connectionResult) {
        this.f5728a.f5665s.lock();
        try {
            this.f5728a.f5663q = connectionResult;
            a.u(this.f5728a);
        } finally {
            this.f5728a.f5665s.unlock();
        }
    }
}
