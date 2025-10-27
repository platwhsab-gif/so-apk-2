package l5;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.g0;
import io.flutter.embedding.engine.systemchannels.i;
import java.io.FileNotFoundException;
import java.util.List;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f14341a;

    /* renamed from: b, reason: collision with root package name */
    private final io.flutter.embedding.engine.systemchannels.i f14342b;

    /* renamed from: c, reason: collision with root package name */
    private final d f14343c;

    /* renamed from: d, reason: collision with root package name */
    private i.j f14344d;

    /* renamed from: e, reason: collision with root package name */
    private int f14345e;

    /* renamed from: f, reason: collision with root package name */
    final i.h f14346f;

    class a implements i.h {
        a() {
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void a() {
            b.this.r();
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void b(List<i.l> list) {
            b.this.x(list);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void c(String str) {
            b.this.t(str);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void d(i.j jVar) {
            b.this.z(jVar);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void e(i.EnumC0138i enumC0138i) {
            b.this.q(enumC0138i);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void f(i.k kVar) {
            b.this.w(kVar);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void g() {
            b.this.v();
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void h() {
            b.this.s();
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void i(int i8) {
            b.this.y(i8);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void j(i.c cVar) {
            b.this.u(cVar);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public void k(i.g gVar) {
            b.this.B(gVar);
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public boolean l() {
            return b.this.n();
        }

        @Override // io.flutter.embedding.engine.systemchannels.i.h
        public CharSequence m(i.e eVar) {
            return b.this.p(eVar);
        }
    }

    /* renamed from: l5.b$b, reason: collision with other inner class name */
    class ViewOnSystemUiVisibilityChangeListenerC0172b implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC0172b() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i8) {
            io.flutter.embedding.engine.systemchannels.i iVar;
            boolean z8;
            if ((i8 & 4) == 0) {
                iVar = b.this.f14342b;
                z8 = false;
            } else {
                iVar = b.this.f14342b;
                z8 = true;
            }
            iVar.m(z8);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14349a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14350b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f14351c;

        static {
            int[] iArr = new int[i.d.values().length];
            f14351c = iArr;
            try {
                iArr[i.d.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14351c[i.d.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[i.l.values().length];
            f14350b = iArr2;
            try {
                iArr2[i.l.TOP_OVERLAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14350b[i.l.BOTTOM_OVERLAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[i.g.values().length];
            f14349a = iArr3;
            try {
                iArr3[i.g.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14349a[i.g.LIGHT_IMPACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14349a[i.g.MEDIUM_IMPACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14349a[i.g.HEAVY_IMPACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14349a[i.g.SELECTION_CLICK.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public interface d {
        boolean a();
    }

    public b(Activity activity, io.flutter.embedding.engine.systemchannels.i iVar, d dVar) {
        a aVar = new a();
        this.f14346f = aVar;
        this.f14341a = activity;
        this.f14342b = iVar;
        iVar.l(aVar);
        this.f14343c = dVar;
        this.f14345e = 1280;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        ClipDescription primaryClipDescription;
        ClipboardManager clipboardManager = (ClipboardManager) this.f14341a.getSystemService("clipboard");
        if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence p(i.e eVar) {
        ClipboardManager clipboardManager = (ClipboardManager) this.f14341a.getSystemService("clipboard");
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            if (primaryClip == null) {
                return null;
            }
            if (eVar != null && eVar != i.e.PLAIN_TEXT) {
                return null;
            }
            ClipData.Item itemAt = primaryClip.getItemAt(0);
            if (itemAt.getUri() != null) {
                this.f14341a.getContentResolver().openTypedAssetFileDescriptor(itemAt.getUri(), "text/*", null);
            }
            return itemAt.coerceToText(this.f14341a);
        } catch (FileNotFoundException unused) {
            return null;
        } catch (SecurityException e8) {
            u4.b.g("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e8);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(i.EnumC0138i enumC0138i) {
        if (enumC0138i == i.EnumC0138i.CLICK) {
            this.f14341a.getWindow().getDecorView().playSoundEffect(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void r() {
        d dVar = this.f14343c;
        if (dVar == null || !dVar.a()) {
            Activity activity = this.f14341a;
            if (activity instanceof androidx.activity.c) {
                ((androidx.activity.c) activity).f().c();
            } else {
                activity.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str) {
        ((ClipboardManager) this.f14341a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(i.c cVar) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 21) {
            return;
        }
        if (i8 < 28 && i8 > 21) {
            this.f14341a.setTaskDescription(new ActivityManager.TaskDescription(cVar.f12528b, (Bitmap) null, cVar.f12527a));
        }
        if (i8 >= 28) {
            this.f14341a.setTaskDescription(new ActivityManager.TaskDescription(cVar.f12528b, 0, cVar.f12527a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.f14341a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC0172b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(i.k kVar) {
        int i8;
        if (kVar == i.k.LEAN_BACK && Build.VERSION.SDK_INT >= 16) {
            i8 = 1798;
        } else if (kVar == i.k.IMMERSIVE && Build.VERSION.SDK_INT >= 19) {
            i8 = 3846;
        } else if (kVar == i.k.IMMERSIVE_STICKY && Build.VERSION.SDK_INT >= 19) {
            i8 = 5894;
        } else if (kVar != i.k.EDGE_TO_EDGE || Build.VERSION.SDK_INT < 29) {
            return;
        } else {
            i8 = 1792;
        }
        this.f14345e = i8;
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(List<i.l> list) {
        int i8 = (list.size() != 0 || Build.VERSION.SDK_INT < 19) ? 1798 : 5894;
        for (int i9 = 0; i9 < list.size(); i9++) {
            int i10 = c.f14350b[list.get(i9).ordinal()];
            if (i10 == 1) {
                i8 &= -5;
            } else if (i10 == 2) {
                i8 = i8 & (-513) & (-3);
            }
        }
        this.f14345e = i8;
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(int i8) {
        this.f14341a.setRequestedOrientation(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(i.j jVar) {
        Window window = this.f14341a.getWindow();
        g0 g0Var = new g0(window, window.getDecorView());
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            i.d dVar = jVar.f12530b;
            if (dVar != null) {
                int i9 = c.f14351c[dVar.ordinal()];
                if (i9 == 1) {
                    g0Var.b(true);
                } else if (i9 == 2) {
                    g0Var.b(false);
                }
            }
            Integer num = jVar.f12529a;
            if (num != null) {
                window.setStatusBarColor(num.intValue());
            }
        }
        Boolean bool = jVar.f12531c;
        if (bool != null && i8 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i8 >= 26) {
            i.d dVar2 = jVar.f12533e;
            if (dVar2 != null) {
                int i10 = c.f14351c[dVar2.ordinal()];
                if (i10 == 1) {
                    g0Var.a(true);
                } else if (i10 == 2) {
                    g0Var.a(false);
                }
            }
            Integer num2 = jVar.f12532d;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        if (jVar.f12534f != null && i8 >= 28) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(134217728);
            window.setNavigationBarDividerColor(jVar.f12534f.intValue());
        }
        Boolean bool2 = jVar.f12535g;
        if (bool2 != null && i8 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f14344d = jVar;
    }

    public void A() {
        this.f14341a.getWindow().getDecorView().setSystemUiVisibility(this.f14345e);
        i.j jVar = this.f14344d;
        if (jVar != null) {
            z(jVar);
        }
    }

    void B(i.g gVar) {
        int i8;
        View decorView = this.f14341a.getWindow().getDecorView();
        int i9 = c.f14349a[gVar.ordinal()];
        int i10 = 1;
        if (i9 != 1) {
            if (i9 != 2) {
                i10 = 3;
                if (i9 != 3) {
                    i10 = 4;
                    if (i9 != 4) {
                        if (i9 != 5 || Build.VERSION.SDK_INT < 21) {
                            return;
                        }
                    } else if (Build.VERSION.SDK_INT < 23) {
                        return;
                    } else {
                        i8 = 6;
                    }
                }
            }
            decorView.performHapticFeedback(i10);
            return;
        }
        i8 = 0;
        decorView.performHapticFeedback(i8);
    }

    public void o() {
        this.f14342b.l(null);
    }
}
