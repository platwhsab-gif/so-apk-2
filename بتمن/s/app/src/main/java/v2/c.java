package v2;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f17890a;

    /* renamed from: b, reason: collision with root package name */
    private final String f17891b;

    /* renamed from: c, reason: collision with root package name */
    private final String f17892c;

    /* renamed from: d, reason: collision with root package name */
    private final String f17893d;

    /* renamed from: e, reason: collision with root package name */
    private final String f17894e;

    /* renamed from: f, reason: collision with root package name */
    private final String f17895f;

    /* renamed from: g, reason: collision with root package name */
    private final String f17896g;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f17897a;

        /* renamed from: b, reason: collision with root package name */
        private String f17898b;

        /* renamed from: c, reason: collision with root package name */
        private String f17899c;

        /* renamed from: d, reason: collision with root package name */
        private String f17900d;

        /* renamed from: e, reason: collision with root package name */
        private String f17901e;

        /* renamed from: f, reason: collision with root package name */
        private String f17902f;

        /* renamed from: g, reason: collision with root package name */
        private String f17903g;

        public final c a() {
            return new c(this.f17898b, this.f17897a, this.f17899c, this.f17900d, this.f17901e, this.f17902f, this.f17903g, (byte) 0);
        }

        public final a b(String str) {
            this.f17897a = Preconditions.h(str, "ApiKey must be set.");
            return this;
        }

        public final a c(String str) {
            this.f17898b = Preconditions.h(str, "ApplicationId must be set.");
            return this;
        }

        public final a d(String str) {
            this.f17901e = str;
            return this;
        }
    }

    private c(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.n(!Strings.a(str), "ApplicationId must be set.");
        this.f17891b = str;
        this.f17890a = str2;
        this.f17892c = str3;
        this.f17893d = str4;
        this.f17894e = str5;
        this.f17895f = str6;
        this.f17896g = str7;
    }

    /* synthetic */ c(String str, String str2, String str3, String str4, String str5, String str6, String str7, byte b8) {
        this(str, str2, str3, str4, str5, str6, str7);
    }

    public static c a(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String strA = stringResourceValueReader.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new c(strA, stringResourceValueReader.a("google_api_key"), stringResourceValueReader.a("firebase_database_url"), stringResourceValueReader.a("ga_trackingId"), stringResourceValueReader.a("gcm_defaultSenderId"), stringResourceValueReader.a("google_storage_bucket"), stringResourceValueReader.a("project_id"));
    }

    public final String b() {
        return this.f17891b;
    }

    public final String c() {
        return this.f17894e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.a(this.f17891b, cVar.f17891b) && Objects.a(this.f17890a, cVar.f17890a) && Objects.a(this.f17892c, cVar.f17892c) && Objects.a(this.f17893d, cVar.f17893d) && Objects.a(this.f17894e, cVar.f17894e) && Objects.a(this.f17895f, cVar.f17895f) && Objects.a(this.f17896g, cVar.f17896g);
    }

    public final int hashCode() {
        return Objects.b(this.f17891b, this.f17890a, this.f17892c, this.f17893d, this.f17894e, this.f17895f, this.f17896g);
    }

    public final String toString() {
        return Objects.c(this).a("applicationId", this.f17891b).a("apiKey", this.f17890a).a("databaseUrl", this.f17892c).a("gcmSenderId", this.f17894e).a("storageBucket", this.f17895f).a("projectId", this.f17896g).toString();
    }
}
