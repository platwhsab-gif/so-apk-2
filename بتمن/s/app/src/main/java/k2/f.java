package k2;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;
import p2.m0;
import p2.r;

/* loaded from: classes.dex */
final class f {
    public static void a(Spannable spannable, int i8, int i9, g gVar, d dVar, Map<String, g> map, int i10) {
        d dVarE;
        Object bVar;
        g gVarF;
        Object absoluteSizeSpan;
        int i11;
        if (gVar.l() != -1) {
            spannable.setSpan(new StyleSpan(gVar.l()), i8, i9, 33);
        }
        if (gVar.s()) {
            spannable.setSpan(new StrikethroughSpan(), i8, i9, 33);
        }
        if (gVar.t()) {
            spannable.setSpan(new UnderlineSpan(), i8, i9, 33);
        }
        if (gVar.q()) {
            h2.c.a(spannable, new ForegroundColorSpan(gVar.c()), i8, i9, 33);
        }
        if (gVar.p()) {
            h2.c.a(spannable, new BackgroundColorSpan(gVar.b()), i8, i9, 33);
        }
        if (gVar.d() != null) {
            h2.c.a(spannable, new TypefaceSpan(gVar.d()), i8, i9, 33);
        }
        if (gVar.o() != null) {
            b bVar2 = (b) p2.a.e(gVar.o());
            int i12 = bVar2.f13935a;
            if (i12 == -1) {
                i12 = (i10 == 2 || i10 == 1) ? 3 : 1;
                i11 = 1;
            } else {
                i11 = bVar2.f13936b;
            }
            int i13 = bVar2.f13937c;
            if (i13 == -2) {
                i13 = 1;
            }
            h2.c.a(spannable, new h2.d(i12, i11, i13), i8, i9, 33);
        }
        int iJ = gVar.j();
        if (iJ == 2) {
            d dVarD = d(dVar, map);
            if (dVarD != null && (dVarE = e(dVarD, map)) != null) {
                if (dVarE.g() != 1 || dVarE.f(0).f13956b == null) {
                    r.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) m0.j(dVarE.f(0).f13956b);
                    g gVarF2 = f(dVarE.f13960f, dVarE.l(), map);
                    int i14 = gVarF2 != null ? gVarF2.i() : -1;
                    if (i14 == -1 && (gVarF = f(dVarD.f13960f, dVarD.l(), map)) != null) {
                        i14 = gVarF.i();
                    }
                    bVar = new h2.b(str, i14);
                    spannable.setSpan(bVar, i8, i9, 33);
                }
            }
        } else if (iJ == 3 || iJ == 4) {
            bVar = new a();
            spannable.setSpan(bVar, i8, i9, 33);
        }
        if (gVar.n()) {
            h2.c.a(spannable, new h2.a(), i8, i9, 33);
        }
        int iF = gVar.f();
        if (iF == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) gVar.e(), true);
        } else if (iF == 2) {
            absoluteSizeSpan = new RelativeSizeSpan(gVar.e());
        } else if (iF != 3) {
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(gVar.e() / 100.0f);
        }
        h2.c.a(spannable, absoluteSizeSpan, i8, i9, 33);
    }

    static String b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    static void c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    private static d d(d dVar, Map<String, g> map) {
        while (dVar != null) {
            g gVarF = f(dVar.f13960f, dVar.l(), map);
            if (gVarF != null && gVarF.j() == 1) {
                return dVar;
            }
            dVar = dVar.f13964j;
        }
        return null;
    }

    private static d e(d dVar, Map<String, g> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(dVar);
        while (!arrayDeque.isEmpty()) {
            d dVar2 = (d) arrayDeque.pop();
            g gVarF = f(dVar2.f13960f, dVar2.l(), map);
            if (gVarF != null && gVarF.j() == 3) {
                return dVar2;
            }
            for (int iG = dVar2.g() - 1; iG >= 0; iG--) {
                arrayDeque.push(dVar2.f(iG));
            }
        }
        return null;
    }

    public static g f(g gVar, String[] strArr, Map<String, g> map) {
        int i8 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i8 < length) {
                    gVar2.a(map.get(strArr[i8]));
                    i8++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return gVar.a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i8 < length2) {
                    gVar.a(map.get(strArr[i8]));
                    i8++;
                }
            }
        }
        return gVar;
    }
}
