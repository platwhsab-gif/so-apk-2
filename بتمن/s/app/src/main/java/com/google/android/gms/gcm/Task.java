package com.google.android.gms.gcm;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class Task implements ReflectedParcelable {

    /* renamed from: g, reason: collision with root package name */
    private final String f6358g;

    /* renamed from: h, reason: collision with root package name */
    private final String f6359h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f6360i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f6361j;

    /* renamed from: k, reason: collision with root package name */
    private final int f6362k;

    /* renamed from: l, reason: collision with root package name */
    private final Set<Uri> f6363l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f6364m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f6365n;

    /* renamed from: o, reason: collision with root package name */
    private final zzl f6366o;

    /* renamed from: p, reason: collision with root package name */
    private final Bundle f6367p;

    public static abstract class Builder {

        /* renamed from: a, reason: collision with root package name */
        protected int f6368a;

        /* renamed from: b, reason: collision with root package name */
        protected String f6369b;

        /* renamed from: c, reason: collision with root package name */
        protected String f6370c;

        /* renamed from: d, reason: collision with root package name */
        protected boolean f6371d;

        /* renamed from: e, reason: collision with root package name */
        protected boolean f6372e;

        /* renamed from: f, reason: collision with root package name */
        protected boolean f6373f;

        /* renamed from: g, reason: collision with root package name */
        protected Set<Uri> f6374g = Collections.emptySet();

        /* renamed from: h, reason: collision with root package name */
        protected zzl f6375h = zzl.f6388d;

        /* renamed from: i, reason: collision with root package name */
        protected Bundle f6376i;

        protected void a() {
            Preconditions.b(this.f6369b != null, "Must provide an endpoint for this task by calling setService(ComponentName).");
            GcmNetworkManager.e(this.f6370c);
            zzl zzlVar = this.f6375h;
            if (zzlVar != null) {
                int iB = zzlVar.b();
                if (iB != 1 && iB != 0) {
                    StringBuilder sb = new StringBuilder(45);
                    sb.append("Must provide a valid RetryPolicy: ");
                    sb.append(iB);
                    throw new IllegalArgumentException(sb.toString());
                }
                int iC = zzlVar.c();
                int iD = zzlVar.d();
                if (iB == 0 && iC < 0) {
                    StringBuilder sb2 = new StringBuilder(52);
                    sb2.append("InitialBackoffSeconds can't be negative: ");
                    sb2.append(iC);
                    throw new IllegalArgumentException(sb2.toString());
                }
                if (iB == 1 && iC < 10) {
                    throw new IllegalArgumentException("RETRY_POLICY_LINEAR must have an initial backoff at least 10 seconds.");
                }
                if (iD < iC) {
                    int iD2 = zzlVar.d();
                    StringBuilder sb3 = new StringBuilder(77);
                    sb3.append("MaximumBackoffSeconds must be greater than InitialBackoffSeconds: ");
                    sb3.append(iD2);
                    throw new IllegalArgumentException(sb3.toString());
                }
            }
            if (this.f6372e) {
                Task.g(this.f6376i);
            }
            if (!this.f6374g.isEmpty() && this.f6368a == 2) {
                throw new IllegalArgumentException("Required URIs may not be used with NETWORK_STATE_ANY");
            }
            Iterator<Uri> it = this.f6374g.iterator();
            while (it.hasNext()) {
                Task.d(it.next());
            }
        }

        public abstract Builder b(Bundle bundle);

        public abstract Builder c(boolean z8);

        public abstract Builder d(int i8);

        public abstract Builder e(boolean z8);

        public abstract Builder f(Class<? extends GcmTaskService> cls);

        public abstract Builder g(String str);

        public abstract Builder h(boolean z8);
    }

    @Deprecated
    Task(Parcel parcel) {
        Log.e("Task", "Constructing a Task object using a parcel.");
        this.f6358g = parcel.readString();
        this.f6359h = parcel.readString();
        this.f6360i = parcel.readInt() == 1;
        this.f6361j = parcel.readInt() == 1;
        this.f6362k = 2;
        this.f6363l = Collections.emptySet();
        this.f6364m = false;
        this.f6365n = false;
        this.f6366o = zzl.f6388d;
        this.f6367p = null;
    }

    Task(Builder builder) {
        this.f6358g = builder.f6369b;
        this.f6359h = builder.f6370c;
        this.f6360i = builder.f6371d;
        this.f6361j = builder.f6372e;
        this.f6362k = builder.f6368a;
        this.f6363l = builder.f6374g;
        this.f6364m = builder.f6373f;
        this.f6365n = false;
        this.f6367p = builder.f6376i;
        zzl zzlVar = builder.f6375h;
        this.f6366o = zzlVar == null ? zzl.f6388d : zzlVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Uri uri) {
        if (uri == null) {
            throw new IllegalArgumentException("Null URI");
        }
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (TextUtils.isEmpty(host) || "null".equals(host)) {
            throw new IllegalArgumentException("URI hostname is required");
        }
        try {
            int port = uri.getPort();
            if (!"tcp".equals(scheme)) {
                if (!"ping".equals(scheme)) {
                    String strValueOf = String.valueOf(scheme);
                    throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported required URI scheme: ".concat(strValueOf) : new String("Unsupported required URI scheme: "));
                }
                if (port != -1) {
                    throw new IllegalArgumentException("Ping does not support port numbers");
                }
                return;
            }
            if (port <= 0 || port > 65535) {
                int port2 = uri.getPort();
                StringBuilder sb = new StringBuilder(38);
                sb.append("Invalid required URI port: ");
                sb.append(port2);
                throw new IllegalArgumentException(sb.toString());
            }
        } catch (NumberFormatException e8) {
            String strValueOf2 = String.valueOf(e8.getMessage());
            throw new IllegalArgumentException(strValueOf2.length() != 0 ? "Invalid port number: ".concat(strValueOf2) : new String("Invalid port number: "));
        }
    }

    public static void g(Bundle bundle) {
        if (bundle != null) {
            Parcel parcelObtain = Parcel.obtain();
            bundle.writeToParcel(parcelObtain, 0);
            int iDataSize = parcelObtain.dataSize();
            parcelObtain.recycle();
            if (iDataSize > 10240) {
                StringBuilder sb = new StringBuilder(55);
                sb.append("Extras exceeding maximum size(10240 bytes): ");
                sb.append(iDataSize);
                throw new IllegalArgumentException(sb.toString());
            }
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                Object obj = bundle.get(it.next());
                if (!((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof String) || (obj instanceof Boolean))) {
                    if (!(obj instanceof Bundle)) {
                        throw new IllegalArgumentException("Only the following extra parameter types are supported: Integer, Long, Double, String, Boolean, and nested Bundles with the same restrictions.");
                    }
                    g((Bundle) obj);
                }
            }
        }
    }

    public String a() {
        return this.f6358g;
    }

    public String b() {
        return this.f6359h;
    }

    public void c(Bundle bundle) {
        bundle.putString("tag", this.f6359h);
        bundle.putBoolean("update_current", this.f6360i);
        bundle.putBoolean("persisted", this.f6361j);
        bundle.putString("service", this.f6358g);
        bundle.putInt("requiredNetwork", this.f6362k);
        if (!this.f6363l.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<Uri> it = this.f6363l.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            bundle.putStringArrayList("reachabilityUris", arrayList);
        }
        bundle.putBoolean("requiresCharging", this.f6364m);
        bundle.putBoolean("requiresIdle", false);
        bundle.putBundle("retryStrategy", this.f6366o.a(new Bundle()));
        bundle.putBundle("extras", this.f6367p);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f6358g);
        parcel.writeString(this.f6359h);
        parcel.writeInt(this.f6360i ? 1 : 0);
        parcel.writeInt(this.f6361j ? 1 : 0);
    }
}
