package com.bumptech.glide.disklrucache;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class DiskLruCache implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    private final File f3270g;

    /* renamed from: h, reason: collision with root package name */
    private final File f3271h;

    /* renamed from: i, reason: collision with root package name */
    private final File f3272i;

    /* renamed from: j, reason: collision with root package name */
    private final File f3273j;

    /* renamed from: k, reason: collision with root package name */
    private final int f3274k;

    /* renamed from: l, reason: collision with root package name */
    private long f3275l;

    /* renamed from: m, reason: collision with root package name */
    private final int f3276m;

    /* renamed from: o, reason: collision with root package name */
    private Writer f3278o;

    /* renamed from: q, reason: collision with root package name */
    private int f3280q;

    /* renamed from: n, reason: collision with root package name */
    private long f3277n = 0;

    /* renamed from: p, reason: collision with root package name */
    private final LinkedHashMap<String, c> f3279p = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: r, reason: collision with root package name */
    private long f3281r = 0;

    /* renamed from: s, reason: collision with root package name */
    final ThreadPoolExecutor f3282s = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: t, reason: collision with root package name */
    private final Callable<Void> f3283t = new a();

    public final class Editor {

        /* renamed from: a, reason: collision with root package name */
        private final c f3284a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean[] f3285b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3286c;

        private Editor(c cVar) {
            this.f3284a = cVar;
            this.f3285b = cVar.f3298e ? null : new boolean[DiskLruCache.this.f3276m];
        }

        /* synthetic */ Editor(DiskLruCache diskLruCache, c cVar, a aVar) {
            this(cVar);
        }

        public void a() throws IOException {
            DiskLruCache.this.y(this, false);
        }

        public void b() {
            if (this.f3286c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            DiskLruCache.this.y(this, true);
            this.f3286c = true;
        }

        public File f(int i8) throws IOException {
            File fileK;
            synchronized (DiskLruCache.this) {
                if (this.f3284a.f3299f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f3284a.f3298e) {
                    this.f3285b[i8] = true;
                }
                fileK = this.f3284a.k(i8);
                DiskLruCache.this.f3270g.mkdirs();
            }
            return fileK;
        }
    }

    public final class Value {

        /* renamed from: a, reason: collision with root package name */
        private final String f3288a;

        /* renamed from: b, reason: collision with root package name */
        private final long f3289b;

        /* renamed from: c, reason: collision with root package name */
        private final long[] f3290c;

        /* renamed from: d, reason: collision with root package name */
        private final File[] f3291d;

        private Value(String str, long j8, File[] fileArr, long[] jArr) {
            this.f3288a = str;
            this.f3289b = j8;
            this.f3291d = fileArr;
            this.f3290c = jArr;
        }

        /* synthetic */ Value(DiskLruCache diskLruCache, String str, long j8, File[] fileArr, long[] jArr, a aVar) {
            this(str, j8, fileArr, jArr);
        }

        public File a(int i8) {
            return this.f3291d[i8];
        }
    }

    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.f3278o == null) {
                    return null;
                }
                DiskLruCache.this.c0();
                if (DiskLruCache.this.U()) {
                    DiskLruCache.this.Z();
                    DiskLruCache.this.f3280q = 0;
                }
                return null;
            }
        }
    }

    private static final class b implements ThreadFactory {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    private final class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f3294a;

        /* renamed from: b, reason: collision with root package name */
        private final long[] f3295b;

        /* renamed from: c, reason: collision with root package name */
        File[] f3296c;

        /* renamed from: d, reason: collision with root package name */
        File[] f3297d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f3298e;

        /* renamed from: f, reason: collision with root package name */
        private Editor f3299f;

        /* renamed from: g, reason: collision with root package name */
        private long f3300g;

        private c(String str) {
            this.f3294a = str;
            this.f3295b = new long[DiskLruCache.this.f3276m];
            this.f3296c = new File[DiskLruCache.this.f3276m];
            this.f3297d = new File[DiskLruCache.this.f3276m];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i8 = 0; i8 < DiskLruCache.this.f3276m; i8++) {
                sb.append(i8);
                this.f3296c[i8] = new File(DiskLruCache.this.f3270g, sb.toString());
                sb.append(".tmp");
                this.f3297d[i8] = new File(DiskLruCache.this.f3270g, sb.toString());
                sb.setLength(length);
            }
        }

        /* synthetic */ c(DiskLruCache diskLruCache, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != DiskLruCache.this.f3276m) {
                throw m(strArr);
            }
            for (int i8 = 0; i8 < strArr.length; i8++) {
                try {
                    this.f3295b[i8] = Long.parseLong(strArr[i8]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i8) {
            return this.f3296c[i8];
        }

        public File k(int i8) {
            return this.f3297d[i8];
        }

        public String l() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j8 : this.f3295b) {
                sb.append(' ');
                sb.append(j8);
            }
            return sb.toString();
        }
    }

    private DiskLruCache(File file, int i8, int i9, long j8) {
        this.f3270g = file;
        this.f3274k = i8;
        this.f3271h = new File(file, "journal");
        this.f3272i = new File(file, "journal.tmp");
        this.f3273j = new File(file, "journal.bkp");
        this.f3276m = i9;
        this.f3275l = j8;
    }

    private static void F(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized Editor L(String str, long j8) throws IOException {
        t();
        c cVar = this.f3279p.get(str);
        a aVar = null;
        if (j8 != -1 && (cVar == null || cVar.f3300g != j8)) {
            return null;
        }
        if (cVar == null) {
            cVar = new c(this, str, aVar);
            this.f3279p.put(str, cVar);
        } else if (cVar.f3299f != null) {
            return null;
        }
        Editor editor = new Editor(this, cVar, aVar);
        cVar.f3299f = editor;
        this.f3278o.append((CharSequence) "DIRTY");
        this.f3278o.append(' ');
        this.f3278o.append((CharSequence) str);
        this.f3278o.append('\n');
        M(this.f3278o);
        return editor;
    }

    @TargetApi(26)
    private static void M(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean U() {
        int i8 = this.f3280q;
        return i8 >= 2000 && i8 >= this.f3279p.size();
    }

    public static DiskLruCache V(File file, int i8, int i9, long j8) throws IOException {
        if (j8 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                b0(file2, file3, false);
            }
        }
        DiskLruCache diskLruCache = new DiskLruCache(file, i8, i9, j8);
        if (diskLruCache.f3271h.exists()) {
            try {
                diskLruCache.X();
                diskLruCache.W();
                return diskLruCache;
            } catch (IOException e8) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e8.getMessage() + ", removing");
                diskLruCache.C();
            }
        }
        file.mkdirs();
        DiskLruCache diskLruCache2 = new DiskLruCache(file, i8, i9, j8);
        diskLruCache2.Z();
        return diskLruCache2;
    }

    private void W() throws IOException {
        F(this.f3272i);
        Iterator<c> it = this.f3279p.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i8 = 0;
            if (next.f3299f == null) {
                while (i8 < this.f3276m) {
                    this.f3277n += next.f3295b[i8];
                    i8++;
                }
            } else {
                next.f3299f = null;
                while (i8 < this.f3276m) {
                    F(next.j(i8));
                    F(next.k(i8));
                    i8++;
                }
                it.remove();
            }
        }
    }

    private void X() throws IOException {
        com.bumptech.glide.disklrucache.a aVar = new com.bumptech.glide.disklrucache.a(new FileInputStream(this.f3271h), com.bumptech.glide.disklrucache.b.f3308a);
        try {
            String strF = aVar.f();
            String strF2 = aVar.f();
            String strF3 = aVar.f();
            String strF4 = aVar.f();
            String strF5 = aVar.f();
            if (!"libcore.io.DiskLruCache".equals(strF) || !"1".equals(strF2) || !Integer.toString(this.f3274k).equals(strF3) || !Integer.toString(this.f3276m).equals(strF4) || !"".equals(strF5)) {
                throw new IOException("unexpected journal header: [" + strF + ", " + strF2 + ", " + strF4 + ", " + strF5 + "]");
            }
            int i8 = 0;
            while (true) {
                try {
                    Y(aVar.f());
                    i8++;
                } catch (EOFException unused) {
                    this.f3280q = i8 - this.f3279p.size();
                    if (aVar.e()) {
                        Z();
                    } else {
                        this.f3278o = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3271h, true), com.bumptech.glide.disklrucache.b.f3308a));
                    }
                    com.bumptech.glide.disklrucache.b.a(aVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bumptech.glide.disklrucache.b.a(aVar);
            throw th;
        }
    }

    private void Y(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i8 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i8);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i8);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f3279p.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i8, iIndexOf2);
        }
        c cVar = this.f3279p.get(strSubstring);
        a aVar = null;
        if (cVar == null) {
            cVar = new c(this, strSubstring, aVar);
            this.f3279p.put(strSubstring, cVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            cVar.f3298e = true;
            cVar.f3299f = null;
            cVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            cVar.f3299f = new Editor(this, cVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Z() throws IOException {
        Writer writer = this.f3278o;
        if (writer != null) {
            u(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3272i), com.bumptech.glide.disklrucache.b.f3308a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f3274k));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f3276m));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (c cVar : this.f3279p.values()) {
                bufferedWriter.write(cVar.f3299f != null ? "DIRTY " + cVar.f3294a + '\n' : "CLEAN " + cVar.f3294a + cVar.l() + '\n');
            }
            u(bufferedWriter);
            if (this.f3271h.exists()) {
                b0(this.f3271h, this.f3273j, true);
            }
            b0(this.f3272i, this.f3271h, false);
            this.f3273j.delete();
            this.f3278o = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3271h, true), com.bumptech.glide.disklrucache.b.f3308a));
        } catch (Throwable th) {
            u(bufferedWriter);
            throw th;
        }
    }

    private static void b0(File file, File file2, boolean z8) throws IOException {
        if (z8) {
            F(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() throws IOException {
        while (this.f3277n > this.f3275l) {
            a0(this.f3279p.entrySet().iterator().next().getKey());
        }
    }

    private void t() {
        if (this.f3278o == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    private static void u(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void y(Editor editor, boolean z8) throws IOException {
        c cVar = editor.f3284a;
        if (cVar.f3299f != editor) {
            throw new IllegalStateException();
        }
        if (z8 && !cVar.f3298e) {
            for (int i8 = 0; i8 < this.f3276m; i8++) {
                if (!editor.f3285b[i8]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i8);
                }
                if (!cVar.k(i8).exists()) {
                    editor.a();
                    return;
                }
            }
        }
        for (int i9 = 0; i9 < this.f3276m; i9++) {
            File fileK = cVar.k(i9);
            if (!z8) {
                F(fileK);
            } else if (fileK.exists()) {
                File fileJ = cVar.j(i9);
                fileK.renameTo(fileJ);
                long j8 = cVar.f3295b[i9];
                long length = fileJ.length();
                cVar.f3295b[i9] = length;
                this.f3277n = (this.f3277n - j8) + length;
            }
        }
        this.f3280q++;
        cVar.f3299f = null;
        if (cVar.f3298e || z8) {
            cVar.f3298e = true;
            this.f3278o.append((CharSequence) "CLEAN");
            this.f3278o.append(' ');
            this.f3278o.append((CharSequence) cVar.f3294a);
            this.f3278o.append((CharSequence) cVar.l());
            this.f3278o.append('\n');
            if (z8) {
                long j9 = this.f3281r;
                this.f3281r = 1 + j9;
                cVar.f3300g = j9;
            }
        } else {
            this.f3279p.remove(cVar.f3294a);
            this.f3278o.append((CharSequence) "REMOVE");
            this.f3278o.append(' ');
            this.f3278o.append((CharSequence) cVar.f3294a);
            this.f3278o.append('\n');
        }
        M(this.f3278o);
        if (this.f3277n > this.f3275l || U()) {
            this.f3282s.submit(this.f3283t);
        }
    }

    public void C() throws IOException {
        close();
        com.bumptech.glide.disklrucache.b.b(this.f3270g);
    }

    public Editor K(String str) throws IOException {
        return L(str, -1L);
    }

    public synchronized Value N(String str) throws IOException {
        t();
        c cVar = this.f3279p.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f3298e) {
            return null;
        }
        for (File file : cVar.f3296c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f3280q++;
        this.f3278o.append((CharSequence) "READ");
        this.f3278o.append(' ');
        this.f3278o.append((CharSequence) str);
        this.f3278o.append('\n');
        if (U()) {
            this.f3282s.submit(this.f3283t);
        }
        return new Value(this, str, cVar.f3300g, cVar.f3296c, cVar.f3295b, null);
    }

    public synchronized boolean a0(String str) throws IOException {
        t();
        c cVar = this.f3279p.get(str);
        if (cVar != null && cVar.f3299f == null) {
            for (int i8 = 0; i8 < this.f3276m; i8++) {
                File fileJ = cVar.j(i8);
                if (fileJ.exists() && !fileJ.delete()) {
                    throw new IOException("failed to delete " + fileJ);
                }
                this.f3277n -= cVar.f3295b[i8];
                cVar.f3295b[i8] = 0;
            }
            this.f3280q++;
            this.f3278o.append((CharSequence) "REMOVE");
            this.f3278o.append(' ');
            this.f3278o.append((CharSequence) str);
            this.f3278o.append('\n');
            this.f3279p.remove(str);
            if (U()) {
                this.f3282s.submit(this.f3283t);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f3278o == null) {
            return;
        }
        Iterator it = new ArrayList(this.f3279p.values()).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f3299f != null) {
                cVar.f3299f.a();
            }
        }
        c0();
        u(this.f3278o);
        this.f3278o = null;
    }
}
