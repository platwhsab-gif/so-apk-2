package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzng {

    /* renamed from: a, reason: collision with root package name */
    private final Collection<zzna<?>> f9434a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Collection<zzna<String>> f9435b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Collection<zzna<String>> f9436c = new ArrayList();

    public final void a(SharedPreferences.Editor editor, int i8, JSONObject jSONObject) {
        for (zzna<?> zznaVar : this.f9434a) {
            if (zznaVar.b() == 1) {
                zznaVar.j(editor, zznaVar.l(jSONObject));
            }
        }
    }

    public final void b(zzna zznaVar) {
        this.f9434a.add(zznaVar);
    }

    public final void c(zzna<String> zznaVar) {
        this.f9435b.add(zznaVar);
    }

    public final void d(zzna<String> zznaVar) {
        this.f9436c.add(zznaVar);
    }

    public final List<String> e() {
        ArrayList arrayList = new ArrayList();
        Iterator<zzna<String>> it = this.f9435b.iterator();
        while (it.hasNext()) {
            String str = (String) zzkb.g().c(it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final List<String> f() {
        List<String> listE = e();
        Iterator<zzna<String>> it = this.f9436c.iterator();
        while (it.hasNext()) {
            String str = (String) zzkb.g().c(it.next());
            if (str != null) {
                listE.add(str);
            }
        }
        return listE;
    }
}
