package u1;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import o2.l;
import o2.t;
import u1.x;

/* loaded from: classes.dex */
public final class m implements x.a {

    /* renamed from: a, reason: collision with root package name */
    private final a f16881a;

    /* renamed from: b, reason: collision with root package name */
    private l.a f16882b;

    /* renamed from: c, reason: collision with root package name */
    private long f16883c;

    /* renamed from: d, reason: collision with root package name */
    private long f16884d;

    /* renamed from: e, reason: collision with root package name */
    private long f16885e;

    /* renamed from: f, reason: collision with root package name */
    private float f16886f;

    /* renamed from: g, reason: collision with root package name */
    private float f16887g;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final a1.r f16888a;

        /* renamed from: b, reason: collision with root package name */
        private final Map<Integer, s2.o<x.a>> f16889b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        private final Set<Integer> f16890c = new HashSet();

        /* renamed from: d, reason: collision with root package name */
        private final Map<Integer, x.a> f16891d = new HashMap();

        /* renamed from: e, reason: collision with root package name */
        private l.a f16892e;

        public a(a1.r rVar) {
            this.f16888a = rVar;
        }

        public void a(l.a aVar) {
            if (aVar != this.f16892e) {
                this.f16892e = aVar;
                this.f16891d.clear();
            }
        }
    }

    public m(Context context, a1.r rVar) {
        this(new t.a(context), rVar);
    }

    public m(l.a aVar, a1.r rVar) {
        this.f16882b = aVar;
        a aVar2 = new a(rVar);
        this.f16881a = aVar2;
        aVar2.a(aVar);
        this.f16883c = -9223372036854775807L;
        this.f16884d = -9223372036854775807L;
        this.f16885e = -9223372036854775807L;
        this.f16886f = -3.4028235E38f;
        this.f16887g = -3.4028235E38f;
    }
}
