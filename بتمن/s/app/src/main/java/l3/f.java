package l3;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.j;
import androidx.core.content.FileProvider;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.R;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes.dex */
public final class f extends com.pushpole.sdk.a.a {

    /* renamed from: a, reason: collision with root package name */
    String f14270a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f14271a;

        /* renamed from: b, reason: collision with root package name */
        private NotificationManager f14272b;

        public final void a(Context context, String str) {
            File file = new File(context.getFilesDir().getAbsolutePath() + "/temp.apk");
            try {
                if (file.exists()) {
                    file.delete();
                } else {
                    file.createNewFile();
                }
                try {
                    j.e eVar = new j.e(context);
                    eVar.A(R.drawable.ic_file_download);
                    eVar.q(context.getString(R.string.pushpole_starting_apk_download_title));
                    eVar.p(context.getString(R.string.pushpole_starting_apk_download));
                    eVar.o(PendingIntent.getActivity(context, 0, new Intent(), 0));
                    eVar.k(false);
                    eVar.y(100, 10, true);
                    eVar.w(true);
                    this.f14272b = (NotificationManager) context.getSystemService("notification");
                    int iA = g4.b.a();
                    this.f14271a = iA;
                    this.f14272b.notify(iA, eVar.c());
                } catch (Exception e8) {
                    com.pushpole.sdk.internal.log.f.q("Can't show download started notification. " + e8.getLocalizedMessage(), new Object[0]);
                }
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                uRLConnectionOpenConnection.setUseCaches(false);
                uRLConnectionOpenConnection.connect();
                BufferedInputStream bufferedInputStream = new BufferedInputStream(uRLConnectionOpenConnection.getInputStream());
                byte[] bArr = new byte[1024];
                if (Build.VERSION.SDK_INT >= 24) {
                    FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("temp.apk", 0);
                    while (true) {
                        int i8 = bufferedInputStream.read(bArr);
                        if (i8 <= 0) {
                            fileOutputStreamOpenFileOutput.close();
                            this.f14272b.cancel(this.f14271a);
                            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".com.pushpole.sdk.pushpoleprovider", new File(new File(context.getFilesDir().getAbsolutePath()), "temp.apk"));
                            Intent intent = new Intent("android.intent.action.INSTALL_PACKAGE");
                            intent.setData(uriForFile).addFlags(1);
                            context.startActivity(intent);
                            return;
                        }
                        fileOutputStreamOpenFileOutput.write(bArr, 0, i8);
                    }
                } else {
                    FileOutputStream fileOutputStreamOpenFileOutput2 = context.openFileOutput("temp.apk", 3);
                    while (true) {
                        int i9 = bufferedInputStream.read(bArr);
                        if (i9 <= 0) {
                            fileOutputStreamOpenFileOutput2.close();
                            this.f14272b.cancel(this.f14271a);
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            intent2.setFlags(268435456);
                            intent2.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
                            context.startActivity(intent2);
                            return;
                        }
                        fileOutputStreamOpenFileOutput2.write(bArr, 0, i9);
                    }
                }
            } catch (Exception e9) {
                com.pushpole.sdk.internal.log.f.q("Error in executing download action", e9);
                this.f14272b.cancel(this.f14271a);
            }
        }
    }

    @Override // com.pushpole.sdk.a.a
    public final com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.DOWNLOAD;
    }

    @Override // com.pushpole.sdk.a.a
    public final void b(Context context) {
        com.pushpole.sdk.internal.log.f.m("Executing download a file action. Url: " + this.f14270a, new Object[0]);
        new a().a(context, this.f14270a);
    }

    @Override // com.pushpole.sdk.a.a
    public final g4.j c() {
        g4.j jVarC = super.c();
        jVarC.put(Constants.a("w\u007fr\u0088\u0085\u007f"), this.f14270a);
        return jVarC;
    }
}
