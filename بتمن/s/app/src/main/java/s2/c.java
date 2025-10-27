package s2;

/* loaded from: classes.dex */
public abstract class c implements k<Character> {

    static abstract class a extends c {
        a() {
        }

        @Override // s2.k
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.b(ch);
        }
    }

    private static final class b extends a {

        /* renamed from: g, reason: collision with root package name */
        private final char f16425g;

        b(char c8) {
            this.f16425g = c8;
        }

        @Override // s2.c
        public boolean e(char c8) {
            return c8 == this.f16425g;
        }

        public String toString() {
            String strG = c.g(this.f16425g);
            StringBuilder sb = new StringBuilder(String.valueOf(strG).length() + 18);
            sb.append("CharMatcher.is('");
            sb.append(strG);
            sb.append("')");
            return sb.toString();
        }
    }

    /* renamed from: s2.c$c, reason: collision with other inner class name */
    static abstract class AbstractC0197c extends a {

        /* renamed from: g, reason: collision with root package name */
        private final String f16426g;

        AbstractC0197c(String str) {
            this.f16426g = (String) j.i(str);
        }

        public final String toString() {
            return this.f16426g;
        }
    }

    private static final class d extends AbstractC0197c {

        /* renamed from: h, reason: collision with root package name */
        static final d f16427h = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // s2.c
        public int c(CharSequence charSequence, int i8) {
            j.k(i8, charSequence.length());
            return -1;
        }

        @Override // s2.c
        public boolean e(char c8) {
            return false;
        }
    }

    protected c() {
    }

    public static c d(char c8) {
        return new b(c8);
    }

    public static c f() {
        return d.f16427h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(char c8) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i8 = 0; i8 < 4; i8++) {
            cArr[5 - i8] = "0123456789ABCDEF".charAt(c8 & 15);
            c8 = (char) (c8 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public boolean b(Character ch) {
        return e(ch.charValue());
    }

    public int c(CharSequence charSequence, int i8) {
        int length = charSequence.length();
        j.k(i8, length);
        while (i8 < length) {
            if (e(charSequence.charAt(i8))) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    public abstract boolean e(char c8);
}
