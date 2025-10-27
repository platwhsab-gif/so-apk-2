package a7;

/* loaded from: classes.dex */
class p extends o {
    public static final String b0(String str, int i8) {
        kotlin.jvm.internal.i.e(str, "<this>");
        if (i8 >= 0) {
            String strSubstring = str.substring(x6.f.c(i8, str.length()));
            kotlin.jvm.internal.i.d(strSubstring, "this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i8 + " is less than zero.").toString());
    }
}
