package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IFragmentWrapper;

@KeepForSdk
/* loaded from: classes.dex */
public final class SupportFragmentWrapper extends IFragmentWrapper.Stub {

    /* renamed from: g, reason: collision with root package name */
    private Fragment f6299g;

    private SupportFragmentWrapper(Fragment fragment) {
        this.f6299g = fragment;
    }

    @KeepForSdk
    public static SupportFragmentWrapper O(Fragment fragment) {
        if (fragment != null) {
            return new SupportFragmentWrapper(fragment);
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean A5() {
        return this.f6299g.d0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void B0(IObjectWrapper iObjectWrapper) {
        View view = (View) ObjectWrapper.T(iObjectWrapper);
        Fragment fragment = this.f6299g;
        Preconditions.k(view);
        fragment.V1(view);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean B1() {
        return this.f6299g.k0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper D2() {
        return ObjectWrapper.Z(this.f6299g.X());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void G2(boolean z8) {
        this.f6299g.O1(z8);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper I1() {
        return ObjectWrapper.Z(this.f6299g.M());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void M(IObjectWrapper iObjectWrapper) {
        View view = (View) ObjectWrapper.T(iObjectWrapper);
        Fragment fragment = this.f6299g;
        Preconditions.k(view);
        fragment.v1(view);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean N0() {
        return this.f6299g.N();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final int O0() {
        return this.f6299g.B();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final Bundle P() {
        return this.f6299g.o();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void P1(boolean z8) {
        this.f6299g.J1(z8);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IFragmentWrapper Q5() {
        return O(this.f6299g.F());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean Y0() {
        return this.f6299g.W();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean Y4() {
        return this.f6299g.c0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper a4() {
        return ObjectWrapper.Z(this.f6299g.j());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void b3(Intent intent) {
        this.f6299g.R1(intent);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void c1(boolean z8) {
        this.f6299g.H1(z8);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean c7() {
        return this.f6299g.o0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean e4() {
        return this.f6299g.h0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final String f6() {
        return this.f6299g.T();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean m3() {
        return this.f6299g.e0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean p2() {
        return this.f6299g.m0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void q3(Intent intent, int i8) {
        this.f6299g.startActivityForResult(intent, i8);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IFragmentWrapper t3() {
        return O(this.f6299g.U());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final int v() {
        return this.f6299g.V();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void z6(boolean z8) {
        this.f6299g.Q1(z8);
    }
}
