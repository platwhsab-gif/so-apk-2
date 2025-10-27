package v0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import m1.l;
import x0.z;

/* loaded from: classes.dex */
public class n implements h3 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f17432a;

    /* renamed from: e, reason: collision with root package name */
    private boolean f17436e;

    /* renamed from: g, reason: collision with root package name */
    private boolean f17438g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17439h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f17440i;

    /* renamed from: b, reason: collision with root package name */
    private final m1.j f17433b = new m1.j();

    /* renamed from: c, reason: collision with root package name */
    private int f17434c = 0;

    /* renamed from: d, reason: collision with root package name */
    private long f17435d = 5000;

    /* renamed from: f, reason: collision with root package name */
    private m1.q f17437f = m1.q.f14600a;

    public n(Context context) {
        this.f17432a = context;
    }

    @Override // v0.h3
    public d3[] a(Handler handler, q2.w wVar, x0.s sVar, d2.n nVar, n1.e eVar) {
        ArrayList<d3> arrayList = new ArrayList<>();
        h(this.f17432a, this.f17434c, this.f17437f, this.f17436e, handler, wVar, this.f17435d, arrayList);
        x0.t tVarC = c(this.f17432a, this.f17438g, this.f17439h, this.f17440i);
        if (tVarC != null) {
            b(this.f17432a, this.f17434c, this.f17437f, this.f17436e, tVarC, handler, sVar, arrayList);
        }
        g(this.f17432a, nVar, handler.getLooper(), this.f17434c, arrayList);
        e(this.f17432a, eVar, handler.getLooper(), this.f17434c, arrayList);
        d(this.f17432a, this.f17434c, arrayList);
        f(this.f17432a, handler, this.f17434c, arrayList);
        return (d3[]) arrayList.toArray(new d3[0]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(5:47|9|10|56|11)|18|54|19|20|(2:49|21)|57|28|29|52|30|59|37|42) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c2, code lost:
    
        r6 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cd, code lost:
    
        r5 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b(android.content.Context r15, int r16, m1.q r17, boolean r18, x0.t r19, android.os.Handler r20, x0.s r21, java.util.ArrayList<v0.d3> r22) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.n.b(android.content.Context, int, m1.q, boolean, x0.t, android.os.Handler, x0.s, java.util.ArrayList):void");
    }

    protected x0.t c(Context context, boolean z8, boolean z9, boolean z10) {
        return new z.e().g(x0.f.c(context)).i(z8).h(z9).j(z10 ? 1 : 0).f();
    }

    protected void d(Context context, int i8, ArrayList<d3> arrayList) {
        arrayList.add(new r2.b());
    }

    protected void e(Context context, n1.e eVar, Looper looper, int i8, ArrayList<d3> arrayList) {
        arrayList.add(new com.google.android.exoplayer2.metadata.a(eVar, looper));
    }

    protected void f(Context context, Handler handler, int i8, ArrayList<d3> arrayList) {
    }

    protected void g(Context context, d2.n nVar, Looper looper, int i8, ArrayList<d3> arrayList) {
        arrayList.add(new d2.o(nVar, looper));
    }

    protected void h(Context context, int i8, m1.q qVar, boolean z8, Handler handler, q2.w wVar, long j8, ArrayList<d3> arrayList) {
        int i9;
        arrayList.add(new q2.h(context, i(), qVar, j8, z8, handler, wVar, 50));
        if (i8 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i8 == 2) {
            size--;
        }
        try {
            try {
                i9 = size + 1;
            } catch (ClassNotFoundException unused) {
            }
            try {
                try {
                    arrayList.add(size, (d3) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, q2.w.class, Integer.TYPE).newInstance(Long.valueOf(j8), handler, wVar, 50));
                    p2.r.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused2) {
                    size = i9;
                    i9 = size;
                    arrayList.add(i9, (d3) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, q2.w.class, Integer.TYPE).newInstance(Long.valueOf(j8), handler, wVar, 50));
                    p2.r.f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                }
                arrayList.add(i9, (d3) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, q2.w.class, Integer.TYPE).newInstance(Long.valueOf(j8), handler, wVar, 50));
                p2.r.f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
            } catch (ClassNotFoundException unused3) {
            } catch (Exception e8) {
                throw new RuntimeException("Error instantiating AV1 extension", e8);
            }
        } catch (Exception e9) {
            throw new RuntimeException("Error instantiating VP9 extension", e9);
        }
    }

    protected l.b i() {
        return this.f17433b;
    }
}
