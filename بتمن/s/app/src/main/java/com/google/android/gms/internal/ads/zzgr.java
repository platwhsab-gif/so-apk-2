package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

@zzadh
/* loaded from: classes.dex */
public final class zzgr {

    /* renamed from: b, reason: collision with root package name */
    private final int f9096b;

    /* renamed from: d, reason: collision with root package name */
    private final zzgq f9098d = new zzgv();

    /* renamed from: a, reason: collision with root package name */
    private final int f9095a = 6;

    /* renamed from: c, reason: collision with root package name */
    private final int f9097c = 0;

    public zzgr(int i8) {
        this.f9096b = i8;
    }

    @VisibleForTesting
    private final String b(String str) {
        String[] strArrSplit = str.split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        zf zfVar = new zf();
        PriorityQueue priorityQueue = new PriorityQueue(this.f9096b, new yf(this));
        for (String str2 : strArrSplit) {
            String[] strArrA = zzgu.a(str2, false);
            if (strArrA.length != 0) {
                zzgx.d(strArrA, this.f9096b, this.f9095a, priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                zfVar.a(this.f9098d.b(((zzgy) it.next()).f9101b));
            } catch (IOException e8) {
                zzane.d("Error while writing hash to byteStream", e8);
            }
        }
        return zfVar.toString();
    }

    public final String a(ArrayList<String> arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            String str = arrayList.get(i8);
            i8++;
            sb.append(str.toLowerCase(Locale.US));
            sb.append('\n');
        }
        return b(sb.toString());
    }
}
