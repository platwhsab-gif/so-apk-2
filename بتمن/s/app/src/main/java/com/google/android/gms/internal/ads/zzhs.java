package com.google.android.gms.internal.ads;

import android.os.Environment;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.internal.ads.zzhu;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzhs {

    /* renamed from: a, reason: collision with root package name */
    private final zzhx f9133a;

    /* renamed from: b, reason: collision with root package name */
    private final zzii f9134b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f9135c;

    private zzhs() {
        this.f9135c = false;
        this.f9133a = new zzhx();
        this.f9134b = new zzii();
        g();
    }

    public zzhs(zzhx zzhxVar) {
        this.f9133a = zzhxVar;
        this.f9135c = ((Boolean) zzkb.g().c(zznk.f9531o4)).booleanValue();
        this.f9134b = new zzii();
        g();
    }

    private final synchronized void c(zzhu.zza.zzb zzbVar) {
        this.f9134b.f9188h = h();
        this.f9133a.a(zzbfi.g(this.f9134b)).c(zzbVar.zzhq()).a();
        String strValueOf = String.valueOf(Integer.toString(zzbVar.zzhq(), 10));
        zzakb.l(strValueOf.length() != 0 ? "Logging Event with event code : ".concat(strValueOf) : new String("Logging Event with event code : "));
    }

    private final synchronized void d(zzhu.zza.zzb zzbVar) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(externalStorageDirectory, "clearcut_events.txt"), true);
            try {
                try {
                    fileOutputStream.write(e(zzbVar).getBytes());
                    fileOutputStream.write(10);
                } catch (IOException unused) {
                    zzakb.l("Could not write Clearcut to file.");
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                        zzakb.l("Could not close Clearcut output stream.");
                    }
                }
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                    zzakb.l("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused4) {
            zzakb.l("Could not find file for Clearcut");
        }
    }

    private final synchronized String e(zzhu.zza.zzb zzbVar) {
        return String.format("id=%s,timestamp=%s,event=%s", this.f9134b.f9184d, Long.valueOf(zzbv.m().a()), Integer.valueOf(zzbVar.zzhq()));
    }

    public static zzhs f() {
        return new zzhs();
    }

    private final synchronized void g() {
        this.f9134b.f9192l = new zzib();
        this.f9134b.f9192l.f9146f = new zzie();
        this.f9134b.f9189i = new zzig();
    }

    private static long[] h() {
        int i8;
        List<String> listD = zznk.d();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listD.iterator();
        while (true) {
            i8 = 0;
            if (!it.hasNext()) {
                break;
            }
            String[] strArrSplit = it.next().split(",");
            int length = strArrSplit.length;
            while (i8 < length) {
                try {
                    arrayList.add(Long.valueOf(strArrSplit[i8]));
                } catch (NumberFormatException unused) {
                    zzakb.l("Experiment ID is not a number");
                }
                i8++;
            }
        }
        long[] jArr = new long[arrayList.size()];
        int size = arrayList.size();
        int i9 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            jArr[i9] = ((Long) obj).longValue();
            i9++;
        }
        return jArr;
    }

    public final synchronized void a(zzht zzhtVar) {
        if (this.f9135c) {
            try {
                zzhtVar.a(this.f9134b);
            } catch (NullPointerException e8) {
                zzbv.j().g(e8, "AdMobClearcutLogger.modify");
            }
        }
    }

    public final synchronized void b(zzhu.zza.zzb zzbVar) {
        if (this.f9135c) {
            if (((Boolean) zzkb.g().c(zznk.f9537p4)).booleanValue()) {
                d(zzbVar);
            } else {
                c(zzbVar);
            }
        }
    }
}
