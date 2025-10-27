package i2;

import android.text.Layout;
import d2.g;
import d2.h;
import i2.c;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.a0;
import p2.m0;
import p2.r;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: t, reason: collision with root package name */
    private static final Pattern f12226t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: o, reason: collision with root package name */
    private final boolean f12227o;

    /* renamed from: p, reason: collision with root package name */
    private final b f12228p;

    /* renamed from: q, reason: collision with root package name */
    private Map<String, c> f12229q;

    /* renamed from: r, reason: collision with root package name */
    private float f12230r;

    /* renamed from: s, reason: collision with root package name */
    private float f12231s;

    public a(List<byte[]> list) {
        super("SsaDecoder");
        this.f12230r = -3.4028235E38f;
        this.f12231s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f12227o = false;
            this.f12228p = null;
            return;
        }
        this.f12227o = true;
        String strD = m0.D(list.get(0));
        p2.a.a(strD.startsWith("Format:"));
        this.f12228p = (b) p2.a.e(b.a(strD));
        H(new a0(list.get(1)));
    }

    private static int C(long j8, List<Long> list, List<List<d2.b>> list2) {
        int i8;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i8 = 0;
                break;
            }
            if (list.get(size).longValue() == j8) {
                return size;
            }
            if (list.get(size).longValue() < j8) {
                i8 = size + 1;
                break;
            }
            size--;
        }
        list.add(i8, Long.valueOf(j8));
        list2.add(i8, i8 == 0 ? new ArrayList() : new ArrayList(list2.get(i8 - 1)));
        return i8;
    }

    private static float D(int i8) {
        if (i8 == 0) {
            return 0.05f;
        }
        if (i8 != 1) {
            return i8 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static d2.b E(java.lang.String r8, i2.c r9, i2.c.b r10, float r11, float r12) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.a.E(java.lang.String, i2.c, i2.c$b, float, float):d2.b");
    }

    private void F(String str, b bVar, List<List<d2.b>> list, List<Long> list2) {
        int i8;
        StringBuilder sb;
        p2.a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", bVar.f12236e);
        if (strArrSplit.length != bVar.f12236e) {
            sb = new StringBuilder();
            sb.append("Skipping dialogue line with fewer columns than format: ");
        } else {
            long jK = K(strArrSplit[bVar.f12232a]);
            if (jK == -9223372036854775807L) {
                sb = new StringBuilder();
            } else {
                long jK2 = K(strArrSplit[bVar.f12233b]);
                if (jK2 != -9223372036854775807L) {
                    Map<String, c> map = this.f12229q;
                    c cVar = (map == null || (i8 = bVar.f12234c) == -1) ? null : map.get(strArrSplit[i8].trim());
                    String str2 = strArrSplit[bVar.f12235d];
                    d2.b bVarE = E(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), cVar, c.b.b(str2), this.f12230r, this.f12231s);
                    int iC = C(jK2, list2, list);
                    for (int iC2 = C(jK, list2, list); iC2 < iC; iC2++) {
                        list.get(iC2).add(bVarE);
                    }
                    return;
                }
                sb = new StringBuilder();
            }
            sb.append("Skipping invalid timing: ");
        }
        sb.append(str);
        r.i("SsaDecoder", sb.toString());
    }

    private void G(a0 a0Var, List<List<d2.b>> list, List<Long> list2) {
        b bVarA = this.f12227o ? this.f12228p : null;
        while (true) {
            String strO = a0Var.o();
            if (strO == null) {
                return;
            }
            if (strO.startsWith("Format:")) {
                bVarA = b.a(strO);
            } else if (strO.startsWith("Dialogue:")) {
                if (bVarA == null) {
                    r.i("SsaDecoder", "Skipping dialogue line before complete format: " + strO);
                } else {
                    F(strO, bVarA, list, list2);
                }
            }
        }
    }

    private void H(a0 a0Var) {
        while (true) {
            String strO = a0Var.o();
            if (strO == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strO)) {
                I(a0Var);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strO)) {
                this.f12229q = J(a0Var);
            } else if ("[V4 Styles]".equalsIgnoreCase(strO)) {
                r.f("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strO)) {
                return;
            }
        }
    }

    private void I(a0 a0Var) {
        while (true) {
            String strO = a0Var.o();
            if (strO == null) {
                return;
            }
            if (a0Var.a() != 0 && a0Var.h() == 91) {
                return;
            }
            String[] strArrSplit = strO.split(":");
            if (strArrSplit.length == 2) {
                String strE = s2.b.e(strArrSplit[0].trim());
                strE.hashCode();
                if (strE.equals("playresx")) {
                    this.f12230r = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.f12231s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, c> J(a0 a0Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strO = a0Var.o();
            if (strO == null || (a0Var.a() != 0 && a0Var.h() == 91)) {
                break;
            }
            if (strO.startsWith("Format:")) {
                aVarA = c.a.a(strO);
            } else if (strO.startsWith("Style:")) {
                if (aVarA == null) {
                    r.i("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + strO);
                } else {
                    c cVarB = c.b(strO, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f12237a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long K(String str) {
        Matcher matcher = f12226t.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) m0.j(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) m0.j(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) m0.j(matcher.group(3))) * 1000000) + (Long.parseLong((String) m0.j(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    private static int L(int i8) {
        switch (i8) {
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
                break;
            case 0:
            default:
                r.i("SsaDecoder", "Unknown alignment: " + i8);
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static int M(int i8) {
        switch (i8) {
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
                break;
            case 0:
            default:
                r.i("SsaDecoder", "Unknown alignment: " + i8);
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static Layout.Alignment N(int i8) {
        switch (i8) {
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
                return null;
            case 0:
            default:
                r.i("SsaDecoder", "Unknown alignment: " + i8);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // d2.g
    protected h A(byte[] bArr, int i8, boolean z8) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        a0 a0Var = new a0(bArr, i8);
        if (!this.f12227o) {
            H(a0Var);
        }
        G(a0Var, arrayList, arrayList2);
        return new d(arrayList, arrayList2);
    }
}
