package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@KeepForSdk
/* loaded from: classes.dex */
public class ProcessUtils {

    /* renamed from: a, reason: collision with root package name */
    private static String f6252a;

    /* renamed from: b, reason: collision with root package name */
    private static int f6253b;

    private ProcessUtils() {
    }

    @KeepForSdk
    public static String a() throws Throwable {
        BufferedReader bufferedReader;
        String string;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads;
        if (f6252a == null) {
            int iMyPid = f6253b;
            if (iMyPid == 0) {
                iMyPid = Process.myPid();
                f6253b = iMyPid;
            }
            String strTrim = null;
            strTrim = null;
            strTrim = null;
            BufferedReader bufferedReader2 = null;
            if (iMyPid > 0) {
                try {
                    StringBuilder sb = new StringBuilder(25);
                    sb.append("/proc/");
                    sb.append(iMyPid);
                    sb.append("/cmdline");
                    string = sb.toString();
                    threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                } catch (IOException unused) {
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferedReader = new BufferedReader(new FileReader(string));
                    try {
                        String line = bufferedReader.readLine();
                        Preconditions.k(line);
                        strTrim = line.trim();
                    } catch (IOException unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        IOUtils.a(bufferedReader2);
                        throw th;
                    }
                    IOUtils.a(bufferedReader);
                } finally {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                }
            }
            f6252a = strTrim;
        }
        return f6252a;
    }
}
