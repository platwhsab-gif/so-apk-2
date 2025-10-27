package f3;

import java.math.BigDecimal;

/* loaded from: classes.dex */
public final class f extends Number {

    /* renamed from: g, reason: collision with root package name */
    private final String f11587g;

    public f(String str) {
        this.f11587g = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f11587g);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        String str = this.f11587g;
        String str2 = ((f) obj).f11587g;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f11587g);
    }

    public int hashCode() {
        return this.f11587g.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f11587g);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.f11587g).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(this.f11587g);
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f11587g);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f11587g).longValue();
        }
    }

    public String toString() {
        return this.f11587g;
    }
}
