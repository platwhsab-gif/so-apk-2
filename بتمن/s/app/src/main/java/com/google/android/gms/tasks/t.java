package com.google.android.gms.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes.dex */
final class t<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f10352a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Queue<s<TResult>> f10353b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10354c;

    t() {
    }

    public final void a(s<TResult> sVar) {
        synchronized (this.f10352a) {
            if (this.f10353b == null) {
                this.f10353b = new ArrayDeque();
            }
            this.f10353b.add(sVar);
        }
    }

    public final void b(Task<TResult> task) {
        s<TResult> sVarPoll;
        synchronized (this.f10352a) {
            if (this.f10353b != null && !this.f10354c) {
                this.f10354c = true;
                while (true) {
                    synchronized (this.f10352a) {
                        sVarPoll = this.f10353b.poll();
                        if (sVarPoll == null) {
                            this.f10354c = false;
                            return;
                        }
                    }
                    sVarPoll.b(task);
                }
            }
        }
    }
}
