package com.evernote.android.job;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
class f {

    /* renamed from: b, reason: collision with root package name */
    private static final o0.d f4316b = new o0.d("JobCreatorHolder");

    /* renamed from: a, reason: collision with root package name */
    private final List<e> f4317a = new CopyOnWriteArrayList();

    public void a(e eVar) {
        this.f4317a.add(eVar);
    }

    public b b(String str) {
        Iterator<e> it = this.f4317a.iterator();
        b bVarB = null;
        boolean z8 = false;
        while (it.hasNext()) {
            z8 = true;
            bVarB = it.next().b(str);
            if (bVarB != null) {
                break;
            }
        }
        if (!z8) {
            f4316b.k("no JobCreator added");
        }
        return bVarB;
    }

    public boolean c() {
        return this.f4317a.isEmpty();
    }
}
