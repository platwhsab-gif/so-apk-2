package com.google.gson.internal.bind;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes.dex */
public final class TypeAdapters {
    public static final com.google.gson.v<String> A;
    public static final com.google.gson.v<BigDecimal> B;
    public static final com.google.gson.v<BigInteger> C;
    public static final com.google.gson.w D;
    public static final com.google.gson.v<StringBuilder> E;
    public static final com.google.gson.w F;
    public static final com.google.gson.v<StringBuffer> G;
    public static final com.google.gson.w H;
    public static final com.google.gson.v<URL> I;
    public static final com.google.gson.w J;
    public static final com.google.gson.v<URI> K;
    public static final com.google.gson.w L;
    public static final com.google.gson.v<InetAddress> M;
    public static final com.google.gson.w N;
    public static final com.google.gson.v<UUID> O;
    public static final com.google.gson.w P;
    public static final com.google.gson.v<Currency> Q;
    public static final com.google.gson.w R;
    public static final com.google.gson.w S;
    public static final com.google.gson.v<Calendar> T;
    public static final com.google.gson.w U;
    public static final com.google.gson.v<Locale> V;
    public static final com.google.gson.w W;
    public static final com.google.gson.v<com.google.gson.l> X;
    public static final com.google.gson.w Y;
    public static final com.google.gson.w Z;

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.gson.v<Class> f10694a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.gson.w f10695b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.gson.v<BitSet> f10696c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.gson.w f10697d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.gson.v<Boolean> f10698e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.gson.v<Boolean> f10699f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.gson.w f10700g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.gson.v<Number> f10701h;

    /* renamed from: i, reason: collision with root package name */
    public static final com.google.gson.w f10702i;

    /* renamed from: j, reason: collision with root package name */
    public static final com.google.gson.v<Number> f10703j;

    /* renamed from: k, reason: collision with root package name */
    public static final com.google.gson.w f10704k;

    /* renamed from: l, reason: collision with root package name */
    public static final com.google.gson.v<Number> f10705l;

    /* renamed from: m, reason: collision with root package name */
    public static final com.google.gson.w f10706m;

    /* renamed from: n, reason: collision with root package name */
    public static final com.google.gson.v<AtomicInteger> f10707n;

    /* renamed from: o, reason: collision with root package name */
    public static final com.google.gson.w f10708o;

    /* renamed from: p, reason: collision with root package name */
    public static final com.google.gson.v<AtomicBoolean> f10709p;

    /* renamed from: q, reason: collision with root package name */
    public static final com.google.gson.w f10710q;

    /* renamed from: r, reason: collision with root package name */
    public static final com.google.gson.v<AtomicIntegerArray> f10711r;

    /* renamed from: s, reason: collision with root package name */
    public static final com.google.gson.w f10712s;

    /* renamed from: t, reason: collision with root package name */
    public static final com.google.gson.v<Number> f10713t;

    /* renamed from: u, reason: collision with root package name */
    public static final com.google.gson.v<Number> f10714u;

    /* renamed from: v, reason: collision with root package name */
    public static final com.google.gson.v<Number> f10715v;

    /* renamed from: w, reason: collision with root package name */
    public static final com.google.gson.v<Number> f10716w;

    /* renamed from: x, reason: collision with root package name */
    public static final com.google.gson.w f10717x;

    /* renamed from: y, reason: collision with root package name */
    public static final com.google.gson.v<Character> f10718y;

    /* renamed from: z, reason: collision with root package name */
    public static final com.google.gson.w f10719z;

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$31, reason: invalid class name */
    class AnonymousClass31 implements com.google.gson.w {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ i3.a f10722g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ com.google.gson.v f10723h;

        @Override // com.google.gson.w
        public <T> com.google.gson.v<T> c(com.google.gson.f fVar, i3.a<T> aVar) {
            if (aVar.equals(this.f10722g)) {
                return this.f10723h;
            }
            return null;
        }
    }

