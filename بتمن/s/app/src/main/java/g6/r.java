package g6;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* loaded from: classes.dex */
final class r {
    private static File a(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        b6.b.w("Unable to create external cache directory");
        return null;
    }

    private static File b(Context context, boolean z8) {
        String externalStorageState;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            externalStorageState = "";
        }
        File fileA = (z8 && "mounted".equals(externalStorageState)) ? a(context) : null;
        if (fileA == null) {
            fileA = context.getCacheDir();
        }
        if (fileA != null) {
            return fileA;
        }
        String str = context.getCacheDir().getPath() + "/";
        b6.b.w("Can't define system cache directory! '" + str + "%s' will be used.");
        return new File(str);
    }

    public static File c(Context context) {
        return new File(b(context, true), "video-cache");
    }
}
