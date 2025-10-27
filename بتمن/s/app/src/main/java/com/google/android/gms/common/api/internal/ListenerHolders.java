package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

@KeepForSdk
/* loaded from: classes.dex */
public class ListenerHolders {

    /* renamed from: a, reason: collision with root package name */
    private final Set<ListenerHolder<?>> f5626a = Collections.newSetFromMap(new WeakHashMap());

    public final void a() {
        Iterator<ListenerHolder<?>> it = this.f5626a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f5626a.clear();
    }
}
