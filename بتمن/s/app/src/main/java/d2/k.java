package d2;

import v0.r1;

/* loaded from: classes.dex */
public interface k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f11178a = new a();

    class a implements k {
        a() {
        }

        @Override // d2.k
        public boolean a(r1 r1Var) {
            String str = r1Var.f17538r;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        @Override // d2.k
        public i b(r1 r1Var) {
            String str = r1Var.f17538r;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new f2.a(r1Var.f17540t);
                    case "application/pgs":
                        return new g2.a();
                    case "application/x-mp4-vtt":
                        return new m2.a();
                    case "text/vtt":
                        return new m2.h();
                    case "application/x-quicktime-tx3g":
                        return new l2.a(r1Var.f17540t);
                    case "text/x-ssa":
                        return new i2.a(r1Var.f17540t);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new e2.a(str, r1Var.J, 16000L);
                    case "text/x-exoplayer-cues":
                        return new f();
                    case "application/cea-708":
                        return new e2.d(r1Var.J, r1Var.f17540t);
                    case "application/x-subrip":
                        return new j2.a();
                    case "application/ttml+xml":
                        return new k2.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(r1 r1Var);

    i b(r1 r1Var);
}
