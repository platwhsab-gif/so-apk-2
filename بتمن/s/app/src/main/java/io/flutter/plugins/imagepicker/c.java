package io.flutter.plugins.imagepicker;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
class c {
    c() {
    }

    private static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int i8 = inputStream.read(bArr);
            if (i8 == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i8);
        }
    }

    private static String b(Context context, Uri uri) {
        String extensionFromMimeType;
        try {
            uri.getPath();
            extensionFromMimeType = uri.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
        } catch (Exception unused) {
            extensionFromMimeType = null;
        }
        if (extensionFromMimeType == null || extensionFromMimeType.isEmpty()) {
            extensionFromMimeType = "jpg";
        }
        return "." + extensionFromMimeType;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:16:0x0034
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    java.lang.String c(android.content.Context r5, android.net.Uri r6) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            java.lang.String r2 = b(r5, r6)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L4e
            android.content.ContentResolver r3 = r5.getContentResolver()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L4e
            java.io.InputStream r6 = r3.openInputStream(r6)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L4e
            java.lang.String r3 = "image_picker"
            java.io.File r5 = r5.getCacheDir()     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c
            java.io.File r5 = java.io.File.createTempFile(r3, r2, r5)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c
            r5.deleteOnExit()     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L38
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L38
            r2.<init>(r5)     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L38
            if (r6 == 0) goto L29
            a(r6, r2)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L51
            r3 = 1
            goto L2a
        L27:
            r5 = move-exception
            goto L3a
        L29:
            r3 = 0
        L2a:
            if (r6 == 0) goto L2f
            r6.close()     // Catch: java.io.IOException -> L2f
        L2f:
            r2.close()     // Catch: java.io.IOException -> L34
            r0 = r3
            goto L5d
        L34:
            goto L5d
        L36:
            r2 = r1
            goto L51
        L38:
            r5 = move-exception
            r2 = r1
        L3a:
            r1 = r6
            goto L41
        L3c:
            r5 = r1
            r2 = r5
            goto L51
        L3f:
            r5 = move-exception
            r2 = r1
        L41:
            if (r1 == 0) goto L48
            r1.close()     // Catch: java.io.IOException -> L47
            goto L48
        L47:
        L48:
            if (r2 == 0) goto L4d
            r2.close()     // Catch: java.io.IOException -> L4d
        L4d:
            throw r5
        L4e:
            r5 = r1
            r6 = r5
            r2 = r6
        L51:
            if (r6 == 0) goto L58
            r6.close()     // Catch: java.io.IOException -> L57
            goto L58
        L57:
        L58:
            if (r2 == 0) goto L5d
            r2.close()     // Catch: java.io.IOException -> L34
        L5d:
            if (r0 == 0) goto L63
            java.lang.String r1 = r5.getPath()
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.c.c(android.content.Context, android.net.Uri):java.lang.String");
    }
}
