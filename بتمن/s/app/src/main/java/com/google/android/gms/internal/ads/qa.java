package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class qa<FieldDescriptorType extends zzbbi<FieldDescriptorType>> {

    /* renamed from: d, reason: collision with root package name */
    private static final qa f7039d = new qa(true);

    /* renamed from: b, reason: collision with root package name */
    private boolean f7041b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7042c = false;

    /* renamed from: a, reason: collision with root package name */
    private final dc<FieldDescriptorType, Object> f7040a = dc.n(16);

    private qa() {
    }

    private qa(boolean z8) {
        k();
    }

    static int f(zzbes zzbesVar, int i8, Object obj) {
        int iM = zzbav.M(i8);
        if (zzbesVar == zzbes.zzeaj) {
            zzbbq.g((zzbcu) obj);
            iM <<= 1;
        }
        return iM + p(zzbesVar, obj);
    }

    private final Object g(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f7040a.get(fielddescriptortype);
        return obj instanceof zzbbx ? zzbbx.e() : obj;
    }

    private final void i(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.b()) {
            j(fielddescriptortype.g(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                j(fielddescriptortype.g(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzbbx) {
            this.f7042c = true;
        }
        this.f7040a.put(fielddescriptortype, obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0011. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void j(com.google.android.gms.internal.ads.zzbes r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.ads.zzbbq.a(r3)
            int[] r0 = com.google.android.gms.internal.ads.ra.f7076a
            com.google.android.gms.internal.ads.zzbex r2 = r2.zzagl()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L41;
                case 2: goto L3e;
                case 3: goto L3b;
                case 4: goto L38;
                case 5: goto L35;
                case 6: goto L32;
                case 7: goto L29;
                case 8: goto L20;
                case 9: goto L15;
                default: goto L14;
            }
        L14:
            goto L44
        L15:
            boolean r2 = r3 instanceof com.google.android.gms.internal.ads.zzbcu
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof com.google.android.gms.internal.ads.zzbbx
            if (r2 == 0) goto L1e
            goto L43
        L1e:
            r0 = 0
            goto L43
        L20:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof com.google.android.gms.internal.ads.zzbbr
            if (r2 == 0) goto L1e
            goto L43
        L29:
            boolean r2 = r3 instanceof com.google.android.gms.internal.ads.zzbah
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1e
            goto L43
        L32:
            boolean r0 = r3 instanceof java.lang.String
            goto L43
        L35:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L43
        L38:
            boolean r0 = r3 instanceof java.lang.Double
            goto L43
        L3b:
            boolean r0 = r3 instanceof java.lang.Float
            goto L43
        L3e:
            boolean r0 = r3 instanceof java.lang.Long
            goto L43
        L41:
            boolean r0 = r3 instanceof java.lang.Integer
        L43:
            r1 = r0
        L44:
            if (r1 == 0) goto L47
            return
        L47:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            goto L50
        L4f:
            throw r2
        L50:
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.qa.j(com.google.android.gms.internal.ads.zzbes, java.lang.Object):void");
    }

    public static <T extends zzbbi<T>> qa<T> l() {
        return f7039d;
    }

    private static int o(zzbbi<?> zzbbiVar, Object obj) {
        zzbes zzbesVarG = zzbbiVar.g();
        int iZzhq = zzbbiVar.zzhq();
        if (!zzbbiVar.b()) {
            return f(zzbesVarG, iZzhq, obj);
        }
        int iF = 0;
        List list = (List) obj;
        if (zzbbiVar.e()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iF += p(zzbesVarG, it.next());
            }
            return zzbav.M(iZzhq) + iF + zzbav.U(iF);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iF += f(zzbesVarG, iZzhq, it2.next());
        }
        return iF;
    }

    private static int p(zzbes zzbesVar, Object obj) {
        switch (ra.f7077b[zzbesVar.ordinal()]) {
            case 1:
                return zzbav.E(((Double) obj).doubleValue());
            case 2:
                return zzbav.F(((Float) obj).floatValue());
            case 3:
                return zzbav.r0(((Long) obj).longValue());
            case 4:
                return zzbav.u0(((Long) obj).longValue());
            case 5:
                return zzbav.N(((Integer) obj).intValue());
            case 6:
                return zzbav.A0(((Long) obj).longValue());
            case 7:
                return zzbav.Q(((Integer) obj).intValue());
            case 8:
                return zzbav.t(((Boolean) obj).booleanValue());
            case 9:
                return zzbav.i0((zzbcu) obj);
            case 10:
                return obj instanceof zzbbx ? zzbav.d((zzbbx) obj) : zzbav.c0((zzbcu) obj);
            case 11:
                return obj instanceof zzbah ? zzbav.r((zzbah) obj) : zzbav.a0((String) obj);
            case 12:
                return obj instanceof zzbah ? zzbav.r((zzbah) obj) : zzbav.y0((byte[]) obj);
            case 13:
                return zzbav.O(((Integer) obj).intValue());
            case 14:
                return zzbav.R(((Integer) obj).intValue());
            case 15:
                return zzbav.C0(((Long) obj).longValue());
            case 16:
                return zzbav.P(((Integer) obj).intValue());
            case 17:
                return zzbav.x0(((Long) obj).longValue());
            case 18:
                return obj instanceof zzbbr ? zzbav.S(((zzbbr) obj).zzhq()) : zzbav.S(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean q(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.i() == zzbex.MESSAGE) {
            boolean zB = key.b();
            Object value = entry.getValue();
            if (zB) {
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    if (!((zzbcu) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                if (!(value instanceof zzbcu)) {
                    if (value instanceof zzbbx) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((zzbcu) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void r(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzbbx) {
            value = zzbbx.e();
        }
        if (key.b()) {
            Object objG = g(key);
            if (objG == null) {
                objG = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objG).add(t(it.next()));
            }
            this.f7040a.put(key, objG);
            return;
        }
        if (key.i() != zzbex.MESSAGE) {
            this.f7040a.put(key, t(value));
            return;
        }
        Object objG2 = g(key);
        if (objG2 == null) {
            this.f7040a.put(key, t(value));
        } else {
            this.f7040a.put(key, objG2 instanceof zzbdb ? key.d((zzbdb) objG2, (zzbdb) value) : key.l(((zzbcu) objG2).f(), (zzbcu) value).t());
        }
    }

    private static int s(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (key.i() != zzbex.MESSAGE || key.b() || key.e()) {
            return o(key, value);
        }
        boolean z8 = value instanceof zzbbx;
        int iZzhq = entry.getKey().zzhq();
        return z8 ? zzbav.w(iZzhq, (zzbbx) value) : zzbav.x(iZzhq, (zzbcu) value);
    }

    private static Object t(Object obj) {
        if (obj instanceof zzbdb) {
            return ((zzbdb) obj).U();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    final Iterator<Map.Entry<FieldDescriptorType, Object>> a() {
        return this.f7042c ? new za(this.f7040a.i().iterator()) : this.f7040a.i().iterator();
    }

    final boolean b() {
        return this.f7040a.isEmpty();
    }

    public final boolean c() {
        return this.f7041b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        qa qaVar = new qa();
        for (int i8 = 0; i8 < this.f7040a.g(); i8++) {
            Map.Entry<K, Object> entryO = this.f7040a.o(i8);
            qaVar.i((zzbbi) entryO.getKey(), entryO.getValue());
        }
        Iterator it = this.f7040a.h().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            qaVar.i((zzbbi) entry.getKey(), entry.getValue());
        }
        qaVar.f7042c = this.f7042c;
        return qaVar;
    }

    public final boolean d() {
        for (int i8 = 0; i8 < this.f7040a.g(); i8++) {
            if (!q(this.f7040a.o(i8))) {
                return false;
            }
        }
        Iterator it = this.f7040a.h().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> e() {
        return this.f7042c ? new za(this.f7040a.entrySet().iterator()) : this.f7040a.entrySet().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qa) {
            return this.f7040a.equals(((qa) obj).f7040a);
        }
        return false;
    }

    public final void h(qa<FieldDescriptorType> qaVar) {
        for (int i8 = 0; i8 < qaVar.f7040a.g(); i8++) {
            r(qaVar.f7040a.o(i8));
        }
        Iterator it = qaVar.f7040a.h().iterator();
        while (it.hasNext()) {
            r((Map.Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.f7040a.hashCode();
    }

    public final void k() {
        if (this.f7041b) {
            return;
        }
        this.f7040a.f();
        this.f7041b = true;
    }

    public final int m() {
        int iO = 0;
        for (int i8 = 0; i8 < this.f7040a.g(); i8++) {
            Map.Entry<K, Object> entryO = this.f7040a.o(i8);
            iO += o((zzbbi) entryO.getKey(), entryO.getValue());
        }
        Iterator it = this.f7040a.h().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iO += o((zzbbi) entry.getKey(), entry.getValue());
        }
        return iO;
    }

    public final int n() {
        int iS = 0;
        for (int i8 = 0; i8 < this.f7040a.g(); i8++) {
            iS += s(this.f7040a.o(i8));
        }
        Iterator it = this.f7040a.h().iterator();
        while (it.hasNext()) {
            iS += s((Map.Entry) it.next());
        }
        return iS;
    }
}
