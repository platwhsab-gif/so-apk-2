package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public class TaskCompletionSource<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final w<TResult> f10313a = new w<>();

    public Task<TResult> a() {
        return this.f10313a;
    }

    public void b(Exception exc) {
        this.f10313a.p(exc);
    }

    public void c(TResult tresult) {
        this.f10313a.q(tresult);
    }

    public boolean d(Exception exc) {
        return this.f10313a.s(exc);
    }

    public boolean e(TResult tresult) {
        return this.f10313a.t(tresult);
    }
}
