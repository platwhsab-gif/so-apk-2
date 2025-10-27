package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.NonGmsServiceBrokerClient;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.zaae;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class GoogleApi<O extends Api.ApiOptions> implements HasApiKey<O> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5517a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5518b;

    /* renamed from: c, reason: collision with root package name */
    private final Api<O> f5519c;

    /* renamed from: d, reason: collision with root package name */
    private final O f5520d;

    /* renamed from: e, reason: collision with root package name */
    private final ApiKey<O> f5521e;

    /* renamed from: f, reason: collision with root package name */
    private final Looper f5522f;

    /* renamed from: g, reason: collision with root package name */
    private final int f5523g;

    /* renamed from: h, reason: collision with root package name */
    private final GoogleApiClient f5524h;

    /* renamed from: i, reason: collision with root package name */
    private final StatusExceptionMapper f5525i;

    /* renamed from: j, reason: collision with root package name */
    protected final GoogleApiManager f5526j;

    @KeepForSdk
    public static class Settings {

        /* renamed from: c, reason: collision with root package name */
        @KeepForSdk
        public static final Settings f5527c = new Builder().a();

        /* renamed from: a, reason: collision with root package name */
        public final StatusExceptionMapper f5528a;

        /* renamed from: b, reason: collision with root package name */
        public final Looper f5529b;

        @KeepForSdk
        public static class Builder {

            /* renamed from: a, reason: collision with root package name */
            private StatusExceptionMapper f5530a;

            /* renamed from: b, reason: collision with root package name */
            private Looper f5531b;

            @KeepForSdk
            public Builder() {
            }

            @KeepForSdk
            public Settings a() {
                if (this.f5530a == null) {
                    this.f5530a = new ApiExceptionMapper();
                }
                if (this.f5531b == null) {
                    this.f5531b = Looper.getMainLooper();
                }
                return new Settings(this.f5530a, this.f5531b);
            }
        }

        @KeepForSdk
        private Settings(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper) {
            this.f5528a = statusExceptionMapper;
            this.f5529b = looper;
        }
    }

    private GoogleApi(Context context, Activity activity, Api<O> api, O o8, Settings settings) {
        Preconditions.l(context, "Null context is not permitted.");
        Preconditions.l(api, "Api must not be null.");
        Preconditions.l(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f5517a = context.getApplicationContext();
        String str = null;
        if (PlatformVersion.o()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(context, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f5518b = str;
        this.f5519c = api;
        this.f5520d = o8;
        this.f5522f = settings.f5529b;
        ApiKey<O> apiKeyA = ApiKey.a(api, o8, str);
        this.f5521e = apiKeyA;
        this.f5524h = new zabv(this);
        GoogleApiManager googleApiManagerX = GoogleApiManager.x(this.f5517a);
        this.f5526j = googleApiManagerX;
        this.f5523g = googleApiManagerX.m();
        this.f5525i = settings.f5528a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            zaae.u(activity, googleApiManagerX, apiKeyA);
        }
        googleApiManagerX.b(this);
    }

    @KeepForSdk
    public GoogleApi(Context context, Api<O> api, O o8, Settings settings) {
        this(context, null, api, o8, settings);
    }

    private final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T m(int i8, T t8) {
        t8.l();
        this.f5526j.D(this, i8, t8);
        return t8;
    }

    private final <TResult, A extends Api.AnyClient> Task<TResult> n(int i8, TaskApiCall<A, TResult> taskApiCall) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f5526j.E(this, i8, taskApiCall, taskCompletionSource, this.f5525i);
        return taskCompletionSource.a();
    }

    @KeepForSdk
    protected ClientSettings.Builder c() {
        Account accountE;
        GoogleSignInAccount googleSignInAccountB;
        GoogleSignInAccount googleSignInAccountB2;
        ClientSettings.Builder builder = new ClientSettings.Builder();
        O o8 = this.f5520d;
        if (!(o8 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccountB2 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) o8).b()) == null) {
            O o9 = this.f5520d;
            accountE = o9 instanceof Api.ApiOptions.HasAccountOptions ? ((Api.ApiOptions.HasAccountOptions) o9).e() : null;
        } else {
            accountE = googleSignInAccountB2.e();
        }
        builder.d(accountE);
        O o10 = this.f5520d;
        builder.c((!(o10 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccountB = ((Api.ApiOptions.HasGoogleSignInAccountOptions) o10).b()) == null) ? Collections.emptySet() : googleSignInAccountB.L());
        builder.e(this.f5517a.getClass().getName());
        builder.b(this.f5517a.getPackageName());
        return builder;
    }

    @KeepForSdk
    public <TResult, A extends Api.AnyClient> Task<TResult> d(TaskApiCall<A, TResult> taskApiCall) {
        return n(2, taskApiCall);
    }

    @KeepForSdk
    public <TResult, A extends Api.AnyClient> Task<TResult> e(TaskApiCall<A, TResult> taskApiCall) {
        return n(0, taskApiCall);
    }

    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T f(T t8) {
        m(1, t8);
        return t8;
    }

    public final ApiKey<O> g() {
        return this.f5521e;
    }

    @KeepForSdk
    protected String h() {
        return this.f5518b;
    }

    @KeepForSdk
    public Looper i() {
        return this.f5522f;
    }

    public final int j() {
        return this.f5523g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Api.Client k(Looper looper, zabq<O> zabqVar) {
        Api.Client clientB = ((Api.AbstractClientBuilder) Preconditions.k(this.f5519c.a())).b(this.f5517a, looper, c().a(), this.f5520d, zabqVar, zabqVar);
        String strH = h();
        if (strH != null && (clientB instanceof BaseGmsClient)) {
            ((BaseGmsClient) clientB).U(strH);
        }
        if (strH != null && (clientB instanceof NonGmsServiceBrokerClient)) {
            ((NonGmsServiceBrokerClient) clientB).w(strH);
        }
        return clientB;
    }

    public final zact l(Context context, Handler handler) {
        return new zact(context, handler, c().a());
    }
}
