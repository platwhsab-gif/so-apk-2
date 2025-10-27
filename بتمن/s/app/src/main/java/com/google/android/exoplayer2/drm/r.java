package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.drm.p;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import o2.d0;
import o2.l;
import o2.p;
import o2.p0;
import p2.m0;
import z0.u;

/* loaded from: classes.dex */
public final class r implements s {

    /* renamed from: a, reason: collision with root package name */
    private final l.a f4539a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4540b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4541c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, String> f4542d;

    public r(String str, boolean z8, l.a aVar) {
        p2.a.a((z8 && TextUtils.isEmpty(str)) ? false : true);
        this.f4539a = aVar;
        this.f4540b = str;
        this.f4541c = z8;
        this.f4542d = new HashMap();
    }

    private static byte[] c(l.a aVar, String str, byte[] bArr, Map<String, String> map) throws u {
        p0 p0Var = new p0(aVar.a());
        o2.p pVarA = new p.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i8 = 0;
        o2.p pVarA2 = pVarA;
        while (true) {
            try {
                o2.n nVar = new o2.n(p0Var, pVarA2);
                try {
                    return m0.U0(nVar);
                } catch (d0 e8) {
                    String strD = d(e8, i8);
                    if (strD == null) {
                        throw e8;
                    }
                    i8++;
                    pVarA2 = pVarA2.a().j(strD).a();
                } finally {
                    m0.n(nVar);
                }
            } catch (Exception e9) {
                throw new u(pVarA, (Uri) p2.a.e(p0Var.p()), p0Var.i(), p0Var.o(), e9);
            }
        }
    }

    private static String d(d0 d0Var, int i8) {
        Map<String, List<String>> map;
        List<String> list;
        int i9 = d0Var.f15152j;
        if (!((i9 == 307 || i9 == 308) && i8 < 5) || (map = d0Var.f15154l) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // com.google.android.exoplayer2.drm.s
    public byte[] a(UUID uuid, p.a aVar) throws u {
        String strB = aVar.b();
        if (this.f4541c || TextUtils.isEmpty(strB)) {
            strB = this.f4540b;
        }
        if (TextUtils.isEmpty(strB)) {
            throw new u(new p.b().i(Uri.EMPTY).a(), Uri.EMPTY, com.google.common.collect.r.j(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = v0.j.f17324e;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : v0.j.f17322c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f4542d) {
            map.putAll(this.f4542d);
        }
        return c(this.f4539a, strB, aVar.a(), map);
    }

    @Override // com.google.android.exoplayer2.drm.s
    public byte[] b(UUID uuid, p.d dVar) throws u {
        return c(this.f4539a, dVar.b() + "&signedRequest=" + m0.D(dVar.a()), null, Collections.emptyMap());
    }

    public void e(String str, String str2) {
        p2.a.e(str);
        p2.a.e(str2);
        synchronized (this.f4542d) {
            this.f4542d.put(str, str2);
        }
    }
}
