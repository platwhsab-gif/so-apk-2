package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.firebase_messaging.zzg;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Properties;

/* loaded from: classes.dex */
final class e0 {
    e0() {
    }

    private final f0 a(Context context, String str, f0 f0Var, boolean z8) {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Writing key to properties file");
        }
        Properties properties = new Properties();
        properties.setProperty("pub", f0Var.e());
        properties.setProperty("pri", f0Var.f());
        properties.setProperty("cre", String.valueOf(f0Var.f10512b));
        File fileQ = q(context, str);
        try {
            fileQ.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(fileQ, "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    channel.lock();
                    if (z8 && channel.size() > 0) {
                        try {
                            channel.position(0L);
                            f0 f0VarD = d(channel);
                            i(null, channel);
                            h(null, randomAccessFile);
                            return f0VarD;
                        } catch (a | IOException e8) {
                            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                                String strValueOf = String.valueOf(e8);
                                StringBuilder sb = new StringBuilder(strValueOf.length() + 64);
                                sb.append("Tried reading key pair before writing new one, but failed with: ");
                                sb.append(strValueOf);
                                Log.d("FirebaseInstanceId", sb.toString());
                            }
                        }
                    }
                    channel.position(0L);
                    properties.store(Channels.newOutputStream(channel), (String) null);
                    i(null, channel);
                    h(null, randomAccessFile);
                    return f0Var;
                } finally {
                }
            } finally {
            }
        } catch (IOException e9) {
            String strValueOf2 = String.valueOf(e9);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 21);
            sb2.append("Failed to write key: ");
            sb2.append(strValueOf2);
            Log.w("FirebaseInstanceId", sb2.toString());
            return null;
        }
    }

    private static f0 b(SharedPreferences sharedPreferences, String str) throws a {
        String string = sharedPreferences.getString(j.g(str, "|P|"), null);
        String string2 = sharedPreferences.getString(j.g(str, "|K|"), null);
        if (string == null || string2 == null) {
            return null;
        }
        return new f0(n(string, string2), j(sharedPreferences, str));
    }

    private final f0 c(File file) throws a, IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                channel.lock(0L, Long.MAX_VALUE, true);
                f0 f0VarD = d(channel);
                i(null, channel);
                g(null, fileInputStream);
                return f0VarD;
            } finally {
            }
        } finally {
        }
    }

    private static f0 d(FileChannel fileChannel) throws a, IOException {
        Properties properties = new Properties();
        properties.load(Channels.newInputStream(fileChannel));
        String property = properties.getProperty("pub");
        String property2 = properties.getProperty("pri");
        if (property == null || property2 == null) {
            throw new a("Invalid properties file");
        }
        try {
            return new f0(n(property, property2), Long.parseLong(properties.getProperty("cre")));
        } catch (NumberFormatException e8) {
            throw new a(e8);
        }
    }

    static void e(Context context) {
        for (File file : l(context).listFiles()) {
            if (file.getName().startsWith("com.google.InstanceId")) {
                file.delete();
            }
        }
    }

    private final void f(Context context, String str, f0 f0Var) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        try {
            if (f0Var.equals(b(sharedPreferences, str))) {
                return;
            }
        } catch (a unused) {
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Writing key to shared preferences");
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(j.g(str, "|P|"), f0Var.e());
        editorEdit.putString(j.g(str, "|K|"), f0Var.f());
        editorEdit.putString(j.g(str, "cre"), String.valueOf(f0Var.f10512b));
        editorEdit.commit();
    }

    private static /* synthetic */ void g(Throwable th, FileInputStream fileInputStream) throws IOException {
        if (th == null) {
            fileInputStream.close();
            return;
        }
        try {
            fileInputStream.close();
        } catch (Throwable th2) {
            zzg.a(th, th2);
        }
    }

    private static /* synthetic */ void h(Throwable th, RandomAccessFile randomAccessFile) throws IOException {
        if (th == null) {
            randomAccessFile.close();
            return;
        }
        try {
            randomAccessFile.close();
        } catch (Throwable th2) {
            zzg.a(th, th2);
        }
    }

    private static /* synthetic */ void i(Throwable th, FileChannel fileChannel) {
        if (th == null) {
            fileChannel.close();
            return;
        }
        try {
            fileChannel.close();
        } catch (Throwable th2) {
            zzg.a(th, th2);
        }
    }

    private static long j(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(j.g(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    private static File l(Context context) {
        File fileI = androidx.core.content.a.i(context);
        if (fileI != null && fileI.isDirectory()) {
            return fileI;
        }
        Log.w("FirebaseInstanceId", "noBackupFilesDir doesn't exist, using regular files directory instead");
        return context.getFilesDir();
    }

    private static KeyPair n(String str, String str2) throws a {
        try {
            byte[] bArrDecode = Base64.decode(str, 8);
            byte[] bArrDecode2 = Base64.decode(str2, 8);
            try {
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e8) {
                String strValueOf = String.valueOf(e8);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 19);
                sb.append("Invalid key stored ");
                sb.append(strValueOf);
                Log.w("FirebaseInstanceId", sb.toString());
                throw new a(e8);
            }
        } catch (IllegalArgumentException e9) {
            throw new a(e9);
        }
    }

    private final f0 o(Context context, String str) throws a {
        f0 f0VarP;
        try {
            f0VarP = p(context, str);
        } catch (a e8) {
            e = e8;
        }
        if (f0VarP != null) {
            f(context, str, f0VarP);
            return f0VarP;
        }
        e = null;
        try {
            f0 f0VarB = b(context.getSharedPreferences("com.google.android.gms.appid", 0), str);
            if (f0VarB != null) {
                a(context, str, f0VarB, false);
                return f0VarB;
            }
        } catch (a e9) {
            e = e9;
        }
        if (e == null) {
            return null;
        }
        throw e;
    }

    private final f0 p(Context context, String str) throws a {
        File fileQ = q(context, str);
        if (!fileQ.exists()) {
            return null;
        }
        try {
            return c(fileQ);
        } catch (a | IOException e8) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e8);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 40);
                sb.append("Failed to read key from file, retrying: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            try {
                return c(fileQ);
            } catch (IOException e9) {
                String strValueOf2 = String.valueOf(e9);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 45);
                sb2.append("IID file exists, but failed to read from it: ");
                sb2.append(strValueOf2);
                Log.w("FirebaseInstanceId", sb2.toString());
                throw new a(e9);
            }
        }
    }

    private static File q(Context context, String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            string = "com.google.InstanceId.properties";
        } else {
            try {
                String strEncodeToString = Base64.encodeToString(str.getBytes("UTF-8"), 11);
                StringBuilder sb = new StringBuilder(String.valueOf(strEncodeToString).length() + 33);
                sb.append("com.google.InstanceId_");
                sb.append(strEncodeToString);
                sb.append(".properties");
                string = sb.toString();
            } catch (UnsupportedEncodingException e8) {
                throw new AssertionError(e8);
            }
        }
        return new File(l(context), string);
    }

    final f0 k(Context context, String str) throws a {
        f0 f0VarO = o(context, str);
        return f0VarO != null ? f0VarO : m(context, str);
    }

    final f0 m(Context context, String str) {
        f0 f0Var = new f0(z2.c.a(), System.currentTimeMillis());
        f0 f0VarA = a(context, str, f0Var, true);
        if (f0VarA != null && !f0VarA.equals(f0Var)) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Loaded key after generating new one, using loaded one");
            }
            return f0VarA;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Generated new key");
        }
        f(context, str, f0Var);
        return f0Var;
    }
}
