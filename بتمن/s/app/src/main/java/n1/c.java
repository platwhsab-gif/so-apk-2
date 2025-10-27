package n1;

import v0.r1;

/* loaded from: classes.dex */
public interface c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f14835a = new a();

    class a implements c {
        a() {
        }

        @Override // n1.c
        public boolean a(r1 r1Var) {
            String str = r1Var.f17538r;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // n1.c
        public b b(r1 r1Var) {
            String str = r1Var.f17538r;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new o1.a();
                    case "application/x-icy":
                        return new q1.a();
                    case "application/id3":
                        return new r1.b();
                    case "application/x-emsg":
                        return new p1.a();
                    case "application/x-scte35":
                        return new com.google.android.exoplayer2.metadata.scte35.a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(r1 r1Var);

    b b(r1 r1Var);
}
