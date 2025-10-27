package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.zada;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import m.a;

@KeepForSdk
@Deprecated
/* loaded from: classes.dex */
public abstract class GoogleApiClient {

    /* renamed from: a, reason: collision with root package name */
    private static final Set<GoogleApiClient> f5533a = Collections.newSetFromMap(new WeakHashMap());

    @KeepForSdk
    @Deprecated
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private Account f5534a;

        /* renamed from: d, reason: collision with root package name */
        private int f5537d;

        /* renamed from: e, reason: collision with root package name */
        private View f5538e;

        /* renamed from: f, reason: collision with root package name */
        private String f5539f;

        /* renamed from: g, reason: collision with root package name */
        private String f5540g;

        /* renamed from: i, reason: collision with root package name */
        private final Context f5542i;

        /* renamed from: l, reason: collision with root package name */
        private Looper f5545l;

        /* renamed from: b, reason: collision with root package name */
        private final Set<Scope> f5535b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        private final Set<Scope> f5536c = new HashSet();

        /* renamed from: h, reason: collision with root package name */
        private final Map<Api<?>, zab> f5541h = new a();

        /* renamed from: j, reason: collision with root package name */
        private final Map<Api<?>, Api.ApiOptions> f5543j = new a();

        /* renamed from: k, reason: collision with root package name */
        private int f5544k = -1;

        /* renamed from: m, reason: collision with root package name */
        private GoogleApiAvailability f5546m = GoogleApiAvailability.p();

        /* renamed from: n, reason: collision with root package name */
        private Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> f5547n = com.google.android.gms.signin.zad.f10304c;

        /* renamed from: o, reason: collision with root package name */
        private final ArrayList<ConnectionCallbacks> f5548o = new ArrayList<>();

        /* renamed from: p, reason: collision with root package name */
        private final ArrayList<OnConnectionFailedListener> f5549p = new ArrayList<>();

        @KeepForSdk
        public Builder(Context context) {
            this.f5542i = context;
            this.f5545l = context.getMainLooper();
            this.f5539f = context.getPackageName();
            this.f5540g = context.getClass().getName();
        }

        @VisibleForTesting
        public final ClientSettings a() {
            SignInOptions signInOptions = SignInOptions.f10282p;
            Map<Api<?>, Api.ApiOptions> map = this.f5543j;
            Api<SignInOptions> api = com.google.android.gms.signin.zad.f10308g;
            if (map.containsKey(api)) {
                signInOptions = (SignInOptions) this.f5543j.get(api);
            }
            return new ClientSettings(this.f5534a, this.f5535b, this.f5541h, this.f5537d, this.f5538e, this.f5539f, this.f5540g, signInOptions, false);
        }
    }

    @Deprecated
    public interface ConnectionCallbacks extends com.google.android.gms.common.api.internal.ConnectionCallbacks {
    }

    @Deprecated
    public interface OnConnectionFailedListener extends com.google.android.gms.common.api.internal.OnConnectionFailedListener {
    }

    public abstract void d();

    public abstract void e();

    public abstract void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T g(T t8) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public Looper h() {
        throw new UnsupportedOperationException();
    }

    public abstract void i(OnConnectionFailedListener onConnectionFailedListener);

    public void j(zada zadaVar) {
        throw new UnsupportedOperationException();
    }
}
