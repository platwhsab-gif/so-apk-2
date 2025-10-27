package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class zzam implements zzb {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, x3> f8101a;

    /* renamed from: b, reason: collision with root package name */
    private long f8102b;

    /* renamed from: c, reason: collision with root package name */
    private final File f8103c;

    /* renamed from: d, reason: collision with root package name */
    private final int f8104d;

    public zzam(File file) {
        this(file, 5242880);
    }

    private zzam(File file, int i8) {
        this.f8101a = new LinkedHashMap(16, 0.75f, true);
        this.f8102b = 0L;
        this.f8103c = file;
        this.f8104d = 5242880;
    }

    private final synchronized void a(String str) {
        boolean zDelete = o(str).delete();
        b(str);
        if (!zDelete) {
            zzaf.a("Could not delete cache entry for key=%s, filename=%s", str, n(str));
        }
    }

    private final void b(String str) {
        x3 x3VarRemove = this.f8101a.remove(str);
        if (x3VarRemove != null) {
            this.f8102b -= x3VarRemove.f7308a;
        }
    }

    private static int c(InputStream inputStream) throws IOException {
        int i8 = inputStream.read();
        if (i8 != -1) {
            return i8;
        }
        throw new EOFException();
    }

    private static InputStream d(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    static String e(n4 n4Var) throws IOException {
        return new String(j(n4Var, m(n4Var)), "UTF-8");
    }

    static void f(OutputStream outputStream, int i8) throws IOException {
        outputStream.write(i8 & 255);
        outputStream.write((i8 >> 8) & 255);
        outputStream.write((i8 >> 16) & 255);
        outputStream.write(i8 >>> 24);
    }

    static void g(OutputStream outputStream, long j8) throws IOException {
        outputStream.write((byte) j8);
        outputStream.write((byte) (j8 >>> 8));
        outputStream.write((byte) (j8 >>> 16));
        outputStream.write((byte) (j8 >>> 24));
        outputStream.write((byte) (j8 >>> 32));
        outputStream.write((byte) (j8 >>> 40));
        outputStream.write((byte) (j8 >>> 48));
        outputStream.write((byte) (j8 >>> 56));
    }

    static void h(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        g(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    private final void i(String str, x3 x3Var) {
        if (this.f8101a.containsKey(str)) {
            this.f8102b += x3Var.f7308a - this.f8101a.get(str).f7308a;
        } else {
            this.f8102b += x3Var.f7308a;
        }
        this.f8101a.put(str, x3Var);
    }

    private static byte[] j(n4 n4Var, long j8) throws IOException {
        long jA = n4Var.a();
        if (j8 >= 0 && j8 <= jA) {
            int i8 = (int) j8;
            if (i8 == j8) {
                byte[] bArr = new byte[i8];
                new DataInputStream(n4Var).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb = new StringBuilder(73);
        sb.append("streamToBytes length=");
        sb.append(j8);
        sb.append(", maxLength=");
        sb.append(jA);
        throw new IOException(sb.toString());
    }

    static int k(InputStream inputStream) throws IOException {
        return (c(inputStream) << 24) | c(inputStream) | 0 | (c(inputStream) << 8) | (c(inputStream) << 16);
    }

    static List<zzl> l(n4 n4Var) throws IOException {
        int iK = k(n4Var);
        List<zzl> listEmptyList = iK == 0 ? Collections.emptyList() : new ArrayList<>(iK);
        for (int i8 = 0; i8 < iK; i8++) {
            listEmptyList.add(new zzl(e(n4Var).intern(), e(n4Var).intern()));
        }
        return listEmptyList;
    }

    static long m(InputStream inputStream) throws IOException {
        return (c(inputStream) & 255) | 0 | ((c(inputStream) & 255) << 8) | ((c(inputStream) & 255) << 16) | ((c(inputStream) & 255) << 24) | ((c(inputStream) & 255) << 32) | ((c(inputStream) & 255) << 40) | ((c(inputStream) & 255) << 48) | ((255 & c(inputStream)) << 56);
    }

    private static String n(String str) {
        int length = str.length() / 2;
        String strValueOf = String.valueOf(String.valueOf(str.substring(0, length).hashCode()));
        String strValueOf2 = String.valueOf(String.valueOf(str.substring(length).hashCode()));
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    private final File o(String str) {
        return new File(this.f8103c, n(str));
    }

    @Override // com.google.android.gms.internal.ads.zzb
    public final synchronized void H0() {
        if (!this.f8103c.exists()) {
            if (!this.f8103c.mkdirs()) {
                zzaf.b("Unable to create cache dir %s", this.f8103c.getAbsolutePath());
            }
            return;
        }
        File[] fileArrListFiles = this.f8103c.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                long length = file.length();
                n4 n4Var = new n4(new BufferedInputStream(d(file)), length);
                try {
                    x3 x3VarB = x3.b(n4Var);
                    x3VarB.f7308a = length;
                    i(x3VarB.f7309b, x3VarB);
                    n4Var.close();
                } catch (Throwable th) {
                    n4Var.close();
                    throw th;
                }
            } catch (IOException unused) {
                file.delete();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzb
    public final synchronized void I0(String str, zzc zzcVar) {
        long j8;
        Iterator<Map.Entry<String, x3>> it;
        if (this.f8102b + zzcVar.f8821a.length >= this.f8104d) {
            if (zzaf.f7672b) {
                zzaf.c("Pruning old cache entries.", new Object[0]);
            }
            long j9 = this.f8102b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<Map.Entry<String, x3>> it2 = this.f8101a.entrySet().iterator();
            int i8 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    j8 = j9;
                    break;
                }
                x3 value = it2.next().getValue();
                j8 = j9;
                if (o(value.f7309b).delete()) {
                    it = it2;
                    this.f8102b -= value.f7308a;
                } else {
                    it = it2;
                    String str2 = value.f7309b;
                    zzaf.a("Could not delete cache entry for key=%s, filename=%s", str2, n(str2));
                }
                it.remove();
                i8++;
                if (this.f8102b + r6 < this.f8104d * 0.9f) {
                    break;
                }
                j9 = j8;
                it2 = it;
            }
            if (zzaf.f7672b) {
                zzaf.c("pruned %d files, %d bytes, %d ms", Integer.valueOf(i8), Long.valueOf(this.f8102b - j8), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        }
        File fileO = o(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileO));
            x3 x3Var = new x3(str, zzcVar);
            if (!x3Var.a(bufferedOutputStream)) {
                bufferedOutputStream.close();
                zzaf.a("Failed to write header for %s", fileO.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(zzcVar.f8821a);
            bufferedOutputStream.close();
            i(str, x3Var);
        } catch (IOException unused) {
            if (fileO.delete()) {
                return;
            }
            zzaf.a("Could not clean up file %s", fileO.getAbsolutePath());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzb
    public final synchronized zzc J0(String str) {
        x3 x3Var = this.f8101a.get(str);
        if (x3Var == null) {
            return null;
        }
        File fileO = o(str);
        try {
            n4 n4Var = new n4(new BufferedInputStream(d(fileO)), fileO.length());
            try {
                x3 x3VarB = x3.b(n4Var);
                if (!TextUtils.equals(str, x3VarB.f7309b)) {
                    zzaf.a("%s: key=%s, found=%s", fileO.getAbsolutePath(), str, x3VarB.f7309b);
                    b(str);
                    return null;
                }
                byte[] bArrJ = j(n4Var, n4Var.a());
                zzc zzcVar = new zzc();
                zzcVar.f8821a = bArrJ;
                zzcVar.f8822b = x3Var.f7310c;
                zzcVar.f8823c = x3Var.f7311d;
                zzcVar.f8824d = x3Var.f7312e;
                zzcVar.f8825e = x3Var.f7313f;
                zzcVar.f8826f = x3Var.f7314g;
                List<zzl> list = x3Var.f7315h;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (zzl zzlVar : list) {
                    treeMap.put(zzlVar.a(), zzlVar.b());
                }
                zzcVar.f8827g = treeMap;
                zzcVar.f8828h = Collections.unmodifiableList(x3Var.f7315h);
                return zzcVar;
            } finally {
                n4Var.close();
            }
        } catch (IOException e8) {
            zzaf.a("%s: %s", fileO.getAbsolutePath(), e8.toString());
            a(str);
            return null;
        }
    }
}
