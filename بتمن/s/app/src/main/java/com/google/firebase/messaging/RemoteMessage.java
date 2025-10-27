package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Map;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new d3.b();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    Bundle f10570g;

    /* renamed from: h, reason: collision with root package name */
    private Map<String, String> f10571h;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Bundle f10572a;

        /* renamed from: b, reason: collision with root package name */
        private final Map<String, String> f10573b;

        public a(String str) {
            Bundle bundle = new Bundle();
            this.f10572a = bundle;
            this.f10573b = new m.a();
            if (TextUtils.isEmpty(str)) {
                String strValueOf = String.valueOf(str);
                throw new IllegalArgumentException(strValueOf.length() != 0 ? "Invalid to: ".concat(strValueOf) : new String("Invalid to: "));
            }
            bundle.putString("google.to", str);
        }

        public RemoteMessage a() {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : this.f10573b.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            bundle.putAll(this.f10572a);
            this.f10572a.remove("from");
            return new RemoteMessage(bundle);
        }

        public a b(Map<String, String> map) {
            this.f10573b.clear();
            this.f10573b.putAll(map);
            return this;
        }

        public a c(String str) {
            this.f10572a.putString("google.message_id", str);
            return this;
        }
    }

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param Bundle bundle) {
        this.f10570g = bundle;
    }

    public final Map<String, String> r() {
        if (this.f10571h == null) {
            Bundle bundle = this.f10570g;
            m.a aVar = new m.a();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        aVar.put(str, str2);
                    }
                }
            }
            this.f10571h = aVar;
        }
        return this.f10571h;
    }

    public final String t() {
        return this.f10570g.getString("from");
    }

    public final String u() {
        return this.f10570g.getString("google.to");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.d(parcel, 2, this.f10570g, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
