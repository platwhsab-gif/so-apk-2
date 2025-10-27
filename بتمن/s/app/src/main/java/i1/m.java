package i1;

import a1.a0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import v0.m2;

/* loaded from: classes.dex */
final class m {

    /* renamed from: d, reason: collision with root package name */
    private static final s2.m f12175d = s2.m.d(':');

    /* renamed from: e, reason: collision with root package name */
    private static final s2.m f12176e = s2.m.d('*');

    /* renamed from: a, reason: collision with root package name */
    private final List<a> f12177a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private int f12178b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f12179c;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f12180a;

        /* renamed from: b, reason: collision with root package name */
        public final long f12181b;

        /* renamed from: c, reason: collision with root package name */
        public final int f12182c;

        public a(int i8, long j8, int i9) {
            this.f12180a = i8;
            this.f12181b = j8;
            this.f12182c = i9;
        }
    }

    private void a(a1.m mVar, a0 a0Var) throws IOException {
        p2.a0 a0Var2 = new p2.a0(8);
        mVar.readFully(a0Var2.d(), 0, 8);
        this.f12179c = a0Var2.p() + 8;
        if (a0Var2.m() != 1397048916) {
            a0Var.f96a = 0L;
        } else {
            a0Var.f96a = mVar.getPosition() - (this.f12179c - 12);
            this.f12178b = 2;
        }
    }

    private static int b(String str) throws m2 {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw m2.a("Invalid SEF name", null);
        }
    }

    private void d(a1.m mVar, a0 a0Var) throws IOException {
        long j8;
        long jA = mVar.a();
        int i8 = (this.f12179c - 12) - 8;
        p2.a0 a0Var2 = new p2.a0(i8);
        mVar.readFully(a0Var2.d(), 0, i8);
        for (int i9 = 0; i9 < i8 / 12; i9++) {
            a0Var2.P(2);
            short sR = a0Var2.r();
            if (sR == 2192 || sR == 2816 || sR == 2817 || sR == 2819 || sR == 2820) {
                this.f12177a.add(new a(sR, (jA - this.f12179c) - a0Var2.p(), a0Var2.p()));
            } else {
                a0Var2.P(8);
            }
        }
        if (this.f12177a.isEmpty()) {
            j8 = 0;
        } else {
            this.f12178b = 3;
            j8 = this.f12177a.get(0).f12181b;
        }
        a0Var.f96a = j8;
    }

    private void e(a1.m mVar, List<Metadata.Entry> list) throws IOException {
        long position = mVar.getPosition();
        int iA = (int) ((mVar.a() - mVar.getPosition()) - this.f12179c);
        p2.a0 a0Var = new p2.a0(iA);
        mVar.readFully(a0Var.d(), 0, iA);
        for (int i8 = 0; i8 < this.f12177a.size(); i8++) {
            a aVar = this.f12177a.get(i8);
            a0Var.O((int) (aVar.f12181b - position));
            a0Var.P(4);
            int iP = a0Var.p();
            int iB = b(a0Var.z(iP));
            int i9 = aVar.f12182c - (iP + 8);
            if (iB == 2192) {
                list.add(f(a0Var, i9));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static SlowMotionData f(p2.a0 a0Var, int i8) throws m2 {
        ArrayList arrayList = new ArrayList();
        List<String> listF = f12176e.f(a0Var.z(i8));
        for (int i9 = 0; i9 < listF.size(); i9++) {
            List<String> listF2 = f12175d.f(listF.get(i9));
            if (listF2.size() != 3) {
                throw m2.a(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong(listF2.get(0)), Long.parseLong(listF2.get(1)), 1 << (Integer.parseInt(listF2.get(2)) - 1)));
            } catch (NumberFormatException e8) {
                throw m2.a(null, e8);
            }
        }
        return new SlowMotionData(arrayList);
    }

    public int c(a1.m mVar, a0 a0Var, List<Metadata.Entry> list) throws IOException {
        int i8 = this.f12178b;
        long j8 = 0;
        if (i8 == 0) {
            long jA = mVar.a();
            if (jA != -1 && jA >= 8) {
                j8 = jA - 8;
            }
            a0Var.f96a = j8;
            this.f12178b = 1;
        } else if (i8 == 1) {
            a(mVar, a0Var);
        } else if (i8 == 2) {
            d(mVar, a0Var);
        } else {
            if (i8 != 3) {
                throw new IllegalStateException();
            }
            e(mVar, list);
            a0Var.f96a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f12177a.clear();
        this.f12178b = 0;
    }
}
