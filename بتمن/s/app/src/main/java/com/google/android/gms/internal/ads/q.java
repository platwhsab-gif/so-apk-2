package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.common.util.PlatformVersion;
import java.io.InputStream;

/* loaded from: classes.dex */
final class q implements zzalz<zzon> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ boolean f7025a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ double f7026b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ boolean f7027c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ String f7028d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzabv f7029e;

    q(zzabv zzabvVar, boolean z8, double d8, boolean z9, String str) {
        this.f7029e = zzabvVar;
        this.f7025a = z8;
        this.f7026b = d8;
        this.f7027c = z9;
        this.f7028d = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzalz
    @TargetApi(19)
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final zzon a(InputStream inputStream) {
        Bitmap bitmapDecodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (this.f7026b * 160.0d);
        if (!this.f7027c) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
        } catch (Exception e8) {
            zzane.d("Error grabbing image.", e8);
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream == null) {
            this.f7029e.o(2, this.f7025a);
            return null;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        if (PlatformVersion.g() && zzakb.m()) {
            int width = bitmapDecodeStream.getWidth();
            int height = bitmapDecodeStream.getHeight();
            int allocationByteCount = bitmapDecodeStream.getAllocationByteCount();
            long j8 = jUptimeMillis2 - jUptimeMillis;
            boolean z8 = Looper.getMainLooper().getThread() == Thread.currentThread();
            StringBuilder sb = new StringBuilder(108);
            sb.append("Decoded image w: ");
            sb.append(width);
            sb.append(" h:");
            sb.append(height);
            sb.append(" bytes: ");
            sb.append(allocationByteCount);
            sb.append(" time: ");
            sb.append(j8);
            sb.append(" on ui thread: ");
            sb.append(z8);
            zzakb.l(sb.toString());
        }
        return new zzon(new BitmapDrawable(Resources.getSystem(), bitmapDecodeStream), Uri.parse(this.f7028d), this.f7026b);
    }

    @Override // com.google.android.gms.internal.ads.zzalz
    public final /* synthetic */ zzon b() {
        this.f7029e.o(2, this.f7025a);
        return null;
    }
}
