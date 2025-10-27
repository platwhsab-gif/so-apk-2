package y1;

import java.util.Locale;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f19113a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f19114b;

    /* renamed from: c, reason: collision with root package name */
    private final String[] f19115c;

    /* renamed from: d, reason: collision with root package name */
    private final int f19116d;

    private n(String[] strArr, int[] iArr, String[] strArr2, int i8) {
        this.f19113a = strArr;
        this.f19114b = iArr;
        this.f19115c = strArr2;
        this.f19116d = i8;
    }

    public static n b(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new n(strArr, iArr, strArr2, c(str, strArr, iArr, strArr2));
    }

    private static int c(String str, String[] strArr, int[] iArr, String[] strArr2) {
        String strSubstring;
        strArr[0] = "";
        int length = 0;
        int i8 = 0;
        while (length < str.length()) {
            int iIndexOf = str.indexOf("$", length);
            if (iIndexOf == -1) {
                strArr[i8] = strArr[i8] + str.substring(length);
                length = str.length();
            } else if (iIndexOf != length) {
                strArr[i8] = strArr[i8] + str.substring(length, iIndexOf);
                length = iIndexOf;
            } else if (str.startsWith("$$", length)) {
                strArr[i8] = strArr[i8] + "$";
                length += 2;
            } else {
                int i9 = length + 1;
                int iIndexOf2 = str.indexOf("$", i9);
                String strSubstring2 = str.substring(i9, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    iArr[i8] = 1;
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring + "d";
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    strSubstring2.hashCode();
                    switch (strSubstring2) {
                        case "Number":
                            iArr[i8] = 2;
                            break;
                        case "Time":
                            iArr[i8] = 4;
                            break;
                        case "Bandwidth":
                            iArr[i8] = 3;
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: " + str);
                    }
                    strArr2[i8] = strSubstring;
                }
                i8++;
                strArr[i8] = "";
                length = iIndexOf2 + 1;
            }
        }
        return i8;
    }

    public String a(String str, long j8, int i8, long j9) {
        String str2;
        StringBuilder sb = new StringBuilder();
        int i9 = 0;
        while (true) {
            int i10 = this.f19116d;
            if (i9 >= i10) {
                sb.append(this.f19113a[i10]);
                return sb.toString();
            }
            sb.append(this.f19113a[i9]);
            int[] iArr = this.f19114b;
            if (iArr[i9] == 1) {
                sb.append(str);
            } else {
                if (iArr[i9] == 2) {
                    str2 = String.format(Locale.US, this.f19115c[i9], Long.valueOf(j8));
                } else if (iArr[i9] == 3) {
                    str2 = String.format(Locale.US, this.f19115c[i9], Integer.valueOf(i8));
                } else if (iArr[i9] == 4) {
                    str2 = String.format(Locale.US, this.f19115c[i9], Long.valueOf(j9));
                }
                sb.append(str2);
            }
            i9++;
        }
    }
}
