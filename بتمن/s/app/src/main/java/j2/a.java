package j2;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import d2.g;
import d2.h;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.a0;
import p2.r;
import p2.s;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: q, reason: collision with root package name */
    private static final Pattern f13481q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: r, reason: collision with root package name */
    private static final Pattern f13482r = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: o, reason: collision with root package name */
    private final StringBuilder f13483o;

    /* renamed from: p, reason: collision with root package name */
    private final ArrayList<String> f13484p;

    public a() {
        super("SubripDecoder");
        this.f13483o = new StringBuilder();
        this.f13484p = new ArrayList<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private d2.b C(android.text.Spanned r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.a.C(android.text.Spanned, java.lang.String):d2.b");
    }

    static float D(int i8) {
        if (i8 == 0) {
            return 0.08f;
        }
        if (i8 == 1) {
            return 0.5f;
        }
        if (i8 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long E(Matcher matcher, int i8) {
        String strGroup = matcher.group(i8 + 1);
        long j8 = (strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) p2.a.e(matcher.group(i8 + 2))) * 60 * 1000) + (Long.parseLong((String) p2.a.e(matcher.group(i8 + 3))) * 1000);
        String strGroup2 = matcher.group(i8 + 4);
        if (strGroup2 != null) {
            j8 += Long.parseLong(strGroup2);
        }
        return j8 * 1000;
    }

    private String F(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f13482r.matcher(strTrim);
        int i8 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i8;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i8 += length;
        }
        return sb.toString();
    }

    @Override // d2.g
    protected h A(byte[] bArr, int i8, boolean z8) {
        StringBuilder sb;
        String str;
        ArrayList arrayList = new ArrayList();
        s sVar = new s();
        a0 a0Var = new a0(bArr, i8);
        while (true) {
            String strO = a0Var.o();
            int i9 = 0;
            if (strO == null) {
                break;
            }
            if (strO.length() != 0) {
                try {
                    Integer.parseInt(strO);
                    strO = a0Var.o();
                } catch (NumberFormatException unused) {
                    sb = new StringBuilder();
                    str = "Skipping invalid index: ";
                }
                if (strO == null) {
                    r.i("SubripDecoder", "Unexpected end");
                    break;
                }
                Matcher matcher = f13481q.matcher(strO);
                if (matcher.matches()) {
                    sVar.a(E(matcher, 1));
                    sVar.a(E(matcher, 6));
                    this.f13483o.setLength(0);
                    this.f13484p.clear();
                    while (true) {
                        String strO2 = a0Var.o();
                        if (TextUtils.isEmpty(strO2)) {
                            break;
                        }
                        if (this.f13483o.length() > 0) {
                            this.f13483o.append("<br>");
                        }
                        this.f13483o.append(F(strO2, this.f13484p));
                    }
                    Spanned spannedFromHtml = Html.fromHtml(this.f13483o.toString());
                    String str2 = null;
                    while (true) {
                        if (i9 >= this.f13484p.size()) {
                            break;
                        }
                        String str3 = this.f13484p.get(i9);
                        if (str3.matches("\\{\\\\an[1-9]\\}")) {
                            str2 = str3;
                            break;
                        }
                        i9++;
                    }
                    arrayList.add(C(spannedFromHtml, str2));
                    arrayList.add(d2.b.f11128x);
                } else {
                    sb = new StringBuilder();
                    str = "Skipping invalid timing: ";
                    sb.append(str);
                    sb.append(strO);
                    r.i("SubripDecoder", sb.toString());
                }
            }
        }
        return new b((d2.b[]) arrayList.toArray(new d2.b[0]), sVar.d());
    }
}
