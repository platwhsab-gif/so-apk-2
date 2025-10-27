package q2;

import p2.a0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f15992a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15993b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15994c;

    private d(int i8, int i9, String str) {
        this.f15992a = i8;
        this.f15993b = i9;
        this.f15994c = str;
    }

    public static d a(a0 a0Var) {
        String str;
        a0Var.P(2);
        int iC = a0Var.C();
        int i8 = iC >> 1;
        int iC2 = ((a0Var.C() >> 3) & 31) | ((iC & 1) << 5);
        if (i8 == 4 || i8 == 5 || i8 == 7) {
            str = "dvhe";
        } else if (i8 == 8) {
            str = "hev1";
        } else {
            if (i8 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i8);
        sb.append(iC2 >= 10 ? "." : ".0");
        sb.append(iC2);
        return new d(i8, iC2, sb.toString());
    }
}
