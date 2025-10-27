package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.w0;
import androidx.core.view.a0;
import androidx.core.view.e0;
import androidx.core.view.f;
import androidx.core.view.v;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import g.b;
import g.f;
import java.lang.Thread;
import java.util.List;
import n.h;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
class e extends androidx.appcompat.app.d implements e.a, LayoutInflater.Factory2 {

    /* renamed from: h0, reason: collision with root package name */
    private static final m.g<String, Integer> f751h0 = new m.g<>();

    /* renamed from: i0, reason: collision with root package name */
    private static final boolean f752i0;

    /* renamed from: j0, reason: collision with root package name */
    private static final int[] f753j0;

    /* renamed from: k0, reason: collision with root package name */
    private static final boolean f754k0;

    /* renamed from: l0, reason: collision with root package name */
    private static final boolean f755l0;

    /* renamed from: m0, reason: collision with root package name */
    private static boolean f756m0;
    private boolean A;
    ViewGroup B;
    private TextView C;
    private View D;
    private boolean E;
    private boolean F;
    boolean G;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    private boolean L;
    private t[] M;
    private t N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    boolean S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private p X;
    private p Y;
    boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    int f757a0;

    /* renamed from: b0, reason: collision with root package name */
    private final Runnable f758b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f759c0;

    /* renamed from: d0, reason: collision with root package name */
    private Rect f760d0;

    /* renamed from: e0, reason: collision with root package name */
    private Rect f761e0;

    /* renamed from: f0, reason: collision with root package name */
    private androidx.appcompat.app.f f762f0;

    /* renamed from: g0, reason: collision with root package name */
    private androidx.appcompat.app.g f763g0;

    /* renamed from: j, reason: collision with root package name */
    final Object f764j;

    /* renamed from: k, reason: collision with root package name */
    final Context f765k;

    /* renamed from: l, reason: collision with root package name */
    Window f766l;

    /* renamed from: m, reason: collision with root package name */
    private n f767m;

    /* renamed from: n, reason: collision with root package name */
    final d.a f768n;

    /* renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f769o;

    /* renamed from: p, reason: collision with root package name */
    MenuInflater f770p;

    /* renamed from: q, reason: collision with root package name */
    private CharSequence f771q;

    /* renamed from: r, reason: collision with root package name */
    private c0 f772r;

    /* renamed from: s, reason: collision with root package name */
    private h f773s;

    /* renamed from: t, reason: collision with root package name */
    private u f774t;

    /* renamed from: u, reason: collision with root package name */
    g.b f775u;

    /* renamed from: v, reason: collision with root package name */
    ActionBarContextView f776v;

    /* renamed from: w, reason: collision with root package name */
    PopupWindow f777w;

    /* renamed from: x, reason: collision with root package name */
    Runnable f778x;

    /* renamed from: y, reason: collision with root package name */
    a0 f779y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f780z;

