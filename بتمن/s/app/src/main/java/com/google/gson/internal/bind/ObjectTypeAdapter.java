package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.v;
import com.google.gson.w;
import f3.g;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ObjectTypeAdapter extends v<Object> {

    /* renamed from: b, reason: collision with root package name */
    public static final w f10657b = new w() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
        @Override // com.google.gson.w
        public <T> v<T> c(f fVar, i3.a<T> aVar) {
            if (aVar.c() == Object.class) {
                return new ObjectTypeAdapter(fVar);
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final f f10658a;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10659a;

        static {
            int[] iArr = new int[j3.b.values().length];
            f10659a = iArr;
            try {
                iArr[j3.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10659a[j3.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10659a[j3.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10659a[j3.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10659a[j3.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10659a[j3.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    ObjectTypeAdapter(f fVar) {
        this.f10658a = fVar;
    }

    @Override // com.google.gson.v
    public Object b(j3.a aVar) throws IOException {
        switch (a.f10659a[aVar.a0().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.u()) {
                    arrayList.add(b(aVar));
                }
                aVar.l();
                return arrayList;
            case 2:
                g gVar = new g();
                aVar.b();
                while (aVar.u()) {
                    gVar.put(aVar.U(), b(aVar));
                }
                aVar.o();
                return gVar;
            case 3:
                return aVar.Y();
            case 4:
                return Double.valueOf(aVar.L());
            case 5:
                return Boolean.valueOf(aVar.K());
            case 6:
                aVar.W();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.v
    public void d(j3.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.F();
            return;
        }
        v vVarL = this.f10658a.l(obj.getClass());
        if (!(vVarL instanceof ObjectTypeAdapter)) {
            vVarL.d(cVar, obj);
        } else {
            cVar.f();
            cVar.o();
        }
    }
}
