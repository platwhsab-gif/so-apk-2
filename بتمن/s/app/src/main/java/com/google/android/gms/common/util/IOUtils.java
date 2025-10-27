package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@ShowFirstParty
@KeepForSdk
@Deprecated
/* loaded from: classes.dex */
public final class IOUtils {
    private IOUtils() {
    }

    @KeepForSdk
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @KeepForSdk
    @Deprecated
    public static long b(InputStream inputStream, OutputStream outputStream, boolean z8, int i8) throws IOException {
        byte[] bArr = new byte[i8];
        long j8 = 0;
        while (true) {
            try {
                int i9 = inputStream.read(bArr, 0, i8);
                if (i9 == -1) {
                    break;
                }
                j8 += i9;
                outputStream.write(bArr, 0, i9);
            } catch (Throwable th) {
                if (z8) {
                    a(inputStream);
                    a(outputStream);
                }
                throw th;
            }
        }
        if (z8) {
            a(inputStream);
            a(outputStream);
        }
        return j8;
    }

    @KeepForSdk
    @Deprecated
    public static byte[] c(InputStream inputStream, boolean z8) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b(inputStream, byteArrayOutputStream, z8, 1024);
        return byteArrayOutputStream.toByteArray();
    }
}
