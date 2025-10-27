package f0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
final class b implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    private final File f11461g;

    /* renamed from: h, reason: collision with root package name */
    private final long f11462h;

    /* renamed from: i, reason: collision with root package name */
    private final File f11463i;

    /* renamed from: j, reason: collision with root package name */
    private final RandomAccessFile f11464j;

    /* renamed from: k, reason: collision with root package name */
    private final FileChannel f11465k;

    /* renamed from: l, reason: collision with root package name */
    private final FileLock f11466l;

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* renamed from: f0.b$b, reason: collision with other inner class name */
    private static class C0113b extends File {

        /* renamed from: g, reason: collision with root package name */
        public long f11468g;

        public C0113b(File file, String str) {
            super(file, str);
            this.f11468g = -1L;
        }
    }

    b(File file, File file2) throws IOException {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f11461g = file;
        this.f11463i = file2;
        this.f11462h = l(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f11464j = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f11465k = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f11466l = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e8) {
                e = e8;
                b(this.f11465k);
                throw e;
            } catch (Error e9) {
                e = e9;
                b(this.f11465k);
                throw e;
            } catch (RuntimeException e10) {
                e = e10;
                b(this.f11465k);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e11) {
            b(this.f11464j);
            throw e11;
        }
    }

    private void a() {
        File[] fileArrListFiles = this.f11463i.listFiles(new a());
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f11463i.getPath() + ").");
            return;
        }
        for (File file : fileArrListFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e8) {
            Log.w("MultiDex", "Failed to close resource", e8);
        }
    }

    private static void e(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i8 = inputStream.read(bArr);
                    if (i8 == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i8);
                    }
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } finally {
            b(inputStream);
            fileCreateTempFile.delete();
        }
    }

    private static SharedPreferences f(Context context) {
        return context.getSharedPreferences("multidex.version", Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    private static long h(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    private static long l(File file) throws IOException {
        long jC = c.c(file);
        return jC == -1 ? jC - 1 : jC;
    }

    private static boolean o(Context context, File file, long j8, String str) {
        SharedPreferences sharedPreferencesF = f(context);
        if (sharedPreferencesF.getLong(str + "timestamp", -1L) == h(file)) {
            if (sharedPreferencesF.getLong(str + "crc", -1L) == j8) {
                return false;
            }
        }
        return true;
    }

    private List<C0113b> t(Context context, String str) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f11461g.getName() + ".classes";
        SharedPreferences sharedPreferencesF = f(context);
        int i8 = sharedPreferencesF.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i8 + (-1));
        int i9 = 2;
        while (i9 <= i8) {
            C0113b c0113b = new C0113b(this.f11463i, str2 + i9 + ".zip");
            if (!c0113b.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c0113b.getPath() + "'");
            }
            c0113b.f11468g = l(c0113b);
            long j8 = sharedPreferencesF.getLong(str + "dex.crc." + i9, -1L);
            long j9 = sharedPreferencesF.getLong(str + "dex.time." + i9, -1L);
            long jLastModified = c0113b.lastModified();
            if (j9 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesF;
                if (j8 == c0113b.f11468g) {
                    arrayList.add(c0113b);
                    i9++;
                    sharedPreferencesF = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c0113b + " (key \"" + str + "\"), expected modification time: " + j9 + ", modification time: " + jLastModified + ", expected crc: " + j8 + ", file crc: " + c0113b.f11468g);
        }
        return arrayList;
    }

    private List<C0113b> u() throws IOException {
        boolean z8;
        String str = this.f11461g.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f11461g);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i8 = 2;
            while (entry != null) {
                C0113b c0113b = new C0113b(this.f11463i, str + i8 + ".zip");
                arrayList.add(c0113b);
                Log.i("MultiDex", "Extraction is needed for file " + c0113b);
                int i9 = 0;
                boolean z9 = false;
                while (i9 < 3 && !z9) {
                    int i10 = i9 + 1;
                    e(zipFile, entry, c0113b, str);
                    try {
                        c0113b.f11468g = l(c0113b);
                        z8 = true;
                    } catch (IOException e8) {
                        Log.w("MultiDex", "Failed to read crc from " + c0113b.getAbsolutePath(), e8);
                        z8 = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z8 ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(c0113b.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(c0113b.length());
                    sb.append(" - crc: ");
                    sb.append(c0113b.f11468g);
                    Log.i("MultiDex", sb.toString());
                    if (!z8) {
                        c0113b.delete();
                        if (c0113b.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c0113b.getPath() + "'");
                        }
                    }
                    z9 = z8;
                    i9 = i10;
                }
                if (!z9) {
                    throw new IOException("Could not create zip file " + c0113b.getAbsolutePath() + " for secondary dex (" + i8 + ")");
                }
                i8++;
                entry = zipFile.getEntry("classes" + i8 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e9) {
                Log.w("MultiDex", "Failed to close resource", e9);
            }
            return arrayList;
        } finally {
        }
    }

    private static void y(Context context, String str, long j8, long j9, List<C0113b> list) {
        SharedPreferences.Editor editorEdit = f(context).edit();
        editorEdit.putLong(str + "timestamp", j8);
        editorEdit.putLong(str + "crc", j9);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        int i8 = 2;
        for (C0113b c0113b : list) {
            editorEdit.putLong(str + "dex.crc." + i8, c0113b.f11468g);
            editorEdit.putLong(str + "dex.time." + i8, c0113b.lastModified());
            i8++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11466l.release();
        this.f11465k.close();
        this.f11464j.close();
    }

    List<? extends File> r(Context context, String str, boolean z8) throws IOException {
        List<C0113b> listT;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f11461g.getPath() + ", " + z8 + ", " + str + ")");
        if (!this.f11466l.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z8 && !o(context, this.f11461g, this.f11462h, str)) {
            try {
                listT = t(context, str);
            } catch (IOException e8) {
                Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e8);
            }
            Log.i("MultiDex", "load found " + listT.size() + " secondary dex files");
            return listT;
        }
        Log.i("MultiDex", z8 ? "Forced extraction must be performed." : "Detected that extraction must be performed.");
        List<C0113b> listU = u();
        y(context, str, h(this.f11461g), this.f11462h, listU);
        listT = listU;
        Log.i("MultiDex", "load found " + listT.size() + " secondary dex files");
        return listT;
    }
}
