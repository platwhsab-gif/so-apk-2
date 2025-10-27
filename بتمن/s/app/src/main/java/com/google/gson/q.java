package com.google.gson;

import java.math.BigInteger;

/* loaded from: classes.dex */
public final class q extends l {

    /* renamed from: a, reason: collision with root package name */
    private final Object f10753a;

    public q(Boolean bool) {
        this.f10753a = f3.a.b(bool);
    }

    public q(Number number) {
        this.f10753a = f3.a.b(number);
    }

    public q(String str) {
        this.f10753a = f3.a.b(str);
    }

    private static boolean q(q qVar) {
        Object obj = qVar.f10753a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.gson.l
    public String d() {
        return r() ? o().toString() : p() ? ((Boolean) this.f10753a).toString() : (String) this.f10753a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f10753a == null) {
            return qVar.f10753a == null;
        }
        if (q(this) && q(qVar)) {
            return o().longValue() == qVar.o().longValue();
        }
        Object obj2 = this.f10753a;
        if (!(obj2 instanceof Number) || !(qVar.f10753a instanceof Number)) {
            return obj2.equals(qVar.f10753a);
        }
        double dDoubleValue = o().doubleValue();
        double dDoubleValue2 = qVar.o().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f10753a == null) {
            return 31;
        }
        if (q(this)) {
            jDoubleToLongBits = o().longValue();
        } else {
            Object obj = this.f10753a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(o().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public boolean k() {
        return p() ? ((Boolean) this.f10753a).booleanValue() : Boolean.parseBoolean(d());
    }

    public double l() {
        return r() ? o().doubleValue() : Double.parseDouble(d());
    }

    public int m() {
        return r() ? o().intValue() : Integer.parseInt(d());
    }

    public long n() {
        return r() ? o().longValue() : Long.parseLong(d());
    }

    public Number o() {
        Object obj = this.f10753a;
        return obj instanceof String ? new f3.f((String) obj) : (Number) obj;
    }

    public boolean p() {
        return this.f10753a instanceof Boolean;
    }

    public boolean r() {
        return this.f10753a instanceof Number;
    }

    public boolean s() {
        return this.f10753a instanceof String;
    }
}