    class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f781a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f781a = uncaughtExceptionHandler;
        }

        private boolean a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!a(th)) {
                this.f781a.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f781a.uncaughtException(thread, notFoundException);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            if ((eVar.f757a0 & 1) != 0) {
                eVar.W(0);
            }
            e eVar2 = e.this;
            if ((eVar2.f757a0 & 4096) != 0) {
                eVar2.W(108);
            }
            e eVar3 = e.this;
            eVar3.Z = false;
            eVar3.f757a0 = 0;
        }
    }

    class c implements androidx.core.view.p {
        c() {
        }

        @Override // androidx.core.view.p
        public e0 a(View view, e0 e0Var) {
            int iK = e0Var.k();
            int iN0 = e.this.N0(e0Var, null);
            if (iK != iN0) {
                e0Var = e0Var.o(e0Var.i(), iN0, e0Var.j(), e0Var.h());
            }
            return v.K(view, e0Var);
        }
    }

    class d implements g0.a {
        d() {
        }

        @Override // androidx.appcompat.widget.g0.a
        public void a(Rect rect) {
            rect.top = e.this.N0(null, rect);
        }
    }

    /* renamed from: androidx.appcompat.app.e$e, reason: collision with other inner class name */
    class C0018e implements ContentFrameLayout.a {
        C0018e() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            e.this.U();
        }
    }

    class f implements Runnable {

        class a extends androidx.core.view.c0 {
            a() {
            }

            @Override // androidx.core.view.b0
            public void b(View view) {
                e.this.f776v.setAlpha(1.0f);
                e.this.f779y.f(null);
                e.this.f779y = null;
            }

            @Override // androidx.core.view.c0, androidx.core.view.b0
            public void c(View view) {
                e.this.f776v.setVisibility(0);
            }
        }

        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.f777w.showAtLocation(eVar.f776v, 55, 0, 0);
            e.this.X();
            if (!e.this.F0()) {
                e.this.f776v.setAlpha(1.0f);
                e.this.f776v.setVisibility(0);
            } else {
                e.this.f776v.setAlpha(0.0f);
                e eVar2 = e.this;
                eVar2.f779y = v.c(eVar2.f776v).a(1.0f);
                e.this.f779y.f(new a());
            }
        }
    }

    class g extends androidx.core.view.c0 {
        g() {
        }

        @Override // androidx.core.view.b0
        public void b(View view) {
            e.this.f776v.setAlpha(1.0f);
            e.this.f779y.f(null);
            e.this.f779y = null;
        }

        @Override // androidx.core.view.c0, androidx.core.view.b0
        public void c(View view) {
            e.this.f776v.setVisibility(0);
            e.this.f776v.sendAccessibilityEvent(32);
            if (e.this.f776v.getParent() instanceof View) {
                v.Q((View) e.this.f776v.getParent());
            }
        }
    }

    private final class h implements j.a {
        h() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z8) {
            e.this.N(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackH0 = e.this.h0();
            if (callbackH0 == null) {
                return true;
            }
            callbackH0.onMenuOpened(108, eVar);
            return true;
        }
    }

    class i implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private b.a f790a;

        class a extends androidx.core.view.c0 {
            a() {
            }

            @Override // androidx.core.view.b0
            public void b(View view) {
                e.this.f776v.setVisibility(8);
                e eVar = e.this;
                PopupWindow popupWindow = eVar.f777w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (eVar.f776v.getParent() instanceof View) {
                    v.Q((View) e.this.f776v.getParent());
                }
                e.this.f776v.k();
                e.this.f779y.f(null);
                e eVar2 = e.this;
                eVar2.f779y = null;
                v.Q(eVar2.B);
            }
        }

        public i(b.a aVar) {
            this.f790a = aVar;
        }

        @Override // g.b.a
        public boolean a(g.b bVar, MenuItem menuItem) {
            return this.f790a.a(bVar, menuItem);
        }

        @Override // g.b.a
        public void b(g.b bVar) {
            this.f790a.b(bVar);
            e eVar = e.this;
            if (eVar.f777w != null) {
                eVar.f766l.getDecorView().removeCallbacks(e.this.f778x);
            }
            e eVar2 = e.this;
            if (eVar2.f776v != null) {
                eVar2.X();
                e eVar3 = e.this;
                eVar3.f779y = v.c(eVar3.f776v).a(0.0f);
                e.this.f779y.f(new a());
            }
            e eVar4 = e.this;
            d.a aVar = eVar4.f768n;
            if (aVar != null) {
                aVar.b(eVar4.f775u);
            }
            e eVar5 = e.this;
            eVar5.f775u = null;
            v.Q(eVar5.B);
        }

        @Override // g.b.a
        public boolean c(g.b bVar, Menu menu) {
            v.Q(e.this.B);
            return this.f790a.c(bVar, menu);
        }

        @Override // g.b.a
        public boolean d(g.b bVar, Menu menu) {
            return this.f790a.d(bVar, menu);
        }
    }

    static class j {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i8 = configuration.densityDpi;
            int i9 = configuration2.densityDpi;
            if (i8 != i9) {
                configuration3.densityDpi = i9;
            }
        }
    }

    static class k {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i8 = configuration.colorMode & 3;
            int i9 = configuration2.colorMode;
            if (i8 != (i9 & 3)) {
                configuration3.colorMode |= i9 & 3;
            }
            int i10 = configuration.colorMode & 12;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 12)) {
                configuration3.colorMode |= i11 & 12;
            }
        }
    }

    class n extends g.i {
        n(Window.Callback callback) {
            super(callback);
        }

        final ActionMode b(ActionMode.Callback callback) {
            f.a aVar = new f.a(e.this.f765k, callback);
            g.b bVarH0 = e.this.H0(aVar);
            if (bVarH0 != null) {
                return aVar.e(bVarH0);
            }
            return null;
        }

        @Override // g.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return e.this.V(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // g.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || e.this.t0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // g.i, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // g.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i8, Menu menu) {
            if (i8 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i8, menu);
            }
            return false;
        }

        @Override // g.i, android.view.Window.Callback
        public boolean onMenuOpened(int i8, Menu menu) {
            super.onMenuOpened(i8, menu);
            e.this.w0(i8);
            return true;
        }

        @Override // g.i, android.view.Window.Callback
        public void onPanelClosed(int i8, Menu menu) {
            super.onPanelClosed(i8, menu);
            e.this.x0(i8);
        }

        @Override // g.i, android.view.Window.Callback
        public boolean onPreparePanel(int i8, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i8 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.a0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i8, view, menu);
            if (eVar != null) {
                eVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // g.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i8) {
            androidx.appcompat.view.menu.e eVar;
            t tVarF0 = e.this.f0(0, true);
            if (tVarF0 == null || (eVar = tVarF0.f811j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i8);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i8);
            }
        }

        @Override // g.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return e.this.o0() ? b(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // g.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i8) {
            return (e.this.o0() && i8 == 0) ? b(callback) : super.onWindowStartingActionMode(callback, i8);
        }
    }

    private class o extends p {

        /* renamed from: c, reason: collision with root package name */
        private final PowerManager f794c;

        o(Context context) {
            super();
            this.f794c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.e.p
        IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.e.p
        public int c() {
            return (Build.VERSION.SDK_INT < 21 || !k.a(this.f794c)) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.e.p
        public void d() {
            e.this.H();
        }
    }

    abstract class p {

        /* renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f796a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                p.this.d();
            }
        }

        p() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f796a;
            if (broadcastReceiver != null) {
                try {
                    e.this.f765k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f796a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f796a == null) {
                this.f796a = new a();
            }
            e.this.f765k.registerReceiver(this.f796a, intentFilterB);
        }
    }

    private class q extends p {

        /* renamed from: c, reason: collision with root package name */
        private final androidx.appcompat.app.k f799c;

        q(androidx.appcompat.app.k kVar) {
            super();
            this.f799c = kVar;
        }

        @Override // androidx.appcompat.app.e.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.e.p
        public int c() {
            return this.f799c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.e.p
        public void d() {
            e.this.H();
        }
    }

    private static class r {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    private class s extends ContentFrameLayout {
        public s(Context context) {
            super(context);
        }

        private boolean c(int i8, int i9) {
            return i8 < -5 || i9 < -5 || i8 > getWidth() + 5 || i9 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return e.this.V(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !c((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            e.this.P(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i8) {
            setBackgroundDrawable(e.a.d(getContext(), i8));
        }
    }

    protected static final class t {

        /* renamed from: a, reason: collision with root package name */
        int f802a;

        /* renamed from: b, reason: collision with root package name */
        int f803b;

        /* renamed from: c, reason: collision with root package name */
        int f804c;

        /* renamed from: d, reason: collision with root package name */
        int f805d;

        /* renamed from: e, reason: collision with root package name */
        int f806e;

        /* renamed from: f, reason: collision with root package name */
        int f807f;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f808g;

        /* renamed from: h, reason: collision with root package name */
        View f809h;

        /* renamed from: i, reason: collision with root package name */
        View f810i;

        /* renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f811j;

        /* renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f812k;

        /* renamed from: l, reason: collision with root package name */
        Context f813l;

        /* renamed from: m, reason: collision with root package name */
        boolean f814m;

        /* renamed from: n, reason: collision with root package name */
        boolean f815n;

        /* renamed from: o, reason: collision with root package name */
        boolean f816o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f817p;

        /* renamed from: q, reason: collision with root package name */
        boolean f818q = false;

        /* renamed from: r, reason: collision with root package name */
        boolean f819r;

        /* renamed from: s, reason: collision with root package name */
        Bundle f820s;

        t(int i8) {
            this.f802a = i8;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f811j == null) {
                return null;
            }
            if (this.f812k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f813l, R.layout.abc_list_menu_item_layout);
                this.f812k = cVar;
                cVar.g(aVar);
                this.f811j.b(this.f812k);
            }
            return this.f812k.i(this.f808g);
        }

        public boolean b() {
            if (this.f809h == null) {
                return false;
            }
            return this.f810i != null || this.f812k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f811j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.O(this.f812k);
            }
            this.f811j = eVar;
            if (eVar == null || (cVar = this.f812k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true);
            int i8 = typedValue.resourceId;
            if (i8 != 0) {
                themeNewTheme.applyStyle(i8, true);
            }
            themeNewTheme.resolveAttribute(R.attr.panelMenuListTheme, typedValue, true);
            int i9 = typedValue.resourceId;
            if (i9 == 0) {
                i9 = R.style.Theme_AppCompat_CompactMenu;
            }
            themeNewTheme.applyStyle(i9, true);
            g.d dVar = new g.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f813l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(R.styleable.AppCompatTheme);
            this.f803b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AppCompatTheme_panelBackground, 0);
            this.f807f = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class u implements j.a {
        u() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z8) {
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            boolean z9 = eVarD != eVar;
            e eVar2 = e.this;
            if (z9) {
                eVar = eVarD;
            }
            t tVarA0 = eVar2.a0(eVar);
            if (tVarA0 != null) {
                if (!z9) {
                    e.this.Q(tVarA0, z8);
                } else {
                    e.this.M(tVarA0.f802a, tVarA0, eVarD);
                    e.this.Q(tVarA0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackH0;
            if (eVar != eVar.D()) {
                return true;
            }
            e eVar2 = e.this;
            if (!eVar2.G || (callbackH0 = eVar2.h0()) == null || e.this.S) {
                return true;
            }
            callbackH0.onMenuOpened(108, eVar);
            return true;
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        boolean z8 = i8 < 21;
        f752i0 = z8;
        f753j0 = new int[]{android.R.attr.windowBackground};
        f754k0 = !"robolectric".equals(Build.FINGERPRINT);
        f755l0 = i8 >= 17;
        if (!z8 || f756m0) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
        f756m0 = true;
    }

    e(Activity activity, d.a aVar) {
        this(activity, null, aVar, activity);
    }

    e(Dialog dialog, d.a aVar) {
        this(dialog.getContext(), dialog.getWindow(), aVar, dialog);
    }

    private e(Context context, Window window, d.a aVar, Object obj) {
        m.g<String, Integer> gVar;
        Integer num;
        androidx.appcompat.app.c cVarK0;
        this.f779y = null;
        this.f780z = true;
        this.T = -100;
        this.f758b0 = new b();
        this.f765k = context;
        this.f768n = aVar;
        this.f764j = obj;
        if (this.T == -100 && (obj instanceof Dialog) && (cVarK0 = K0()) != null) {
            this.T = cVarK0.x().k();
        }
        if (this.T == -100 && (num = (gVar = f751h0).get(obj.getClass().getName())) != null) {
            this.T = num.intValue();
            gVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            K(window);
        }
        androidx.appcompat.widget.j.h();
    }

    private boolean B0(t tVar, int i8, KeyEvent keyEvent, int i9) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((tVar.f814m || C0(tVar, keyEvent)) && (eVar = tVar.f811j) != null) {
            zPerformShortcut = eVar.performShortcut(i8, keyEvent, i9);
        }
        if (zPerformShortcut && (i9 & 1) == 0 && this.f772r == null) {
            Q(tVar, true);
        }
        return zPerformShortcut;
    }

    private boolean C0(t tVar, KeyEvent keyEvent) {
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        if (this.S) {
            return false;
        }
        if (tVar.f814m) {
            return true;
        }
        t tVar2 = this.N;
        if (tVar2 != null && tVar2 != tVar) {
            Q(tVar2, false);
        }
        Window.Callback callbackH0 = h0();
        if (callbackH0 != null) {
            tVar.f810i = callbackH0.onCreatePanelView(tVar.f802a);
        }
        int i8 = tVar.f802a;
        boolean z8 = i8 == 0 || i8 == 108;
        if (z8 && (c0Var3 = this.f772r) != null) {
            c0Var3.c();
        }
        if (tVar.f810i == null && (!z8 || !(A0() instanceof androidx.appcompat.app.i))) {
            androidx.appcompat.view.menu.e eVar = tVar.f811j;
            if (eVar == null || tVar.f819r) {
                if (eVar == null && (!l0(tVar) || tVar.f811j == null)) {
                    return false;
                }
                if (z8 && this.f772r != null) {
                    if (this.f773s == null) {
                        this.f773s = new h();
                    }
                    this.f772r.a(tVar.f811j, this.f773s);
                }
                tVar.f811j.d0();
                if (!callbackH0.onCreatePanelMenu(tVar.f802a, tVar.f811j)) {
                    tVar.c(null);
                    if (z8 && (c0Var = this.f772r) != null) {
                        c0Var.a(null, this.f773s);
                    }
                    return false;
                }
                tVar.f819r = false;
            }
            tVar.f811j.d0();
            Bundle bundle = tVar.f820s;
            if (bundle != null) {
                tVar.f811j.P(bundle);
                tVar.f820s = null;
            }
            if (!callbackH0.onPreparePanel(0, tVar.f810i, tVar.f811j)) {
                if (z8 && (c0Var2 = this.f772r) != null) {
                    c0Var2.a(null, this.f773s);
                }
                tVar.f811j.c0();
                return false;
            }
            boolean z9 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            tVar.f817p = z9;
            tVar.f811j.setQwertyMode(z9);
            tVar.f811j.c0();
        }
        tVar.f814m = true;
        tVar.f815n = false;
        this.N = tVar;
        return true;
    }

    private void D0(boolean z8) {
        c0 c0Var = this.f772r;
        if (c0Var == null || !c0Var.d() || (ViewConfiguration.get(this.f765k).hasPermanentMenuKey() && !this.f772r.e())) {
            t tVarF0 = f0(0, true);
            tVarF0.f818q = true;
            Q(tVarF0, false);
            z0(tVarF0, null);
            return;
        }
        Window.Callback callbackH0 = h0();
        if (this.f772r.b() && z8) {
            this.f772r.f();
            if (this.S) {
                return;
            }
            callbackH0.onPanelClosed(108, f0(0, true).f811j);
            return;
        }
        if (callbackH0 == null || this.S) {
            return;
        }
        if (this.Z && (this.f757a0 & 1) != 0) {
            this.f766l.getDecorView().removeCallbacks(this.f758b0);
            this.f758b0.run();
        }
        t tVarF02 = f0(0, true);
        androidx.appcompat.view.menu.e eVar = tVarF02.f811j;
        if (eVar == null || tVarF02.f819r || !callbackH0.onPreparePanel(0, tVarF02.f810i, eVar)) {
            return;
        }
        callbackH0.onMenuOpened(108, tVarF02.f811j);
        this.f772r.g();
    }

    private int E0(int i8) {
        if (i8 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i8 != 9) {
            return i8;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean G0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f766l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || v.D((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private boolean I(boolean z8) throws IllegalArgumentException {
        if (this.S) {
            return false;
        }
        int iL = L();
        boolean zL0 = L0(p0(this.f765k, iL), z8);
        if (iL == 0) {
            e0(this.f765k).e();
        } else {
            p pVar = this.X;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iL == 3) {
            d0(this.f765k).e();
        } else {
            p pVar2 = this.Y;
            if (pVar2 != null) {
                pVar2.a();
            }
        }
        return zL0;
    }

    private void J() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(android.R.id.content);
        View decorView = this.f766l.getDecorView();
        contentFrameLayout.b(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f765k.obtainStyledAttributes(R.styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i8 = R.styleable.AppCompatTheme_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            typedArrayObtainStyledAttributes.getValue(i8, contentFrameLayout.getFixedWidthMajor());
        }
        int i9 = R.styleable.AppCompatTheme_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            typedArrayObtainStyledAttributes.getValue(i9, contentFrameLayout.getFixedWidthMinor());
        }
        int i10 = R.styleable.AppCompatTheme_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            typedArrayObtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedHeightMajor());
        }
        int i11 = R.styleable.AppCompatTheme_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            typedArrayObtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void J0() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void K(Window window) {
        if (this.f766l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f767m = nVar;
        window.setCallback(nVar);
        w0 w0VarT = w0.t(this.f765k, null, f753j0);
        Drawable drawableG = w0VarT.g(0);
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        w0VarT.v();
        this.f766l = window;
    }

    private androidx.appcompat.app.c K0() {
        for (Context baseContext = this.f765k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private int L() {
        int i8 = this.T;
        return i8 != -100 ? i8 : androidx.appcompat.app.d.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean L0(int r7, boolean r8) throws java.lang.IllegalArgumentException {
        /*
            r6 = this;
            android.content.Context r0 = r6.f765k
            r1 = 0
            android.content.res.Configuration r0 = r6.R(r0, r7, r1)
            boolean r2 = r6.n0()
            android.content.Context r3 = r6.f765k
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.uiMode
            r3 = r3 & 48
            int r0 = r0.uiMode
            r0 = r0 & 48
            r4 = 1
            if (r3 == r0) goto L47
            if (r8 == 0) goto L47
            if (r2 != 0) goto L47
            boolean r8 = r6.P
            if (r8 == 0) goto L47
            boolean r8 = androidx.appcompat.app.e.f754k0
            if (r8 != 0) goto L30
            boolean r8 = r6.Q
            if (r8 == 0) goto L47
        L30:
            java.lang.Object r8 = r6.f764j
            boolean r5 = r8 instanceof android.app.Activity
            if (r5 == 0) goto L47
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r8 = r8.isChild()
            if (r8 != 0) goto L47
            java.lang.Object r8 = r6.f764j
            android.app.Activity r8 = (android.app.Activity) r8
            androidx.core.app.a.o(r8)
            r8 = 1
            goto L48
        L47:
            r8 = 0
        L48:
            if (r8 != 0) goto L50
            if (r3 == r0) goto L50
            r6.M0(r0, r2, r1)
            goto L51
        L50:
            r4 = r8
        L51:
            if (r4 == 0) goto L5e
            java.lang.Object r8 = r6.f764j
            boolean r0 = r8 instanceof androidx.appcompat.app.c
            if (r0 == 0) goto L5e
            androidx.appcompat.app.c r8 = (androidx.appcompat.app.c) r8
            r8.B(r7)
        L5e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.L0(int, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void M0(int i8, boolean z8, Configuration configuration) throws IllegalArgumentException {
        Resources resources = this.f765k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i8 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 26) {
            androidx.appcompat.app.h.a(resources);
        }
        int i10 = this.U;
        if (i10 != 0) {
            this.f765k.setTheme(i10);
            if (i9 >= 23) {
                this.f765k.getTheme().applyStyle(this.U, true);
            }
        }
        if (z8) {
            Object obj = this.f764j;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof LifecycleOwner) {
                    if (!((LifecycleOwner) activity).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        return;
                    }
                } else if (!this.R) {
                    return;
                }
                activity.onConfigurationChanged(configuration2);
            }
        }
    }

    private void O() {
        p pVar = this.X;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.Y;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    private void O0(View view) {
        Context context;
        int i8;
        if ((v.z(view) & 8192) != 0) {
            context = this.f765k;
            i8 = R.color.abc_decor_view_status_guard_light;
        } else {
            context = this.f765k;
            i8 = R.color.abc_decor_view_status_guard;
        }
        view.setBackgroundColor(androidx.core.content.a.c(context, i8));
    }

    private Configuration R(Context context, int i8, Configuration configuration) {
        int i9 = i8 != 1 ? i8 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i9 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    private ViewGroup S() throws SecurityException, IllegalArgumentException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f765k.obtainStyledAttributes(R.styleable.AppCompatTheme);
        int i8 = R.styleable.AppCompatTheme_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i8)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowNoTitle, false)) {
            z(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i8, false)) {
            z(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            z(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            z(10);
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        Z();
        this.f766l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f765k);
        if (this.K) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.I ? R.layout.abc_screen_simple_overlay_action_mode : R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.H = false;
            this.G = false;
        } else if (this.G) {
            TypedValue typedValue = new TypedValue();
            this.f765k.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new g.d(this.f765k, typedValue.resourceId) : this.f765k).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
            c0 c0Var = (c0) viewGroup.findViewById(R.id.decor_content_parent);
            this.f772r = c0Var;
            c0Var.setWindowCallback(h0());
            if (this.H) {
                this.f772r.h(109);
            }
            if (this.E) {
                this.f772r.h(2);
            }
            if (this.F) {
                this.f772r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            v.b0(viewGroup, new c());
        } else if (viewGroup instanceof g0) {
            ((g0) viewGroup).setOnFitSystemWindowsListener(new d());
        }
        if (this.f772r == null) {
            this.C = (TextView) viewGroup.findViewById(R.id.title);
        }
        c1.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f766l.findViewById(android.R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(android.R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f766l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C0018e());
        return viewGroup;
    }

    private void Y() {
        if (this.A) {
            return;
        }
        this.B = S();
        CharSequence charSequenceG0 = g0();
        if (!TextUtils.isEmpty(charSequenceG0)) {
            c0 c0Var = this.f772r;
            if (c0Var != null) {
                c0Var.setWindowTitle(charSequenceG0);
            } else if (A0() != null) {
                A0().t(charSequenceG0);
            } else {
                TextView textView = this.C;
                if (textView != null) {
                    textView.setText(charSequenceG0);
                }
            }
        }
        J();
        y0(this.B);
        this.A = true;
        t tVarF0 = f0(0, false);
        if (this.S) {
            return;
        }
        if (tVarF0 == null || tVarF0.f811j == null) {
            m0(108);
        }
    }

    private void Z() {
        if (this.f766l == null) {
            Object obj = this.f764j;
            if (obj instanceof Activity) {
                K(((Activity) obj).getWindow());
            }
        }
        if (this.f766l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration b0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f8 = configuration.fontScale;
            float f9 = configuration2.fontScale;
            if (f8 != f9) {
                configuration3.fontScale = f9;
            }
            int i8 = configuration.mcc;
            int i9 = configuration2.mcc;
            if (i8 != i9) {
                configuration3.mcc = i9;
            }
            int i10 = configuration.mnc;
            int i11 = configuration2.mnc;
            if (i10 != i11) {
                configuration3.mnc = i11;
            }
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 24) {
                l.a(configuration, configuration2, configuration3);
            } else if (!w.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i13 = configuration.touchscreen;
            int i14 = configuration2.touchscreen;
            if (i13 != i14) {
                configuration3.touchscreen = i14;
            }
            int i15 = configuration.keyboard;
            int i16 = configuration2.keyboard;
            if (i15 != i16) {
                configuration3.keyboard = i16;
            }
            int i17 = configuration.keyboardHidden;
            int i18 = configuration2.keyboardHidden;
            if (i17 != i18) {
                configuration3.keyboardHidden = i18;
            }
            int i19 = configuration.navigation;
            int i20 = configuration2.navigation;
            if (i19 != i20) {
                configuration3.navigation = i20;
            }
            int i21 = configuration.navigationHidden;
            int i22 = configuration2.navigationHidden;
            if (i21 != i22) {
                configuration3.navigationHidden = i22;
            }
            int i23 = configuration.orientation;
            int i24 = configuration2.orientation;
            if (i23 != i24) {
                configuration3.orientation = i24;
            }
            int i25 = configuration.screenLayout & 15;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 15)) {
                configuration3.screenLayout |= i26 & 15;
            }
            int i27 = configuration.screenLayout & 192;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 192)) {
                configuration3.screenLayout |= i28 & 192;
            }
            int i29 = configuration.screenLayout & 48;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 48)) {
                configuration3.screenLayout |= i30 & 48;
            }
            int i31 = configuration.screenLayout & 768;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 768)) {
                configuration3.screenLayout |= i32 & 768;
            }
            if (i12 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i33 = configuration.uiMode & 15;
            int i34 = configuration2.uiMode;
            if (i33 != (i34 & 15)) {
                configuration3.uiMode |= i34 & 15;
            }
            int i35 = configuration.uiMode & 48;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 48)) {
                configuration3.uiMode |= i36 & 48;
            }
            int i37 = configuration.screenWidthDp;
            int i38 = configuration2.screenWidthDp;
            if (i37 != i38) {
                configuration3.screenWidthDp = i38;
            }
            int i39 = configuration.screenHeightDp;
            int i40 = configuration2.screenHeightDp;
            if (i39 != i40) {
                configuration3.screenHeightDp = i40;
            }
            int i41 = configuration.smallestScreenWidthDp;
            int i42 = configuration2.smallestScreenWidthDp;
            if (i41 != i42) {
                configuration3.smallestScreenWidthDp = i42;
            }
            if (i12 >= 17) {
                j.b(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }

    private p d0(Context context) {
        if (this.Y == null) {
            this.Y = new o(context);
        }
        return this.Y;
    }

    private p e0(Context context) {
        if (this.X == null) {
            this.X = new q(androidx.appcompat.app.k.a(context));
        }
        return this.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i0() {
        /*
            r3 = this;
            r3.Y()
            boolean r0 = r3.G
            if (r0 == 0) goto L37
            androidx.appcompat.app.a r0 = r3.f769o
            if (r0 == 0) goto Lc
            goto L37
        Lc:
            java.lang.Object r0 = r3.f764j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L20
            androidx.appcompat.app.l r0 = new androidx.appcompat.app.l
            java.lang.Object r1 = r3.f764j
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r3.H
            r0.<init>(r1, r2)
        L1d:
            r3.f769o = r0
            goto L2e
        L20:
            boolean r0 = r0 instanceof android.app.Dialog
            if (r0 == 0) goto L2e
            androidx.appcompat.app.l r0 = new androidx.appcompat.app.l
            java.lang.Object r1 = r3.f764j
            android.app.Dialog r1 = (android.app.Dialog) r1
            r0.<init>(r1)
            goto L1d
        L2e:
            androidx.appcompat.app.a r0 = r3.f769o
            if (r0 == 0) goto L37
            boolean r1 = r3.f759c0
            r0.q(r1)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.i0():void");
    }

    private boolean j0(t tVar) {
        View view = tVar.f810i;
        if (view != null) {
            tVar.f809h = view;
            return true;
        }
        if (tVar.f811j == null) {
            return false;
        }
        if (this.f774t == null) {
            this.f774t = new u();
        }
        View view2 = (View) tVar.a(this.f774t);
        tVar.f809h = view2;
        return view2 != null;
    }

    private boolean k0(t tVar) {
        tVar.d(c0());
        tVar.f808g = new s(tVar.f813l);
        tVar.f804c = 81;
        return true;
    }

    private boolean l0(t tVar) {
        Context context = this.f765k;
        int i8 = tVar.f802a;
        if ((i8 == 0 || i8 == 108) && this.f772r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
            Resources.Theme themeNewTheme = null;
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                g.d dVar = new g.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.R(this);
        tVar.c(eVar);
        return true;
    }

    private void m0(int i8) {
        this.f757a0 = (1 << i8) | this.f757a0;
        if (this.Z) {
            return;
        }
        v.O(this.f766l.getDecorView(), this.f758b0);
        this.Z = true;
    }

    private boolean n0() {
        if (!this.W && (this.f764j instanceof Activity)) {
            PackageManager packageManager = this.f765k.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i8 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f765k, this.f764j.getClass()), i8 >= 29 ? 269221888 : i8 >= 24 ? 786432 : 0);
                this.V = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e8) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e8);
                this.V = false;
            }
        }
        this.W = true;
        return this.V;
    }

    private boolean s0(int i8, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        t tVarF0 = f0(i8, true);
        if (tVarF0.f816o) {
            return false;
        }
        return C0(tVarF0, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean v0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            g.b r0 = r4.f775u
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.e$t r2 = r4.f0(r5, r0)
            if (r5 != 0) goto L43
            androidx.appcompat.widget.c0 r5 = r4.f772r
            if (r5 == 0) goto L43
            boolean r5 = r5.d()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f765k
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            androidx.appcompat.widget.c0 r5 = r4.f772r
            boolean r5 = r5.b()
            if (r5 != 0) goto L3c
            boolean r5 = r4.S
            if (r5 != 0) goto L62
            boolean r5 = r4.C0(r2, r6)
            if (r5 == 0) goto L62
            androidx.appcompat.widget.c0 r5 = r4.f772r
            boolean r0 = r5.g()
            goto L68
        L3c:
            androidx.appcompat.widget.c0 r5 = r4.f772r
            boolean r0 = r5.f()
            goto L68
        L43:
            boolean r5 = r2.f816o
            if (r5 != 0) goto L64
            boolean r3 = r2.f815n
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f814m
            if (r5 == 0) goto L62
            boolean r5 = r2.f819r
            if (r5 == 0) goto L5b
            r2.f814m = r1
            boolean r5 = r4.C0(r2, r6)
            goto L5c
        L5b:
            r5 = 1
        L5c:
            if (r5 == 0) goto L62
            r4.z0(r2, r6)
            goto L68
        L62:
            r0 = 0
            goto L68
        L64:
            r4.Q(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L85
            android.content.Context r5 = r4.f765k
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L7e
            r5.playSoundEffect(r1)
            goto L85
        L7e:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.v0(int, android.view.KeyEvent):boolean");
    }

    private void z0(t tVar, KeyEvent keyEvent) {
        int i8;
        ViewGroup.LayoutParams layoutParams;
        if (tVar.f816o || this.S) {
            return;
        }
        if (tVar.f802a == 0) {
            if ((this.f765k.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackH0 = h0();
        if (callbackH0 != null && !callbackH0.onMenuOpened(tVar.f802a, tVar.f811j)) {
            Q(tVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f765k.getSystemService("window");
        if (windowManager != null && C0(tVar, keyEvent)) {
            ViewGroup viewGroup = tVar.f808g;
            if (viewGroup != null && !tVar.f818q) {
                View view = tVar.f810i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i8 = -1;
                }
                tVar.f815n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i8, -2, tVar.f805d, tVar.f806e, 1002, 8519680, -3);
                layoutParams2.gravity = tVar.f804c;
                layoutParams2.windowAnimations = tVar.f807f;
                windowManager.addView(tVar.f808g, layoutParams2);
                tVar.f816o = true;
            }
            if (viewGroup == null) {
                if (!k0(tVar) || tVar.f808g == null) {
                    return;
                }
            } else if (tVar.f818q && viewGroup.getChildCount() > 0) {
                tVar.f808g.removeAllViews();
            }
            if (!j0(tVar) || !tVar.b()) {
                tVar.f818q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = tVar.f809h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            tVar.f808g.setBackgroundResource(tVar.f803b);
            ViewParent parent = tVar.f809h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(tVar.f809h);
            }
            tVar.f808g.addView(tVar.f809h, layoutParams3);
            if (!tVar.f809h.hasFocus()) {
                tVar.f809h.requestFocus();
            }
            i8 = -2;
            tVar.f815n = false;
            WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i8, -2, tVar.f805d, tVar.f806e, 1002, 8519680, -3);
            layoutParams22.gravity = tVar.f804c;
            layoutParams22.windowAnimations = tVar.f807f;
            windowManager.addView(tVar.f808g, layoutParams22);
            tVar.f816o = true;
        }
    }

    final androidx.appcompat.app.a A0() {
        return this.f769o;
    }

    @Override // androidx.appcompat.app.d
    public void B(int i8) {
        Y();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f765k).inflate(i8, viewGroup);
        this.f767m.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public void C(View view) {
        Y();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f767m.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public void D(View view, ViewGroup.LayoutParams layoutParams) {
        Y();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f767m.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public void E(Toolbar toolbar) {
        Window window;
        Window.Callback callbackW;
        if (this.f764j instanceof Activity) {
            androidx.appcompat.app.a aVarM = m();
            if (aVarM instanceof androidx.appcompat.app.l) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f770p = null;
            if (aVarM != null) {
                aVarM.m();
            }
            if (toolbar != null) {
                androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(toolbar, g0(), this.f767m);
                this.f769o = iVar;
                window = this.f766l;
                callbackW = iVar.w();
            } else {
                this.f769o = null;
                window = this.f766l;
                callbackW = this.f767m;
            }
            window.setCallback(callbackW);
            o();
        }
    }

    @Override // androidx.appcompat.app.d
    public void F(int i8) {
        this.U = i8;
    }

    final boolean F0() {
        ViewGroup viewGroup;
        return this.A && (viewGroup = this.B) != null && v.E(viewGroup);
    }

    @Override // androidx.appcompat.app.d
    public final void G(CharSequence charSequence) {
        this.f771q = charSequence;
        c0 c0Var = this.f772r;
        if (c0Var != null) {
            c0Var.setWindowTitle(charSequence);
            return;
        }
        if (A0() != null) {
            A0().t(charSequence);
            return;
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public boolean H() {
        return I(true);
    }

    public g.b H0(b.a aVar) {
        d.a aVar2;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        g.b bVar = this.f775u;
        if (bVar != null) {
            bVar.c();
        }
        i iVar = new i(aVar);
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            g.b bVarU = aVarM.u(iVar);
            this.f775u = bVarU;
            if (bVarU != null && (aVar2 = this.f768n) != null) {
                aVar2.g(bVarU);
            }
        }
        if (this.f775u == null) {
            this.f775u = I0(iVar);
        }
        return this.f775u;
    }

    g.b I0(b.a aVar) {
        g.b bVarE;
        Context dVar;
        d.a aVar2;
        X();
        g.b bVar = this.f775u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        d.a aVar3 = this.f768n;
        if (aVar3 == null || this.S) {
            bVarE = null;
        } else {
            try {
                bVarE = aVar3.e(aVar);
            } catch (AbstractMethodError unused) {
            }
        }
        if (bVarE != null) {
            this.f775u = bVarE;
        } else {
            if (this.f776v == null) {
                if (this.J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f765k.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f765k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new g.d(this.f765k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f765k;
                    }
                    this.f776v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    this.f777w = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f777w.setContentView(this.f776v);
                    this.f777w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    this.f776v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f777w.setHeight(-2);
                    this.f778x = new f();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(c0()));
                        this.f776v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f776v != null) {
                X();
                this.f776v.k();
                g.e eVar = new g.e(this.f776v.getContext(), this.f776v, aVar, this.f777w == null);
                if (aVar.d(eVar, eVar.e())) {
                    eVar.k();
                    this.f776v.h(eVar);
                    this.f775u = eVar;
                    if (F0()) {
                        this.f776v.setAlpha(0.0f);
                        a0 a0VarA = v.c(this.f776v).a(1.0f);
                        this.f779y = a0VarA;
                        a0VarA.f(new g());
                    } else {
                        this.f776v.setAlpha(1.0f);
                        this.f776v.setVisibility(0);
                        this.f776v.sendAccessibilityEvent(32);
                        if (this.f776v.getParent() instanceof View) {
                            v.Q((View) this.f776v.getParent());
                        }
                    }
                    if (this.f777w != null) {
                        this.f766l.getDecorView().post(this.f778x);
                    }
                } else {
                    this.f775u = null;
                }
            }
        }
        g.b bVar2 = this.f775u;
        if (bVar2 != null && (aVar2 = this.f768n) != null) {
            aVar2.g(bVar2);
        }
        return this.f775u;
    }

    void M(int i8, t tVar, Menu menu) {
        if (menu == null) {
            if (tVar == null && i8 >= 0) {
                t[] tVarArr = this.M;
                if (i8 < tVarArr.length) {
                    tVar = tVarArr[i8];
                }
            }
            if (tVar != null) {
                menu = tVar.f811j;
            }
        }
        if ((tVar == null || tVar.f816o) && !this.S) {
            this.f767m.a().onPanelClosed(i8, menu);
        }
    }

    void N(androidx.appcompat.view.menu.e eVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.f772r.i();
        Window.Callback callbackH0 = h0();
        if (callbackH0 != null && !this.S) {
            callbackH0.onPanelClosed(108, eVar);
        }
        this.L = false;
    }

    final int N0(e0 e0Var, Rect rect) {
        boolean z8;
        boolean z9;
        int iK = e0Var != null ? e0Var.k() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f776v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z8 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f776v.getLayoutParams();
            if (this.f776v.isShown()) {
                if (this.f760d0 == null) {
                    this.f760d0 = new Rect();
                    this.f761e0 = new Rect();
                }
                Rect rect2 = this.f760d0;
                Rect rect3 = this.f761e0;
                if (e0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(e0Var.i(), e0Var.k(), e0Var.j(), e0Var.h());
                }
                c1.a(this.B, rect2, rect3);
                int i8 = rect2.top;
                int i9 = rect2.left;
                int i10 = rect2.right;
                e0 e0VarW = v.w(this.B);
                int i11 = e0VarW == null ? 0 : e0VarW.i();
                int iJ = e0VarW == null ? 0 : e0VarW.j();
                if (marginLayoutParams.topMargin == i8 && marginLayoutParams.leftMargin == i9 && marginLayoutParams.rightMargin == i10) {
                    z9 = false;
                } else {
                    marginLayoutParams.topMargin = i8;
                    marginLayoutParams.leftMargin = i9;
                    marginLayoutParams.rightMargin = i10;
                    z9 = true;
                }
                if (i8 <= 0 || this.D != null) {
                    View view = this.D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i12 = marginLayoutParams2.height;
                        int i13 = marginLayoutParams.topMargin;
                        if (i12 != i13 || marginLayoutParams2.leftMargin != i11 || marginLayoutParams2.rightMargin != iJ) {
                            marginLayoutParams2.height = i13;
                            marginLayoutParams2.leftMargin = i11;
                            marginLayoutParams2.rightMargin = iJ;
                            this.D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f765k);
                    this.D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i11;
                    layoutParams.rightMargin = iJ;
                    this.B.addView(this.D, -1, layoutParams);
                }
                View view3 = this.D;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    O0(this.D);
                }
                if (!this.I && z) {
                    iK = 0;
                }
                z8 = z;
                z = z9;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z8 = false;
            } else {
                z8 = false;
                z = false;
            }
            if (z) {
                this.f776v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.D;
        if (view4 != null) {
            view4.setVisibility(z8 ? 0 : 8);
        }
        return iK;
    }

    void P(int i8) {
        Q(f0(i8, true), true);
    }

    void Q(t tVar, boolean z8) {
        ViewGroup viewGroup;
        c0 c0Var;
        if (z8 && tVar.f802a == 0 && (c0Var = this.f772r) != null && c0Var.b()) {
            N(tVar.f811j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f765k.getSystemService("window");
        if (windowManager != null && tVar.f816o && (viewGroup = tVar.f808g) != null) {
            windowManager.removeView(viewGroup);
            if (z8) {
                M(tVar.f802a, tVar, null);
            }
        }
        tVar.f814m = false;
        tVar.f815n = false;
        tVar.f816o = false;
        tVar.f809h = null;
        tVar.f818q = true;
        if (this.N == tVar) {
            this.N = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View T(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z8;
        androidx.appcompat.app.f fVar;
        boolean zG0 = false;
        if (this.f762f0 == null) {
            String string = this.f765k.obtainStyledAttributes(R.styleable.AppCompatTheme).getString(R.styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                fVar = new androidx.appcompat.app.f();
            } else {
                try {
                    this.f762f0 = (androidx.appcompat.app.f) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    fVar = new androidx.appcompat.app.f();
                }
            }
            this.f762f0 = fVar;
        }
        boolean z9 = f752i0;
        if (z9) {
            if (this.f763g0 == null) {
                this.f763g0 = new androidx.appcompat.app.g();
            }
            if (this.f763g0.a(attributeSet)) {
                z8 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zG0 = G0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zG0 = true;
                }
                z8 = zG0;
            }
        } else {
            z8 = false;
        }
        return this.f762f0.q(view, str, context, attributeSet, z8, z9, true, b1.c());
    }

    void U() {
        androidx.appcompat.view.menu.e eVar;
        c0 c0Var = this.f772r;
        if (c0Var != null) {
            c0Var.i();
        }
        if (this.f777w != null) {
            this.f766l.getDecorView().removeCallbacks(this.f778x);
            if (this.f777w.isShowing()) {
                try {
                    this.f777w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f777w = null;
        }
        X();
        t tVarF0 = f0(0, false);
        if (tVarF0 == null || (eVar = tVarF0.f811j) == null) {
            return;
        }
        eVar.close();
    }

    boolean V(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f764j;
        if (((obj instanceof f.a) || (obj instanceof d.b)) && (decorView = this.f766l.getDecorView()) != null && androidx.core.view.f.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f767m.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? r0(keyCode, keyEvent) : u0(keyCode, keyEvent);
    }

    void W(int i8) {
        t tVarF0;
        t tVarF02 = f0(i8, true);
        if (tVarF02.f811j != null) {
            Bundle bundle = new Bundle();
            tVarF02.f811j.Q(bundle);
            if (bundle.size() > 0) {
                tVarF02.f820s = bundle;
            }
            tVarF02.f811j.d0();
            tVarF02.f811j.clear();
        }
        tVarF02.f819r = true;
        tVarF02.f818q = true;
        if ((i8 != 108 && i8 != 0) || this.f772r == null || (tVarF0 = f0(0, false)) == null) {
            return;
        }
        tVarF0.f814m = false;
        C0(tVarF0, null);
    }

    void X() {
        a0 a0Var = this.f779y;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        t tVarA0;
        Window.Callback callbackH0 = h0();
        if (callbackH0 == null || this.S || (tVarA0 = a0(eVar.D())) == null) {
            return false;
        }
        return callbackH0.onMenuItemSelected(tVarA0.f802a, menuItem);
    }

    t a0(Menu menu) {
        t[] tVarArr = this.M;
        int length = tVarArr != null ? tVarArr.length : 0;
        for (int i8 = 0; i8 < length; i8++) {
            t tVar = tVarArr[i8];
            if (tVar != null && tVar.f811j == menu) {
                return tVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        D0(true);
    }

    final Context c0() {
        androidx.appcompat.app.a aVarM = m();
        Context contextJ = aVarM != null ? aVarM.j() : null;
        return contextJ == null ? this.f765k : contextJ;
    }

    @Override // androidx.appcompat.app.d
    public void d(View view, ViewGroup.LayoutParams layoutParams) {
        Y();
        ((ViewGroup) this.B.findViewById(android.R.id.content)).addView(view, layoutParams);
        this.f767m.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public Context f(Context context) {
        this.P = true;
        int iP0 = p0(context, L());
        Configuration configurationB0 = null;
        if (f755l0 && (context instanceof ContextThemeWrapper)) {
            try {
                r.a((ContextThemeWrapper) context, R(context, iP0, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof g.d) {
            try {
                ((g.d) context).a(R(context, iP0, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f754k0) {
            return super.f(context);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Configuration configuration = new Configuration();
            configuration.uiMode = -1;
            configuration.fontScale = 0.0f;
            Configuration configuration2 = j.a(context, configuration).getResources().getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            configuration2.uiMode = configuration3.uiMode;
            if (!configuration2.equals(configuration3)) {
                configurationB0 = b0(configuration2, configuration3);
            }
        }
        Configuration configurationR = R(context, iP0, configurationB0);
        g.d dVar = new g.d(context, R.style.Theme_AppCompat_Empty);
        dVar.a(configurationR);
        boolean z8 = false;
        try {
            z8 = context.getTheme() != null;
        } catch (NullPointerException unused3) {
        }
        if (z8) {
            h.e.a(dVar.getTheme());
        }
        return super.f(dVar);
    }

    protected t f0(int i8, boolean z8) {
        t[] tVarArr = this.M;
        if (tVarArr == null || tVarArr.length <= i8) {
            t[] tVarArr2 = new t[i8 + 1];
            if (tVarArr != null) {
                System.arraycopy(tVarArr, 0, tVarArr2, 0, tVarArr.length);
            }
            this.M = tVarArr2;
            tVarArr = tVarArr2;
        }
        t tVar = tVarArr[i8];
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(i8);
        tVarArr[i8] = tVar2;
        return tVar2;
    }

    final CharSequence g0() {
        Object obj = this.f764j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f771q;
    }

    final Window.Callback h0() {
        return this.f766l.getCallback();
    }

    @Override // androidx.appcompat.app.d
    public <T extends View> T i(int i8) {
        Y();
        return (T) this.f766l.findViewById(i8);
    }

    @Override // androidx.appcompat.app.d
    public int k() {
        return this.T;
    }

    @Override // androidx.appcompat.app.d
    public MenuInflater l() {
        if (this.f770p == null) {
            i0();
            androidx.appcompat.app.a aVar = this.f769o;
            this.f770p = new g.g(aVar != null ? aVar.j() : this.f765k);
        }
        return this.f770p;
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.app.a m() {
        i0();
        return this.f769o;
    }

    @Override // androidx.appcompat.app.d
    public void n() throws IllegalArgumentException {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f765k);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.g.b(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof e) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.d
    public void o() {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM == null || !aVarM.k()) {
            m0(0);
        }
    }

    public boolean o0() {
        return this.f780z;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return T(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.d
    public void p(Configuration configuration) throws IllegalArgumentException {
        androidx.appcompat.app.a aVarM;
        if (this.G && this.A && (aVarM = m()) != null) {
            aVarM.l(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f765k);
        I(false);
    }

    int p0(Context context, int i8) {
        p pVarE0;
        if (i8 == -100) {
            return -1;
        }
        if (i8 != -1) {
            if (i8 != 0) {
                if (i8 != 1 && i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    pVarE0 = d0(context);
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                pVarE0 = e0(context);
            }
            return pVarE0.c();
        }
        return i8;
    }

    @Override // androidx.appcompat.app.d
    public void q(Bundle bundle) throws IllegalArgumentException {
        this.P = true;
        I(false);
        Z();
        Object obj = this.f764j;
        if (obj instanceof Activity) {
            String strC = null;
            try {
                strC = androidx.core.app.h.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarA0 = A0();
                if (aVarA0 == null) {
                    this.f759c0 = true;
                } else {
                    aVarA0.q(true);
                }
            }
            androidx.appcompat.app.d.c(this);
        }
        this.Q = true;
    }

    boolean q0() {
        g.b bVar = this.f775u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarM = m();
        return aVarM != null && aVarM.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // androidx.appcompat.app.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f764j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.d.x(r3)
        L9:
            boolean r0 = r3.Z
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f766l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f758b0
            r0.removeCallbacks(r1)
        L18:
            r0 = 0
            r3.R = r0
            r0 = 1
            r3.S = r0
            int r0 = r3.T
            r1 = -100
            if (r0 == r1) goto L48
            java.lang.Object r0 = r3.f764j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L48
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L48
            m.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.e.f751h0
            java.lang.Object r1 = r3.f764j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.T
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L57
        L48:
            m.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.e.f751h0
            java.lang.Object r1 = r3.f764j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L57:
            androidx.appcompat.app.a r0 = r3.f769o
            if (r0 == 0) goto L5e
            r0.m()
        L5e:
            r3.O()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.e.r():void");
    }

    boolean r0(int i8, KeyEvent keyEvent) {
        if (i8 == 4) {
            this.O = (keyEvent.getFlags() & 128) != 0;
        } else if (i8 == 82) {
            s0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.d
    public void s(Bundle bundle) {
        Y();
    }

    @Override // androidx.appcompat.app.d
    public void t() {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            aVarM.s(true);
        }
    }

    boolean t0(int i8, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null && aVarM.n(i8, keyEvent)) {
            return true;
        }
        t tVar = this.N;
        if (tVar != null && B0(tVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            t tVar2 = this.N;
            if (tVar2 != null) {
                tVar2.f815n = true;
            }
            return true;
        }
        if (this.N == null) {
            t tVarF0 = f0(0, true);
            C0(tVarF0, keyEvent);
            boolean zB0 = B0(tVarF0, keyEvent.getKeyCode(), keyEvent, 1);
            tVarF0.f814m = false;
            if (zB0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.d
    public void u(Bundle bundle) {
    }

    boolean u0(int i8, KeyEvent keyEvent) {
        if (i8 == 4) {
            boolean z8 = this.O;
            this.O = false;
            t tVarF0 = f0(0, false);
            if (tVarF0 != null && tVarF0.f816o) {
                if (!z8) {
                    Q(tVarF0, true);
                }
                return true;
            }
            if (q0()) {
                return true;
            }
        } else if (i8 == 82) {
            v0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.d
    public void v() {
        this.R = true;
        H();
    }

    @Override // androidx.appcompat.app.d
    public void w() {
        this.R = false;
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            aVarM.s(false);
        }
    }

    void w0(int i8) {
        androidx.appcompat.app.a aVarM;
        if (i8 != 108 || (aVarM = m()) == null) {
            return;
        }
        aVarM.h(true);
    }

    void x0(int i8) {
        if (i8 == 108) {
            androidx.appcompat.app.a aVarM = m();
            if (aVarM != null) {
                aVarM.h(false);
                return;
            }
            return;
        }
        if (i8 == 0) {
            t tVarF0 = f0(i8, true);
            if (tVarF0.f816o) {
                Q(tVarF0, false);
            }
        }
    }

    void y0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.d
    public boolean z(int i8) {
        int iE0 = E0(i8);
        if (this.K && iE0 == 108) {
            return false;
        }
        if (this.G && iE0 == 1) {
            this.G = false;
        }
        if (iE0 == 1) {
            J0();
            this.K = true;
            return true;
        }
        if (iE0 == 2) {
            J0();
            this.E = true;
            return true;
        }
        if (iE0 == 5) {
            J0();
            this.F = true;
            return true;
        }
        if (iE0 == 10) {
            J0();
            this.I = true;
            return true;
        }
        if (iE0 == 108) {
            J0();
            this.G = true;
            return true;
        }
        if (iE0 != 109) {
            return this.f766l.requestFeature(iE0);
        }
        J0();
        this.H = true;
        return true;
    }
}
