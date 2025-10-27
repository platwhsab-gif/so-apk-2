package e2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import d2.b;
import d2.h;
import d2.j;
import d2.l;
import d2.m;
import e2.d;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p2.a0;
import p2.r;
import p2.z;

/* loaded from: classes.dex */
public final class d extends f {

    /* renamed from: g, reason: collision with root package name */
    private final a0 f11297g = new a0();

    /* renamed from: h, reason: collision with root package name */
    private final z f11298h = new z();

    /* renamed from: i, reason: collision with root package name */
    private int f11299i = -1;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f11300j;

    /* renamed from: k, reason: collision with root package name */
    private final int f11301k;

    /* renamed from: l, reason: collision with root package name */
    private final b[] f11302l;

    /* renamed from: m, reason: collision with root package name */
    private b f11303m;

    /* renamed from: n, reason: collision with root package name */
    private List<d2.b> f11304n;

    /* renamed from: o, reason: collision with root package name */
    private List<d2.b> f11305o;

    /* renamed from: p, reason: collision with root package name */
    private c f11306p;

    /* renamed from: q, reason: collision with root package name */
    private int f11307q;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* renamed from: c, reason: collision with root package name */
        private static final Comparator<a> f11308c = new Comparator() { // from class: e2.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d.a.c((d.a) obj, (d.a) obj2);
            }
        };

        /* renamed from: a, reason: collision with root package name */
        public final d2.b f11309a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11310b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f8, int i8, int i9, float f9, int i10, float f10, boolean z8, int i11, int i12) {
            b.C0099b c0099bN = new b.C0099b().o(charSequence).p(alignment).h(f8, i8).i(i9).k(f9).l(i10).n(f10);
            if (z8) {
                c0099bN.s(i11);
            }
            this.f11309a = c0099bN.a();
            this.f11310b = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int c(a aVar, a aVar2) {
            return e2.b.a(aVar2.f11310b, aVar.f11310b);
        }
    }

    private static final class b {
        private static final int[] A;
        private static final int[] B;
        private static final boolean[] C;
        private static final int[] D;
        private static final int[] E;
        private static final int[] F;
        private static final int[] G;

        /* renamed from: w, reason: collision with root package name */
        public static final int f11311w = h(2, 2, 2, 0);

        /* renamed from: x, reason: collision with root package name */
        public static final int f11312x;

        /* renamed from: y, reason: collision with root package name */
        public static final int f11313y;

        /* renamed from: z, reason: collision with root package name */
        private static final int[] f11314z;

        /* renamed from: a, reason: collision with root package name */
        private final List<SpannableString> f11315a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f11316b = new SpannableStringBuilder();

        /* renamed from: c, reason: collision with root package name */
        private boolean f11317c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f11318d;

        /* renamed from: e, reason: collision with root package name */
        private int f11319e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f11320f;

        /* renamed from: g, reason: collision with root package name */
        private int f11321g;

        /* renamed from: h, reason: collision with root package name */
        private int f11322h;

        /* renamed from: i, reason: collision with root package name */
        private int f11323i;

        /* renamed from: j, reason: collision with root package name */
        private int f11324j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f11325k;

        /* renamed from: l, reason: collision with root package name */
        private int f11326l;

        /* renamed from: m, reason: collision with root package name */
        private int f11327m;

        /* renamed from: n, reason: collision with root package name */
        private int f11328n;

        /* renamed from: o, reason: collision with root package name */
        private int f11329o;

        /* renamed from: p, reason: collision with root package name */
        private int f11330p;

        /* renamed from: q, reason: collision with root package name */
        private int f11331q;

        /* renamed from: r, reason: collision with root package name */
        private int f11332r;

        /* renamed from: s, reason: collision with root package name */
        private int f11333s;

        /* renamed from: t, reason: collision with root package name */
        private int f11334t;

        /* renamed from: u, reason: collision with root package name */
        private int f11335u;

        /* renamed from: v, reason: collision with root package name */
        private int f11336v;

        static {
            int iH = h(0, 0, 0, 0);
            f11312x = iH;
            int iH2 = h(0, 0, 0, 3);
            f11313y = iH2;
            f11314z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i8, int i9, int i10) {
            return h(i8, i9, i10, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int h(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                p2.a.c(r4, r0, r1)
                p2.a.c(r5, r0, r1)
                p2.a.c(r6, r0, r1)
                p2.a.c(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L21
                if (r7 == r1) goto L21
                r3 = 2
                if (r7 == r3) goto L1e
                r3 = 3
                if (r7 == r3) goto L1c
                goto L21
            L1c:
                r7 = 0
                goto L23
            L1e:
                r7 = 127(0x7f, float:1.78E-43)
                goto L23
            L21:
                r7 = 255(0xff, float:3.57E-43)
            L23:
                if (r4 <= r1) goto L28
                r4 = 255(0xff, float:3.57E-43)
                goto L29
            L28:
                r4 = 0
            L29:
                if (r5 <= r1) goto L2e
                r5 = 255(0xff, float:3.57E-43)
                goto L2f
            L2e:
                r5 = 0
            L2f:
                if (r6 <= r1) goto L33
                r0 = 255(0xff, float:3.57E-43)
            L33:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: e2.d.b.h(int, int, int, int):int");
        }

        public void a(char c8) {
            if (c8 != '\n') {
                this.f11316b.append(c8);
                return;
            }
            this.f11315a.add(d());
            this.f11316b.clear();
            if (this.f11330p != -1) {
                this.f11330p = 0;
            }
            if (this.f11331q != -1) {
                this.f11331q = 0;
            }
            if (this.f11332r != -1) {
                this.f11332r = 0;
            }
            if (this.f11334t != -1) {
                this.f11334t = 0;
            }
            while (true) {
                if ((!this.f11325k || this.f11315a.size() < this.f11324j) && this.f11315a.size() < 15) {
                    return;
                } else {
                    this.f11315a.remove(0);
                }
            }
        }

        public void b() {
            int length = this.f11316b.length();
            if (length > 0) {
                this.f11316b.delete(length - 1, length);
            }
        }

        public a c() {
            Layout.Alignment alignment;
            float f8;
            float f9;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i8 = 0; i8 < this.f11315a.size(); i8++) {
                spannableStringBuilder.append((CharSequence) this.f11315a.get(i8));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i9 = this.f11326l;
            if (i9 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i9 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i9 != 2) {
                if (i9 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f11326l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f11320f) {
                f8 = this.f11322h / 99.0f;
                f9 = this.f11321g / 99.0f;
            } else {
                f8 = this.f11322h / 209.0f;
                f9 = this.f11321g / 74.0f;
            }
            float f10 = (f8 * 0.9f) + 0.05f;
            float f11 = (f9 * 0.9f) + 0.05f;
            int i10 = this.f11323i;
            return new a(spannableStringBuilder, alignment2, f11, 0, i10 / 3 == 0 ? 0 : i10 / 3 == 1 ? 1 : 2, f10, i10 % 3 == 0 ? 0 : i10 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.f11329o != f11312x, this.f11329o, this.f11319e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f11316b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f11330p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f11330p, length, 33);
                }
                if (this.f11331q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f11331q, length, 33);
                }
                if (this.f11332r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f11333s), this.f11332r, length, 33);
                }
                if (this.f11334t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f11335u), this.f11334t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f11315a.clear();
            this.f11316b.clear();
            this.f11330p = -1;
            this.f11331q = -1;
            this.f11332r = -1;
            this.f11334t = -1;
            this.f11336v = 0;
        }

        public void f(boolean z8, boolean z9, boolean z10, int i8, boolean z11, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f11317c = true;
            this.f11318d = z8;
            this.f11325k = z9;
            this.f11319e = i8;
            this.f11320f = z11;
            this.f11321g = i9;
            this.f11322h = i10;
            this.f11323i = i13;
            int i16 = i11 + 1;
            if (this.f11324j != i16) {
                this.f11324j = i16;
                while (true) {
                    if ((!z9 || this.f11315a.size() < this.f11324j) && this.f11315a.size() < 15) {
                        break;
                    } else {
                        this.f11315a.remove(0);
                    }
                }
            }
            if (i14 != 0 && this.f11327m != i14) {
                this.f11327m = i14;
                int i17 = i14 - 1;
                q(D[i17], f11313y, C[i17], 0, A[i17], B[i17], f11314z[i17]);
            }
            if (i15 == 0 || this.f11328n == i15) {
                return;
            }
            this.f11328n = i15;
            int i18 = i15 - 1;
            m(0, 1, 1, false, false, F[i18], E[i18]);
            n(f11311w, G[i18], f11312x);
        }

        public boolean i() {
            return this.f11317c;
        }

        public boolean j() {
            return !i() || (this.f11315a.isEmpty() && this.f11316b.length() == 0);
        }

        public boolean k() {
            return this.f11318d;
        }

        public void l() {
            e();
            this.f11317c = false;
            this.f11318d = false;
            this.f11319e = 4;
            this.f11320f = false;
            this.f11321g = 0;
            this.f11322h = 0;
            this.f11323i = 0;
            this.f11324j = 15;
            this.f11325k = true;
            this.f11326l = 0;
            this.f11327m = 0;
            this.f11328n = 0;
            int i8 = f11312x;
            this.f11329o = i8;
            this.f11333s = f11311w;
            this.f11335u = i8;
        }

        public void m(int i8, int i9, int i10, boolean z8, boolean z9, int i11, int i12) {
            if (this.f11330p != -1) {
                if (!z8) {
                    this.f11316b.setSpan(new StyleSpan(2), this.f11330p, this.f11316b.length(), 33);
                    this.f11330p = -1;
                }
            } else if (z8) {
                this.f11330p = this.f11316b.length();
            }
            if (this.f11331q == -1) {
                if (z9) {
                    this.f11331q = this.f11316b.length();
                }
            } else {
                if (z9) {
                    return;
                }
                this.f11316b.setSpan(new UnderlineSpan(), this.f11331q, this.f11316b.length(), 33);
                this.f11331q = -1;
            }
        }

        public void n(int i8, int i9, int i10) {
            if (this.f11332r != -1 && this.f11333s != i8) {
                this.f11316b.setSpan(new ForegroundColorSpan(this.f11333s), this.f11332r, this.f11316b.length(), 33);
            }
            if (i8 != f11311w) {
                this.f11332r = this.f11316b.length();
                this.f11333s = i8;
            }
            if (this.f11334t != -1 && this.f11335u != i9) {
                this.f11316b.setSpan(new BackgroundColorSpan(this.f11335u), this.f11334t, this.f11316b.length(), 33);
            }
            if (i9 != f11312x) {
                this.f11334t = this.f11316b.length();
                this.f11335u = i9;
            }
        }

        public void o(int i8, int i9) {
            if (this.f11336v != i8) {
                a('\n');
            }
            this.f11336v = i8;
        }

        public void p(boolean z8) {
            this.f11318d = z8;
        }

        public void q(int i8, int i9, boolean z8, int i10, int i11, int i12, int i13) {
            this.f11329o = i8;
            this.f11326l = i13;
        }
    }

    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f11337a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11338b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f11339c;

        /* renamed from: d, reason: collision with root package name */
        int f11340d = 0;

        public c(int i8, int i9) {
            this.f11337a = i8;
            this.f11338b = i9;
            this.f11339c = new byte[(i9 * 2) - 1];
        }
    }

    public d(int i8, List<byte[]> list) {
        this.f11301k = i8 == -1 ? 1 : i8;
        this.f11300j = list != null && p2.e.h(list);
        this.f11302l = new b[8];
        for (int i9 = 0; i9 < 8; i9++) {
            this.f11302l[i9] = new b();
        }
        this.f11303m = this.f11302l[0];
    }

    private void A() {
        this.f11303m.m(this.f11298h.h(4), this.f11298h.h(2), this.f11298h.h(2), this.f11298h.g(), this.f11298h.g(), this.f11298h.h(3), this.f11298h.h(3));
    }

    private void B() {
        int iH = b.h(this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2));
        int iH2 = b.h(this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2));
        this.f11298h.r(2);
        this.f11303m.n(iH, iH2, b.g(this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2)));
    }

    private void C() {
        this.f11298h.r(4);
        int iH = this.f11298h.h(4);
        this.f11298h.r(2);
        this.f11303m.o(iH, this.f11298h.h(6));
    }

    private void D() {
        int iH = b.h(this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2));
        int iH2 = this.f11298h.h(2);
        int iG = b.g(this.f11298h.h(2), this.f11298h.h(2), this.f11298h.h(2));
        if (this.f11298h.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f11298h.g();
        int iH3 = this.f11298h.h(2);
        int iH4 = this.f11298h.h(2);
        int iH5 = this.f11298h.h(2);
        this.f11298h.r(8);
        this.f11303m.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    private void E() {
        StringBuilder sb;
        String str;
        c cVar = this.f11306p;
        if (cVar.f11340d != (cVar.f11338b * 2) - 1) {
            r.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f11306p.f11338b * 2) - 1) + ", but current index is " + this.f11306p.f11340d + " (sequence number " + this.f11306p.f11337a + ");");
        }
        boolean z8 = false;
        z zVar = this.f11298h;
        c cVar2 = this.f11306p;
        zVar.o(cVar2.f11339c, cVar2.f11340d);
        while (true) {
            if (this.f11298h.b() <= 0) {
                break;
            }
            int iH = this.f11298h.h(3);
            int iH2 = this.f11298h.h(5);
            if (iH == 7) {
                this.f11298h.r(2);
                iH = this.f11298h.h(6);
                if (iH < 7) {
                    r.i("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH != 0) {
                    r.i("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                }
            } else if (iH != this.f11301k) {
                this.f11298h.s(iH2);
            } else {
                int iE = this.f11298h.e() + (iH2 * 8);
                while (this.f11298h.e() < iE) {
                    int iH3 = this.f11298h.h(8);
                    if (iH3 == 16) {
                        iH3 = this.f11298h.h(8);
                        if (iH3 <= 31) {
                            t(iH3);
                        } else {
                            if (iH3 <= 127) {
                                y(iH3);
                            } else if (iH3 <= 159) {
                                u(iH3);
                            } else if (iH3 <= 255) {
                                z(iH3);
                            } else {
                                sb = new StringBuilder();
                                str = "Invalid extended command: ";
                                sb.append(str);
                                sb.append(iH3);
                                r.i("Cea708Decoder", sb.toString());
                            }
                            z8 = true;
                        }
                    } else if (iH3 <= 31) {
                        r(iH3);
                    } else {
                        if (iH3 <= 127) {
                            w(iH3);
                        } else if (iH3 <= 159) {
                            s(iH3);
                        } else if (iH3 <= 255) {
                            x(iH3);
                        } else {
                            sb = new StringBuilder();
                            str = "Invalid base command: ";
                            sb.append(str);
                            sb.append(iH3);
                            r.i("Cea708Decoder", sb.toString());
                        }
                        z8 = true;
                    }
                }
            }
        }
        if (z8) {
            this.f11304n = q();
        }
    }

    private void F() {
        for (int i8 = 0; i8 < 8; i8++) {
            this.f11302l[i8].l();
        }
    }

    private void p() {
        if (this.f11306p == null) {
            return;
        }
        E();
        this.f11306p = null;
    }

    private List<d2.b> q() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < 8; i8++) {
            if (!this.f11302l[i8].j() && this.f11302l[i8].k() && (aVarC = this.f11302l[i8].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f11308c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            arrayList2.add(((a) arrayList.get(i9)).f11309a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void r(int i8) {
        z zVar;
        if (i8 != 0) {
            if (i8 == 3) {
                this.f11304n = q();
            }
            int i9 = 8;
            if (i8 == 8) {
                this.f11303m.b();
                return;
            }
            switch (i8) {
                case 12:
                    F();
                    break;
                case 13:
                    this.f11303m.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i8 >= 17 && i8 <= 23) {
                        r.i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i8);
                        zVar = this.f11298h;
                    } else if (i8 < 24 || i8 > 31) {
                        r.i("Cea708Decoder", "Invalid C0 command: " + i8);
                        break;
                    } else {
                        r.i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i8);
                        zVar = this.f11298h;
                        i9 = 16;
                    }
                    zVar.r(i9);
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void s(int i8) {
        b bVar;
        z zVar;
        int i9 = 16;
        int i10 = 1;
        switch (i8) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i11 = i8 - 128;
                if (this.f11307q != i11) {
                    this.f11307q = i11;
                    bVar = this.f11302l[i11];
                    this.f11303m = bVar;
                    break;
                }
                break;
            case 136:
                while (i10 <= 8) {
                    if (this.f11298h.g()) {
                        this.f11302l[8 - i10].e();
                    }
                    i10++;
                }
                break;
            case 137:
                for (int i12 = 1; i12 <= 8; i12++) {
                    if (this.f11298h.g()) {
                        this.f11302l[8 - i12].p(true);
                    }
                }
                break;
            case 138:
                while (i10 <= 8) {
                    if (this.f11298h.g()) {
                        this.f11302l[8 - i10].p(false);
                    }
                    i10++;
                }
                break;
            case 139:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f11298h.g()) {
                        this.f11302l[8 - i13].p(!r0.k());
                    }
                }
                break;
            case 140:
                while (i10 <= 8) {
                    if (this.f11298h.g()) {
                        this.f11302l[8 - i10].l();
                    }
                    i10++;
                }
                break;
            case 141:
                this.f11298h.r(8);
                break;
            case 142:
                break;
            case 143:
                F();
                break;
            case 144:
                if (this.f11303m.i()) {
                    A();
                    break;
                }
                zVar = this.f11298h;
                zVar.r(i9);
                break;
            case 145:
                if (this.f11303m.i()) {
                    B();
                    break;
                } else {
                    zVar = this.f11298h;
                    i9 = 24;
                    zVar.r(i9);
                    break;
                }
            case 146:
                if (this.f11303m.i()) {
                    C();
                    break;
                }
                zVar = this.f11298h;
                zVar.r(i9);
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                r.i("Cea708Decoder", "Invalid C1 command: " + i8);
                break;
            case 151:
                if (this.f11303m.i()) {
                    D();
                    break;
                } else {
                    zVar = this.f11298h;
                    i9 = 32;
                    zVar.r(i9);
                    break;
                }
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i14 = i8 - 152;
                v(i14);
                if (this.f11307q != i14) {
                    this.f11307q = i14;
                    bVar = this.f11302l[i14];
                    this.f11303m = bVar;
                    break;
                }
                break;
        }
    }

    private void t(int i8) {
        z zVar;
        int i9;
        if (i8 <= 7) {
            return;
        }
        if (i8 <= 15) {
            zVar = this.f11298h;
            i9 = 8;
        } else if (i8 <= 23) {
            zVar = this.f11298h;
            i9 = 16;
        } else {
            if (i8 > 31) {
                return;
            }
            zVar = this.f11298h;
            i9 = 24;
        }
        zVar.r(i9);
    }

    private void u(int i8) {
        z zVar;
        int i9;
        if (i8 <= 135) {
            zVar = this.f11298h;
            i9 = 32;
        } else {
            if (i8 > 143) {
                if (i8 <= 159) {
                    this.f11298h.r(2);
                    this.f11298h.r(this.f11298h.h(6) * 8);
                    return;
                }
                return;
            }
            zVar = this.f11298h;
            i9 = 40;
        }
        zVar.r(i9);
    }

    private void v(int i8) {
        b bVar = this.f11302l[i8];
        this.f11298h.r(2);
        boolean zG = this.f11298h.g();
        boolean zG2 = this.f11298h.g();
        boolean zG3 = this.f11298h.g();
        int iH = this.f11298h.h(3);
        boolean zG4 = this.f11298h.g();
        int iH2 = this.f11298h.h(7);
        int iH3 = this.f11298h.h(8);
        int iH4 = this.f11298h.h(4);
        int iH5 = this.f11298h.h(4);
        this.f11298h.r(2);
        int iH6 = this.f11298h.h(6);
        this.f11298h.r(2);
        bVar.f(zG, zG2, zG3, iH, zG4, iH2, iH3, iH5, iH6, iH4, this.f11298h.h(3), this.f11298h.h(3));
    }

    private void w(int i8) {
        if (i8 == 127) {
            this.f11303m.a((char) 9835);
        } else {
            this.f11303m.a((char) (i8 & 255));
        }
    }

    private void x(int i8) {
        this.f11303m.a((char) (i8 & 255));
    }

    private void y(int i8) {
        b bVar;
        char c8 = ' ';
        if (i8 == 32) {
            bVar = this.f11303m;
        } else if (i8 == 33) {
            bVar = this.f11303m;
            c8 = 160;
        } else if (i8 == 37) {
            bVar = this.f11303m;
            c8 = 8230;
        } else if (i8 == 42) {
            bVar = this.f11303m;
            c8 = 352;
        } else if (i8 == 44) {
            bVar = this.f11303m;
            c8 = 338;
        } else if (i8 == 63) {
            bVar = this.f11303m;
            c8 = 376;
        } else if (i8 == 57) {
            bVar = this.f11303m;
            c8 = 8482;
        } else if (i8 == 58) {
            bVar = this.f11303m;
            c8 = 353;
        } else if (i8 == 60) {
            bVar = this.f11303m;
            c8 = 339;
        } else if (i8 != 61) {
            switch (i8) {
                case 48:
                    bVar = this.f11303m;
                    c8 = 9608;
                    break;
                case 49:
                    bVar = this.f11303m;
                    c8 = 8216;
                    break;
                case 50:
                    bVar = this.f11303m;
                    c8 = 8217;
                    break;
                case 51:
                    bVar = this.f11303m;
                    c8 = 8220;
                    break;
                case 52:
                    bVar = this.f11303m;
                    c8 = 8221;
                    break;
                case 53:
                    bVar = this.f11303m;
                    c8 = 8226;
                    break;
                default:
                    switch (i8) {
                        case 118:
                            bVar = this.f11303m;
                            c8 = 8539;
                            break;
                        case 119:
                            bVar = this.f11303m;
                            c8 = 8540;
                            break;
                        case 120:
                            bVar = this.f11303m;
                            c8 = 8541;
                            break;
                        case 121:
                            bVar = this.f11303m;
                            c8 = 8542;
                            break;
                        case 122:
                            bVar = this.f11303m;
                            c8 = 9474;
                            break;
                        case 123:
                            bVar = this.f11303m;
                            c8 = 9488;
                            break;
                        case 124:
                            bVar = this.f11303m;
                            c8 = 9492;
                            break;
                        case 125:
                            bVar = this.f11303m;
                            c8 = 9472;
                            break;
                        case 126:
                            bVar = this.f11303m;
                            c8 = 9496;
                            break;
                        case 127:
                            bVar = this.f11303m;
                            c8 = 9484;
                            break;
                        default:
                            r.i("Cea708Decoder", "Invalid G2 character: " + i8);
                            return;
                    }
            }
        } else {
            bVar = this.f11303m;
            c8 = 8480;
        }
        bVar.a(c8);
    }

    private void z(int i8) {
        b bVar;
        char c8;
        if (i8 == 160) {
            bVar = this.f11303m;
            c8 = 13252;
        } else {
            r.i("Cea708Decoder", "Invalid G3 character: " + i8);
            bVar = this.f11303m;
            c8 = '_';
        }
        bVar.a(c8);
    }

    @Override // e2.f, y0.d
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // e2.f, d2.i
    public /* bridge */ /* synthetic */ void b(long j8) {
        super.b(j8);
    }

    @Override // e2.f
    protected h f() {
        List<d2.b> list = this.f11304n;
        this.f11305o = list;
        return new g((List) p2.a.e(list));
    }

    @Override // e2.f, y0.d
    public void flush() {
        super.flush();
        this.f11304n = null;
        this.f11305o = null;
        this.f11307q = 0;
        this.f11303m = this.f11302l[0];
        F();
        this.f11306p = null;
    }

    @Override // e2.f
    protected void g(l lVar) {
        ByteBuffer byteBuffer = (ByteBuffer) p2.a.e(lVar.f18988i);
        this.f11297g.M(byteBuffer.array(), byteBuffer.limit());
        while (this.f11297g.a() >= 3) {
            int iC = this.f11297g.C() & 7;
            int i8 = iC & 3;
            boolean z8 = (iC & 4) == 4;
            byte bC = (byte) this.f11297g.C();
            byte bC2 = (byte) this.f11297g.C();
            if (i8 == 2 || i8 == 3) {
                if (z8) {
                    if (i8 == 3) {
                        p();
                        int i9 = (bC & 192) >> 6;
                        int i10 = this.f11299i;
                        if (i10 != -1 && i9 != (i10 + 1) % 4) {
                            F();
                            r.i("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f11299i + " current=" + i9);
                        }
                        this.f11299i = i9;
                        int i11 = bC & 63;
                        if (i11 == 0) {
                            i11 = 64;
                        }
                        c cVar = new c(i9, i11);
                        this.f11306p = cVar;
                        byte[] bArr = cVar.f11339c;
                        int i12 = cVar.f11340d;
                        cVar.f11340d = i12 + 1;
                        bArr[i12] = bC2;
                    } else {
                        p2.a.a(i8 == 2);
                        c cVar2 = this.f11306p;
                        if (cVar2 == null) {
                            r.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f11339c;
                            int i13 = cVar2.f11340d;
                            int i14 = i13 + 1;
                            cVar2.f11340d = i14;
                            bArr2[i13] = bC;
                            cVar2.f11340d = i14 + 1;
                            bArr2[i14] = bC2;
                        }
                    }
                    c cVar3 = this.f11306p;
                    if (cVar3.f11340d == (cVar3.f11338b * 2) - 1) {
                        p();
                    }
                }
            }
        }
    }

    @Override // e2.f
    /* renamed from: h */
    public /* bridge */ /* synthetic */ l d() throws j {
        return super.d();
    }

    @Override // e2.f
    /* renamed from: i */
    public /* bridge */ /* synthetic */ m c() throws j {
        return super.c();
    }

    @Override // e2.f
    protected boolean l() {
        return this.f11304n != this.f11305o;
    }

    @Override // e2.f
    /* renamed from: m */
    public /* bridge */ /* synthetic */ void e(l lVar) throws j {
        super.e(lVar);
    }
}
