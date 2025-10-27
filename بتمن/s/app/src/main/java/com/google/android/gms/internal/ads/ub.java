package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
final class ub {

    /* renamed from: c, reason: collision with root package name */
    private static final ub f7208c = new ub();

    /* renamed from: a, reason: collision with root package name */
    private final bc f7209a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, ac<?>> f7210b = new ConcurrentHashMap();

    private ub() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        bc bcVarD = null;
        for (int i8 = 0; i8 <= 0; i8++) {
            bcVarD = d(strArr[0]);
            if (bcVarD != null) {
                break;
            }
        }
        this.f7209a = bcVarD == null ? new fb() : bcVarD;
    }

    public static ub b() {
        return f7208c;
    }

    private static bc d(String str) {
        try {
            return (bc) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final <T> ac<T> a(T t8) {
        return c(t8.getClass());
    }

    public final <T> ac<T> c(Class<T> cls) {
        zzbbq.e(cls, "messageType");
        ac<T> acVar = (ac) this.f7210b.get(cls);
        if (acVar != null) {
            return acVar;
        }
        ac<T> acVarA = this.f7209a.a(cls);
        zzbbq.e(cls, "messageType");
        zzbbq.e(acVarA, "schema");
        ac<T> acVar2 = (ac) this.f7210b.putIfAbsent(cls, acVarA);
        return acVar2 != null ? acVar2 : acVarA;
    }
}
