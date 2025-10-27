package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class x3 {

    /* renamed from: a, reason: collision with root package name */
    long f7308a;

    /* renamed from: b, reason: collision with root package name */
    final String f7309b;

    /* renamed from: c, reason: collision with root package name */
    final String f7310c;

    /* renamed from: d, reason: collision with root package name */
    final long f7311d;

    /* renamed from: e, reason: collision with root package name */
    final long f7312e;

    /* renamed from: f, reason: collision with root package name */
    final long f7313f;

    /* renamed from: g, reason: collision with root package name */
    final long f7314g;

    /* renamed from: h, reason: collision with root package name */
    final List<zzl> f7315h;

    /* JADX WARN: Illegal instructions before constructor call */
    x3(String str, zzc zzcVar) {
        List<zzl> list;
        String str2 = zzcVar.f8822b;
        long j8 = zzcVar.f8823c;
        long j9 = zzcVar.f8824d;
        long j10 = zzcVar.f8825e;
        long j11 = zzcVar.f8826f;
        List<zzl> list2 = zzcVar.f8828h;
        if (list2 != null) {
            list = list2;
        } else {
            Map<String, String> map = zzcVar.f8827g;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new zzl(entry.getKey(), entry.getValue()));
            }
            list = arrayList;
        }
        this(str, str2, j8, j9, j10, j11, list);
        this.f7308a = zzcVar.f8821a.length;
    }

    private x3(String str, String str2, long j8, long j9, long j10, long j11, List<zzl> list) {
        this.f7309b = str;
        this.f7310c = "".equals(str2) ? null : str2;
        this.f7311d = j8;
        this.f7312e = j9;
        this.f7313f = j10;
        this.f7314g = j11;
        this.f7315h = list;
    }

    static x3 b(n4 n4Var) throws IOException {
        if (zzam.k(n4Var) == 538247942) {
            return new x3(zzam.e(n4Var), zzam.e(n4Var), zzam.m(n4Var), zzam.m(n4Var), zzam.m(n4Var), zzam.m(n4Var), zzam.l(n4Var));
        }
        throw new IOException();
    }

    final boolean a(OutputStream outputStream) {
        try {
            zzam.f(outputStream, 538247942);
            zzam.h(outputStream, this.f7309b);
            String str = this.f7310c;
            if (str == null) {
                str = "";
            }
            zzam.h(outputStream, str);
            zzam.g(outputStream, this.f7311d);
            zzam.g(outputStream, this.f7312e);
            zzam.g(outputStream, this.f7313f);
            zzam.g(outputStream, this.f7314g);
            List<zzl> list = this.f7315h;
            if (list != null) {
                zzam.f(outputStream, list.size());
                for (zzl zzlVar : list) {
                    zzam.h(outputStream, zzlVar.a());
                    zzam.h(outputStream, zzlVar.b());
                }
            } else {
                zzam.f(outputStream, 0);
            }
            outputStream.flush();
            return true;
        } catch (IOException e8) {
            zzaf.a("%s", e8.toString());
            return false;
        }
    }
}
