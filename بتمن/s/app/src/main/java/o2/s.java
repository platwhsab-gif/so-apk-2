package o2;

import android.content.Context;
import android.os.Handler;
import java.util.HashMap;
import java.util.Map;
import o2.f;
import p2.y;

/* loaded from: classes.dex */
public final class s implements f, q0 {

    /* renamed from: p, reason: collision with root package name */
    public static final com.google.common.collect.q<Long> f15288p = com.google.common.collect.q.v(4800000L, 3100000L, 2100000L, 1500000L, 800000L);

    /* renamed from: q, reason: collision with root package name */
    public static final com.google.common.collect.q<Long> f15289q = com.google.common.collect.q.v(1500000L, 1000000L, 730000L, 440000L, 170000L);

    /* renamed from: r, reason: collision with root package name */
    public static final com.google.common.collect.q<Long> f15290r = com.google.common.collect.q.v(2200000L, 1400000L, 1100000L, 910000L, 620000L);

    /* renamed from: s, reason: collision with root package name */
    public static final com.google.common.collect.q<Long> f15291s = com.google.common.collect.q.v(3000000L, 1900000L, 1400000L, 1000000L, 660000L);

    /* renamed from: t, reason: collision with root package name */
    public static final com.google.common.collect.q<Long> f15292t = com.google.common.collect.q.v(6000000L, 4100000L, 3200000L, 1800000L, 1000000L);

    /* renamed from: u, reason: collision with root package name */
    public static final com.google.common.collect.q<Long> f15293u = com.google.common.collect.q.v(2800000L, 2400000L, 1600000L, 1100000L, 950000L);

    /* renamed from: v, reason: collision with root package name */
    private static s f15294v;

    /* renamed from: a, reason: collision with root package name */
    private final com.google.common.collect.r<Integer, Long> f15295a;

    /* renamed from: b, reason: collision with root package name */
    private final f.a.C0183a f15296b;

    /* renamed from: c, reason: collision with root package name */
    private final o0 f15297c;

    /* renamed from: d, reason: collision with root package name */
    private final p2.d f15298d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f15299e;

    /* renamed from: f, reason: collision with root package name */
    private int f15300f;

    /* renamed from: g, reason: collision with root package name */
    private long f15301g;

    /* renamed from: h, reason: collision with root package name */
    private long f15302h;

    /* renamed from: i, reason: collision with root package name */
    private int f15303i;

    /* renamed from: j, reason: collision with root package name */
    private long f15304j;

    /* renamed from: k, reason: collision with root package name */
    private long f15305k;

    /* renamed from: l, reason: collision with root package name */
    private long f15306l;

    /* renamed from: m, reason: collision with root package name */
    private long f15307m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f15308n;

    /* renamed from: o, reason: collision with root package name */
    private int f15309o;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Context f15310a;

        /* renamed from: b, reason: collision with root package name */
        private Map<Integer, Long> f15311b;

        /* renamed from: c, reason: collision with root package name */
        private int f15312c;

        /* renamed from: d, reason: collision with root package name */
        private p2.d f15313d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f15314e;

        public b(Context context) {
            this.f15310a = context == null ? null : context.getApplicationContext();
            this.f15311b = b(p2.m0.N(context));
            this.f15312c = 2000;
            this.f15313d = p2.d.f15806a;
            this.f15314e = true;
        }

        private static Map<Integer, Long> b(String str) {
            int[] iArrL = s.l(str);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            com.google.common.collect.q<Long> qVar = s.f15288p;
            map.put(2, qVar.get(iArrL[0]));
            map.put(3, s.f15289q.get(iArrL[1]));
            map.put(4, s.f15290r.get(iArrL[2]));
            map.put(5, s.f15291s.get(iArrL[3]));
            map.put(10, s.f15292t.get(iArrL[4]));
            map.put(9, s.f15293u.get(iArrL[5]));
            map.put(7, qVar.get(iArrL[0]));
            return map;
        }

