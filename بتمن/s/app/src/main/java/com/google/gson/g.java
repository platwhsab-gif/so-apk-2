package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: h, reason: collision with root package name */
    private String f10619h;

    /* renamed from: a, reason: collision with root package name */
    private Excluder f10612a = Excluder.f10629m;

    /* renamed from: b, reason: collision with root package name */
    private u f10613b = u.DEFAULT;

    /* renamed from: c, reason: collision with root package name */
    private e f10614c = d.IDENTITY;

    /* renamed from: d, reason: collision with root package name */
    private final Map<Type, h<?>> f10615d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final List<w> f10616e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final List<w> f10617f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private boolean f10618g = false;

    /* renamed from: i, reason: collision with root package name */
    private int f10620i = 2;

    /* renamed from: j, reason: collision with root package name */
    private int f10621j = 2;

    /* renamed from: k, reason: collision with root package name */
    private boolean f10622k = false;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10623l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10624m = true;

    /* renamed from: n, reason: collision with root package name */
    private boolean f10625n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f10626o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f10627p = false;

    private void a(String str, int i8, int i9, List<w> list) {
        a aVar;
        a aVar2;
        a aVar3;
        if (str != null && !"".equals(str.trim())) {
            aVar = new a(Date.class, str);
            aVar2 = new a(Timestamp.class, str);
            aVar3 = new a(java.sql.Date.class, str);
        } else {
            if (i8 == 2 || i9 == 2) {
                return;
            }
            a aVar4 = new a(Date.class, i8, i9);
            a aVar5 = new a(Timestamp.class, i8, i9);
            a aVar6 = new a(java.sql.Date.class, i8, i9);
            aVar = aVar4;
            aVar2 = aVar5;
            aVar3 = aVar6;
        }
        list.add(TypeAdapters.a(Date.class, aVar));
        list.add(TypeAdapters.a(Timestamp.class, aVar2));
        list.add(TypeAdapters.a(java.sql.Date.class, aVar3));
    }

    public f b() {
        List<w> arrayList = new ArrayList<>(this.f10616e.size() + this.f10617f.size() + 3);
        arrayList.addAll(this.f10616e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f10617f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.f10619h, this.f10620i, this.f10621j, arrayList);
        return new f(this.f10612a, this.f10614c, this.f10615d, this.f10618g, this.f10622k, this.f10626o, this.f10624m, this.f10625n, this.f10627p, this.f10623l, this.f10613b, this.f10619h, this.f10620i, this.f10621j, this.f10616e, this.f10617f, arrayList);
    }

    public g c(Class<?> cls, Object obj) {
        boolean z8 = obj instanceof s;
        f3.a.a(z8 || (obj instanceof k) || (obj instanceof v));
        if ((obj instanceof k) || z8) {
            this.f10617f.add(TreeTypeAdapter.f(cls, obj));
        }
        if (obj instanceof v) {
            this.f10616e.add(TypeAdapters.d(cls, (v) obj));
        }
        return this;
    }
}
