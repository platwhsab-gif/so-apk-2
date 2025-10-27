package z1;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import k1.h0;
import p2.i0;
import p2.v;
import v0.r1;
import w0.u1;

/* loaded from: classes.dex */
public final class d implements h {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f19227d = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: b, reason: collision with root package name */
    private final int f19228b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f19229c;

    public d() {
        this(0, true);
    }

    public d(int i8, boolean z8) {
        this.f19228b = i8;
        this.f19229c = z8;
    }

    private static void b(int i8, List<Integer> list) {
        if (u2.d.g(f19227d, i8) == -1 || list.contains(Integer.valueOf(i8))) {
            return;
        }
        list.add(Integer.valueOf(i8));
    }

    @SuppressLint({"SwitchIntDef"})
    private a1.l d(int i8, r1 r1Var, List<r1> list, i0 i0Var) {
        if (i8 == 0) {
            return new k1.b();
        }
        if (i8 == 1) {
            return new k1.e();
        }
        if (i8 == 2) {
            return new k1.h();
        }
        if (i8 == 7) {
            return new h1.f(0, 0L);
        }
        if (i8 == 8) {
            return e(i0Var, r1Var, list);
        }
        if (i8 == 11) {
            return f(this.f19228b, this.f19229c, r1Var, list, i0Var);
        }
        if (i8 != 13) {
            return null;
        }
        return new s(r1Var.f17529i, i0Var);
    }

    private static i1.g e(i0 i0Var, r1 r1Var, List<r1> list) {
        int i8 = g(r1Var) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new i1.g(i8, i0Var, null, list);
    }

    private static h0 f(int i8, boolean z8, r1 r1Var, List<r1> list, i0 i0Var) {
        int i9 = i8 | 16;
        if (list != null) {
            i9 |= 32;
        } else {
            list = z8 ? Collections.singletonList(new r1.b().e0("application/cea-608").E()) : Collections.emptyList();
        }
        String str = r1Var.f17535o;
        if (!TextUtils.isEmpty(str)) {
            if (!v.b(str, "audio/mp4a-latm")) {
                i9 |= 2;
            }
            if (!v.b(str, "video/avc")) {
                i9 |= 4;
            }
        }
        return new h0(2, i0Var, new k1.j(i9, list));
    }

    private static boolean g(r1 r1Var) {
        Metadata metadata = r1Var.f17536p;
        if (metadata == null) {
            return false;
        }
        for (int i8 = 0; i8 < metadata.d(); i8++) {
            if (metadata.c(i8) instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) r2).f4815i.isEmpty();
            }
        }
        return false;
    }

    private static boolean h(a1.l lVar, a1.m mVar) throws IOException {
        try {
            boolean zH = lVar.h(mVar);
            mVar.k();
            return zH;
        } catch (EOFException unused) {
            mVar.k();
            return false;
        } catch (Throwable th) {
            mVar.k();
            throw th;
        }
    }

    @Override // z1.h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public b a(Uri uri, r1 r1Var, List<r1> list, i0 i0Var, Map<String, List<String>> map, a1.m mVar, u1 u1Var) throws IOException {
        int iA = p2.k.a(r1Var.f17538r);
        int iB = p2.k.b(map);
        int iC = p2.k.c(uri);
        int[] iArr = f19227d;
        ArrayList arrayList = new ArrayList(iArr.length);
        b(iA, arrayList);
        b(iB, arrayList);
        b(iC, arrayList);
        for (int i8 : iArr) {
            b(i8, arrayList);
        }
        a1.l lVar = null;
        mVar.k();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            int iIntValue = ((Integer) arrayList.get(i9)).intValue();
            a1.l lVar2 = (a1.l) p2.a.e(d(iIntValue, r1Var, list, i0Var));
            if (h(lVar2, mVar)) {
                return new b(lVar2, r1Var, i0Var);
            }
            if (lVar == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                lVar = lVar2;
            }
        }
        return new b((a1.l) p2.a.e(lVar), r1Var, i0Var);
    }
}
