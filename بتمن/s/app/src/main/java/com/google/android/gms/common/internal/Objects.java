package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public final class Objects {

    @KeepForSdk
    public static final class ToStringHelper {

        /* renamed from: a, reason: collision with root package name */
        private final List<String> f6026a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f6027b;

        /* synthetic */ ToStringHelper(Object obj, zzah zzahVar) {
            Preconditions.k(obj);
            this.f6027b = obj;
            this.f6026a = new ArrayList();
        }

        @KeepForSdk
        public ToStringHelper a(String str, Object obj) {
            List<String> list = this.f6026a;
            Preconditions.k(str);
            String strValueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(str.length() + 1 + strValueOf.length());
            sb.append(str);
            sb.append("=");
            sb.append(strValueOf);
            list.add(sb.toString());
            return this;
        }

        @KeepForSdk
        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f6027b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f6026a.size();
            for (int i8 = 0; i8 < size; i8++) {
                sb.append(this.f6026a.get(i8));
                if (i8 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    private Objects() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    @KeepForSdk
    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @KeepForSdk
    public static ToStringHelper c(Object obj) {
        return new ToStringHelper(obj, null);
    }
}
