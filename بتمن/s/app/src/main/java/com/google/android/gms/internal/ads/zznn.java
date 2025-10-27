package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

@zzadh
/* loaded from: classes.dex */
public final class zznn {

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    private ExecutorService f9603b;

    /* renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    private String f9606e;

    /* renamed from: f, reason: collision with root package name */
    @VisibleForTesting
    private Context f9607f;

    /* renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    private String f9608g;

    /* renamed from: h, reason: collision with root package name */
    private AtomicBoolean f9609h;

    /* renamed from: i, reason: collision with root package name */
    private File f9610i;

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private BlockingQueue<zznx> f9602a = new ArrayBlockingQueue(100);

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    private LinkedHashMap<String, String> f9604c = new LinkedHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    private Map<String, zznr> f9605d = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() throws Throwable {
        while (true) {
            try {
                zznx zznxVarTake = this.f9602a.take();
                String strH = zznxVarTake.h();
                if (!TextUtils.isEmpty(strH)) {
                    Map<String, String> mapA = a(this.f9604c, zznxVarTake.i());
                    Uri.Builder builderBuildUpon = Uri.parse(this.f9606e).buildUpon();
                    for (Map.Entry<String, String> entry : mapA.entrySet()) {
                        builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                    String str = builderBuildUpon.build().toString() + "&it=" + strH;
                    if (this.f9609h.get()) {
                        File file = this.f9610i;
                        if (file != null) {
                            FileOutputStream fileOutputStream = null;
                            try {
                                try {
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                                    try {
                                        fileOutputStream2.write(str.getBytes());
                                        fileOutputStream2.write(10);
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException e8) {
                                            zzane.e("CsiReporter: Cannot close file: sdk_csi_data.txt.", e8);
                                        }
                                    } catch (IOException e9) {
                                        e = e9;
                                        fileOutputStream = fileOutputStream2;
                                        zzane.e("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream = fileOutputStream2;
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e10) {
                                                zzane.e("CsiReporter: Cannot close file: sdk_csi_data.txt.", e10);
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (IOException e11) {
                                e = e11;
                            }
                        } else {
                            zzane.i("CsiReporter: File doesn't exists. Cannot write CSI data to file.");
                        }
                    } else {
                        zzbv.f();
                        zzakk.U(this.f9607f, this.f9608g, str);
                    }
                }
            } catch (InterruptedException e12) {
                zzane.e("CsiReporter:reporter interrupted", e12);
                return;
            }
        }
    }

    final Map<String, String> a(Map<String, String> map, Map<String, String> map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        if (map2 == null) {
            return linkedHashMap;
        }
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            linkedHashMap.put(key, e(key).a((String) linkedHashMap.get(key), value));
        }
        return linkedHashMap;
    }

    public final void b(Context context, String str, String str2, Map<String, String> map) {
        File externalStorageDirectory;
        this.f9607f = context;
        this.f9608g = str;
        this.f9606e = str2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f9609h = atomicBoolean;
        atomicBoolean.set(((Boolean) zzkb.g().c(zznk.f9497j0)).booleanValue());
        if (this.f9609h.get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            this.f9610i = new File(externalStorageDirectory, "sdk_csi_data.txt");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f9604c.put(entry.getKey(), entry.getValue());
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f9603b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new ch(this));
        Map<String, zznr> map2 = this.f9605d;
        zznr zznrVar = zznr.f9612b;
        map2.put("action", zznrVar);
        this.f9605d.put("ad_format", zznrVar);
        this.f9605d.put("e", zznr.f9613c);
    }

    public final boolean d(zznx zznxVar) {
        return this.f9602a.offer(zznxVar);
    }

    public final zznr e(String str) {
        zznr zznrVar = this.f9605d.get(str);
        return zznrVar != null ? zznrVar : zznr.f9611a;
    }

    public final void f(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f9604c.put("e", TextUtils.join(",", list));
    }
}
