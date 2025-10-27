package androidx.appcompat.app;

/* loaded from: classes.dex */
class j {

    /* renamed from: d, reason: collision with root package name */
    private static j f854d;

    /* renamed from: a, reason: collision with root package name */
    public long f855a;

    /* renamed from: b, reason: collision with root package name */
    public long f856b;

    /* renamed from: c, reason: collision with root package name */
    public int f857c;

    j() {
    }

    static j b() {
        if (f854d == null) {
            f854d = new j();
        }
        return f854d;
    }

    public void a(long j8, double d8, double d9) {
        float f8 = (j8 - 946728000000L) / 8.64E7f;
        double d10 = (0.01720197f * f8) + 6.24006f;
        double dSin = Math.sin(d10) * 0.03341960161924362d;
        Double.isNaN(d10);
        double dSin2 = dSin + d10 + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        Double.isNaN(f8 - 9.0E-4f);
        double dRound = Math.round(r11 - r9) + 9.0E-4f;
        Double.isNaN(dRound);
        double dSin3 = dRound + ((-d9) / 360.0d) + (Math.sin(d10) * 0.0053d) + (Math.sin(2.0d * dSin2) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin2) * Math.sin(0.4092797040939331d));
        double d11 = 0.01745329238474369d * d8;
        double dSin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(d11) * Math.sin(dAsin))) / (Math.cos(d11) * Math.cos(dAsin));
        if (dSin4 >= 1.0d) {
            this.f857c = 1;
        } else {
            if (dSin4 > -1.0d) {
                double dAcos = (float) (Math.acos(dSin4) / 6.283185307179586d);
                Double.isNaN(dAcos);
                this.f855a = Math.round((dSin3 + dAcos) * 8.64E7d) + 946728000000L;
                Double.isNaN(dAcos);
                long jRound = Math.round((dSin3 - dAcos) * 8.64E7d) + 946728000000L;
                this.f856b = jRound;
                if (jRound >= j8 || this.f855a <= j8) {
                    this.f857c = 1;
                    return;
                } else {
                    this.f857c = 0;
                    return;
                }
            }
            this.f857c = 0;
        }
        this.f855a = -1L;
        this.f856b = -1L;
    }
}
