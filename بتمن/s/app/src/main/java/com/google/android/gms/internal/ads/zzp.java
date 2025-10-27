package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class zzp {

    /* renamed from: a, reason: collision with root package name */
    public final int f9720a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f9721b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, String> f9722c;

    /* renamed from: d, reason: collision with root package name */
    public final List<zzl> f9723d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9724e;

    /* renamed from: f, reason: collision with root package name */
    private final long f9725f;

    private zzp(int i8, byte[] bArr, Map<String, String> map, List<zzl> list, boolean z8, long j8) {
        this.f9720a = i8;
        this.f9721b = bArr;
        this.f9722c = map;
        this.f9723d = list == null ? null : Collections.unmodifiableList(list);
        this.f9724e = z8;
        this.f9725f = j8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public zzp(int i8, byte[] bArr, Map<String, String> map, boolean z8, long j8) {
        List arrayList;
        if (map == null) {
            arrayList = null;
        } else if (map.isEmpty()) {
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new zzl(entry.getKey(), entry.getValue()));
            }
        }
        this(i8, bArr, map, arrayList, z8, j8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzp(int i8, byte[] bArr, boolean z8, long j8, List<zzl> list) {
        Map treeMap;
        if (list == null) {
            treeMap = null;
        } else if (list.isEmpty()) {
            treeMap = Collections.emptyMap();
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (zzl zzlVar : list) {
                treeMap.put(zzlVar.a(), zzlVar.b());
            }
        }
        this(i8, bArr, treeMap, list, z8, j8);
    }

    @Deprecated
    public zzp(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }
}
