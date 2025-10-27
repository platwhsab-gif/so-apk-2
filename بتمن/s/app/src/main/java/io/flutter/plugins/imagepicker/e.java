package io.flutter.plugins.imagepicker;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import i5.j;
import i5.k;
import i5.m;
import i5.p;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public class e implements m, p {

    /* renamed from: a, reason: collision with root package name */
    final String f12689a;

    /* renamed from: b, reason: collision with root package name */
    private final Activity f12690b;

    /* renamed from: c, reason: collision with root package name */
    private final File f12691c;

    /* renamed from: d, reason: collision with root package name */
    private final io.flutter.plugins.imagepicker.g f12692d;

    /* renamed from: e, reason: collision with root package name */
    private final io.flutter.plugins.imagepicker.d f12693e;

    /* renamed from: f, reason: collision with root package name */
    private final i f12694f;

    /* renamed from: g, reason: collision with root package name */
    private final g f12695g;

    /* renamed from: h, reason: collision with root package name */
    private final f f12696h;

    /* renamed from: i, reason: collision with root package name */
    private final io.flutter.plugins.imagepicker.c f12697i;

    /* renamed from: j, reason: collision with root package name */
    private io.flutter.plugins.imagepicker.a f12698j;

    /* renamed from: k, reason: collision with root package name */
    private Uri f12699k;

    /* renamed from: l, reason: collision with root package name */
    private k.d f12700l;

    /* renamed from: m, reason: collision with root package name */
    private j f12701m;

    class a implements i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f12702a;

        a(Activity activity) {
            this.f12702a = activity;
        }

        @Override // io.flutter.plugins.imagepicker.e.i
        public void a(String str, int i8) {
            androidx.core.app.a.p(this.f12702a, new String[]{str}, i8);
        }

        @Override // io.flutter.plugins.imagepicker.e.i
        public boolean b() {
            return io.flutter.plugins.imagepicker.f.b(this.f12702a);
        }

        @Override // io.flutter.plugins.imagepicker.e.i
        public boolean c(String str) {
            return androidx.core.content.a.a(this.f12702a, str) == 0;
        }
    }

    class b implements g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f12703a;

        b(Activity activity) {
            this.f12703a = activity;
        }

        @Override // io.flutter.plugins.imagepicker.e.g
        public boolean a(Intent intent) {
            return intent.resolveActivity(this.f12703a.getPackageManager()) != null;
        }
    }

    class c implements f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f12704a;

        class a implements MediaScannerConnection.OnScanCompletedListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f12705a;

            a(h hVar) {
                this.f12705a = hVar;
            }

            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String str, Uri uri) {
                this.f12705a.a(str);
            }
        }

        c(Activity activity) {
            this.f12704a = activity;
        }

        @Override // io.flutter.plugins.imagepicker.e.f
        public Uri a(String str, File file) {
            return FileProvider.getUriForFile(this.f12704a, str, file);
        }

        @Override // io.flutter.plugins.imagepicker.e.f
        public void b(Uri uri, h hVar) {
            Activity activity = this.f12704a;
            String[] strArr = new String[1];
            strArr[0] = uri != null ? uri.getPath() : "";
            MediaScannerConnection.scanFile(activity, strArr, null, new a(hVar));
        }
    }

    class d implements h {
        d() {
        }

        @Override // io.flutter.plugins.imagepicker.e.h
        public void a(String str) throws Throwable {
            e.this.q(str, true);
        }
    }

    /* renamed from: io.flutter.plugins.imagepicker.e$e, reason: collision with other inner class name */
    class C0140e implements h {
        C0140e() {
        }

        @Override // io.flutter.plugins.imagepicker.e.h
        public void a(String str) {
            e.this.r(str);
        }
    }

    interface f {
        Uri a(String str, File file);

        void b(Uri uri, h hVar);
    }

    interface g {
        boolean a(Intent intent);
    }

    interface h {
        void a(String str);
    }

    interface i {
        void a(String str, int i8);

        boolean b();

        boolean c(String str);
    }

    e(Activity activity, File file, io.flutter.plugins.imagepicker.g gVar, k.d dVar, j jVar, io.flutter.plugins.imagepicker.d dVar2, i iVar, g gVar2, f fVar, io.flutter.plugins.imagepicker.c cVar) {
        this.f12690b = activity;
        this.f12691c = file;
        this.f12692d = gVar;
        this.f12689a = activity.getPackageName() + ".flutter.image_provider";
        this.f12700l = dVar;
        this.f12701m = jVar;
        this.f12694f = iVar;
        this.f12695g = gVar2;
        this.f12696h = fVar;
        this.f12697i = cVar;
        this.f12693e = dVar2;
    }

    public e(Activity activity, File file, io.flutter.plugins.imagepicker.g gVar, io.flutter.plugins.imagepicker.d dVar) {
        this(activity, file, gVar, null, null, dVar, new a(activity), new b(activity), new c(activity), new io.flutter.plugins.imagepicker.c());
    }

    private boolean B(j jVar, k.d dVar) {
        if (this.f12700l != null) {
            return false;
        }
        this.f12701m = jVar;
        this.f12700l = dVar;
        this.f12693e.a();
        return true;
    }

    private void E(Intent intent) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 22) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            return;
        }
        intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
        if (i8 >= 26) {
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        }
    }

    private void e() {
        this.f12701m = null;
        this.f12700l = null;
    }

    private File f(String str) {
        try {
            return File.createTempFile(UUID.randomUUID().toString(), str, this.f12691c);
        } catch (IOException e8) {
            throw new RuntimeException(e8);
        }
    }

    private File g() {
        return f(".jpg");
    }

    private File h() {
        return f(".mp4");
    }

    private void i(k.d dVar) {
        dVar.b("already_active", "Image picker is already active", null);
    }

    private void j(String str, String str2) {
        k.d dVar = this.f12700l;
        if (dVar == null) {
            this.f12693e.f(null, str, str2);
        } else {
            dVar.b(str, str2, null);
            e();
        }
    }

    private void k(String str) {
        k.d dVar = this.f12700l;
        if (dVar == null) {
            this.f12693e.f(str, null, null);
        } else {
            dVar.a(str);
            e();
        }
    }

    private void l(Intent intent, Uri uri) {
        Iterator<ResolveInfo> it = this.f12690b.getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            this.f12690b.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    private void m(int i8) {
        if (i8 != -1) {
            k(null);
            return;
        }
        f fVar = this.f12696h;
        Uri uri = this.f12699k;
        if (uri == null) {
            uri = Uri.parse(this.f12693e.c());
        }
        fVar.b(uri, new d());
    }

    private void n(int i8) {
        if (i8 != -1) {
            k(null);
            return;
        }
        f fVar = this.f12696h;
        Uri uri = this.f12699k;
        if (uri == null) {
            uri = Uri.parse(this.f12693e.c());
        }
        fVar.b(uri, new C0140e());
    }

    private void o(int i8, Intent intent) throws Throwable {
        if (i8 != -1 || intent == null) {
            k(null);
        } else {
            q(this.f12697i.c(this.f12690b, intent.getData()), false);
        }
    }

    private void p(int i8, Intent intent) {
        if (i8 != -1 || intent == null) {
            k(null);
        } else {
            r(this.f12697i.c(this.f12690b, intent.getData()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str, boolean z8) throws Throwable {
        j jVar = this.f12701m;
        if (jVar == null) {
            k(str);
            return;
        }
        String strH = this.f12692d.h(str, (Double) jVar.a("maxWidth"), (Double) this.f12701m.a("maxHeight"), (Integer) this.f12701m.a("imageQuality"));
        k(strH);
        if (strH == null || strH.equals(str) || !z8) {
            return;
        }
        new File(str).delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str) {
        k(str);
    }

    private void s() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        this.f12690b.startActivityForResult(intent, 2342);
    }

    private void t() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("video/*");
        this.f12690b.startActivityForResult(intent, 2352);
    }

    private void u() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (this.f12698j == io.flutter.plugins.imagepicker.a.FRONT) {
            E(intent);
        }
        if (!this.f12695g.a(intent)) {
            j("no_available_camera", "No cameras available for taking pictures.");
            return;
        }
        File fileG = g();
        this.f12699k = Uri.parse("file:" + fileG.getAbsolutePath());
        Uri uriA = this.f12696h.a(this.f12689a, fileG);
        intent.putExtra("output", uriA);
        l(intent, uriA);
        this.f12690b.startActivityForResult(intent, 2343);
    }

    private void v() {
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        j jVar = this.f12701m;
        if (jVar != null && jVar.a("maxDuration") != null) {
            intent.putExtra("android.intent.extra.durationLimit", ((Integer) this.f12701m.a("maxDuration")).intValue());
        }
        if (this.f12698j == io.flutter.plugins.imagepicker.a.FRONT) {
            E(intent);
        }
        if (!this.f12695g.a(intent)) {
            j("no_available_camera", "No cameras available for taking pictures.");
            return;
        }
        File fileH = h();
        this.f12699k = Uri.parse("file:" + fileH.getAbsolutePath());
        Uri uriA = this.f12696h.a(this.f12689a, fileH);
        intent.putExtra("output", uriA);
        l(intent, uriA);
        this.f12690b.startActivityForResult(intent, 2353);
    }

    private boolean x() {
        i iVar = this.f12694f;
        if (iVar == null) {
            return false;
        }
        return iVar.b();
    }

    void A(io.flutter.plugins.imagepicker.a aVar) {
        this.f12698j = aVar;
    }

    public void C(j jVar, k.d dVar) {
        if (!B(jVar, dVar)) {
            i(dVar);
        } else if (!x() || this.f12694f.c("android.permission.CAMERA")) {
            u();
        } else {
            this.f12694f.a("android.permission.CAMERA", 2345);
        }
    }

    public void D(j jVar, k.d dVar) {
        if (!B(jVar, dVar)) {
            i(dVar);
        } else if (!x() || this.f12694f.c("android.permission.CAMERA")) {
            v();
        } else {
            this.f12694f.a("android.permission.CAMERA", 2355);
        }
    }

    public void c(j jVar, k.d dVar) {
        if (!B(jVar, dVar)) {
            i(dVar);
        } else if (this.f12694f.c("android.permission.READ_EXTERNAL_STORAGE")) {
            s();
        } else {
            this.f12694f.a("android.permission.READ_EXTERNAL_STORAGE", 2344);
        }
    }

    public void d(j jVar, k.d dVar) {
        if (!B(jVar, dVar)) {
            i(dVar);
        } else if (this.f12694f.c("android.permission.READ_EXTERNAL_STORAGE")) {
            t();
        } else {
            this.f12694f.a("android.permission.READ_EXTERNAL_STORAGE", 2354);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
    
        if (r6 != 2355) goto L31;
     */
    @Override // i5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onRequestPermissionsResult(int r6, java.lang.String[] r7, int[] r8) {
        /*
            r5 = this;
            int r7 = r8.length
            r0 = 1
            r1 = 0
            if (r7 <= 0) goto Lb
            r7 = r8[r1]
            if (r7 != 0) goto Lb
            r7 = 1
            goto Lc
        Lb:
            r7 = 0
        Lc:
            r8 = 2355(0x933, float:3.3E-42)
            r2 = 2354(0x932, float:3.299E-42)
            r3 = 2345(0x929, float:3.286E-42)
            r4 = 2344(0x928, float:3.285E-42)
            if (r6 == r4) goto L2f
            if (r6 == r3) goto L29
            if (r6 == r2) goto L23
            if (r6 == r8) goto L1d
            return r1
        L1d:
            if (r7 == 0) goto L34
            r5.v()
            goto L34
        L23:
            if (r7 == 0) goto L34
            r5.t()
            goto L34
        L29:
            if (r7 == 0) goto L34
            r5.u()
            goto L34
        L2f:
            if (r7 == 0) goto L34
            r5.s()
        L34:
            if (r7 != 0) goto L4b
            if (r6 == r4) goto L44
            if (r6 == r3) goto L3f
            if (r6 == r2) goto L44
            if (r6 == r8) goto L3f
            goto L4b
        L3f:
            java.lang.String r6 = "camera_access_denied"
            java.lang.String r7 = "The user did not allow camera access."
            goto L48
        L44:
            java.lang.String r6 = "photo_access_denied"
            java.lang.String r7 = "The user did not allow photo access."
        L48:
            r5.j(r6, r7)
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.e.onRequestPermissionsResult(int, java.lang.String[], int[]):boolean");
    }

    @Override // i5.m
    public boolean w(int i8, int i9, Intent intent) throws Throwable {
        if (i8 == 2342) {
            o(i9, intent);
            return true;
        }
        if (i8 == 2343) {
            m(i9);
            return true;
        }
        if (i8 == 2352) {
            p(i9, intent);
            return true;
        }
        if (i8 != 2353) {
            return false;
        }
        n(i9);
        return true;
    }

    void y(k.d dVar) {
        Map<String, Object> mapB = this.f12693e.b();
        String str = (String) mapB.get("path");
        if (str != null) {
            mapB.put("path", this.f12692d.h(str, (Double) mapB.get("maxWidth"), (Double) mapB.get("maxHeight"), Integer.valueOf(mapB.get("imageQuality") == null ? 100 : ((Integer) mapB.get("imageQuality")).intValue())));
        }
        if (mapB.isEmpty()) {
            mapB = null;
        }
        dVar.a(mapB);
        this.f12693e.a();
    }

    void z() {
        j jVar = this.f12701m;
        if (jVar == null) {
            return;
        }
        this.f12693e.g(jVar.f12313a);
        this.f12693e.d(this.f12701m);
        Uri uri = this.f12699k;
        if (uri != null) {
            this.f12693e.e(uri);
        }
    }
}
