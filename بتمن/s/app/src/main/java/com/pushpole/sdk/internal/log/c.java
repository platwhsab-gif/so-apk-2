package com.pushpole.sdk.internal.log;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class c implements Iterable<String> {

    /* renamed from: g, reason: collision with root package name */
    private Bundle f10874g;

    public c() {
    }

    public c(String... strArr) {
        this();
        for (int i8 = 0; i8 < (strArr.length / 2) * 2; i8 += 2) {
            b(strArr[i8], strArr[i8 + 1]);
        }
    }

    public final Bundle a() {
        if (this.f10874g == null) {
            this.f10874g = new Bundle();
        }
        return this.f10874g;
    }

    public final void b(String str, String str2) {
        a().putString(str, str2);
    }

    public final Map<String, String> c() {
        HashMap map = new HashMap();
        for (String str : a().keySet()) {
            map.put(str, this.f10874g.getString(str));
        }
        return map;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return a().keySet().iterator();
    }
}
