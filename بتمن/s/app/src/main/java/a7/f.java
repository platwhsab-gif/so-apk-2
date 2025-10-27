package a7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l6.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f extends e {

    static final class a extends kotlin.jvm.internal.j implements u6.l<String, String> {

        /* renamed from: g, reason: collision with root package name */
        public static final a f369g = new a();

        a() {
            super(1);
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            kotlin.jvm.internal.i.e(line, "line");
            return line;
        }
    }

    static final class b extends kotlin.jvm.internal.j implements u6.l<String, String> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f370g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f370g = str;
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            kotlin.jvm.internal.i.e(line, "line");
            return this.f370g + line;
        }
    }

    private static final u6.l<String, String> b(String str) {
        return str.length() == 0 ? a.f369g : new b(str);
    }

    private static final int c(String str) {
        int length = str.length();
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                i8 = -1;
                break;
            }
            if (!a7.a.c(str.charAt(i8))) {
                break;
            }
            i8++;
        }
        return i8 == -1 ? str.length() : i8;
    }

    public static final String d(String str, String newIndent) {
        String strInvoke;
        kotlin.jvm.internal.i.e(str, "<this>");
        kotlin.jvm.internal.i.e(newIndent, "newIndent");
        List<String> listI = n.I(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (!m.l((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(l6.j.g(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(c((String) it.next())));
        }
        Integer num = (Integer) q.n(arrayList2);
        int i8 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listI.size());
        u6.l<String, String> lVarB = b(newIndent);
        int iC = l6.i.c(listI);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listI) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                l6.i.f();
            }
            String str2 = (String) obj2;
            if ((i8 == 0 || i8 == iC) && m.l(str2)) {
                str2 = null;
            } else {
                String strB0 = p.b0(str2, iIntValue);
                if (strB0 != null && (strInvoke = lVarB.invoke(strB0)) != null) {
                    str2 = strInvoke;
                }
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i8 = i9;
        }
        String string = ((StringBuilder) q.j(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        kotlin.jvm.internal.i.d(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static String e(String str) {
        kotlin.jvm.internal.i.e(str, "<this>");
        return d(str, "");
    }
}
