package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public abstract class FastJsonResponse {

    @VisibleForTesting
    @SafeParcelable.Class
    @ShowFirstParty
    @KeepForSdk
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final zaj CREATOR = new zaj();

        /* renamed from: g, reason: collision with root package name */
        @SafeParcelable.VersionField
        private final int f6170g;

        /* renamed from: h, reason: collision with root package name */
        @SafeParcelable.Field
        protected final int f6171h;

        /* renamed from: i, reason: collision with root package name */
        @SafeParcelable.Field
        protected final boolean f6172i;

        /* renamed from: j, reason: collision with root package name */
        @SafeParcelable.Field
        protected final int f6173j;

        /* renamed from: k, reason: collision with root package name */
        @SafeParcelable.Field
        protected final boolean f6174k;

        /* renamed from: l, reason: collision with root package name */
        @SafeParcelable.Field
        protected final String f6175l;

        /* renamed from: m, reason: collision with root package name */
        @SafeParcelable.Field
        protected final int f6176m;

        /* renamed from: n, reason: collision with root package name */
        protected final Class<? extends FastJsonResponse> f6177n;

        /* renamed from: o, reason: collision with root package name */
        @SafeParcelable.Field
        protected final String f6178o;

        /* renamed from: p, reason: collision with root package name */
        private zan f6179p;

        /* renamed from: q, reason: collision with root package name */
        @SafeParcelable.Field
        private FieldConverter<I, O> f6180q;

        @SafeParcelable.Constructor
        Field(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param boolean z8, @SafeParcelable.Param int i10, @SafeParcelable.Param boolean z9, @SafeParcelable.Param String str, @SafeParcelable.Param int i11, @SafeParcelable.Param String str2, @SafeParcelable.Param zaa zaaVar) {
            this.f6170g = i8;
            this.f6171h = i9;
            this.f6172i = z8;
            this.f6173j = i10;
            this.f6174k = z9;
            this.f6175l = str;
            this.f6176m = i11;
            if (str2 == null) {
                this.f6177n = null;
                this.f6178o = null;
            } else {
                this.f6177n = SafeParcelResponse.class;
                this.f6178o = str2;
            }
            if (zaaVar == null) {
                this.f6180q = null;
            } else {
                this.f6180q = (FieldConverter<I, O>) zaaVar.t();
            }
        }

        final String C() {
            String str = this.f6178o;
            if (str == null) {
                return null;
            }
            return str;
        }

        public final Map<String, Field<?, ?>> F() {
            Preconditions.k(this.f6178o);
            Preconditions.k(this.f6179p);
            return (Map) Preconditions.k(this.f6179p.t(this.f6178o));
        }

        public final void K(zan zanVar) {
            this.f6179p = zanVar;
        }

        public final boolean L() {
            return this.f6180q != null;
        }

        @KeepForSdk
        public int r() {
            return this.f6176m;
        }

        final zaa t() {
            FieldConverter<I, O> fieldConverter = this.f6180q;
            if (fieldConverter == null) {
                return null;
            }
            return zaa.r(fieldConverter);
        }

        public final String toString() {
            Objects.ToStringHelper toStringHelperA = Objects.c(this).a("versionCode", Integer.valueOf(this.f6170g)).a("typeIn", Integer.valueOf(this.f6171h)).a("typeInArray", Boolean.valueOf(this.f6172i)).a("typeOut", Integer.valueOf(this.f6173j)).a("typeOutArray", Boolean.valueOf(this.f6174k)).a("outputFieldName", this.f6175l).a("safeParcelFieldId", Integer.valueOf(this.f6176m)).a("concreteTypeName", C());
            Class<? extends FastJsonResponse> cls = this.f6177n;
            if (cls != null) {
                toStringHelperA.a("concreteType.class", cls.getCanonicalName());
            }
            FieldConverter<I, O> fieldConverter = this.f6180q;
            if (fieldConverter != null) {
                toStringHelperA.a("converterName", fieldConverter.getClass().getCanonicalName());
            }
            return toStringHelperA.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i8) {
            int iA = SafeParcelWriter.a(parcel);
            SafeParcelWriter.i(parcel, 1, this.f6170g);
            SafeParcelWriter.i(parcel, 2, this.f6171h);
            SafeParcelWriter.c(parcel, 3, this.f6172i);
            SafeParcelWriter.i(parcel, 4, this.f6173j);
            SafeParcelWriter.c(parcel, 5, this.f6174k);
            SafeParcelWriter.p(parcel, 6, this.f6175l, false);
            SafeParcelWriter.i(parcel, 7, r());
            SafeParcelWriter.p(parcel, 8, C(), false);
            SafeParcelWriter.n(parcel, 9, t(), i8, false);
            SafeParcelWriter.b(parcel, iA);
        }

        public final I y(O o8) {
            Preconditions.k(this.f6180q);
            return this.f6180q.a(o8);
        }
    }

    @ShowFirstParty
    public interface FieldConverter<I, O> {
        I a(O o8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static final <O, I> I g(Field<I, O> field, Object obj) {
        return ((Field) field).f6180q != null ? field.y(obj) : obj;
    }

    private static final void i(StringBuilder sb, Field field, Object obj) {
        String string;
        int i8 = field.f6171h;
        if (i8 == 11) {
            Class<? extends FastJsonResponse> cls = field.f6177n;
            Preconditions.k(cls);
            string = cls.cast(obj).toString();
        } else if (i8 != 7) {
            sb.append(obj);
            return;
        } else {
            string = "\"";
            sb.append("\"");
            sb.append(JsonUtils.a((String) obj));
        }
        sb.append(string);
    }

    @KeepForSdk
    public abstract Map<String, Field<?, ?>> a();

    @KeepForSdk
    protected Object b(Field field) {
        String str = field.f6175l;
        if (field.f6177n == null) {
            return c(str);
        }
        Preconditions.o(c(str) == null, "Concrete field shouldn't be value object: %s", field.f6175l);
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 4);
            sb.append("get");
            sb.append(upperCase);
            sb.append(strSubstring);
            return getClass().getMethod(sb.toString(), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e8) {
            throw new RuntimeException(e8);
        }
    }

    @KeepForSdk
    protected abstract Object c(String str);

    @KeepForSdk
    protected boolean d(Field field) {
        if (field.f6173j != 11) {
            return e(field.f6175l);
        }
        if (field.f6174k) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    @KeepForSdk
    protected abstract boolean e(String str);

    @KeepForSdk
    public String toString() {
        String str;
        String strA;
        Map<String, Field<?, ?>> mapA = a();
        StringBuilder sb = new StringBuilder(100);
        for (String str2 : mapA.keySet()) {
            Field<?, ?> field = mapA.get(str2);
            if (d(field)) {
                Object objG = g(field, b(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str2);
                sb.append("\":");
                if (objG != null) {
                    switch (field.f6173j) {
                        case 8:
                            sb.append("\"");
                            strA = Base64Utils.a((byte[]) objG);
                            sb.append(strA);
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            strA = Base64Utils.b((byte[]) objG);
                            sb.append(strA);
                            sb.append("\"");
                            break;
                        case 10:
                            MapUtils.a(sb, (HashMap) objG);
                            break;
                        default:
                            if (field.f6172i) {
                                ArrayList arrayList = (ArrayList) objG;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i8 = 0; i8 < size; i8++) {
                                    if (i8 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i8);
                                    if (obj != null) {
                                        i(sb, field, obj);
                                    }
                                }
                                str = "]";
                                break;
                            } else {
                                i(sb, field, objG);
                                break;
                            }
                    }
                } else {
                    str = "null";
                }
                sb.append(str);
            }
        }
        sb.append(sb.length() > 0 ? "}" : "{}");
        return sb.toString();
    }
}
