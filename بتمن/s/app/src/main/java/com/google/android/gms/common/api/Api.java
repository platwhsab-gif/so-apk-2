package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* loaded from: classes.dex */
public final class Api<O extends ApiOptions> {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractClientBuilder<?, O> f5506a;

    /* renamed from: b, reason: collision with root package name */
    private final ClientKey<?> f5507b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5508c;

    @VisibleForTesting
    @KeepForSdk
    public static abstract class AbstractClientBuilder<T extends Client, O> extends BaseClientBuilder<T, O> {
        @KeepForSdk
        @Deprecated
        public T b(Context context, Looper looper, ClientSettings clientSettings, O o8, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return (T) c(context, looper, clientSettings, o8, connectionCallbacks, onConnectionFailedListener);
        }

        @KeepForSdk
        public T c(Context context, Looper looper, ClientSettings clientSettings, O o8, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    @KeepForSdk
    public interface AnyClient {
    }

    @KeepForSdk
    public static class AnyClientKey<C extends AnyClient> {
    }

    public interface ApiOptions {

        /* renamed from: d, reason: collision with root package name */
        public static final NoOptions f5509d = new NoOptions(null);

        public interface HasAccountOptions extends HasOptions, NotRequiredOptions {
            Account e();
        }

        public interface HasGoogleSignInAccountOptions extends HasOptions {
            GoogleSignInAccount b();
        }

        public interface HasOptions extends ApiOptions {
        }

        public static final class NoOptions implements NotRequiredOptions {
            private NoOptions() {
            }

            /* synthetic */ NoOptions(zaa zaaVar) {
            }
        }

        public interface NotRequiredOptions extends ApiOptions {
        }

        public interface Optional extends HasOptions, NotRequiredOptions {
        }
    }

    @VisibleForTesting
    @KeepForSdk
    public static abstract class BaseClientBuilder<T extends AnyClient, O> {
        @KeepForSdk
        public int a() {
            return Integer.MAX_VALUE;
        }
    }

    @KeepForSdk
    public interface Client extends AnyClient {
        @KeepForSdk
        boolean a();

        @KeepForSdk
        boolean b();

        @KeepForSdk
        Set<Scope> c();

        @KeepForSdk
        void d(IAccountAccessor iAccountAccessor, Set<Scope> set);

        @KeepForSdk
        void e();

        @KeepForSdk
        void f(String str);

        @KeepForSdk
        boolean g();

        @KeepForSdk
        String h();

        @KeepForSdk
        void i(BaseGmsClient.ConnectionProgressReportCallbacks connectionProgressReportCallbacks);

        @KeepForSdk
        void j(BaseGmsClient.SignOutCallbacks signOutCallbacks);

        @KeepForSdk
        void k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        @KeepForSdk
        boolean l();

        @KeepForSdk
        int n();

        @KeepForSdk
        Feature[] o();

        @KeepForSdk
        String r();

        @KeepForSdk
        Intent s();

        @KeepForSdk
        boolean t();
    }

    @VisibleForTesting
    @KeepForSdk
    public static final class ClientKey<C extends Client> extends AnyClientKey<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KeepForSdk
    public <C extends Client> Api(String str, AbstractClientBuilder<C, O> abstractClientBuilder, ClientKey<C> clientKey) {
        Preconditions.l(abstractClientBuilder, "Cannot construct an Api with a null ClientBuilder");
        Preconditions.l(clientKey, "Cannot construct an Api with a null ClientKey");
        this.f5508c = str;
        this.f5506a = abstractClientBuilder;
        this.f5507b = clientKey;
    }

    public final AbstractClientBuilder<?, O> a() {
        return this.f5506a;
    }

    public final AnyClientKey<?> b() {
        return this.f5507b;
    }

    public final BaseClientBuilder<?, O> c() {
        return this.f5506a;
    }

    public final String d() {
        return this.f5508c;
    }
}
