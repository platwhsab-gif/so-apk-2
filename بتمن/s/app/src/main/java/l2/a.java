package l2;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import d2.b;
import d2.g;
import d2.h;
import d2.j;
import java.util.List;
import p2.a0;
import p2.m0;
import p2.r;
import s2.d;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: o, reason: collision with root package name */
    private final a0 f14258o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f14259p;

    /* renamed from: q, reason: collision with root package name */
    private final int f14260q;

    /* renamed from: r, reason: collision with root package name */
    private final int f14261r;

    /* renamed from: s, reason: collision with root package name */
    private final String f14262s;

    /* renamed from: t, reason: collision with root package name */
    private final float f14263t;

    /* renamed from: u, reason: collision with root package name */
    private final int f14264u;

    public a(List<byte[]> list) {
        super("Tx3gDecoder");
        this.f14258o = new a0();
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f14260q = 0;
            this.f14261r = -1;
            this.f14262s = "sans-serif";
            this.f14259p = false;
            this.f14263t = 0.85f;
            this.f14264u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f14260q = bArr[24];
        this.f14261r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f14262s = "Serif".equals(m0.E(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i8 = bArr[25] * 20;
        this.f14264u = i8;
        boolean z8 = (bArr[0] & 32) != 0;
        this.f14259p = z8;
        if (z8) {
            this.f14263t = m0.p(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i8, 0.0f, 0.95f);
        } else {
            this.f14263t = 0.85f;
        }
    }

    private void C(a0 a0Var, SpannableStringBuilder spannableStringBuilder) throws j {
        int length;
        D(a0Var.a() >= 12);
        int I = a0Var.I();
        int I2 = a0Var.I();
        a0Var.P(2);
        int iC = a0Var.C();
        a0Var.P(1);
        int iM = a0Var.m();
        if (I2 > spannableStringBuilder.length()) {
            r.i("Tx3gDecoder", "Truncating styl end (" + I2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            length = spannableStringBuilder.length();
        } else {
            length = I2;
        }
        if (I < length) {
            int i8 = length;
            F(spannableStringBuilder, iC, this.f14260q, I, i8, 0);
            E(spannableStringBuilder, iM, this.f14261r, I, i8, 0);
            return;
        }
        r.i("Tx3gDecoder", "Ignoring styl with start (" + I + ") >= end (" + length + ").");
    }

    private static void D(boolean z8) throws j {
        if (!z8) {
            throw new j("Unexpected subtitle format.");
        }
    }

    private static void E(SpannableStringBuilder spannableStringBuilder, int i8, int i9, int i10, int i11, int i12) {
        if (i8 != i9) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i8 >>> 8) | ((i8 & 255) << 24)), i10, i11, i12 | 33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void F(android.text.SpannableStringBuilder r5, int r6, int r7, int r8, int r9, int r10) {
        /*
            if (r6 == r7) goto L4c
            r7 = r10 | 33
            r10 = r6 & 1
            r0 = 0
            r1 = 1
            if (r10 == 0) goto Lc
            r10 = 1
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r2 = r6 & 2
            if (r2 == 0) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            if (r10 == 0) goto L23
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            if (r2 == 0) goto L1f
            r4 = 3
            r3.<init>(r4)
            goto L2b
        L1f:
            r3.<init>(r1)
            goto L2b
        L23:
            if (r2 == 0) goto L2e
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r4 = 2
            r3.<init>(r4)
        L2b:
            r5.setSpan(r3, r8, r9, r7)
        L2e:
            r6 = r6 & 4
            if (r6 == 0) goto L33
            goto L34
        L33:
            r1 = 0
        L34:
            if (r1 == 0) goto L3e
            android.text.style.UnderlineSpan r6 = new android.text.style.UnderlineSpan
            r6.<init>()
            r5.setSpan(r6, r8, r9, r7)
        L3e:
            if (r1 != 0) goto L4c
            if (r10 != 0) goto L4c
            if (r2 != 0) goto L4c
            android.text.style.StyleSpan r6 = new android.text.style.StyleSpan
            r6.<init>(r0)
            r5.setSpan(r6, r8, r9, r7)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.a.F(android.text.SpannableStringBuilder, int, int, int, int, int):void");
    }

    private static void G(SpannableStringBuilder spannableStringBuilder, String str, int i8, int i9) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i8, i9, 16711713);
        }
    }

    private static String H(a0 a0Var) throws j {
        char cG;
        D(a0Var.a() >= 2);
        int I = a0Var.I();
        if (I == 0) {
            return "";
        }
        return a0Var.A(I, (a0Var.a() < 2 || !((cG = a0Var.g()) == 65279 || cG == 65534)) ? d.f16430c : d.f16433f);
    }

    @Override // d2.g
    protected h A(byte[] bArr, int i8, boolean z8) throws j {
        this.f14258o.M(bArr, i8);
        String strH = H(this.f14258o);
        if (strH.isEmpty()) {
            return b.f14265h;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strH);
        F(spannableStringBuilder, this.f14260q, 0, 0, spannableStringBuilder.length(), 16711680);
        E(spannableStringBuilder, this.f14261r, -1, 0, spannableStringBuilder.length(), 16711680);
        G(spannableStringBuilder, this.f14262s, 0, spannableStringBuilder.length());
        float fP = this.f14263t;
        while (this.f14258o.a() >= 8) {
            int iE = this.f14258o.e();
            int iM = this.f14258o.m();
            int iM2 = this.f14258o.m();
            if (iM2 == 1937013100) {
                D(this.f14258o.a() >= 2);
                int I = this.f14258o.I();
                for (int i9 = 0; i9 < I; i9++) {
                    C(this.f14258o, spannableStringBuilder);
                }
            } else if (iM2 == 1952608120 && this.f14259p) {
                D(this.f14258o.a() >= 2);
                fP = m0.p(this.f14258o.I() / this.f14264u, 0.0f, 0.95f);
            }
            this.f14258o.O(iE + iM);
        }
        return new b(new b.C0099b().o(spannableStringBuilder).h(fP, 0).i(0).a());
    }
}
