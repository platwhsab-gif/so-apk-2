package w3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.pushpole.sdk.internal.log.f;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public final class b {
    public static Bitmap a(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            return BitmapFactory.decodeStream(httpURLConnection.getInputStream());
        } catch (IOException unused) {
            f.p("Downloading image failed", new com.pushpole.sdk.internal.log.c("Url", str));
            return null;
        }
    }
}