    class a extends com.google.gson.v<AtomicIntegerArray> {
        a() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(j3.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.u()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.M()));
                } catch (NumberFormatException e8) {
                    throw new com.google.gson.t(e8);
                }
            }
            aVar.l();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i8 = 0; i8 < size; i8++) {
                atomicIntegerArray.set(i8, ((Integer) arrayList.get(i8)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.e();
            int length = atomicIntegerArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                cVar.Z(atomicIntegerArray.get(i8));
            }
            cVar.l();
        }
    }

    class a0 extends com.google.gson.v<Number> {
        a0() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            try {
                return Integer.valueOf(aVar.M());
            } catch (NumberFormatException e8) {
                throw new com.google.gson.t(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            cVar.b0(number);
        }
    }

    class b extends com.google.gson.v<Number> {
        b() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            try {
                return Long.valueOf(aVar.N());
            } catch (NumberFormatException e8) {
                throw new com.google.gson.t(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            cVar.b0(number);
        }
    }

    class b0 extends com.google.gson.v<AtomicInteger> {
        b0() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(j3.a aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.M());
            } catch (NumberFormatException e8) {
                throw new com.google.gson.t(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.Z(atomicInteger.get());
        }
    }

    class c extends com.google.gson.v<Number> {
        c() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return Float.valueOf((float) aVar.L());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            cVar.b0(number);
        }
    }

    class c0 extends com.google.gson.v<AtomicBoolean> {
        c0() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(j3.a aVar) throws IOException {
            return new AtomicBoolean(aVar.K());
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.d0(atomicBoolean.get());
        }
    }

    class d extends com.google.gson.v<Number> {
        d() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return Double.valueOf(aVar.L());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            cVar.b0(number);
        }
    }

    private static final class d0<T extends Enum<T>> extends com.google.gson.v<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Map<String, T> f10736a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        private final Map<T, String> f10737b = new HashMap();

        public d0(Class<T> cls) {
            try {
                for (T t8 : cls.getEnumConstants()) {
                    String strName = t8.name();
                    e3.c cVar = (e3.c) cls.getField(strName).getAnnotation(e3.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.f10736a.put(str, t8);
                        }
                    }
                    this.f10736a.put(strName, t8);
                    this.f10737b.put(t8, strName);
                }
            } catch (NoSuchFieldException e8) {
                throw new AssertionError(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return this.f10736a.get(aVar.Y());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, T t8) throws IOException {
            cVar.c0(t8 == null ? null : this.f10737b.get(t8));
        }
    }

    class e extends com.google.gson.v<Number> {
        e() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            j3.b bVarA0 = aVar.a0();
            int i8 = v.f10738a[bVarA0.ordinal()];
            if (i8 == 1 || i8 == 3) {
                return new f3.f(aVar.Y());
            }
            if (i8 == 4) {
                aVar.W();
                return null;
            }
            throw new com.google.gson.t("Expecting number, got: " + bVarA0);
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            cVar.b0(number);
        }
    }

    class f extends com.google.gson.v<Character> {
        f() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            String strY = aVar.Y();
            if (strY.length() == 1) {
                return Character.valueOf(strY.charAt(0));
            }
            throw new com.google.gson.t("Expecting character, got: " + strY);
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Character ch) throws IOException {
            cVar.c0(ch == null ? null : String.valueOf(ch));
        }
    }

    class g extends com.google.gson.v<String> {
        g() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(j3.a aVar) throws IOException {
            j3.b bVarA0 = aVar.a0();
            if (bVarA0 != j3.b.NULL) {
                return bVarA0 == j3.b.BOOLEAN ? Boolean.toString(aVar.K()) : aVar.Y();
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, String str) throws IOException {
            cVar.c0(str);
        }
    }

    class h extends com.google.gson.v<BigDecimal> {
        h() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            try {
                return new BigDecimal(aVar.Y());
            } catch (NumberFormatException e8) {
                throw new com.google.gson.t(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.b0(bigDecimal);
        }
    }

    class i extends com.google.gson.v<BigInteger> {
        i() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            try {
                return new BigInteger(aVar.Y());
            } catch (NumberFormatException e8) {
                throw new com.google.gson.t(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, BigInteger bigInteger) throws IOException {
            cVar.b0(bigInteger);
        }
    }

    class j extends com.google.gson.v<StringBuilder> {
        j() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return new StringBuilder(aVar.Y());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, StringBuilder sb) throws IOException {
            cVar.c0(sb == null ? null : sb.toString());
        }
    }

    class k extends com.google.gson.v<Class> {
        k() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(j3.a aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    class l extends com.google.gson.v<StringBuffer> {
        l() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return new StringBuffer(aVar.Y());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.c0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    class m extends com.google.gson.v<URL> {
        m() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            String strY = aVar.Y();
            if ("null".equals(strY)) {
                return null;
            }
            return new URL(strY);
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, URL url) throws IOException {
            cVar.c0(url == null ? null : url.toExternalForm());
        }
    }

    class n extends com.google.gson.v<URI> {
        n() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            try {
                String strY = aVar.Y();
                if ("null".equals(strY)) {
                    return null;
                }
                return new URI(strY);
            } catch (URISyntaxException e8) {
                throw new com.google.gson.m(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, URI uri) throws IOException {
            cVar.c0(uri == null ? null : uri.toASCIIString());
        }
    }

    class o extends com.google.gson.v<InetAddress> {
        o() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return InetAddress.getByName(aVar.Y());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, InetAddress inetAddress) throws IOException {
            cVar.c0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class p extends com.google.gson.v<UUID> {
        p() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return UUID.fromString(aVar.Y());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, UUID uuid) throws IOException {
            cVar.c0(uuid == null ? null : uuid.toString());
        }
    }

    class q extends com.google.gson.v<Currency> {
        q() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(j3.a aVar) throws IOException {
            return Currency.getInstance(aVar.Y());
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Currency currency) throws IOException {
            cVar.c0(currency.getCurrencyCode());
        }
    }

    class r extends com.google.gson.v<Calendar> {
        r() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(j3.a aVar) throws IOException, NumberFormatException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            aVar.b();
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (aVar.a0() != j3.b.END_OBJECT) {
                String strU = aVar.U();
                int iM = aVar.M();
                if ("year".equals(strU)) {
                    i8 = iM;
                } else if ("month".equals(strU)) {
                    i9 = iM;
                } else if ("dayOfMonth".equals(strU)) {
                    i10 = iM;
                } else if ("hourOfDay".equals(strU)) {
                    i11 = iM;
                } else if ("minute".equals(strU)) {
                    i12 = iM;
                } else if ("second".equals(strU)) {
                    i13 = iM;
                }
            }
            aVar.o();
            return new GregorianCalendar(i8, i9, i10, i11, i12, i13);
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.F();
                return;
            }
            cVar.f();
            cVar.y("year");
            cVar.Z(calendar.get(1));
            cVar.y("month");
            cVar.Z(calendar.get(2));
            cVar.y("dayOfMonth");
            cVar.Z(calendar.get(5));
            cVar.y("hourOfDay");
            cVar.Z(calendar.get(11));
            cVar.y("minute");
            cVar.Z(calendar.get(12));
            cVar.y("second");
            cVar.Z(calendar.get(13));
            cVar.o();
        }
    }

    class s extends com.google.gson.v<Locale> {
        s() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.Y(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Locale locale) throws IOException {
            cVar.c0(locale == null ? null : locale.toString());
        }
    }

    class t extends com.google.gson.v<com.google.gson.l> {
        t() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.gson.l b(j3.a aVar) throws IOException {
            switch (v.f10738a[aVar.a0().ordinal()]) {
                case 1:
                    return new com.google.gson.q(new f3.f(aVar.Y()));
                case 2:
                    return new com.google.gson.q(Boolean.valueOf(aVar.K()));
                case 3:
                    return new com.google.gson.q(aVar.Y());
                case 4:
                    aVar.W();
                    return com.google.gson.n.f10751a;
                case 5:
                    com.google.gson.i iVar = new com.google.gson.i();
                    aVar.a();
                    while (aVar.u()) {
                        iVar.k(b(aVar));
                    }
                    aVar.l();
                    return iVar;
                case 6:
                    com.google.gson.o oVar = new com.google.gson.o();
                    aVar.b();
                    while (aVar.u()) {
                        oVar.k(aVar.U(), b(aVar));
                    }
                    aVar.o();
                    return oVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, com.google.gson.l lVar) throws IOException {
            if (lVar == null || lVar.g()) {
                cVar.F();
                return;
            }
            if (lVar.j()) {
                com.google.gson.q qVarC = lVar.c();
                if (qVarC.r()) {
                    cVar.b0(qVarC.o());
                    return;
                } else if (qVarC.p()) {
                    cVar.d0(qVarC.k());
                    return;
                } else {
                    cVar.c0(qVarC.d());
                    return;
                }
            }
            if (lVar.e()) {
                cVar.e();
                Iterator<com.google.gson.l> it = lVar.a().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.l();
                return;
            }
            if (!lVar.i()) {
                throw new IllegalArgumentException("Couldn't write " + lVar.getClass());
            }
            cVar.f();
            for (Map.Entry<String, com.google.gson.l> entry : lVar.b().l()) {
                cVar.y(entry.getKey());
                d(cVar, entry.getValue());
            }
            cVar.o();
        }
    }

    class u extends com.google.gson.v<BitSet> {
        u() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.util.BitSet b(j3.a r8) throws java.io.IOException {
            /*
                r7 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r8.a()
                j3.b r1 = r8.a0()
                r2 = 0
                r3 = 0
            Le:
                j3.b r4 = j3.b.END_ARRAY
                if (r1 == r4) goto L75
                int[] r4 = com.google.gson.internal.bind.TypeAdapters.v.f10738a
                int r5 = r1.ordinal()
                r4 = r4[r5]
                r5 = 1
                if (r4 == r5) goto L63
                r6 = 2
                if (r4 == r6) goto L5e
                r6 = 3
                if (r4 != r6) goto L47
                java.lang.String r1 = r8.Y()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L30
                if (r1 == 0) goto L2e
                goto L69
            L2e:
                r5 = 0
                goto L69
            L30:
                com.google.gson.t r8 = new com.google.gson.t
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L47:
                com.google.gson.t r8 = new com.google.gson.t
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Invalid bitset value type: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L5e:
                boolean r5 = r8.K()
                goto L69
            L63:
                int r1 = r8.M()
                if (r1 == 0) goto L2e
            L69:
                if (r5 == 0) goto L6e
                r0.set(r3)
            L6e:
                int r3 = r3 + 1
                j3.b r1 = r8.a0()
                goto Le
            L75:
                r8.l()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters.u.b(j3.a):java.util.BitSet");
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, BitSet bitSet) throws IOException {
            cVar.e();
            int length = bitSet.length();
            for (int i8 = 0; i8 < length; i8++) {
                cVar.Z(bitSet.get(i8) ? 1L : 0L);
            }
            cVar.l();
        }
    }

    static /* synthetic */ class v {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10738a;

        static {
            int[] iArr = new int[j3.b.values().length];
            f10738a = iArr;
            try {
                iArr[j3.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10738a[j3.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10738a[j3.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10738a[j3.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10738a[j3.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10738a[j3.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10738a[j3.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10738a[j3.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10738a[j3.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10738a[j3.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    class w extends com.google.gson.v<Boolean> {
        w() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(j3.a aVar) throws IOException {
            j3.b bVarA0 = aVar.a0();
            if (bVarA0 != j3.b.NULL) {
                return bVarA0 == j3.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.Y())) : Boolean.valueOf(aVar.K());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Boolean bool) throws IOException {
            cVar.a0(bool);
        }
    }

    class x extends com.google.gson.v<Boolean> {
        x() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return Boolean.valueOf(aVar.Y());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Boolean bool) throws IOException {
            cVar.c0(bool == null ? "null" : bool.toString());
        }
    }

    class y extends com.google.gson.v<Number> {
        y() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.M());
            } catch (NumberFormatException e8) {
                throw new com.google.gson.t(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            cVar.b0(number);
        }
    }

    class z extends com.google.gson.v<Number> {
        z() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.M());
            } catch (NumberFormatException e8) {
                throw new com.google.gson.t(e8);
            }
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            cVar.b0(number);
        }
    }

    static {
        com.google.gson.v<Class> vVarA = new k().a();
        f10694a = vVarA;
        f10695b = a(Class.class, vVarA);
        com.google.gson.v<BitSet> vVarA2 = new u().a();
        f10696c = vVarA2;
        f10697d = a(BitSet.class, vVarA2);
        w wVar = new w();
        f10698e = wVar;
        f10699f = new x();
        f10700g = b(Boolean.TYPE, Boolean.class, wVar);
        y yVar = new y();
        f10701h = yVar;
        f10702i = b(Byte.TYPE, Byte.class, yVar);
        z zVar = new z();
        f10703j = zVar;
        f10704k = b(Short.TYPE, Short.class, zVar);
        a0 a0Var = new a0();
        f10705l = a0Var;
        f10706m = b(Integer.TYPE, Integer.class, a0Var);
        com.google.gson.v<AtomicInteger> vVarA3 = new b0().a();
        f10707n = vVarA3;
        f10708o = a(AtomicInteger.class, vVarA3);
        com.google.gson.v<AtomicBoolean> vVarA4 = new c0().a();
        f10709p = vVarA4;
        f10710q = a(AtomicBoolean.class, vVarA4);
        com.google.gson.v<AtomicIntegerArray> vVarA5 = new a().a();
        f10711r = vVarA5;
        f10712s = a(AtomicIntegerArray.class, vVarA5);
        f10713t = new b();
        f10714u = new c();
        f10715v = new d();
        e eVar = new e();
        f10716w = eVar;
        f10717x = a(Number.class, eVar);
        f fVar = new f();
        f10718y = fVar;
        f10719z = b(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        B = new h();
        C = new i();
        D = a(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = a(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = a(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = a(URL.class, mVar);
        n nVar = new n();
        K = nVar;
        L = a(URI.class, nVar);
        o oVar = new o();
        M = oVar;
        N = d(InetAddress.class, oVar);
        p pVar = new p();
        O = pVar;
        P = a(UUID.class, pVar);
        com.google.gson.v<Currency> vVarA6 = new q().a();
        Q = vVarA6;
        R = a(Currency.class, vVarA6);
        S = new com.google.gson.w() { // from class: com.google.gson.internal.bind.TypeAdapters.26

            /* renamed from: com.google.gson.internal.bind.TypeAdapters$26$a */
            class a extends com.google.gson.v<Timestamp> {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ com.google.gson.v f10720a;

                a(com.google.gson.v vVar) {
                    this.f10720a = vVar;
                }

                @Override // com.google.gson.v
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Timestamp b(j3.a aVar) throws IOException {
                    Date date = (Date) this.f10720a.b(aVar);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                @Override // com.google.gson.v
                /* renamed from: f, reason: merged with bridge method [inline-methods] */
                public void d(j3.c cVar, Timestamp timestamp) throws IOException {
                    this.f10720a.d(cVar, timestamp);
                }
            }

            @Override // com.google.gson.w
            public <T> com.google.gson.v<T> c(com.google.gson.f fVar2, i3.a<T> aVar) {
                if (aVar.c() != Timestamp.class) {
                    return null;
                }
                return new a(fVar2.l(Date.class));
            }
        };
        r rVar = new r();
        T = rVar;
        U = c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        V = sVar;
        W = a(Locale.class, sVar);
        t tVar = new t();
        X = tVar;
        Y = d(com.google.gson.l.class, tVar);
        Z = new com.google.gson.w() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.w
            public <T> com.google.gson.v<T> c(com.google.gson.f fVar2, i3.a<T> aVar) {
                Class<? super T> clsC = aVar.c();
                if (!Enum.class.isAssignableFrom(clsC) || clsC == Enum.class) {
                    return null;
                }
                if (!clsC.isEnum()) {
                    clsC = clsC.getSuperclass();
                }
                return new d0(clsC);
            }
        };
    }

    public static <TT> com.google.gson.w a(final Class<TT> cls, final com.google.gson.v<TT> vVar) {
        return new com.google.gson.w() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // com.google.gson.w
            public <T> com.google.gson.v<T> c(com.google.gson.f fVar, i3.a<T> aVar) {
                if (aVar.c() == cls) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <TT> com.google.gson.w b(final Class<TT> cls, final Class<TT> cls2, final com.google.gson.v<? super TT> vVar) {
        return new com.google.gson.w() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // com.google.gson.w
            public <T> com.google.gson.v<T> c(com.google.gson.f fVar, i3.a<T> aVar) {
                Class<? super T> clsC = aVar.c();
                if (clsC == cls || clsC == cls2) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <TT> com.google.gson.w c(final Class<TT> cls, final Class<? extends TT> cls2, final com.google.gson.v<? super TT> vVar) {
        return new com.google.gson.w() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // com.google.gson.w
            public <T> com.google.gson.v<T> c(com.google.gson.f fVar, i3.a<T> aVar) {
                Class<? super T> clsC = aVar.c();
                if (clsC == cls || clsC == cls2) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <T1> com.google.gson.w d(final Class<T1> cls, final com.google.gson.v<T1> vVar) {
        return new com.google.gson.w() { // from class: com.google.gson.internal.bind.TypeAdapters.35

            /* JADX INFO: Add missing generic type declarations: [T1] */
            /* renamed from: com.google.gson.internal.bind.TypeAdapters$35$a */
            class a<T1> extends com.google.gson.v<T1> {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Class f10734a;

                a(Class cls) {
                    this.f10734a = cls;
                }

                @Override // com.google.gson.v
                public T1 b(j3.a aVar) throws IOException {
                    T1 t12 = (T1) vVar.b(aVar);
                    if (t12 == null || this.f10734a.isInstance(t12)) {
                        return t12;
                    }
                    throw new com.google.gson.t("Expected a " + this.f10734a.getName() + " but was " + t12.getClass().getName());
                }

                @Override // com.google.gson.v
                public void d(j3.c cVar, T1 t12) throws IOException {
                    vVar.d(cVar, t12);
                }
            }

            @Override // com.google.gson.w
            public <T2> com.google.gson.v<T2> c(com.google.gson.f fVar, i3.a<T2> aVar) {
                Class<? super T2> clsC = aVar.c();
                if (cls.isAssignableFrom(clsC)) {
                    return new a(clsC);
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }
}
