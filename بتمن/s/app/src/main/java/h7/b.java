package h7;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import i5.j;
import i5.k;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final a f12041a;

    public b(a aVar) {
        this.f12041a = aVar;
    }

    private void b(k.d dVar) {
        Bundle extras = this.f12041a.f12033k.getIntent().getExtras();
        HashMap map = new HashMap();
        String str = "";
        if (extras != null) {
            for (String str2 : extras.keySet()) {
                map.put(str2, extras.get(str2) != null ? extras.get(str2).toString() : "");
            }
        }
        Uri data = this.f12041a.f12033k.getIntent().getData();
        if (data != null) {
            try {
                URL url = new URL(data.getScheme(), data.getHost(), data.getPath());
                String query = data.getQuery();
                if (query != null) {
                    str = "?" + query;
                }
                map.put("url", url + str);
            } catch (MalformedURLException e8) {
                e8.printStackTrace();
            }
        }
        dVar.a(map);
    }

    private void c(String str, k.d dVar) {
        dVar.a(this.f12041a.f12033k.getContentResolver().getType(FileProvider.getUriForFile(this.f12041a.f12033k, this.f12041a.f12033k.getPackageName() + ".provider", new File(str))));
    }

    private void d(String str, k.d dVar) {
        if (str.equals("write")) {
            str = "android.permission.WRITE_EXTERNAL_STORAGE";
        }
        if (str.equals("read")) {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (str.equals("record_audio")) {
            str = "android.permission.RECORD_AUDIO";
        }
        if (str.equals("modify_audio")) {
            str = "android.permission.MODIFY_AUDIO_SETTINGS";
        }
        if (str.equals("camera")) {
            str = "android.permission.CAMERA";
        }
        dVar.a(androidx.core.content.a.a(this.f12041a.f12033k, str) == 0 ? Boolean.TRUE : Boolean.FALSE);
    }

    private void g(String str, String str2, k.d dVar) {
        Uri uriForFile = FileProvider.getUriForFile(this.f12041a.f12033k, this.f12041a.f12033k.getPackageName() + ".provider", new File(str));
        Intent intent = new Intent();
        intent.setFlags(67108864);
        intent.setFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(uriForFile, str2);
        intent.addFlags(1);
        try {
            this.f12041a.f12033k.startActivity(intent);
            dVar.a(Boolean.TRUE);
        } catch (ActivityNotFoundException unused) {
            dVar.a(Boolean.FALSE);
        }
    }

    private void h(String str, k.d dVar) {
        if (str.equals("write")) {
            str = "android.permission.WRITE_EXTERNAL_STORAGE";
        }
        if (str.equals("read")) {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (str.equals("record_audio")) {
            str = "android.permission.RECORD_AUDIO";
        }
        if (str.equals("modify_audio")) {
            str = "android.permission.MODIFY_AUDIO_SETTINGS";
        }
        if (str.equals("camera")) {
            str = "android.permission.CAMERA";
        }
        androidx.core.app.a.p(this.f12041a.f12033k, new String[]{str}, 1);
        dVar.a(Boolean.TRUE);
    }

    private void j(j jVar, k.d dVar) {
        Boolean bool;
        String str = (String) jVar.a("type");
        String str2 = (String) jVar.a("uri");
        String str3 = (String) jVar.a("package");
        Context applicationContext = this.f12041a.f12033k.getApplicationContext();
        if (str.equals("edit")) {
            str = "android.intent.action.EDIT";
        }
        if (str.equals("view")) {
            str = "android.intent.action.VIEW";
        }
        Intent intent = new Intent(str);
        intent.setData(Uri.parse(str2));
        intent.setFlags(268435456);
        if (str3 == null || str3.equals("")) {
            applicationContext.startActivity(intent);
            bool = Boolean.TRUE;
        } else if (c.c(applicationContext, str3)) {
            intent.setPackage(str3);
            applicationContext.startActivity(intent);
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        dVar.a(bool);
    }

    private void k(k.d dVar) {
        Context applicationContext = this.f12041a.f12033k.getApplicationContext();
        String str = applicationContext.getApplicationInfo().sourceDir;
        Intent intent = new Intent("android.intent.action.SEND");
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, applicationContext.getPackageName() + ".provider", new File(str));
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.addFlags(1);
        Intent intentCreateChooser = Intent.createChooser(intent, "Share app via");
        intentCreateChooser.addFlags(268435456);
        try {
            applicationContext.startActivity(intentCreateChooser);
            dVar.a(Boolean.TRUE);
        } catch (ActivityNotFoundException unused) {
            dVar.a(Boolean.FALSE);
        }
    }

    private void l(String str, String str2, k.d dVar) {
        Uri uriForFile = FileProvider.getUriForFile(this.f12041a.f12033k, this.f12041a.f12033k.getPackageName() + ".provider", new File(str));
        Intent intent = new Intent();
        intent.setFlags(67108864);
        intent.setFlags(268435456);
        intent.setAction("android.intent.action.SEND");
        intent.setType(str2);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.addFlags(1);
        Intent intentCreateChooser = Intent.createChooser(intent, "send to");
        intentCreateChooser.setFlags(67108864);
        intentCreateChooser.setFlags(268435456);
        try {
            this.f12041a.f12033k.startActivity(intentCreateChooser);
            dVar.a(Boolean.TRUE);
        } catch (ActivityNotFoundException unused) {
            dVar.a(Boolean.FALSE);
        }
    }

    private void m(String str, k.d dVar) {
        Activity activity = this.f12041a.f12033k;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        try {
            activity.startActivity(Intent.createChooser(intent, "Share using"));
            dVar.a(Boolean.TRUE);
        } catch (ActivityNotFoundException unused) {
            dVar.a(Boolean.FALSE);
        }
    }

    void a() {
        this.f12041a.f12033k.getWindow().setFlags(8192, 8192);
    }

    void e(int i8, int i9, Intent intent) {
    }

    void f(int i8, String[] strArr, int[] iArr) {
        k kVar;
        Boolean bool;
        if (i8 == 1) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                kVar = this.f12041a.f12040r;
                bool = Boolean.FALSE;
            } else {
                kVar = this.f12041a.f12040r;
                bool = Boolean.TRUE;
            }
            kVar.c("onRequestPermissionsResult", bool);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void i(j jVar, k.d dVar) {
        Object absolutePath;
        boolean zC;
        String str = (String) jVar.a("method");
        str.hashCode();
        switch (str) {
            case "getIntentData":
                b(dVar);
                break;
            case "shareFile":
                l((String) jVar.a("path"), (String) jVar.a("mime"), dVar);
                break;
            case "shareText":
                m((String) jVar.a("text"), dVar);
                break;
            case "openPdf":
                g((String) jVar.a("path"), "application/pdf", dVar);
                break;
            case "runIntent":
                j(jVar, dVar);
                break;
            case "shareApp":
                k(dVar);
                break;
            case "openFile":
                g((String) jVar.a("path"), (String) jVar.a("mime"), dVar);
                break;
            case "existPackage":
                zC = c.c(this.f12041a.f12033k.getApplicationContext(), (String) jVar.a("package"));
                absolutePath = Boolean.valueOf(zC);
                dVar.a(absolutePath);
                break;
            case "toast":
                Toast.makeText(this.f12041a.f12033k, (CharSequence) jVar.a("text"), ((Integer) jVar.a("duration")).intValue() == 0 ? 0 : 1).show();
                dVar.a(Boolean.TRUE);
                a();
                dVar.a(Boolean.TRUE);
                absolutePath = null;
                dVar.a(absolutePath);
                break;
            case "hasPermission":
                d((String) jVar.a("name"), dVar);
                break;
            case "getDownloadsDirectory":
                absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
                dVar.a(absolutePath);
                break;
            case "isConnected":
                zC = c.b(this.f12041a.f12033k);
                absolutePath = Boolean.valueOf(zC);
                dVar.a(absolutePath);
                break;
            case "getMimeType":
                c((String) jVar.a("path"), dVar);
                break;
            case "requestPermission":
                h((String) jVar.a("name"), dVar);
                break;
            case "addSecureFlag":
                a();
                dVar.a(Boolean.TRUE);
                absolutePath = null;
                dVar.a(absolutePath);
                break;
            default:
                absolutePath = null;
                dVar.a(absolutePath);
                break;
        }
    }
}
