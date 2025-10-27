package n2;

import android.os.SystemClock;
import com.google.common.collect.q;
import java.util.Arrays;
import java.util.List;
import n2.v;
import o2.h0;
import u1.w0;
import u1.y0;
import v0.w3;

/* loaded from: classes.dex */
public final class b0 {
    public static w3 a(v.a aVar, List<? extends w>[] listArr) {
        boolean z8;
        q.a aVar2 = new q.a();
        for (int i8 = 0; i8 < aVar.d(); i8++) {
            y0 y0VarF = aVar.f(i8);
            List<? extends w> list = listArr[i8];
            for (int i9 = 0; i9 < y0VarF.f17032g; i9++) {
                w0 w0VarB = y0VarF.b(i9);
                boolean z9 = aVar.a(i8, i9, false) != 0;
                int i10 = w0VarB.f17020g;
                int[] iArr = new int[i10];
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 < w0VarB.f17020g; i11++) {
                    iArr[i11] = aVar.g(i8, i9, i11);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= list.size()) {
                            z8 = false;
                            break;
                        }
                        w wVar = list.get(i12);
                        if (wVar.a().equals(w0VarB) && wVar.e(i11) != -1) {
                            z8 = true;
                            break;
                        }
                        i12++;
                    }
                    zArr[i11] = z8;
                }
                aVar2.a(new w3.a(w0VarB, z9, iArr, zArr));
            }
        }
        y0 y0VarH = aVar.h();
        for (int i13 = 0; i13 < y0VarH.f17032g; i13++) {
            w0 w0VarB2 = y0VarH.b(i13);
            int[] iArr2 = new int[w0VarB2.f17020g];
            Arrays.fill(iArr2, 0);
            aVar2.a(new w3.a(w0VarB2, false, iArr2, new boolean[w0VarB2.f17020g]));
        }
        return new w3(aVar2.h());
    }

    public static w3 b(v.a aVar, w[] wVarArr) {
        List[] listArr = new List[wVarArr.length];
        for (int i8 = 0; i8 < wVarArr.length; i8++) {
            w wVar = wVarArr[i8];
            listArr[i8] = wVar != null ? com.google.common.collect.q.s(wVar) : com.google.common.collect.q.r();
        }
        return a(aVar, listArr);
    }

    public static h0.a c(t tVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = tVar.length();
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (tVar.j(i9, jElapsedRealtime)) {
                i8++;
            }
        }
        return new h0.a(1, 0, length, i8);
    }
}
