package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class zzcz {

    /* renamed from: s, reason: collision with root package name */
    private static final String f8871s = "zzcz";

    /* renamed from: a, reason: collision with root package name */
    protected Context f8872a;

    /* renamed from: b, reason: collision with root package name */
    private ExecutorService f8873b;

    /* renamed from: c, reason: collision with root package name */
    private DexClassLoader f8874c;

    /* renamed from: d, reason: collision with root package name */
    private zzck f8875d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f8876e;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8880i;

    /* renamed from: l, reason: collision with root package name */
    private zzcc f8883l;

    /* renamed from: o, reason: collision with root package name */
    private Map<Pair<String, String>, zzeg> f8886o;

    /* renamed from: f, reason: collision with root package name */
    private volatile AdvertisingIdClient f8877f = null;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f8878g = false;

    /* renamed from: h, reason: collision with root package name */
    private Future f8879h = null;

    /* renamed from: j, reason: collision with root package name */
    private volatile zzba f8881j = null;

    /* renamed from: k, reason: collision with root package name */
    private Future f8882k = null;

    /* renamed from: m, reason: collision with root package name */
    private boolean f8884m = false;

    /* renamed from: n, reason: collision with root package name */
    private boolean f8885n = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f8887p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f8888q = true;

    /* renamed from: r, reason: collision with root package name */
    private boolean f8889r = false;

    final class a extends BroadcastReceiver {
        private a() {
        }

        /* synthetic */ a(zzcz zzczVar, ke keVar) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                zzcz.this.f8888q = true;
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                zzcz.this.f8888q = false;
            }
        }
    }

    private zzcz(Context context) {
        Context applicationContext = context.getApplicationContext();
        boolean z8 = applicationContext != null;
        this.f8880i = z8;
        this.f8872a = z8 ? applicationContext : context;
        this.f8886o = new HashMap();
    }

    private final boolean A(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        File file2 = new File(String.format("%s/%s.tmp", file, str));
        if (!file2.exists()) {
            return false;
        }
        File file3 = new File(String.format("%s/%s.dex", file, str));
        if (file3.exists()) {
            return false;
        }
        FileInputStream fileInputStream = null;
        try {
            long length = file2.length();
            if (length <= 0) {
                y(file2);
                return false;
            }
            byte[] bArr = new byte[(int) length];
            FileInputStream fileInputStream2 = new FileInputStream(file2);
            try {
                try {
                    if (fileInputStream2.read(bArr) <= 0) {
                        Log.d(f8871s, "Cannot read the cache data.");
                        y(file2);
                        try {
                            fileInputStream2.close();
                        } catch (IOException unused) {
                        }
                        return false;
                    }
                    zzbe zzbeVar = (zzbe) zzbfi.b(new zzbe(), bArr);
                    if (str.equals(new String(zzbeVar.f8606e)) && Arrays.equals(zzbeVar.f8605d, kd.e(zzbeVar.f8604c)) && Arrays.equals(zzbeVar.f8607f, Build.VERSION.SDK.getBytes())) {
                        byte[] bArrB = this.f8875d.b(this.f8876e, new String(zzbeVar.f8604c));
                        file3.createNewFile();
                        fileOutputStream = new FileOutputStream(file3);
                        try {
                            fileOutputStream.write(bArrB, 0, bArrB.length);
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused2) {
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                            return true;
                        } catch (zzcl | IOException | NoSuchAlgorithmException unused4) {
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused5) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused6) {
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused7) {
                                }
                            }
                            if (fileOutputStream == null) {
                                throw th;
                            }
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (IOException unused8) {
                                throw th;
                            }
                        }
                    }
                    y(file2);
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused9) {
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (zzcl | IOException | NoSuchAlgorithmException unused10) {
                fileOutputStream = null;
            }
        } catch (zzcl | IOException | NoSuchAlgorithmException unused11) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    private static void B(String str) {
        y(new File(str));
    }

    public static zzcz d(Context context, String str, String str2, boolean z8) throws Throwable {
        zzcz zzczVar = new zzcz(context);
        try {
            zzczVar.f8873b = Executors.newCachedThreadPool(new ke());
            zzczVar.f8878g = z8;
            if (z8) {
                zzczVar.f8879h = zzczVar.f8873b.submit(new le(zzczVar));
            }
            zzczVar.f8873b.execute(new ne(zzczVar));
            try {
                GoogleApiAvailabilityLight googleApiAvailabilityLightH = GoogleApiAvailabilityLight.h();
                zzczVar.f8884m = googleApiAvailabilityLightH.b(zzczVar.f8872a) > 0;
                zzczVar.f8885n = googleApiAvailabilityLightH.i(zzczVar.f8872a) == 0;
            } catch (Throwable unused) {
            }
            zzczVar.f(0, true);
            if (zzdg.a() && ((Boolean) zzkb.g().c(zznk.f9595z2)).booleanValue()) {
                throw new IllegalStateException("Task Context initialization must not be called from the UI thread.");
            }
            ke keVar = null;
            zzck zzckVar = new zzck(null);
            zzczVar.f8875d = zzckVar;
            try {
                zzczVar.f8876e = zzckVar.d(str);
                try {
                    try {
                        try {
                            File cacheDir = zzczVar.f8872a.getCacheDir();
                            if (cacheDir == null && (cacheDir = zzczVar.f8872a.getDir("dex", 0)) == null) {
                                throw new zzcw();
                            }
                            File file = new File(String.format("%s/%s.jar", cacheDir, "1521499837408"));
                            if (!file.exists()) {
                                byte[] bArrB = zzczVar.f8875d.b(zzczVar.f8876e, str2);
                                file.createNewFile();
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                fileOutputStream.write(bArrB, 0, bArrB.length);
                                fileOutputStream.close();
                            }
                            zzczVar.A(cacheDir, "1521499837408");
                            try {
                                zzczVar.f8874c = new DexClassLoader(file.getAbsolutePath(), cacheDir.getAbsolutePath(), null, zzczVar.f8872a.getClassLoader());
                                y(file);
                                zzczVar.h(cacheDir, "1521499837408");
                                B(String.format("%s/%s.dex", cacheDir, "1521499837408"));
                                if (!zzczVar.f8889r) {
                                    IntentFilter intentFilter = new IntentFilter();
                                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                                    zzczVar.f8872a.registerReceiver(new a(zzczVar, keVar), intentFilter);
                                    zzczVar.f8889r = true;
                                }
                                zzczVar.f8883l = new zzcc(zzczVar);
                                zzczVar.f8887p = true;
                            } catch (Throwable th) {
                                y(file);
                                zzczVar.h(cacheDir, "1521499837408");
                                B(String.format("%s/%s.dex", cacheDir, "1521499837408"));
                                throw th;
                            }
                        } catch (zzcl e8) {
                            throw new zzcw(e8);
                        } catch (NullPointerException e9) {
                            throw new zzcw(e9);
                        }
                    } catch (IOException e10) {
                        throw new zzcw(e10);
                    }
                } catch (FileNotFoundException e11) {
                    throw new zzcw(e11);
                }
            } catch (zzcl e12) {
                throw new zzcw(e12);
            }
        } catch (zzcw unused2) {
        }
        return zzczVar;
    }

    private final void h(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        File file2 = new File(String.format("%s/%s.tmp", file, str));
        if (file2.exists()) {
            return;
        }
        File file3 = new File(String.format("%s/%s.dex", file, str));
        if (!file3.exists()) {
            return;
        }
        long length = file3.length();
        if (length <= 0) {
            return;
        }
        byte[] bArr = new byte[(int) length];
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file3);
            try {
                try {
                    if (fileInputStream2.read(bArr) <= 0) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException unused) {
                        }
                        y(file3);
                        return;
                    }
                    zzbe zzbeVar = new zzbe();
                    zzbeVar.f8607f = Build.VERSION.SDK.getBytes();
                    zzbeVar.f8606e = str.getBytes();
                    byte[] bytes = this.f8875d.c(this.f8876e, bArr).getBytes();
                    zzbeVar.f8604c = bytes;
                    zzbeVar.f8605d = kd.e(bytes);
                    file2.createNewFile();
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArrG = zzbfi.g(zzbeVar);
                        fileOutputStream.write(bArrG, 0, bArrG.length);
                        fileOutputStream.close();
                        try {
                            fileInputStream2.close();
                        } catch (IOException unused2) {
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                        y(file3);
                    } catch (zzcl | IOException | NoSuchAlgorithmException unused4) {
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused6) {
                            }
                        }
                        y(file3);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused7) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused8) {
                            }
                        }
                        y(file3);
                        throw th;
                    }
                } catch (zzcl | IOException | NoSuchAlgorithmException unused9) {
                    fileOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (zzcl | IOException | NoSuchAlgorithmException unused10) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean i(int i8, zzba zzbaVar) {
        Long l8;
        String str;
        if (i8 >= 4) {
            return false;
        }
        if (zzbaVar == null) {
            return true;
        }
        if (((Boolean) zzkb.g().c(zznk.C2)).booleanValue() && ((str = zzbaVar.f8518y) == null || str.equals("0000000000000000000000000000000000000000000000000000000000000000"))) {
            return true;
        }
        if (!((Boolean) zzkb.g().c(zznk.D2)).booleanValue()) {
            return false;
        }
        zzbf zzbfVar = zzbaVar.f8512s0;
        return zzbfVar == null || (l8 = zzbfVar.f8627c) == null || l8.longValue() == -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        try {
            if (this.f8877f == null && this.f8880i) {
                AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(this.f8872a);
                advertisingIdClient.e();
                this.f8877f = advertisingIdClient;
            }
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException unused) {
            this.f8877f = null;
        }
    }

    private final zzba v() {
        try {
            PackageInfo packageInfo = this.f8872a.getPackageManager().getPackageInfo(this.f8872a.getPackageName(), 0);
            Context context = this.f8872a;
            return zzatq.a(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void y(File file) {
        if (file.exists()) {
            file.delete();
        } else {
            Log.d(f8871s, String.format("File %s not found. No need for deletion", file.getAbsolutePath()));
        }
    }

    public final int C() {
        if (this.f8883l != null) {
            return zzcc.c();
        }
        return Integer.MIN_VALUE;
    }

    public final Context a() {
        return this.f8872a;
    }

    public final boolean b() {
        return this.f8887p;
    }

    public final Method e(String str, String str2) {
        zzeg zzegVar = this.f8886o.get(new Pair(str, str2));
        if (zzegVar == null) {
            return null;
        }
        return zzegVar.c();
    }

    final void f(int i8, boolean z8) {
        if (this.f8885n) {
            Future<?> futureSubmit = this.f8873b.submit(new me(this, i8, z8));
            if (i8 == 0) {
                this.f8882k = futureSubmit;
            }
        }
    }

    public final boolean k(String str, String str2, Class<?>... clsArr) {
        if (this.f8886o.containsKey(new Pair(str, str2))) {
            return false;
        }
        this.f8886o.put(new Pair<>(str, str2), new zzeg(this, str, str2, clsArr));
        return true;
    }

    public final ExecutorService l() {
        return this.f8873b;
    }

    public final DexClassLoader m() {
        return this.f8874c;
    }

    public final zzck n() {
        return this.f8875d;
    }

    public final byte[] o() {
        return this.f8876e;
    }

    public final boolean p() {
        return this.f8884m;
    }

    public final zzcc q() {
        return this.f8883l;
    }

    public final boolean r() {
        return this.f8888q;
    }

    public final zzba s() {
        return this.f8881j;
    }

    public final Future t() {
        return this.f8882k;
    }

    public final AdvertisingIdClient w() {
        if (!this.f8878g) {
            return null;
        }
        if (this.f8877f != null) {
            return this.f8877f;
        }
        Future future = this.f8879h;
        if (future != null) {
            try {
                future.get(2000L, TimeUnit.MILLISECONDS);
                this.f8879h = null;
            } catch (InterruptedException | ExecutionException unused) {
            } catch (TimeoutException unused2) {
                this.f8879h.cancel(true);
            }
        }
        return this.f8877f;
    }

    final zzba x(int i8, boolean z8) {
        if (i8 > 0 && z8) {
            try {
                Thread.sleep(i8 * 1000);
            } catch (InterruptedException unused) {
            }
        }
        return v();
    }
}
