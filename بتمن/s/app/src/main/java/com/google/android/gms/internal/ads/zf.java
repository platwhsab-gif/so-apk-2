package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@VisibleForTesting
/* loaded from: classes.dex */
final class zf {

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private ByteArrayOutputStream f7405a = new ByteArrayOutputStream(4096);

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    private Base64OutputStream f7406b = new Base64OutputStream(this.f7405a, 10);

    public final void a(byte[] bArr) throws IOException {
        this.f7406b.write(bArr);
    }

    public final String toString() {
        String string;
        try {
            this.f7406b.close();
        } catch (IOException e8) {
            zzane.d("HashManager: Unable to convert to Base64.", e8);
        }
        try {
            try {
                this.f7405a.close();
                string = this.f7405a.toString();
            } catch (IOException e9) {
                zzane.d("HashManager: Unable to convert to Base64.", e9);
                string = "";
            }
            return string;
        } finally {
            this.f7405a = null;
            this.f7406b = null;
        }
    }
}
