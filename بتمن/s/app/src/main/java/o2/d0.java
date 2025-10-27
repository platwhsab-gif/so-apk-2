package o2;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class d0 extends b0 {

    /* renamed from: j, reason: collision with root package name */
    public final int f15152j;

    /* renamed from: k, reason: collision with root package name */
    public final String f15153k;

    /* renamed from: l, reason: collision with root package name */
    public final Map<String, List<String>> f15154l;

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f15155m;

    public d0(int i8, String str, IOException iOException, Map<String, List<String>> map, p pVar, byte[] bArr) {
        super("Response code: " + i8, iOException, pVar, 2004, 1);
        this.f15152j = i8;
        this.f15153k = str;
        this.f15154l = map;
        this.f15155m = bArr;
    }
}
