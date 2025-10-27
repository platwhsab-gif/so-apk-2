package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.PriorityQueue;

@zzadh
/* loaded from: classes.dex */
public final class zzgx {
    @VisibleForTesting
    private static long a(long j8, int i8) {
        if (i8 == 0) {
            return 1L;
        }
        if (i8 == 1) {
            return j8;
        }
        return (i8 % 2 == 0 ? a((j8 * j8) % 1073807359, i8 / 2) : j8 * (a((j8 * j8) % 1073807359, i8 / 2) % 1073807359)) % 1073807359;
    }

    @VisibleForTesting
    private static String b(String[] strArr, int i8, int i9) {
        int i10 = i9 + i8;
        if (strArr.length < i10) {
            zzane.a("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i11 = i10 - 1;
            if (i8 >= i11) {
                sb.append(strArr[i11]);
                return sb.toString();
            }
            sb.append(strArr[i8]);
            sb.append(' ');
            i8++;
        }
    }

    @VisibleForTesting
    private static void c(int i8, long j8, String str, int i9, PriorityQueue<zzgy> priorityQueue) {
        zzgy zzgyVar = new zzgy(j8, str, i9);
        if ((priorityQueue.size() != i8 || (priorityQueue.peek().f9102c <= zzgyVar.f9102c && priorityQueue.peek().f9100a <= zzgyVar.f9100a)) && !priorityQueue.contains(zzgyVar)) {
            priorityQueue.add(zzgyVar);
            if (priorityQueue.size() > i8) {
                priorityQueue.poll();
            }
        }
    }

    public static void d(String[] strArr, int i8, int i9, PriorityQueue<zzgy> priorityQueue) {
        if (strArr.length < i9) {
            c(i8, e(strArr, 0, strArr.length), b(strArr, 0, strArr.length), strArr.length, priorityQueue);
            return;
        }
        long jE = e(strArr, 0, i9);
        c(i8, jE, b(strArr, 0, i9), i9, priorityQueue);
        long jA = a(16785407L, i9 - 1);
        for (int i10 = 1; i10 < (strArr.length - i9) + 1; i10++) {
            jE = ((((((jE + 1073807359) - ((((zzgu.b(strArr[i10 - 1]) + 2147483647L) % 1073807359) * jA) % 1073807359)) % 1073807359) * 16785407) % 1073807359) + ((zzgu.b(strArr[(i10 + i9) - 1]) + 2147483647L) % 1073807359)) % 1073807359;
            c(i8, jE, b(strArr, i10, i9), strArr.length, priorityQueue);
        }
    }

    private static long e(String[] strArr, int i8, int i9) {
        long jB = (zzgu.b(strArr[0]) + 2147483647L) % 1073807359;
        for (int i10 = 1; i10 < i9; i10++) {
            jB = (((jB * 16785407) % 1073807359) + ((zzgu.b(strArr[i10]) + 2147483647L) % 1073807359)) % 1073807359;
        }
        return jB;
    }
}
