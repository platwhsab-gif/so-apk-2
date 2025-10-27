package k1;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import k1.i0;
import v0.r1;

/* loaded from: classes.dex */
public final class j implements i0.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f13715a;

    /* renamed from: b, reason: collision with root package name */
    private final List<r1> f13716b;

    public j(int i8) {
        this(i8, com.google.common.collect.q.r());
    }

    public j(int i8, List<r1> list) {
        this.f13715a = i8;
        this.f13716b = list;
    }

    private d0 c(i0.b bVar) {
        return new d0(e(bVar));
    }

    private k0 d(i0.b bVar) {
        return new k0(e(bVar));
    }

    private List<r1> e(i0.b bVar) {
        String str;
        int i8;
        if (f(32)) {
            return this.f13716b;
        }
        p2.a0 a0Var = new p2.a0(bVar.f13709d);
        List<r1> arrayList = this.f13716b;
        while (a0Var.a() > 0) {
            int iC = a0Var.C();
            int iE = a0Var.e() + a0Var.C();
            if (iC == 134) {
                arrayList = new ArrayList<>();
                int iC2 = a0Var.C() & 31;
                for (int i9 = 0; i9 < iC2; i9++) {
                    String strZ = a0Var.z(3);
                    int iC3 = a0Var.C();
                    boolean z8 = (iC3 & 128) != 0;
                    if (z8) {
                        i8 = iC3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i8 = 1;
                    }
                    byte bC = (byte) a0Var.C();
                    a0Var.P(1);
                    List<byte[]> listB = null;
                    if (z8) {
                        listB = p2.e.b((bC & 64) != 0);
                    }
                    arrayList.add(new r1.b().e0(str).V(strZ).F(i8).T(listB).E());
                }
            }
            a0Var.O(iE);
        }
        return arrayList;
    }

    private boolean f(int i8) {
        return (i8 & this.f13715a) != 0;
    }

    @Override // k1.i0.c
    public i0 a(int i8, i0.b bVar) {
        if (i8 != 2) {
            if (i8 == 3 || i8 == 4) {
                return new w(new t(bVar.f13707b));
            }
            if (i8 == 21) {
                return new w(new r());
            }
            if (i8 == 27) {
                if (f(4)) {
                    return null;
                }
                return new w(new p(c(bVar), f(1), f(8)));
            }
            if (i8 == 36) {
                return new w(new q(c(bVar)));
            }
            if (i8 == 89) {
                return new w(new l(bVar.f13708c));
            }
            if (i8 != 138) {
                if (i8 == 172) {
                    return new w(new f(bVar.f13707b));
                }
                if (i8 == 257) {
                    return new c0(new v("application/vnd.dvb.ait"));
                }
                if (i8 == 134) {
                    if (f(16)) {
                        return null;
                    }
                    return new c0(new v("application/x-scte35"));
                }
                if (i8 != 135) {
                    switch (i8) {
                        case 15:
                            if (!f(2)) {
                                break;
                            }
                            break;
                        case 16:
                            break;
                        case 17:
                            if (!f(2)) {
                                break;
                            }
                            break;
                        default:
                            switch (i8) {
                                case 130:
                                    if (!f(64)) {
                                    }
                                    break;
                            }
                    }
                    return null;
                }
                return new w(new c(bVar.f13707b));
            }
            return new w(new k(bVar.f13707b));
        }
        return new w(new n(d(bVar)));
    }

    @Override // k1.i0.c
    public SparseArray<i0> b() {
        return new SparseArray<>();
    }
}
