package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.HashAccumulator;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SafeParcelable.Class
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: r, reason: collision with root package name */
    public static final GoogleSignInOptions f5429r;

    /* renamed from: s, reason: collision with root package name */
    public static final GoogleSignInOptions f5430s;

    /* renamed from: t, reason: collision with root package name */
    @VisibleForTesting
    public static final Scope f5431t = new Scope("profile");

    /* renamed from: u, reason: collision with root package name */
    @VisibleForTesting
    public static final Scope f5432u = new Scope("email");

    /* renamed from: v, reason: collision with root package name */
    @VisibleForTesting
    public static final Scope f5433v = new Scope("openid");

    /* renamed from: w, reason: collision with root package name */
    @VisibleForTesting
    public static final Scope f5434w;

    /* renamed from: x, reason: collision with root package name */
    @VisibleForTesting
    public static final Scope f5435x;

    /* renamed from: y, reason: collision with root package name */
    private static Comparator<Scope> f5436y;

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5437g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final ArrayList<Scope> f5438h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private Account f5439i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private boolean f5440j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f5441k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f5442l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5443m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5444n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    private ArrayList<GoogleSignInOptionsExtensionParcelable> f5445o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    private String f5446p;

    /* renamed from: q, reason: collision with root package name */
    private Map<Integer, GoogleSignInOptionsExtensionParcelable> f5447q;

    public static final class Builder {

        /* renamed from: b, reason: collision with root package name */
        private boolean f5449b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f5450c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f5451d;

        /* renamed from: e, reason: collision with root package name */
        private String f5452e;

        /* renamed from: f, reason: collision with root package name */
        private Account f5453f;

        /* renamed from: g, reason: collision with root package name */
        private String f5454g;

        /* renamed from: i, reason: collision with root package name */
        private String f5456i;

        /* renamed from: a, reason: collision with root package name */
        private Set<Scope> f5448a = new HashSet();

        /* renamed from: h, reason: collision with root package name */
        private Map<Integer, GoogleSignInOptionsExtensionParcelable> f5455h = new HashMap();

        public GoogleSignInOptions a() {
            if (this.f5448a.contains(GoogleSignInOptions.f5435x)) {
                Set<Scope> set = this.f5448a;
                Scope scope = GoogleSignInOptions.f5434w;
                if (set.contains(scope)) {
                    this.f5448a.remove(scope);
                }
            }
            if (this.f5451d && (this.f5453f == null || !this.f5448a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.f5448a), this.f5453f, this.f5451d, this.f5449b, this.f5450c, this.f5452e, this.f5454g, this.f5455h, this.f5456i);
        }

        public Builder b() {
            this.f5448a.add(GoogleSignInOptions.f5433v);
            return this;
        }

        public Builder c() {
            this.f5448a.add(GoogleSignInOptions.f5431t);
            return this;
        }

        public Builder d(Scope scope, Scope... scopeArr) {
            this.f5448a.add(scope);
            this.f5448a.addAll(Arrays.asList(scopeArr));
            return this;
        }
    }

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f5434w = scope;
        f5435x = new Scope("https://www.googleapis.com/auth/games");
        Builder builder = new Builder();
        builder.b();
        builder.c();
        f5429r = builder.a();
        Builder builder2 = new Builder();
        builder2.d(scope, new Scope[0]);
        f5430s = builder2.a();
        CREATOR = new zae();
        f5436y = new a();
    }

    @SafeParcelable.Constructor
    GoogleSignInOptions(@SafeParcelable.Param int i8, @SafeParcelable.Param ArrayList<Scope> arrayList, @SafeParcelable.Param Account account, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param boolean z10, @SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param ArrayList<GoogleSignInOptionsExtensionParcelable> arrayList2, @SafeParcelable.Param String str3) {
        this(i8, arrayList, account, z8, z9, z10, str, str2, L(arrayList2), str3);
    }

    private GoogleSignInOptions(int i8, ArrayList<Scope> arrayList, Account account, boolean z8, boolean z9, boolean z10, String str, String str2, Map<Integer, GoogleSignInOptionsExtensionParcelable> map, String str3) {
        this.f5437g = i8;
        this.f5438h = arrayList;
        this.f5439i = account;
        this.f5440j = z8;
        this.f5441k = z9;
        this.f5442l = z10;
        this.f5443m = str;
        this.f5444n = str2;
        this.f5445o = new ArrayList<>(map.values());
        this.f5447q = map;
        this.f5446p = str3;
    }

    private static Map<Integer, GoogleSignInOptionsExtensionParcelable> L(List<GoogleSignInOptionsExtensionParcelable> list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        for (GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable : list) {
            map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.r()), googleSignInOptionsExtensionParcelable);
        }
        return map;
    }

    @KeepForSdk
    public boolean C() {
        return this.f5442l;
    }

    @KeepForSdk
    public boolean F() {
        return this.f5440j;
    }

    @KeepForSdk
    public boolean K() {
        return this.f5441k;
    }

    @KeepForSdk
    public Account e() {
        return this.f5439i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r4     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r3.f5445o     // Catch: java.lang.ClassCastException -> L90
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L90
            if (r1 > 0) goto L90
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r4.f5445o     // Catch: java.lang.ClassCastException -> L90
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L90
            if (r1 <= 0) goto L18
            goto L90
        L18:
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.f5438h     // Catch: java.lang.ClassCastException -> L90
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.u()     // Catch: java.lang.ClassCastException -> L90
            int r2 = r2.size()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.f5438h     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.u()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.containsAll(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L35
            goto L90
        L35:
            android.accounts.Account r1 = r3.f5439i     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L40
            android.accounts.Account r1 = r4.e()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L90
            goto L4a
        L40:
            android.accounts.Account r2 = r4.e()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
        L4a:
            java.lang.String r1 = r3.f5443m     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.y()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
            goto L6a
        L5d:
            java.lang.String r1 = r3.f5443m     // Catch: java.lang.ClassCastException -> L90
            java.lang.String r2 = r4.y()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L6a
            goto L90
        L6a:
            boolean r1 = r3.f5442l     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.C()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f5440j     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.F()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f5441k     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.K()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.lang.String r1 = r3.f5446p     // Catch: java.lang.ClassCastException -> L90
            java.lang.String r4 = r4.t()     // Catch: java.lang.ClassCastException -> L90
            boolean r4 = android.text.TextUtils.equals(r1, r4)     // Catch: java.lang.ClassCastException -> L90
            if (r4 == 0) goto L90
            r4 = 1
            return r4
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Scope> arrayList2 = this.f5438h;
        int size = arrayList2.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(arrayList2.get(i8).r());
        }
        Collections.sort(arrayList);
        HashAccumulator hashAccumulator = new HashAccumulator();
        hashAccumulator.a(arrayList);
        hashAccumulator.a(this.f5439i);
        hashAccumulator.a(this.f5443m);
        hashAccumulator.c(this.f5442l);
        hashAccumulator.c(this.f5440j);
        hashAccumulator.c(this.f5441k);
        hashAccumulator.a(this.f5446p);
        return hashAccumulator.b();
    }

    @KeepForSdk
    public ArrayList<GoogleSignInOptionsExtensionParcelable> r() {
        return this.f5445o;
    }

    @KeepForSdk
    public String t() {
        return this.f5446p;
    }

    @KeepForSdk
    public ArrayList<Scope> u() {
        return new ArrayList<>(this.f5438h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5437g);
        SafeParcelWriter.t(parcel, 2, u(), false);
        SafeParcelWriter.n(parcel, 3, e(), i8, false);
        SafeParcelWriter.c(parcel, 4, F());
        SafeParcelWriter.c(parcel, 5, K());
        SafeParcelWriter.c(parcel, 6, C());
        SafeParcelWriter.p(parcel, 7, y(), false);
        SafeParcelWriter.p(parcel, 8, this.f5444n, false);
        SafeParcelWriter.t(parcel, 9, r(), false);
        SafeParcelWriter.p(parcel, 10, t(), false);
        SafeParcelWriter.b(parcel, iA);
    }

    @KeepForSdk
    public String y() {
        return this.f5443m;
    }
}
