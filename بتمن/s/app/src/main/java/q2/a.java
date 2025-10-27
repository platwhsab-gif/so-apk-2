package q2;

import java.util.ArrayList;
import java.util.List;
import p2.a0;
import p2.w;
import v0.m2;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List<byte[]> f15979a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15980b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15981c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15982d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15983e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15984f;

    private a(List<byte[]> list, int i8, int i9, int i10, float f8, String str) {
        this.f15979a = list;
        this.f15980b = i8;
        this.f15981c = i9;
        this.f15982d = i10;
        this.f15983e = f8;
        this.f15984f = str;
    }

    private static byte[] a(a0 a0Var) {
        int I = a0Var.I();
        int iE = a0Var.e();
        a0Var.P(I);
        return p2.e.d(a0Var.d(), iE, I);
    }

    public static a b(a0 a0Var) throws m2 {
        String strA;
        int i8;
        float f8;
        try {
            a0Var.P(4);
            int iC = (a0Var.C() & 3) + 1;
            if (iC == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iC2 = a0Var.C() & 31;
            for (int i9 = 0; i9 < iC2; i9++) {
                arrayList.add(a(a0Var));
            }
            int iC3 = a0Var.C();
            for (int i10 = 0; i10 < iC3; i10++) {
                arrayList.add(a(a0Var));
            }
            int i11 = -1;
            if (iC2 > 0) {
                w.c cVarL = p2.w.l((byte[]) arrayList.get(0), iC, ((byte[]) arrayList.get(0)).length);
                int i12 = cVarL.f15922f;
                int i13 = cVarL.f15923g;
                float f9 = cVarL.f15924h;
                strA = p2.e.a(cVarL.f15917a, cVarL.f15918b, cVarL.f15919c);
                i11 = i12;
                i8 = i13;
                f8 = f9;
            } else {
                strA = null;
                i8 = -1;
                f8 = 1.0f;
            }
            return new a(arrayList, iC, i11, i8, f8, strA);
        } catch (ArrayIndexOutOfBoundsException e8) {
            throw m2.a("Error parsing AVC config", e8);
        }
    }
}
