package k2;

import android.text.TextUtils;
import com.google.common.collect.s;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
final class b {

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f13930d = Pattern.compile("\\s+");

    /* renamed from: e, reason: collision with root package name */
    private static final s<String> f13931e = s.r("auto", "none");

    /* renamed from: f, reason: collision with root package name */
    private static final s<String> f13932f = s.s("dot", "sesame", "circle");

    /* renamed from: g, reason: collision with root package name */
    private static final s<String> f13933g = s.r("filled", "open");

    /* renamed from: h, reason: collision with root package name */
    private static final s<String> f13934h = s.s("after", "before", "outside");

    /* renamed from: a, reason: collision with root package name */
    public final int f13935a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13936b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13937c;

    private b(int i8, int i9, int i10) {
        this.f13935a = i8;
        this.f13936b = i9;
        this.f13937c = i10;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        String strE = s2.b.e(str.trim());
        if (strE.isEmpty()) {
            return null;
        }
        return b(s.m(TextUtils.split(strE, f13930d)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static k2.b b(com.google.common.collect.s<java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.b.b(com.google.common.collect.s):k2.b");
    }
}
