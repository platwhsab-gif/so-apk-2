package com.bumptech.glide.manager;

import android.util.Log;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class RequestTracker {

    /* renamed from: a, reason: collision with root package name */
    private final Set<Request> f4066a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    private final List<Request> f4067b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private boolean f4068c;

    public boolean a(Request request) {
        boolean z8 = true;
        if (request == null) {
            return true;
        }
        boolean zRemove = this.f4066a.remove(request);
        if (!this.f4067b.remove(request) && !zRemove) {
            z8 = false;
        }
        if (z8) {
            request.clear();
        }
        return z8;
    }

    public void b() {
        Iterator it = Util.j(this.f4066a).iterator();
        while (it.hasNext()) {
            a((Request) it.next());
        }
        this.f4067b.clear();
    }

    public void c() {
        this.f4068c = true;
        for (Request request : Util.j(this.f4066a)) {
            if (request.isRunning() || request.j()) {
                request.clear();
                this.f4067b.add(request);
            }
        }
    }

    public void d() {
        this.f4068c = true;
        for (Request request : Util.j(this.f4066a)) {
            if (request.isRunning()) {
                request.pause();
                this.f4067b.add(request);
            }
        }
    }

    public void e() {
        for (Request request : Util.j(this.f4066a)) {
            if (!request.j() && !request.f()) {
                request.clear();
                if (this.f4068c) {
                    this.f4067b.add(request);
                } else {
                    request.h();
                }
            }
        }
    }

    public void f() {
        this.f4068c = false;
        for (Request request : Util.j(this.f4066a)) {
            if (!request.j() && !request.isRunning()) {
                request.h();
            }
        }
        this.f4067b.clear();
    }

    public void g(Request request) {
        this.f4066a.add(request);
        if (!this.f4068c) {
            request.h();
            return;
        }
        request.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f4067b.add(request);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f4066a.size() + ", isPaused=" + this.f4068c + "}";
    }
}
