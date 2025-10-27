package s4;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f16459b = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f16460c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: a, reason: collision with root package name */
    private final b f16461a;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f16462a;

        public a(byte[] bArr, int i8) {
            this.f16462a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i8);
        }

        public short a(int i8) {
            return this.f16462a.getShort(i8);
        }

        public int b(int i8) {
            return this.f16462a.getInt(i8);
        }

        public int c() {
            return this.f16462a.remaining();
        }

        public void d(ByteOrder byteOrder) {
            this.f16462a.order(byteOrder);
        }
    }

    private interface b {
        int a() throws IOException;

        int b(byte[] bArr, int i8) throws IOException;

        short c() throws IOException;

        long skip(long j8) throws IOException;
    }

    private static class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final InputStream f16463a;

        public c(InputStream inputStream) {
            this.f16463a = inputStream;
        }

        @Override // s4.f.b
        public int a() throws IOException {
            return ((this.f16463a.read() << 8) & 65280) | (this.f16463a.read() & 255);
        }

        @Override // s4.f.b
        public int b(byte[] bArr, int i8) throws IOException {
            int i9 = i8;
            while (i9 > 0) {
                int i10 = this.f16463a.read(bArr, i8 - i9, i9);
                if (i10 == -1) {
                    break;
                }
                i9 -= i10;
            }
            return i8 - i9;
        }

        @Override // s4.f.b
        public short c() throws IOException {
            return (short) (this.f16463a.read() & 255);
        }

        @Override // s4.f.b
        public long skip(long j8) throws IOException {
            if (j8 < 0) {
                return 0L;
            }
            long j9 = j8;
            while (j9 > 0) {
                long jSkip = this.f16463a.skip(j9);
                if (jSkip <= 0) {
                    if (this.f16463a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j9 -= jSkip;
            }
            return j8 - j9;
        }
    }

    public f(InputStream inputStream) {
        this.f16461a = new c(inputStream);
    }

    private static int a(int i8, int i9) {
        return i8 + 2 + (i9 * 12);
    }

    public static void b(a0.a aVar, int i8, int i9, String str) throws Throwable {
        try {
            f(aVar, new a0.a(str), i8, i9);
        } catch (IOException e8) {
            Log.d("ImageHeaderParser", e8.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0069 -> B:54:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.content.Context r4, int r5, int r6, android.net.Uri r7, android.net.Uri r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "ImageHeaderParser"
            if (r4 != 0) goto La
            java.lang.String r4 = "context is null"
            android.util.Log.d(r0, r4)
            return
        La:
            r1 = 0
            android.content.ContentResolver r2 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            java.io.InputStream r7 = r2.openInputStream(r7)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            a0.a r2 = new a0.a     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            java.lang.String r3 = "rw"
            android.os.ParcelFileDescriptor r1 = r4.openFileDescriptor(r8, r3)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            a0.a r4 = new a0.a     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            java.io.FileDescriptor r8 = r1.getFileDescriptor()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            f(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            if (r7 == 0) goto L3c
            r7.close()     // Catch: java.io.IOException -> L34
            goto L3c
        L34:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            android.util.Log.d(r0, r5, r4)
        L3c:
            r1.close()     // Catch: java.io.IOException -> L68
            goto L70
        L40:
            r4 = move-exception
            r5 = r1
            r1 = r7
            goto L72
        L44:
            r4 = move-exception
            r5 = r1
            r1 = r7
            goto L4d
        L48:
            r4 = move-exception
            r5 = r1
            goto L72
        L4b:
            r4 = move-exception
            r5 = r1
        L4d:
            java.lang.String r6 = r4.getMessage()     // Catch: java.lang.Throwable -> L71
            android.util.Log.d(r0, r6, r4)     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L62
            r1.close()     // Catch: java.io.IOException -> L5a
            goto L62
        L5a:
            r4 = move-exception
            java.lang.String r6 = r4.getMessage()
            android.util.Log.d(r0, r6, r4)
        L62:
            if (r5 == 0) goto L70
            r5.close()     // Catch: java.io.IOException -> L68
            goto L70
        L68:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            android.util.Log.d(r0, r5, r4)
        L70:
            return
        L71:
            r4 = move-exception
        L72:
            if (r1 == 0) goto L80
            r1.close()     // Catch: java.io.IOException -> L78
            goto L80
        L78:
            r6 = move-exception
            java.lang.String r7 = r6.getMessage()
            android.util.Log.d(r0, r7, r6)
        L80:
            if (r5 == 0) goto L8e
            r5.close()     // Catch: java.io.IOException -> L86
            goto L8e
        L86:
            r5 = move-exception
            java.lang.String r6 = r5.getMessage()
            android.util.Log.d(r0, r6, r5)
        L8e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s4.f.c(android.content.Context, int, int, android.net.Uri, android.net.Uri):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0037 -> B:31:0x003e). Please report as a decompilation issue!!! */
    public static void d(Context context, int i8, int i9, Uri uri, String str) {
        if (context == null) {
            Log.d("ImageHeaderParser", "context is null");
            return;
        }
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    f(new a0.a(inputStreamOpenInputStream), new a0.a(str), i8, i9);
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                } catch (Throwable th) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e8) {
                            Log.d("ImageHeaderParser", e8.getMessage(), e8);
                        }
                    }
                    throw th;
                }
            } catch (IOException e9) {
                Log.d("ImageHeaderParser", e9.getMessage(), e9);
            }
        } catch (IOException e10) {
            Log.d("ImageHeaderParser", e10.getMessage(), e10);
            if (inputStreamOpenInputStream == null) {
            } else {
                inputStreamOpenInputStream.close();
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0036 -> B:28:0x003d). Please report as a decompilation issue!!! */
    public static void e(Context context, a0.a aVar, int i8, int i9, Uri uri) {
        if (context == null) {
            Log.d("ImageHeaderParser", "context is null");
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        try {
            try {
                try {
                    parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
                    f(aVar, new a0.a(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), i8, i9);
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e8) {
                            Log.d("ImageHeaderParser", e8.getMessage(), e8);
                        }
                    }
                    throw th;
                }
            } catch (IOException e9) {
                Log.d("ImageHeaderParser", e9.getMessage());
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                } else {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
            }
        } catch (IOException e10) {
            Log.d("ImageHeaderParser", e10.getMessage(), e10);
        }
    }

    private static void f(a0.a aVar, a0.a aVar2, int i8, int i9) throws Throwable {
        String[] strArr = {"FNumber", "DateTime", "DateTimeDigitized", "ExposureTime", "Flash", "FocalLength", "GPSAltitude", "GPSAltitudeRef", "GPSDateStamp", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "GPSProcessingMethod", "GPSTimeStamp", "PhotographicSensitivity", "Make", "Model", "SubSecTime", "SubSecTimeDigitized", "SubSecTimeOriginal", "WhiteBalance"};
        for (int i10 = 0; i10 < 22; i10++) {
            String str = strArr[i10];
            String strJ = aVar.j(str);
            if (!TextUtils.isEmpty(strJ)) {
                aVar2.a0(str, strJ);
            }
        }
        aVar2.a0("ImageWidth", String.valueOf(i8));
        aVar2.a0("ImageLength", String.valueOf(i9));
        aVar2.a0("Orientation", "0");
        aVar2.W();
    }

    private static boolean h(int i8) {
        return (i8 & 65496) == 65496 || i8 == 19789 || i8 == 18761;
    }

    private boolean i(byte[] bArr, int i8) {
        boolean z8 = bArr != null && i8 > f16459b.length;
        if (z8) {
            int i9 = 0;
            while (true) {
                byte[] bArr2 = f16459b;
                if (i9 >= bArr2.length) {
                    break;
                }
                if (bArr[i9] != bArr2[i9]) {
                    return false;
                }
                i9++;
            }
        }
        return z8;
    }

    private int j() throws IOException {
        short sC;
        int iA;
        long j8;
        long jSkip;
        do {
            short sC2 = this.f16461a.c();
            if (sC2 != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + ((int) sC2));
                }
                return -1;
            }
            sC = this.f16461a.c();
            if (sC == 218) {
                return -1;
            }
            if (sC == 217) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iA = this.f16461a.a() - 2;
            if (sC == 225) {
                return iA;
            }
            j8 = iA;
            jSkip = this.f16461a.skip(j8);
        } while (jSkip == j8);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + ((int) sC) + ", wanted to skip: " + iA + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    private static int k(a aVar) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        String string;
        short sA = aVar.a(6);
        if (sA == 19789) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (sA == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Unknown endianness = " + ((int) sA));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aVar.d(byteOrder);
        int iB = aVar.b(10) + 6;
        short sA2 = aVar.a(iB);
        for (int i8 = 0; i8 < sA2; i8++) {
            int iA = a(iB, i8);
            short sA3 = aVar.a(iA);
            if (sA3 == 274) {
                short sA4 = aVar.a(iA + 2);
                if (sA4 >= 1 && sA4 <= 12) {
                    int iB2 = aVar.b(iA + 4);
                    if (iB2 >= 0) {
                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                            Log.d("ImageHeaderParser", "Got tagIndex=" + i8 + " tagType=" + ((int) sA3) + " formatCode=" + ((int) sA4) + " componentCount=" + iB2);
                        }
                        int i9 = iB2 + f16460c[sA4];
                        if (i9 <= 4) {
                            int i10 = iA + 8;
                            if (i10 >= 0 && i10 <= aVar.c()) {
                                if (i9 >= 0 && i9 + i10 <= aVar.c()) {
                                    return aVar.a(i10);
                                }
                                if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    sb.append("Illegal number of bytes for TI tag data tagType=");
                                    sb.append((int) sA3);
                                }
                            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                string = "Illegal tagValueOffset=" + i10 + " tagType=" + ((int) sA3);
                                Log.d("ImageHeaderParser", string);
                            }
                        } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) sA4);
                        }
                    } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                        string = "Negative tiff component count";
                        Log.d("ImageHeaderParser", string);
                    }
                } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) sA4);
                }
                string = sb.toString();
                Log.d("ImageHeaderParser", string);
            }
        }
        return -1;
    }

    private int l(byte[] bArr, int i8) throws IOException {
        int iB = this.f16461a.b(bArr, i8);
        if (iB == i8) {
            if (i(bArr, i8)) {
                return k(new a(bArr, i8));
            }
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to read exif segment data, length: " + i8 + ", actually read: " + iB);
        }
        return -1;
    }

    public int g() throws IOException {
        int iA = this.f16461a.a();
        if (h(iA)) {
            int iJ = j();
            if (iJ != -1) {
                return l(new byte[iJ], iJ);
            }
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
            }
            return -1;
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Parser doesn't handle magic number: " + iA);
        }
        return -1;
    }
}