        public s a() {
            return new s(this.f15310a, this.f15311b, this.f15312c, this.f15313d, this.f15314e);
        }
    }

    private s(Context context, Map<Integer, Long> map, int i8, p2.d dVar, boolean z8) {
        this.f15295a = com.google.common.collect.r.c(map);
        this.f15296b = new f.a.C0183a();
        this.f15297c = new o0(i8);
        this.f15298d = dVar;
        this.f15299e = z8;
        if (context == null) {
            this.f15303i = 0;
            this.f15306l = m(0);
            return;
        }
        p2.y yVarD = p2.y.d(context);
        int iF = yVarD.f();
        this.f15303i = iF;
        this.f15306l = m(iF);
        yVarD.i(new y.c() { // from class: o2.r
            @Override // p2.y.c
            public final void a(int i9) {
                this.f15278a.q(i9);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int[] l(String str) {
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case 2083:
                if (str.equals("AD")) {
                    c8 = 0;
                    break;
                }
                break;
            case 2084:
                if (str.equals("AE")) {
                    c8 = 1;
                    break;
                }
                break;
            case 2085:
                if (str.equals("AF")) {
                    c8 = 2;
                    break;
                }
                break;
            case 2086:
                if (str.equals("AG")) {
                    c8 = 3;
                    break;
                }
                break;
            case 2088:
                if (str.equals("AI")) {
                    c8 = 4;
                    break;
                }
                break;
            case 2091:
                if (str.equals("AL")) {
                    c8 = 5;
                    break;
                }
                break;
            case 2092:
                if (str.equals("AM")) {
                    c8 = 6;
                    break;
                }
                break;
            case 2094:
                if (str.equals("AO")) {
                    c8 = 7;
                    break;
                }
                break;
            case 2096:
                if (str.equals("AQ")) {
                    c8 = '\b';
                    break;
                }
                break;
            case 2097:
                if (str.equals("AR")) {
                    c8 = '\t';
                    break;
                }
                break;
            case 2098:
                if (str.equals("AS")) {
                    c8 = '\n';
                    break;
                }
                break;
            case 2099:
                if (str.equals("AT")) {
                    c8 = 11;
                    break;
                }
                break;
            case 2100:
                if (str.equals("AU")) {
                    c8 = '\f';
                    break;
                }
                break;
            case 2102:
                if (str.equals("AW")) {
                    c8 = '\r';
                    break;
                }
                break;
            case 2103:
                if (str.equals("AX")) {
                    c8 = 14;
                    break;
                }
                break;
            case 2105:
                if (str.equals("AZ")) {
                    c8 = 15;
                    break;
                }
                break;
            case 2111:
                if (str.equals("BA")) {
                    c8 = 16;
                    break;
                }
                break;
            case 2112:
                if (str.equals("BB")) {
                    c8 = 17;
                    break;
                }
                break;
            case 2114:
                if (str.equals("BD")) {
                    c8 = 18;
                    break;
                }
                break;
            case 2115:
                if (str.equals("BE")) {
                    c8 = 19;
                    break;
                }
                break;
            case 2116:
                if (str.equals("BF")) {
                    c8 = 20;
                    break;
                }
                break;
            case 2117:
                if (str.equals("BG")) {
                    c8 = 21;
                    break;
                }
                break;
            case 2118:
                if (str.equals("BH")) {
                    c8 = 22;
                    break;
                }
                break;
            case 2119:
                if (str.equals("BI")) {
                    c8 = 23;
                    break;
                }
                break;
            case 2120:
                if (str.equals("BJ")) {
                    c8 = 24;
                    break;
                }
                break;
            case 2122:
                if (str.equals("BL")) {
                    c8 = 25;
                    break;
                }
                break;
            case 2123:
                if (str.equals("BM")) {
                    c8 = 26;
                    break;
                }
                break;
            case 2124:
                if (str.equals("BN")) {
                    c8 = 27;
                    break;
                }
                break;
            case 2125:
                if (str.equals("BO")) {
                    c8 = 28;
                    break;
                }
                break;
            case 2127:
                if (str.equals("BQ")) {
                    c8 = 29;
                    break;
                }
                break;
            case 2129:
                if (str.equals("BS")) {
                    c8 = 30;
                    break;
                }
                break;
            case 2130:
                if (str.equals("BT")) {
                    c8 = 31;
                    break;
                }
                break;
            case 2133:
                if (str.equals("BW")) {
                    c8 = ' ';
                    break;
                }
                break;
            case 2135:
                if (str.equals("BY")) {
                    c8 = '!';
                    break;
                }
                break;
            case 2136:
                if (str.equals("BZ")) {
                    c8 = '\"';
                    break;
                }
                break;
            case 2142:
                if (str.equals("CA")) {
                    c8 = '#';
                    break;
                }
                break;
            case 2145:
                if (str.equals("CD")) {
                    c8 = '$';
                    break;
                }
                break;
            case 2147:
                if (str.equals("CF")) {
                    c8 = '%';
                    break;
                }
                break;
            case 2148:
                if (str.equals("CG")) {
                    c8 = '&';
                    break;
                }
                break;
            case 2149:
                if (str.equals("CH")) {
                    c8 = '\'';
                    break;
                }
                break;
            case 2150:
                if (str.equals("CI")) {
                    c8 = '(';
                    break;
                }
                break;
            case 2152:
                if (str.equals("CK")) {
                    c8 = ')';
                    break;
                }
                break;
            case 2153:
                if (str.equals("CL")) {
                    c8 = '*';
                    break;
                }
                break;
            case 2154:
                if (str.equals("CM")) {
                    c8 = '+';
                    break;
                }
                break;
            case 2155:
                if (str.equals("CN")) {
                    c8 = ',';
                    break;
                }
                break;
            case 2156:
                if (str.equals("CO")) {
                    c8 = '-';
                    break;
                }
                break;
            case 2159:
                if (str.equals("CR")) {
                    c8 = '.';
                    break;
                }
                break;
            case 2162:
                if (str.equals("CU")) {
                    c8 = '/';
                    break;
                }
                break;
            case 2163:
                if (str.equals("CV")) {
                    c8 = '0';
                    break;
                }
                break;
            case 2164:
                if (str.equals("CW")) {
                    c8 = '1';
                    break;
                }
                break;
            case 2165:
                if (str.equals("CX")) {
                    c8 = '2';
                    break;
                }
                break;
            case 2166:
                if (str.equals("CY")) {
                    c8 = '3';
                    break;
                }
                break;
            case 2167:
                if (str.equals("CZ")) {
                    c8 = '4';
                    break;
                }
                break;
            case 2177:
                if (str.equals("DE")) {
                    c8 = '5';
                    break;
                }
                break;
            case 2182:
                if (str.equals("DJ")) {
                    c8 = '6';
                    break;
                }
                break;
            case 2183:
                if (str.equals("DK")) {
                    c8 = '7';
                    break;
                }
                break;
            case 2185:
                if (str.equals("DM")) {
                    c8 = '8';
                    break;
                }
                break;
            case 2187:
                if (str.equals("DO")) {
                    c8 = '9';
                    break;
                }
                break;
            case 2198:
                if (str.equals("DZ")) {
                    c8 = ':';
                    break;
                }
                break;
            case 2206:
                if (str.equals("EC")) {
                    c8 = ';';
                    break;
                }
                break;
            case 2208:
                if (str.equals("EE")) {
                    c8 = '<';
                    break;
                }
                break;
            case 2210:
                if (str.equals("EG")) {
                    c8 = '=';
                    break;
                }
                break;
            case 2221:
                if (str.equals("ER")) {
                    c8 = '>';
                    break;
                }
                break;
            case 2222:
                if (str.equals("ES")) {
                    c8 = '?';
                    break;
                }
                break;
            case 2223:
                if (str.equals("ET")) {
                    c8 = '@';
                    break;
                }
                break;
            case 2243:
                if (str.equals("FI")) {
                    c8 = 'A';
                    break;
                }
                break;
            case 2244:
                if (str.equals("FJ")) {
                    c8 = 'B';
                    break;
                }
                break;
            case 2245:
                if (str.equals("FK")) {
                    c8 = 'C';
                    break;
                }
                break;
            case 2247:
                if (str.equals("FM")) {
                    c8 = 'D';
                    break;
                }
                break;
            case 2249:
                if (str.equals("FO")) {
                    c8 = 'E';
                    break;
                }
                break;
            case 2252:
                if (str.equals("FR")) {
                    c8 = 'F';
                    break;
                }
                break;
            case 2266:
                if (str.equals("GA")) {
                    c8 = 'G';
                    break;
                }
                break;
            case 2267:
                if (str.equals("GB")) {
                    c8 = 'H';
                    break;
                }
                break;
            case 2269:
                if (str.equals("GD")) {
                    c8 = 'I';
                    break;
                }
                break;
            case 2270:
                if (str.equals("GE")) {
                    c8 = 'J';
                    break;
                }
                break;
            case 2271:
                if (str.equals("GF")) {
                    c8 = 'K';
                    break;
                }
                break;
            case 2272:
                if (str.equals("GG")) {
                    c8 = 'L';
                    break;
                }
                break;
            case 2273:
                if (str.equals("GH")) {
                    c8 = 'M';
                    break;
                }
                break;
            case 2274:
                if (str.equals("GI")) {
                    c8 = 'N';
                    break;
                }
                break;
            case 2277:
                if (str.equals("GL")) {
                    c8 = 'O';
                    break;
                }
                break;
            case 2278:
                if (str.equals("GM")) {
                    c8 = 'P';
                    break;
                }
                break;
            case 2279:
                if (str.equals("GN")) {
                    c8 = 'Q';
                    break;
                }
                break;
            case 2281:
                if (str.equals("GP")) {
                    c8 = 'R';
                    break;
                }
                break;
            case 2282:
                if (str.equals("GQ")) {
                    c8 = 'S';
                    break;
                }
                break;
            case 2283:
                if (str.equals("GR")) {
                    c8 = 'T';
                    break;
                }
                break;
            case 2285:
                if (str.equals("GT")) {
                    c8 = 'U';
                    break;
                }
                break;
            case 2286:
                if (str.equals("GU")) {
                    c8 = 'V';
                    break;
                }
                break;
            case 2288:
                if (str.equals("GW")) {
                    c8 = 'W';
                    break;
                }
                break;
            case 2290:
                if (str.equals("GY")) {
                    c8 = 'X';
                    break;
                }
                break;
            case 2307:
                if (str.equals("HK")) {
                    c8 = 'Y';
                    break;
                }
                break;
            case 2314:
                if (str.equals("HR")) {
                    c8 = 'Z';
                    break;
                }
                break;
            case 2316:
                if (str.equals("HT")) {
                    c8 = '[';
                    break;
                }
                break;
            case 2317:
                if (str.equals("HU")) {
                    c8 = '\\';
                    break;
                }
                break;
            case 2331:
                if (str.equals("ID")) {
                    c8 = ']';
                    break;
                }
                break;
            case 2332:
                if (str.equals("IE")) {
                    c8 = '^';
                    break;
                }
                break;
            case 2339:
                if (str.equals("IL")) {
                    c8 = '_';
                    break;
                }
                break;
            case 2340:
                if (str.equals("IM")) {
                    c8 = '`';
                    break;
                }
                break;
            case 2341:
                if (str.equals("IN")) {
                    c8 = 'a';
                    break;
                }
                break;
            case 2342:
                if (str.equals("IO")) {
                    c8 = 'b';
                    break;
                }
                break;
            case 2344:
                if (str.equals("IQ")) {
                    c8 = 'c';
                    break;
                }
                break;
            case 2345:
                if (str.equals("IR")) {
                    c8 = 'd';
                    break;
                }
                break;
            case 2346:
                if (str.equals("IS")) {
                    c8 = 'e';
                    break;
                }
                break;
            case 2347:
                if (str.equals("IT")) {
                    c8 = 'f';
                    break;
                }
                break;
            case 2363:
                if (str.equals("JE")) {
                    c8 = 'g';
                    break;
                }
                break;
            case 2371:
                if (str.equals("JM")) {
                    c8 = 'h';
                    break;
                }
                break;
            case 2373:
                if (str.equals("JO")) {
                    c8 = 'i';
                    break;
                }
                break;
            case 2374:
                if (str.equals("JP")) {
                    c8 = 'j';
                    break;
                }
                break;
            case 2394:
                if (str.equals("KE")) {
                    c8 = 'k';
                    break;
                }
                break;
            case 2396:
                if (str.equals("KG")) {
                    c8 = 'l';
                    break;
                }
                break;
            case 2397:
                if (str.equals("KH")) {
                    c8 = 'm';
                    break;
                }
                break;
            case 2398:
                if (str.equals("KI")) {
                    c8 = 'n';
                    break;
                }
                break;
            case 2402:
                if (str.equals("KM")) {
                    c8 = 'o';
                    break;
                }
                break;
            case 2403:
                if (str.equals("KN")) {
                    c8 = 'p';
                    break;
                }
                break;
            case 2405:
                if (str.equals("KP")) {
                    c8 = 'q';
                    break;
                }
                break;
            case 2407:
                if (str.equals("KR")) {
                    c8 = 'r';
                    break;
                }
                break;
            case 2412:
                if (str.equals("KW")) {
                    c8 = 's';
                    break;
                }
                break;
            case 2414:
                if (str.equals("KY")) {
                    c8 = 't';
                    break;
                }
                break;
            case 2415:
                if (str.equals("KZ")) {
                    c8 = 'u';
                    break;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    c8 = 'v';
                    break;
                }
                break;
            case 2422:
                if (str.equals("LB")) {
                    c8 = 'w';
                    break;
                }
                break;
            case 2423:
                if (str.equals("LC")) {
                    c8 = 'x';
                    break;
                }
                break;
            case 2429:
                if (str.equals("LI")) {
                    c8 = 'y';
                    break;
                }
                break;
            case 2431:
                if (str.equals("LK")) {
                    c8 = 'z';
                    break;
                }
                break;
            case 2438:
                if (str.equals("LR")) {
                    c8 = '{';
                    break;
                }
                break;
            case 2439:
                if (str.equals("LS")) {
                    c8 = '|';
                    break;
                }
                break;
            case 2440:
                if (str.equals("LT")) {
                    c8 = '}';
                    break;
                }
                break;
            case 2441:
                if (str.equals("LU")) {
                    c8 = '~';
                    break;
                }
                break;
            case 2442:
                if (str.equals("LV")) {
                    c8 = 127;
                    break;
                }
                break;
            case 2445:
                if (str.equals("LY")) {
                    c8 = 128;
                    break;
                }
                break;
            case 2452:
                if (str.equals("MA")) {
                    c8 = 129;
                    break;
                }
                break;
            case 2454:
                if (str.equals("MC")) {
                    c8 = 130;
                    break;
                }
                break;
            case 2455:
                if (str.equals("MD")) {
                    c8 = 131;
                    break;
                }
                break;
            case 2456:
                if (str.equals("ME")) {
                    c8 = 132;
                    break;
                }
                break;
            case 2457:
                if (str.equals("MF")) {
                    c8 = 133;
                    break;
                }
                break;
            case 2458:
                if (str.equals("MG")) {
                    c8 = 134;
                    break;
                }
                break;
            case 2459:
                if (str.equals("MH")) {
                    c8 = 135;
                    break;
                }
                break;
            case 2462:
                if (str.equals("MK")) {
                    c8 = 136;
                    break;
                }
                break;
            case 2463:
                if (str.equals("ML")) {
                    c8 = 137;
                    break;
                }
                break;
            case 2464:
                if (str.equals("MM")) {
                    c8 = 138;
                    break;
                }
                break;
            case 2465:
                if (str.equals("MN")) {
                    c8 = 139;
                    break;
                }
                break;
            case 2466:
                if (str.equals("MO")) {
                    c8 = 140;
                    break;
                }
                break;
            case 2467:
                if (str.equals("MP")) {
                    c8 = 141;
                    break;
                }
                break;
            case 2468:
                if (str.equals("MQ")) {
                    c8 = 142;
                    break;
                }
                break;
            case 2469:
                if (str.equals("MR")) {
                    c8 = 143;
                    break;
                }
                break;
            case 2470:
                if (str.equals("MS")) {
                    c8 = 144;
                    break;
                }
                break;
            case 2471:
                if (str.equals("MT")) {
                    c8 = 145;
                    break;
                }
                break;
            case 2472:
                if (str.equals("MU")) {
                    c8 = 146;
                    break;
                }
                break;
            case 2473:
                if (str.equals("MV")) {
                    c8 = 147;
                    break;
                }
                break;
            case 2474:
                if (str.equals("MW")) {
                    c8 = 148;
                    break;
                }
                break;
            case 2475:
                if (str.equals("MX")) {
                    c8 = 149;
                    break;
                }
                break;
            case 2476:
                if (str.equals("MY")) {
                    c8 = 150;
                    break;
                }
                break;
            case 2477:
                if (str.equals("MZ")) {
                    c8 = 151;
                    break;
                }
                break;
            case 2483:
                if (str.equals("NA")) {
                    c8 = 152;
                    break;
                }
                break;
            case 2485:
                if (str.equals("NC")) {
                    c8 = 153;
                    break;
                }
                break;
            case 2487:
                if (str.equals("NE")) {
                    c8 = 154;
                    break;
                }
                break;
            case 2489:
                if (str.equals("NG")) {
                    c8 = 155;
                    break;
                }
                break;
            case 2491:
                if (str.equals("NI")) {
                    c8 = 156;
                    break;
                }
                break;
            case 2494:
                if (str.equals("NL")) {
                    c8 = 157;
                    break;
                }
                break;
            case 2497:
                if (str.equals("NO")) {
                    c8 = 158;
                    break;
                }
                break;
            case 2498:
                if (str.equals("NP")) {
                    c8 = 159;
                    break;
                }
                break;
            case 2500:
                if (str.equals("NR")) {
                    c8 = 160;
                    break;
                }
                break;
            case 2503:
                if (str.equals("NU")) {
                    c8 = 161;
                    break;
                }
                break;
            case 2508:
                if (str.equals("NZ")) {
                    c8 = 162;
                    break;
                }
                break;
            case 2526:
                if (str.equals("OM")) {
                    c8 = 163;
                    break;
                }
                break;
            case 2545:
                if (str.equals("PA")) {
                    c8 = 164;
                    break;
                }
                break;
            case 2549:
                if (str.equals("PE")) {
                    c8 = 165;
                    break;
                }
                break;
            case 2550:
                if (str.equals("PF")) {
                    c8 = 166;
                    break;
                }
                break;
            case 2551:
                if (str.equals("PG")) {
                    c8 = 167;
                    break;
                }
                break;
            case 2552:
                if (str.equals("PH")) {
                    c8 = 168;
                    break;
                }
                break;
            case 2555:
                if (str.equals("PK")) {
                    c8 = 169;
                    break;
                }
                break;
            case 2556:
                if (str.equals("PL")) {
                    c8 = 170;
                    break;
                }
                break;
            case 2557:
                if (str.equals("PM")) {
                    c8 = 171;
                    break;
                }
                break;
            case 2562:
                if (str.equals("PR")) {
                    c8 = 172;
                    break;
                }
                break;
            case 2563:
                if (str.equals("PS")) {
                    c8 = 173;
                    break;
                }
                break;
            case 2564:
                if (str.equals("PT")) {
                    c8 = 174;
                    break;
                }
                break;
            case 2567:
                if (str.equals("PW")) {
                    c8 = 175;
                    break;
                }
                break;
            case 2576:
                if (str.equals("QA")) {
                    c8 = 176;
                    break;
                }
                break;
            case 2611:
                if (str.equals("RE")) {
                    c8 = 177;
                    break;
                }
                break;
            case 2621:
                if (str.equals("RO")) {
                    c8 = 178;
                    break;
                }
                break;
            case 2625:
                if (str.equals("RS")) {
                    c8 = 179;
                    break;
                }
                break;
            case 2627:
                if (str.equals("RU")) {
                    c8 = 180;
                    break;
                }
                break;
            case 2629:
                if (str.equals("RW")) {
                    c8 = 181;
                    break;
                }
                break;
            case 2638:
                if (str.equals("SA")) {
                    c8 = 182;
                    break;
                }
                break;
            case 2639:
                if (str.equals("SB")) {
                    c8 = 183;
                    break;
                }
                break;
            case 2640:
                if (str.equals("SC")) {
                    c8 = 184;
                    break;
                }
                break;
            case 2641:
                if (str.equals("SD")) {
                    c8 = 185;
                    break;
                }
                break;
            case 2642:
                if (str.equals("SE")) {
                    c8 = 186;
                    break;
                }
                break;
            case 2644:
                if (str.equals("SG")) {
                    c8 = 187;
                    break;
                }
                break;
            case 2645:
                if (str.equals("SH")) {
                    c8 = 188;
                    break;
                }
                break;
            case 2646:
                if (str.equals("SI")) {
                    c8 = 189;
                    break;
                }
                break;
            case 2648:
                if (str.equals("SK")) {
                    c8 = 190;
                    break;
                }
                break;
            case 2649:
                if (str.equals("SL")) {
                    c8 = 191;
                    break;
                }
                break;
            case 2650:
                if (str.equals("SM")) {
                    c8 = 192;
                    break;
                }
                break;
            case 2651:
                if (str.equals("SN")) {
                    c8 = 193;
                    break;
                }
                break;
            case 2652:
                if (str.equals("SO")) {
                    c8 = 194;
                    break;
                }
                break;
            case 2655:
                if (str.equals("SR")) {
                    c8 = 195;
                    break;
                }
                break;
            case 2656:
                if (str.equals("SS")) {
                    c8 = 196;
                    break;
                }
                break;
            case 2657:
                if (str.equals("ST")) {
                    c8 = 197;
                    break;
                }
                break;
            case 2659:
                if (str.equals("SV")) {
                    c8 = 198;
                    break;
                }
                break;
            case 2661:
                if (str.equals("SX")) {
                    c8 = 199;
                    break;
                }
                break;
            case 2662:
                if (str.equals("SY")) {
                    c8 = 200;
                    break;
                }
                break;
            case 2663:
                if (str.equals("SZ")) {
                    c8 = 201;
                    break;
                }
                break;
            case 2671:
                if (str.equals("TC")) {
                    c8 = 202;
                    break;
                }
                break;
            case 2672:
                if (str.equals("TD")) {
                    c8 = 203;
                    break;
                }
                break;
            case 2675:
                if (str.equals("TG")) {
                    c8 = 204;
                    break;
                }
                break;
            case 2676:
                if (str.equals("TH")) {
                    c8 = 205;
                    break;
                }
                break;
            case 2678:
                if (str.equals("TJ")) {
                    c8 = 206;
                    break;
                }
                break;
            case 2679:
                if (str.equals("TK")) {
                    c8 = 207;
                    break;
                }
                break;
            case 2680:
                if (str.equals("TL")) {
                    c8 = 208;
                    break;
                }
                break;
            case 2681:
                if (str.equals("TM")) {
                    c8 = 209;
                    break;
                }
                break;
            case 2682:
                if (str.equals("TN")) {
                    c8 = 210;
                    break;
                }
                break;
            case 2683:
                if (str.equals("TO")) {
                    c8 = 211;
                    break;
                }
                break;
            case 2686:
                if (str.equals("TR")) {
                    c8 = 212;
                    break;
                }
                break;
            case 2688:
                if (str.equals("TT")) {
                    c8 = 213;
                    break;
                }
                break;
            case 2690:
                if (str.equals("TV")) {
                    c8 = 214;
                    break;
                }
                break;
            case 2691:
                if (str.equals("TW")) {
                    c8 = 215;
                    break;
                }
                break;
            case 2694:
                if (str.equals("TZ")) {
                    c8 = 216;
                    break;
                }
                break;
            case 2700:
                if (str.equals("UA")) {
                    c8 = 217;
                    break;
                }
                break;
            case 2706:
                if (str.equals("UG")) {
                    c8 = 218;
                    break;
                }
                break;
            case 2718:
                if (str.equals("US")) {
                    c8 = 219;
                    break;
                }
                break;
            case 2724:
                if (str.equals("UY")) {
                    c8 = 220;
                    break;
                }
                break;
            case 2725:
                if (str.equals("UZ")) {
                    c8 = 221;
                    break;
                }
                break;
            case 2731:
                if (str.equals("VA")) {
                    c8 = 222;
                    break;
                }
                break;
            case 2733:
                if (str.equals("VC")) {
                    c8 = 223;
                    break;
                }
                break;
            case 2735:
                if (str.equals("VE")) {
                    c8 = 224;
                    break;
                }
                break;
            case 2737:
                if (str.equals("VG")) {
                    c8 = 225;
                    break;
                }
                break;
            case 2739:
                if (str.equals("VI")) {
                    c8 = 226;
                    break;
                }
                break;
            case 2744:
                if (str.equals("VN")) {
                    c8 = 227;
                    break;
                }
                break;
            case 2751:
                if (str.equals("VU")) {
                    c8 = 228;
                    break;
                }
                break;
            case 2767:
                if (str.equals("WF")) {
                    c8 = 229;
                    break;
                }
                break;
            case 2780:
                if (str.equals("WS")) {
                    c8 = 230;
                    break;
                }
                break;
            case 2803:
                if (str.equals("XK")) {
                    c8 = 231;
                    break;
                }
                break;
            case 2828:
                if (str.equals("YE")) {
                    c8 = 232;
                    break;
                }
                break;
            case 2843:
                if (str.equals("YT")) {
                    c8 = 233;
                    break;
                }
                break;
            case 2855:
                if (str.equals("ZA")) {
                    c8 = 234;
                    break;
                }
                break;
            case 2867:
                if (str.equals("ZM")) {
                    c8 = 235;
                    break;
                }
                break;
            case 2877:
                if (str.equals("ZW")) {
                    c8 = 236;
                    break;
                }
                break;
        }
        int[] iArr = {1, 2, 0, 0, 2, 2};
        switch (c8) {
            case 0:
            case 26:
            case 29:
            case 'I':
            case 'O':
            case 'p':
            case 't':
            case 'x':
            case 223:
                break;
            case 1:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 0;
                break;
            case 2:
            case 'P':
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 3:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 4:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 5:
            case 231:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 6:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 7:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '\b':
            case '>':
            case 188:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '\t':
            case 'l':
            case 210:
            case 220:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '\n':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 11:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 0;
                iArr[5] = 0;
                break;
            case '\f':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 0;
                break;
            case '\r':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 14:
            case 'y':
            case 144:
            case 171:
            case 192:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 15:
            case 'K':
            case 128:
            case 169:
            case 194:
            case 211:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 16:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 17:
            case '8':
            case 'E':
            case 'N':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 18:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 19:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case 20:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 21:
            case 145:
            case 190:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 22:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case 23:
            case '[':
            case 'o':
            case 134:
            case 154:
            case 185:
            case 203:
            case 224:
            case 232:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 24:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 25:
            case '2':
            case 222:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 27:
            case '1':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 28:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 30:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 31:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ' ':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '!':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '\"':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '#':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case '$':
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '%':
            case 'n':
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '&':
            case '=':
            case 'W':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '\'':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case '(':
            case ':':
            case '{':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ')':
            case 166:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '*':
            case '_':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case '+':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ',':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case '-':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '.':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '/':
            case '6':
            case 200:
            case 206:
            case 208:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '0':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '3':
            case 's':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case '4':
            case 158:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case '5':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 3;
                break;
            case '7':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case '9':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case ';':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '<':
            case 'e':
            case 127:
            case 174:
            case 186:
            case 215:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case '?':
            case '^':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '@':
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'A':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 3;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case 'B':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'C':
            case 'k':
            case 'q':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'D':
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'F':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case 'G':
            case 204:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'H':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 1;
                break;
            case 'J':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'L':
            case 226:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'M':
            case 152:
            case 228:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'Q':
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'R':
            case 142:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'S':
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'T':
            case 'Z':
            case 189:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 'U':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'V':
            case 165:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case 'X':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'Y':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 0;
                break;
            case '\\':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case ']':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case '`':
            case 217:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'a':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 3;
                break;
            case 'b':
            case 135:
            case 214:
            case 229:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'c':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'd':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 4;
                iArr[5] = 1;
                break;
            case 'f':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 'g':
            case 233:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'h':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'i':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'j':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 4;
                break;
            case 'm':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'r':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 4;
                iArr[5] = 4;
                break;
            case 'u':
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'v':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'w':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 'z':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case '|':
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '}':
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case '~':
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 1;
                iArr[5] = 4;
                break;
            case 129:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 130:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 131:
            case 179:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 132:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 133:
            case 177:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 136:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case 137:
            case 167:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 138:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 139:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 140:
            case 141:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 143:
            case 236:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 146:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 147:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 148:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 149:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 150:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case 151:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 153:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 155:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 156:
            case 164:
            case 198:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 157:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 0;
                iArr[5] = 3;
                break;
            case 159:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 160:
            case 161:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 162:
            case 170:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case 163:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case 168:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 3;
                iArr[5] = 0;
                break;
            case 172:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 0;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 1;
                break;
            case 173:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 175:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 176:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case 178:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 180:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 4;
                iArr[5] = 3;
                break;
            case 181:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 182:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 183:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 184:
            case 209:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 187:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 1;
                break;
            case 191:
            case 218:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 193:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 195:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 196:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 197:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 199:
            case 202:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 201:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 205:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 3;
                iArr[5] = 4;
                break;
            case 207:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 212:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 213:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 216:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 219:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 1;
                break;
            case 221:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 225:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 227:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 230:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 234:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 235:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            default:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
        }
        return iArr;
    }

    private long m(int i8) {
        Long l8 = this.f15295a.get(Integer.valueOf(i8));
        if (l8 == null) {
            l8 = this.f15295a.get(0);
        }
        if (l8 == null) {
            l8 = 1000000L;
        }
        return l8.longValue();
    }

    public static synchronized s n(Context context) {
        if (f15294v == null) {
            f15294v = new b(context).a();
        }
        return f15294v;
    }

    private static boolean o(p pVar, boolean z8) {
        return z8 && !pVar.d(8);
    }

    private void p(int i8, long j8, long j9) {
        if (i8 == 0 && j8 == 0 && j9 == this.f15307m) {
            return;
        }
        this.f15307m = j9;
        this.f15296b.c(i8, j8, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void q(int i8) {
        int i9 = this.f15303i;
        if (i9 == 0 || this.f15299e) {
            if (this.f15308n) {
                i8 = this.f15309o;
            }
            if (i9 == i8) {
                return;
            }
            this.f15303i = i8;
            if (i8 != 1 && i8 != 0 && i8 != 8) {
                this.f15306l = m(i8);
                long jA = this.f15298d.a();
                p(this.f15300f > 0 ? (int) (jA - this.f15301g) : 0, this.f15302h, this.f15306l);
                this.f15301g = jA;
                this.f15302h = 0L;
                this.f15305k = 0L;
                this.f15304j = 0L;
                this.f15297c.i();
            }
        }
    }

    @Override // o2.q0
    public void a(l lVar, p pVar, boolean z8) {
    }

    @Override // o2.f
    public void b(Handler handler, f.a aVar) {
        p2.a.e(handler);
        p2.a.e(aVar);
        this.f15296b.b(handler, aVar);
    }

    @Override // o2.q0
    public synchronized void c(l lVar, p pVar, boolean z8) {
        if (o(pVar, z8)) {
            if (this.f15300f == 0) {
                this.f15301g = this.f15298d.a();
            }
            this.f15300f++;
        }
    }

    @Override // o2.f
    public /* synthetic */ long d() {
        return d.a(this);
    }

    @Override // o2.f
    public void e(f.a aVar) {
        this.f15296b.e(aVar);
    }

    @Override // o2.f
    public q0 f() {
        return this;
    }

    @Override // o2.f
    public synchronized long g() {
        return this.f15306l;
    }

    @Override // o2.q0
    public synchronized void h(l lVar, p pVar, boolean z8) {
        if (o(pVar, z8)) {
            p2.a.f(this.f15300f > 0);
            long jA = this.f15298d.a();
            int i8 = (int) (jA - this.f15301g);
            this.f15304j += i8;
            long j8 = this.f15305k;
            long j9 = this.f15302h;
            this.f15305k = j8 + j9;
            if (i8 > 0) {
                this.f15297c.c((int) Math.sqrt(j9), (j9 * 8000.0f) / i8);
                if (this.f15304j >= 2000 || this.f15305k >= 524288) {
                    this.f15306l = (long) this.f15297c.f(0.5f);
                }
                p(i8, this.f15302h, this.f15306l);
                this.f15301g = jA;
                this.f15302h = 0L;
            }
            this.f15300f--;
        }
    }

    @Override // o2.q0
    public synchronized void i(l lVar, p pVar, boolean z8, int i8) {
        if (o(pVar, z8)) {
            this.f15302h += i8;
        }
    }
}
