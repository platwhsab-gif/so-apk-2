package e1;

import a1.k;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p2.a0;

/* loaded from: classes.dex */
final class d extends e {

    /* renamed from: b, reason: collision with root package name */
    private long f11255b;

    /* renamed from: c, reason: collision with root package name */
    private long[] f11256c;

    /* renamed from: d, reason: collision with root package name */
    private long[] f11257d;

    public d() {
        super(new k());
        this.f11255b = -9223372036854775807L;
        this.f11256c = new long[0];
        this.f11257d = new long[0];
    }

    private static Boolean g(a0 a0Var) {
        return Boolean.valueOf(a0Var.C() == 1);
    }

    private static Object h(a0 a0Var, int i8) {
        if (i8 == 0) {
            return j(a0Var);
        }
        if (i8 == 1) {
            return g(a0Var);
        }
        if (i8 == 2) {
            return n(a0Var);
        }
        if (i8 == 3) {
            return l(a0Var);
        }
        if (i8 == 8) {
            return k(a0Var);
        }
        if (i8 == 10) {
            return m(a0Var);
        }
        if (i8 != 11) {
            return null;
        }
        return i(a0Var);
    }

    private static Date i(a0 a0Var) {
        Date date = new Date((long) j(a0Var).doubleValue());
        a0Var.P(2);
        return date;
    }

    private static Double j(a0 a0Var) {
        return Double.valueOf(Double.longBitsToDouble(a0Var.v()));
    }

    private static HashMap<String, Object> k(a0 a0Var) {
        int iG = a0Var.G();
        HashMap<String, Object> map = new HashMap<>(iG);
        for (int i8 = 0; i8 < iG; i8++) {
            String strN = n(a0Var);
            Object objH = h(a0Var, o(a0Var));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap<String, Object> l(a0 a0Var) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strN = n(a0Var);
            int iO = o(a0Var);
            if (iO == 9) {
                return map;
            }
            Object objH = h(a0Var, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList<Object> m(a0 a0Var) {
        int iG = a0Var.G();
        ArrayList<Object> arrayList = new ArrayList<>(iG);
        for (int i8 = 0; i8 < iG; i8++) {
            Object objH = h(a0Var, o(a0Var));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(a0 a0Var) {
        int I = a0Var.I();
        int iE = a0Var.e();
        a0Var.P(I);
        return new String(a0Var.d(), iE, I);
    }

    private static int o(a0 a0Var) {
        return a0Var.C();
    }

    @Override // e1.e
    protected boolean b(a0 a0Var) {
        return true;
    }

    @Override // e1.e
    protected boolean c(a0 a0Var, long j8) {
        if (o(a0Var) != 2 || !"onMetaData".equals(n(a0Var)) || a0Var.a() == 0 || o(a0Var) != 8) {
            return false;
        }
        HashMap<String, Object> mapK = k(a0Var);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f11255b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f11256c = new long[size];
                this.f11257d = new long[size];
                for (int i8 = 0; i8 < size; i8++) {
                    Object obj5 = list.get(i8);
                    Object obj6 = list2.get(i8);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f11256c = new long[0];
                        this.f11257d = new long[0];
                        break;
                    }
                    this.f11256c[i8] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f11257d[i8] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f11255b;
    }

    public long[] e() {
        return this.f11257d;
    }

    public long[] f() {
        return this.f11256c;
    }
}
