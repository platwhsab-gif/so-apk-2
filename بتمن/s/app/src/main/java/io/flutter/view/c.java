package io.flutter.view;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.systemchannels.a;
import io.flutter.view.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class c extends AccessibilityNodeProvider {

    /* renamed from: a, reason: collision with root package name */
    private final View f12941a;

    /* renamed from: b, reason: collision with root package name */
    private final io.flutter.embedding.engine.systemchannels.a f12942b;

    /* renamed from: c, reason: collision with root package name */
    private final AccessibilityManager f12943c;

    /* renamed from: d, reason: collision with root package name */
    private final AccessibilityViewEmbedder f12944d;

    /* renamed from: e, reason: collision with root package name */
    private final l5.i f12945e;

    /* renamed from: f, reason: collision with root package name */
    private final ContentResolver f12946f;

    /* renamed from: g, reason: collision with root package name */
    private final Map<Integer, l> f12947g;

    /* renamed from: h, reason: collision with root package name */
    private final Map<Integer, h> f12948h;

    /* renamed from: i, reason: collision with root package name */
    private l f12949i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f12950j;

    /* renamed from: k, reason: collision with root package name */
    private Integer f12951k;

    /* renamed from: l, reason: collision with root package name */
    private int f12952l;

    /* renamed from: m, reason: collision with root package name */
    private l f12953m;

    /* renamed from: n, reason: collision with root package name */
    private l f12954n;

    /* renamed from: o, reason: collision with root package name */
    private l f12955o;

    /* renamed from: p, reason: collision with root package name */
    private final List<Integer> f12956p;

    /* renamed from: q, reason: collision with root package name */
    private int f12957q;

    /* renamed from: r, reason: collision with root package name */
    private Integer f12958r;

    /* renamed from: s, reason: collision with root package name */
    private k f12959s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f12960t;

    /* renamed from: u, reason: collision with root package name */
    private final a.b f12961u;

    /* renamed from: v, reason: collision with root package name */
    private final AccessibilityManager.AccessibilityStateChangeListener f12962v;

    /* renamed from: w, reason: collision with root package name */
    @TargetApi(19)
    private final AccessibilityManager.TouchExplorationStateChangeListener f12963w;

    /* renamed from: x, reason: collision with root package name */
    private final ContentObserver f12964x;

    /* renamed from: y, reason: collision with root package name */
    private static final int f12939y = ((g.SCROLL_RIGHT.value | g.SCROLL_LEFT.value) | g.SCROLL_UP.value) | g.SCROLL_DOWN.value;

    /* renamed from: z, reason: collision with root package name */
    private static final int f12940z = ((((((((((i.HAS_CHECKED_STATE.value | i.IS_CHECKED.value) | i.IS_SELECTED.value) | i.IS_TEXT_FIELD.value) | i.IS_FOCUSED.value) | i.HAS_ENABLED_STATE.value) | i.IS_ENABLED.value) | i.IS_IN_MUTUALLY_EXCLUSIVE_GROUP.value) | i.HAS_TOGGLED_STATE.value) | i.IS_TOGGLED.value) | i.IS_FOCUSABLE.value) | i.IS_SLIDER.value;
    private static int A = 267386881;

    class a implements a.b {
        a() {
        }

        @Override // io.flutter.embedding.engine.FlutterJNI.a
        public void a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            for (ByteBuffer byteBuffer2 : byteBufferArr) {
                byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            }
            c.this.W(byteBuffer, strArr, byteBufferArr);
        }

        @Override // io.flutter.embedding.engine.FlutterJNI.a
        public void b(ByteBuffer byteBuffer, String[] strArr) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            c.this.V(byteBuffer, strArr);
        }

        @Override // io.flutter.embedding.engine.systemchannels.a.b
        public void c(int i8) {
            c.this.O(i8, 1);
        }

        @Override // io.flutter.embedding.engine.systemchannels.a.b
        public void d(String str) {
            c.this.f12941a.announceForAccessibility(str);
        }

        @Override // io.flutter.embedding.engine.systemchannels.a.b
        public void e(String str) {
            if (Build.VERSION.SDK_INT >= 28) {
                return;
            }
            AccessibilityEvent accessibilityEventF = c.this.F(0, 32);
            accessibilityEventF.getText().add(str);
            c.this.P(accessibilityEventF);
        }

        @Override // io.flutter.embedding.engine.systemchannels.a.b
        public void f(int i8) {
            c.this.O(i8, 2);
        }
    }

    class b implements AccessibilityManager.AccessibilityStateChangeListener {
        b() {
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z8) {
            if (c.this.f12960t) {
                return;
            }
            io.flutter.embedding.engine.systemchannels.a aVar = c.this.f12942b;
            if (z8) {
                aVar.g(c.this.f12961u);
                c.this.f12942b.e();
            } else {
                aVar.g(null);
                c.this.f12942b.d();
            }
            if (c.this.f12959s != null) {
                c.this.f12959s.a(z8, c.this.f12943c.isTouchExplorationEnabled());
            }
        }
    }

    /* renamed from: io.flutter.view.c$c, reason: collision with other inner class name */
    class C0142c extends ContentObserver {
        C0142c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z8) {
            onChange(z8, null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z8, Uri uri) {
            if (c.this.f12960t) {
                return;
            }
            String string = Build.VERSION.SDK_INT < 17 ? null : Settings.Global.getString(c.this.f12946f, "transition_animation_scale");
            if (string != null && string.equals("0")) {
                c.f(c.this, f.DISABLE_ANIMATIONS.value);
            } else {
                c.e(c.this, f.DISABLE_ANIMATIONS.value ^ (-1));
            }
            c.this.Q();
        }
    }

    class d implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccessibilityManager f12968a;

        d(AccessibilityManager accessibilityManager) {
            this.f12968a = accessibilityManager;
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z8) {
            if (c.this.f12960t) {
                return;
            }
            c cVar = c.this;
            if (z8) {
                c.f(cVar, f.ACCESSIBLE_NAVIGATION.value);
            } else {
                cVar.I();
                c.e(c.this, f.ACCESSIBLE_NAVIGATION.value ^ (-1));
            }
            c.this.Q();
            if (c.this.f12959s != null) {
                c.this.f12959s.a(this.f12968a.isEnabled(), z8);
            }
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12970a;

        static {
            int[] iArr = new int[o.values().length];
            f12970a = iArr;
            try {
                iArr[o.SPELLOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12970a[o.LOCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private enum f {
        ACCESSIBLE_NAVIGATION(1),
        INVERT_COLORS(2),
        DISABLE_ANIMATIONS(4);

        final int value;

        f(int i8) {
            this.value = i8;
        }
    }

    public enum g {
        TAP(1),
        LONG_PRESS(2),
        SCROLL_LEFT(4),
        SCROLL_RIGHT(8),
        SCROLL_UP(16),
        SCROLL_DOWN(32),
        INCREASE(64),
        DECREASE(128),
        SHOW_ON_SCREEN(256),
        MOVE_CURSOR_FORWARD_BY_CHARACTER(512),
        MOVE_CURSOR_BACKWARD_BY_CHARACTER(1024),
        SET_SELECTION(2048),
        COPY(4096),
        CUT(8192),
        PASTE(16384),
        DID_GAIN_ACCESSIBILITY_FOCUS(32768),
        DID_LOSE_ACCESSIBILITY_FOCUS(65536),
        CUSTOM_ACTION(131072),
        DISMISS(262144),
        MOVE_CURSOR_FORWARD_BY_WORD(524288),
        MOVE_CURSOR_BACKWARD_BY_WORD(1048576),
        SET_TEXT(2097152);

        public final int value;

        g(int i8) {
            this.value = i8;
        }
    }

    private static class h {

        /* renamed from: a, reason: collision with root package name */
        private int f12971a = -1;

        /* renamed from: b, reason: collision with root package name */
        private int f12972b = -1;

        /* renamed from: c, reason: collision with root package name */
        private int f12973c = -1;

        /* renamed from: d, reason: collision with root package name */
        private String f12974d;

        /* renamed from: e, reason: collision with root package name */
        private String f12975e;

        h() {
        }
    }

    enum i {
        HAS_CHECKED_STATE(1),
        IS_CHECKED(2),
        IS_SELECTED(4),
        IS_BUTTON(8),
        IS_TEXT_FIELD(16),
        IS_FOCUSED(32),
        HAS_ENABLED_STATE(64),
        IS_ENABLED(128),
        IS_IN_MUTUALLY_EXCLUSIVE_GROUP(256),
        IS_HEADER(512),
        IS_OBSCURED(1024),
        SCOPES_ROUTE(2048),
        NAMES_ROUTE(4096),
        IS_HIDDEN(8192),
        IS_IMAGE(16384),
        IS_LIVE_REGION(32768),
        HAS_TOGGLED_STATE(65536),
        IS_TOGGLED(131072),
        HAS_IMPLICIT_SCROLLING(262144),
        IS_READ_ONLY(1048576),
        IS_FOCUSABLE(2097152),
        IS_LINK(4194304),
        IS_SLIDER(8388608),
        IS_KEYBOARD_KEY(16777216);

        final int value;

        i(int i8) {
            this.value = i8;
        }
    }

    private static class j extends n {

        /* renamed from: d, reason: collision with root package name */
        String f12976d;

        private j() {
            super(null);
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    public interface k {
        void a(boolean z8, boolean z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class l {
        private p A;
        private int C;
        private int D;
        private int E;
        private int F;
        private float G;
        private float H;
        private float I;
        private String J;
        private String K;
        private float L;
        private float M;
        private float N;
        private float O;
        private float[] P;
        private l Q;
        private List<h> T;
        private h U;
        private h V;
        private float[] X;
        private float[] Z;

        /* renamed from: a, reason: collision with root package name */
        final c f12977a;

        /* renamed from: a0, reason: collision with root package name */
        private Rect f12978a0;

        /* renamed from: c, reason: collision with root package name */
        private int f12980c;

        /* renamed from: d, reason: collision with root package name */
        private int f12981d;

        /* renamed from: e, reason: collision with root package name */
        private int f12982e;

        /* renamed from: f, reason: collision with root package name */
        private int f12983f;

        /* renamed from: g, reason: collision with root package name */
        private int f12984g;

        /* renamed from: h, reason: collision with root package name */
        private int f12985h;

        /* renamed from: i, reason: collision with root package name */
        private int f12986i;

        /* renamed from: j, reason: collision with root package name */
        private int f12987j;

        /* renamed from: k, reason: collision with root package name */
        private int f12988k;

        /* renamed from: l, reason: collision with root package name */
        private float f12989l;

        /* renamed from: m, reason: collision with root package name */
        private float f12990m;

        /* renamed from: n, reason: collision with root package name */
        private float f12991n;

        /* renamed from: o, reason: collision with root package name */
        private String f12992o;

        /* renamed from: p, reason: collision with root package name */
        private List<n> f12993p;

        /* renamed from: q, reason: collision with root package name */
        private String f12994q;

        /* renamed from: r, reason: collision with root package name */
        private List<n> f12995r;

        /* renamed from: s, reason: collision with root package name */
        private String f12996s;

        /* renamed from: t, reason: collision with root package name */
        private List<n> f12997t;

        /* renamed from: u, reason: collision with root package name */
        private String f12998u;

        /* renamed from: v, reason: collision with root package name */
        private List<n> f12999v;

        /* renamed from: w, reason: collision with root package name */
        private String f13000w;

        /* renamed from: x, reason: collision with root package name */
        private List<n> f13001x;

        /* renamed from: y, reason: collision with root package name */
        private String f13002y;

        /* renamed from: b, reason: collision with root package name */
        private int f12979b = -1;

        /* renamed from: z, reason: collision with root package name */
        private int f13003z = -1;
        private boolean B = false;
        private List<l> R = new ArrayList();
        private List<l> S = new ArrayList();
        private boolean W = true;
        private boolean Y = true;

        l(c cVar) {
            this.f12977a = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c0(List<l> list) {
            if (p0(i.SCOPES_ROUTE)) {
                list.add(this);
            }
            Iterator<l> it = this.R.iterator();
            while (it.hasNext()) {
                it.next().c0(list);
            }
        }

        @TargetApi(21)
        private SpannableString d0(String str, List<n> list) {
            if (str == null) {
                return null;
            }
            SpannableString spannableString = new SpannableString(str);
            if (list != null) {
                for (n nVar : list) {
                    int i8 = e.f12970a[nVar.f13006c.ordinal()];
                    if (i8 == 1) {
                        spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), nVar.f13004a, nVar.f13005b, 0);
                    } else if (i8 == 2) {
                        spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((j) nVar).f12976d)), nVar.f13004a, nVar.f13005b, 0);
                    }
                }
            }
            return spannableString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e0() {
            String str;
            String str2 = this.f12992o;
            if (str2 == null && this.K == null) {
                return false;
            }
            return str2 == null || (str = this.K) == null || !str2.equals(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f0() {
            return (Float.isNaN(this.f12989l) || Float.isNaN(this.G) || this.G == this.f12989l) ? false : true;
        }

        private void g0() {
            if (this.W) {
                this.W = false;
                if (this.X == null) {
                    this.X = new float[16];
                }
                if (Matrix.invertM(this.X, 0, this.P, 0)) {
                    return;
                }
                Arrays.fill(this.X, 0.0f);
            }
        }

        private l h0(u5.c<l> cVar) {
            for (l lVar = this.Q; lVar != null; lVar = lVar.Q) {
                if (cVar.test(lVar)) {
                    return lVar;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Rect i0() {
            return this.f12978a0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String j0() {
            String str;
            if (p0(i.NAMES_ROUTE) && (str = this.f12992o) != null && !str.isEmpty()) {
                return this.f12992o;
            }
            Iterator<l> it = this.R.iterator();
            while (it.hasNext()) {
                String strJ0 = it.next().j0();
                if (strJ0 != null && !strJ0.isEmpty()) {
                    return strJ0;
                }
            }
            return null;
        }

        static /* synthetic */ int k(l lVar, int i8) {
            int i9 = lVar.f12985h + i8;
            lVar.f12985h = i9;
            return i9;
        }

        private List<n> k0(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
            int i8 = byteBuffer.getInt();
            a aVar = null;
            if (i8 == -1) {
                return null;
            }
            ArrayList arrayList = new ArrayList(i8);
            for (int i9 = 0; i9 < i8; i9++) {
                int i10 = byteBuffer.getInt();
                int i11 = byteBuffer.getInt();
                o oVar = o.values()[byteBuffer.getInt()];
                int i12 = e.f12970a[oVar.ordinal()];
                if (i12 == 1) {
                    byteBuffer.getInt();
                    m mVar = new m(aVar);
                    mVar.f13004a = i10;
                    mVar.f13005b = i11;
                    mVar.f13006c = oVar;
                    arrayList.add(mVar);
                } else if (i12 == 2) {
                    ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                    j jVar = new j(aVar);
                    jVar.f13004a = i10;
                    jVar.f13005b = i11;
                    jVar.f13006c = oVar;
                    jVar.f12976d = Charset.forName("UTF-8").decode(byteBuffer2).toString();
                    arrayList.add(jVar);
                }
            }
            return arrayList;
        }

        static /* synthetic */ int l(l lVar, int i8) {
            int i9 = lVar.f12985h - i8;
            lVar.f12985h = i9;
            return i9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CharSequence l0() {
            CharSequence charSequenceConcat = null;
            for (CharSequence charSequence : Build.VERSION.SDK_INT < 21 ? new CharSequence[]{this.f12994q, this.f12992o, this.f13000w} : new CharSequence[]{d0(this.f12994q, this.f12995r), d0(this.f12992o, this.f12993p), d0(this.f13000w, this.f13001x)}) {
                if (charSequence != null && charSequence.length() > 0) {
                    charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
                }
            }
            return charSequenceConcat;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean m0(g gVar) {
            return (gVar.value & this.D) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean n0(i iVar) {
            return (iVar.value & this.C) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o0(g gVar) {
            return (gVar.value & this.f12981d) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean p0(i iVar) {
            return (iVar.value & this.f12980c) != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public l q0(float[] fArr) {
            float f8 = fArr[3];
            float f9 = fArr[0] / f8;
            float f10 = fArr[1] / f8;
            if (f9 < this.L || f9 >= this.N || f10 < this.M || f10 >= this.O) {
                return null;
            }
            float[] fArr2 = new float[4];
            for (l lVar : this.S) {
                if (!lVar.p0(i.IS_HIDDEN)) {
                    lVar.g0();
                    Matrix.multiplyMV(fArr2, 0, lVar.X, 0, fArr, 0);
                    l lVarQ0 = lVar.q0(fArr2);
                    if (lVarQ0 != null) {
                        return lVarQ0;
                    }
                }
            }
            if (r0()) {
                return this;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean r0() {
            String str;
            String str2;
            String str3;
            if (p0(i.SCOPES_ROUTE)) {
                return false;
            }
            return (!p0(i.IS_FOCUSABLE) && (this.f12981d & (c.f12939y ^ (-1))) == 0 && (this.f12980c & c.f12940z) == 0 && ((str = this.f12992o) == null || str.isEmpty()) && (((str2 = this.f12994q) == null || str2.isEmpty()) && ((str3 = this.f13000w) == null || str3.isEmpty()))) ? false : true;
        }

        private float s0(float f8, float f9, float f10, float f11) {
            return Math.max(f8, Math.max(f9, Math.max(f10, f11)));
        }

        private float t0(float f8, float f9, float f10, float f11) {
            return Math.min(f8, Math.min(f9, Math.min(f10, f11)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean u0(l lVar, u5.c<l> cVar) {
            return (lVar == null || lVar.h0(cVar) == null) ? false : true;
        }

        private void v0(float[] fArr, float[] fArr2, float[] fArr3) {
            Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
            float f8 = fArr[3];
            fArr[0] = fArr[0] / f8;
            fArr[1] = fArr[1] / f8;
            fArr[2] = fArr[2] / f8;
            fArr[3] = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w0(float[] fArr, Set<l> set, boolean z8) {
            set.add(this);
            if (this.Y) {
                z8 = true;
            }
            if (z8) {
                if (this.Z == null) {
                    this.Z = new float[16];
                }
                Matrix.multiplyMM(this.Z, 0, fArr, 0, this.P, 0);
                float[] fArr2 = {this.L, this.M, 0.0f, 1.0f};
                float[] fArr3 = new float[4];
                float[] fArr4 = new float[4];
                float[] fArr5 = new float[4];
                float[] fArr6 = new float[4];
                v0(fArr3, this.Z, fArr2);
                fArr2[0] = this.N;
                fArr2[1] = this.M;
                v0(fArr4, this.Z, fArr2);
                fArr2[0] = this.N;
                fArr2[1] = this.O;
                v0(fArr5, this.Z, fArr2);
                fArr2[0] = this.L;
                fArr2[1] = this.O;
                v0(fArr6, this.Z, fArr2);
                if (this.f12978a0 == null) {
                    this.f12978a0 = new Rect();
                }
                this.f12978a0.set(Math.round(t0(fArr3[0], fArr4[0], fArr5[0], fArr6[0])), Math.round(t0(fArr3[1], fArr4[1], fArr5[1], fArr6[1])), Math.round(s0(fArr3[0], fArr4[0], fArr5[0], fArr6[0])), Math.round(s0(fArr3[1], fArr4[1], fArr5[1], fArr6[1])));
                this.Y = false;
            }
            int i8 = -1;
            for (l lVar : this.R) {
                lVar.f13003z = i8;
                i8 = lVar.f12979b;
                lVar.w0(this.Z, set, z8);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x0(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
            this.B = true;
            this.J = this.f12994q;
            this.K = this.f12992o;
            this.C = this.f12980c;
            this.D = this.f12981d;
            this.E = this.f12984g;
            this.F = this.f12985h;
            this.G = this.f12989l;
            this.H = this.f12990m;
            this.I = this.f12991n;
            this.f12980c = byteBuffer.getInt();
            this.f12981d = byteBuffer.getInt();
            this.f12982e = byteBuffer.getInt();
            this.f12983f = byteBuffer.getInt();
            this.f12984g = byteBuffer.getInt();
            this.f12985h = byteBuffer.getInt();
            this.f12986i = byteBuffer.getInt();
            this.f12987j = byteBuffer.getInt();
            this.f12988k = byteBuffer.getInt();
            this.f12989l = byteBuffer.getFloat();
            this.f12990m = byteBuffer.getFloat();
            this.f12991n = byteBuffer.getFloat();
            int i8 = byteBuffer.getInt();
            this.f12992o = i8 == -1 ? null : strArr[i8];
            this.f12993p = k0(byteBuffer, byteBufferArr);
            int i9 = byteBuffer.getInt();
            this.f12994q = i9 == -1 ? null : strArr[i9];
            this.f12995r = k0(byteBuffer, byteBufferArr);
            int i10 = byteBuffer.getInt();
            this.f12996s = i10 == -1 ? null : strArr[i10];
            this.f12997t = k0(byteBuffer, byteBufferArr);
            int i11 = byteBuffer.getInt();
            this.f12998u = i11 == -1 ? null : strArr[i11];
            this.f12999v = k0(byteBuffer, byteBufferArr);
            int i12 = byteBuffer.getInt();
            this.f13000w = i12 == -1 ? null : strArr[i12];
            this.f13001x = k0(byteBuffer, byteBufferArr);
            int i13 = byteBuffer.getInt();
            this.f13002y = i13 == -1 ? null : strArr[i13];
            this.A = p.fromInt(byteBuffer.getInt());
            this.L = byteBuffer.getFloat();
            this.M = byteBuffer.getFloat();
            this.N = byteBuffer.getFloat();
            this.O = byteBuffer.getFloat();
            if (this.P == null) {
                this.P = new float[16];
            }
            for (int i14 = 0; i14 < 16; i14++) {
                this.P[i14] = byteBuffer.getFloat();
            }
            this.W = true;
            this.Y = true;
            int i15 = byteBuffer.getInt();
            this.R.clear();
            this.S.clear();
            for (int i16 = 0; i16 < i15; i16++) {
                l lVarY = this.f12977a.y(byteBuffer.getInt());
                lVarY.Q = this;
                this.R.add(lVarY);
            }
            for (int i17 = 0; i17 < i15; i17++) {
                l lVarY2 = this.f12977a.y(byteBuffer.getInt());
                lVarY2.Q = this;
                this.S.add(lVarY2);
            }
            int i18 = byteBuffer.getInt();
            if (i18 == 0) {
                this.T = null;
                return;
            }
            List<h> list = this.T;
            if (list == null) {
                this.T = new ArrayList(i18);
            } else {
                list.clear();
            }
            for (int i19 = 0; i19 < i18; i19++) {
                h hVarX = this.f12977a.x(byteBuffer.getInt());
                if (hVarX.f12973c == g.TAP.value) {
                    this.U = hVarX;
                } else if (hVarX.f12973c == g.LONG_PRESS.value) {
                    this.V = hVarX;
                } else {
                    this.T.add(hVarX);
                }
                this.T.add(hVarX);
            }
        }
    }

    private static class m extends n {
        private m() {
            super(null);
        }

        /* synthetic */ m(a aVar) {
            this();
        }
    }

    private static class n {

        /* renamed from: a, reason: collision with root package name */
        int f13004a;

        /* renamed from: b, reason: collision with root package name */
        int f13005b;

        /* renamed from: c, reason: collision with root package name */
        o f13006c;

        private n() {
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    private enum o {
        SPELLOUT,
        LOCALE
    }

    private enum p {
        UNKNOWN,
        LTR,
        RTL;

        public static p fromInt(int i8) {
            return i8 != 1 ? i8 != 2 ? UNKNOWN : LTR : RTL;
        }
    }

    public c(View view, io.flutter.embedding.engine.systemchannels.a aVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, AccessibilityViewEmbedder accessibilityViewEmbedder, l5.i iVar) {
        this.f12947g = new HashMap();
        this.f12948h = new HashMap();
        this.f12952l = 0;
        this.f12956p = new ArrayList();
        this.f12957q = 0;
        this.f12958r = 0;
        this.f12960t = false;
        this.f12961u = new a();
        b bVar = new b();
        this.f12962v = bVar;
        C0142c c0142c = new C0142c(new Handler());
        this.f12964x = c0142c;
        this.f12941a = view;
        this.f12942b = aVar;
        this.f12943c = accessibilityManager;
        this.f12946f = contentResolver;
        this.f12944d = accessibilityViewEmbedder;
        this.f12945e = iVar;
        bVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(bVar);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 19) {
            d dVar = new d(accessibilityManager);
            this.f12963w = dVar;
            dVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
            accessibilityManager.addTouchExplorationStateChangeListener(dVar);
        } else {
            this.f12963w = null;
        }
        if (i8 >= 17) {
            c0142c.onChange(false);
            contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, c0142c);
        }
        iVar.a(this);
    }

    public c(View view, io.flutter.embedding.engine.systemchannels.a aVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, l5.i iVar) {
        this(view, aVar, accessibilityManager, contentResolver, new AccessibilityViewEmbedder(view, 65536), iVar);
    }

    private void A(float f8, float f9) {
        l lVarQ0;
        if (this.f12947g.isEmpty() || (lVarQ0 = z().q0(new float[]{f8, f9, 0.0f, 1.0f})) == this.f12955o) {
            return;
        }
        if (lVarQ0 != null) {
            O(lVarQ0.f12979b, 128);
        }
        l lVar = this.f12955o;
        if (lVar != null) {
            O(lVar.f12979b, 256);
        }
        this.f12955o = lVarQ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean D(l lVar, l lVar2) {
        return lVar2 == lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean E(l lVar) {
        return lVar.p0(i.HAS_IMPLICIT_SCROLLING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AccessibilityEvent F(int i8, int i9) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i9);
        accessibilityEventObtain.setPackageName(this.f12941a.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.f12941a, i8);
        return accessibilityEventObtain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        l lVar = this.f12955o;
        if (lVar != null) {
            O(lVar.f12979b, 256);
            this.f12955o = null;
        }
    }

    private void J(l lVar) {
        String strJ0 = lVar.j0();
        if (strJ0 == null) {
            strJ0 = " ";
        }
        if (Build.VERSION.SDK_INT >= 28) {
            S(strJ0);
            return;
        }
        AccessibilityEvent accessibilityEventF = F(lVar.f12979b, 32);
        accessibilityEventF.getText().add(strJ0);
        P(accessibilityEventF);
    }

    @TargetApi(18)
    private boolean K(l lVar, int i8, Bundle bundle, boolean z8) {
        int i9 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z9 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i10 = lVar.f12984g;
        int i11 = lVar.f12985h;
        M(lVar, i9, z8, z9);
        if (i10 != lVar.f12984g || i11 != lVar.f12985h) {
            String str = lVar.f12994q != null ? lVar.f12994q : "";
            AccessibilityEvent accessibilityEventF = F(lVar.f12979b, 8192);
            accessibilityEventF.getText().add(str);
            accessibilityEventF.setFromIndex(lVar.f12984g);
            accessibilityEventF.setToIndex(lVar.f12985h);
            accessibilityEventF.setItemCount(str.length());
            P(accessibilityEventF);
        }
        if (i9 == 1) {
            if (z8) {
                g gVar = g.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (lVar.o0(gVar)) {
                    this.f12942b.c(i8, gVar, Boolean.valueOf(z9));
                    return true;
                }
            }
            if (z8) {
                return false;
            }
            g gVar2 = g.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
            if (!lVar.o0(gVar2)) {
                return false;
            }
            this.f12942b.c(i8, gVar2, Boolean.valueOf(z9));
            return true;
        }
        if (i9 != 2) {
            return i9 == 4 || i9 == 8 || i9 == 16;
        }
        if (z8) {
            g gVar3 = g.MOVE_CURSOR_FORWARD_BY_WORD;
            if (lVar.o0(gVar3)) {
                this.f12942b.c(i8, gVar3, Boolean.valueOf(z9));
                return true;
            }
        }
        if (z8) {
            return false;
        }
        g gVar4 = g.MOVE_CURSOR_BACKWARD_BY_WORD;
        if (!lVar.o0(gVar4)) {
            return false;
        }
        this.f12942b.c(i8, gVar4, Boolean.valueOf(z9));
        return true;
    }

    @TargetApi(21)
    private boolean L(l lVar, int i8, Bundle bundle) {
        String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
        this.f12942b.c(i8, g.SET_TEXT, string);
        lVar.f12994q = string;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        if (r6 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0024, code lost:
    
        r5 = r4.f12994q.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
    
        r4.f12985h = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        r4.f12985h = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r5.find() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        io.flutter.view.c.l.k(r4, r5.start(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        if (r5.find() != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        r5 = r5.start(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c1, code lost:
    
        if (r5.find() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e6, code lost:
    
        if (r5.find() != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void M(io.flutter.view.c.l r4, int r5, boolean r6, boolean r7) {
        /*
            r3 = this;
            int r0 = io.flutter.view.c.l.i(r4)
            if (r0 < 0) goto L111
            int r0 = io.flutter.view.c.l.g(r4)
            if (r0 >= 0) goto Le
            goto L111
        Le:
            r0 = 1
            if (r5 == r0) goto Le9
            r1 = 2
            r2 = 0
            if (r5 == r1) goto L94
            r1 = 4
            if (r5 == r1) goto L36
            r0 = 8
            if (r5 == r0) goto L22
            r0 = 16
            if (r5 == r0) goto L22
            goto L108
        L22:
            if (r6 == 0) goto L31
        L24:
            java.lang.String r5 = io.flutter.view.c.l.o(r4)
            int r5 = r5.length()
        L2c:
            io.flutter.view.c.l.j(r4, r5)
            goto L108
        L31:
            io.flutter.view.c.l.j(r4, r2)
            goto L108
        L36:
            if (r6 == 0) goto L6b
            int r5 = io.flutter.view.c.l.i(r4)
            java.lang.String r1 = io.flutter.view.c.l.o(r4)
            int r1 = r1.length()
            if (r5 >= r1) goto L6b
            java.lang.String r5 = "(?!^)(\\n)"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            java.lang.String r6 = io.flutter.view.c.l.o(r4)
            int r1 = io.flutter.view.c.l.i(r4)
            java.lang.String r6 = r6.substring(r1)
            java.util.regex.Matcher r5 = r5.matcher(r6)
            boolean r6 = r5.find()
            if (r6 == 0) goto L24
        L62:
            int r5 = r5.start(r0)
            io.flutter.view.c.l.k(r4, r5)
            goto L108
        L6b:
            if (r6 != 0) goto L108
            int r5 = io.flutter.view.c.l.i(r4)
            if (r5 <= 0) goto L108
            java.lang.String r5 = "(?s:.*)(\\n)"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            java.lang.String r6 = io.flutter.view.c.l.o(r4)
            int r1 = io.flutter.view.c.l.i(r4)
            java.lang.String r6 = r6.substring(r2, r1)
            java.util.regex.Matcher r5 = r5.matcher(r6)
            boolean r6 = r5.find()
            if (r6 == 0) goto L31
        L8f:
            int r5 = r5.start(r0)
            goto L2c
        L94:
            if (r6 == 0) goto Lc4
            int r5 = io.flutter.view.c.l.i(r4)
            java.lang.String r1 = io.flutter.view.c.l.o(r4)
            int r1 = r1.length()
            if (r5 >= r1) goto Lc4
            java.lang.String r5 = "\\p{L}(\\b)"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            java.lang.String r6 = io.flutter.view.c.l.o(r4)
            int r1 = io.flutter.view.c.l.i(r4)
            java.lang.String r6 = r6.substring(r1)
            java.util.regex.Matcher r5 = r5.matcher(r6)
            r5.find()
            boolean r6 = r5.find()
            if (r6 == 0) goto L24
            goto L62
        Lc4:
            if (r6 != 0) goto L108
            int r5 = io.flutter.view.c.l.i(r4)
            if (r5 <= 0) goto L108
            java.lang.String r5 = "(?s:.*)(\\b)\\p{L}"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            java.lang.String r6 = io.flutter.view.c.l.o(r4)
            int r1 = io.flutter.view.c.l.i(r4)
            java.lang.String r6 = r6.substring(r2, r1)
            java.util.regex.Matcher r5 = r5.matcher(r6)
            boolean r6 = r5.find()
            if (r6 == 0) goto L108
            goto L8f
        Le9:
            if (r6 == 0) goto Lfd
            int r5 = io.flutter.view.c.l.i(r4)
            java.lang.String r1 = io.flutter.view.c.l.o(r4)
            int r1 = r1.length()
            if (r5 >= r1) goto Lfd
            io.flutter.view.c.l.k(r4, r0)
            goto L108
        Lfd:
            if (r6 != 0) goto L108
            int r5 = io.flutter.view.c.l.i(r4)
            if (r5 <= 0) goto L108
            io.flutter.view.c.l.l(r4, r0)
        L108:
            if (r7 != 0) goto L111
            int r5 = io.flutter.view.c.l.i(r4)
            io.flutter.view.c.l.h(r4, r5)
        L111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.c.M(io.flutter.view.c$l, int, boolean, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(int i8, int i9) {
        if (this.f12943c.isEnabled()) {
            P(F(i8, i9));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(AccessibilityEvent accessibilityEvent) {
        if (this.f12943c.isEnabled()) {
            this.f12941a.getParent().requestSendAccessibilityEvent(this.f12941a, accessibilityEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        this.f12942b.f(this.f12952l);
    }

    private void R(int i8) {
        AccessibilityEvent accessibilityEventF = F(i8, 2048);
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityEventF.setContentChangeTypes(1);
        }
        P(accessibilityEventF);
    }

    @TargetApi(28)
    private void S(String str) {
        this.f12941a.setAccessibilityPaneTitle(str);
    }

    private boolean U(final l lVar) {
        return lVar.f12987j > 0 && (l.u0(this.f12949i, new u5.c() { // from class: io.flutter.view.a
            @Override // u5.c
            public final boolean test(Object obj) {
                return c.D(lVar, (c.l) obj);
            }
        }) || !l.u0(this.f12949i, new u5.c() { // from class: io.flutter.view.b
            @Override // u5.c
            public final boolean test(Object obj) {
                return c.E((c.l) obj);
            }
        }));
    }

    @TargetApi(19)
    private void X(l lVar) {
        View viewB;
        Integer num;
        lVar.Q = null;
        if (lVar.f12986i != -1 && (num = this.f12950j) != null && this.f12944d.platformViewOfNode(num.intValue()) == this.f12945e.b(lVar.f12986i)) {
            O(this.f12950j.intValue(), 65536);
            this.f12950j = null;
        }
        if (lVar.f12986i != -1 && (viewB = this.f12945e.b(lVar.f12986i)) != null) {
            viewB.setImportantForAccessibility(4);
        }
        l lVar2 = this.f12949i;
        if (lVar2 == lVar) {
            O(lVar2.f12979b, 65536);
            this.f12949i = null;
        }
        if (this.f12953m == lVar) {
            this.f12953m = null;
        }
        if (this.f12955o == lVar) {
            this.f12955o = null;
        }
    }

    static /* synthetic */ int e(c cVar, int i8) {
        int i9 = i8 & cVar.f12952l;
        cVar.f12952l = i9;
        return i9;
    }

    static /* synthetic */ int f(c cVar, int i8) {
        int i9 = i8 | cVar.f12952l;
        cVar.f12952l = i9;
        return i9;
    }

    private AccessibilityEvent u(int i8, String str, String str2) {
        AccessibilityEvent accessibilityEventF = F(i8, 16);
        accessibilityEventF.setBeforeText(str);
        accessibilityEventF.getText().add(str2);
        int i9 = 0;
        while (i9 < str.length() && i9 < str2.length() && str.charAt(i9) == str2.charAt(i9)) {
            i9++;
        }
        if (i9 >= str.length() && i9 >= str2.length()) {
            return null;
        }
        accessibilityEventF.setFromIndex(i9);
        int length = str.length() - 1;
        int length2 = str2.length() - 1;
        while (length >= i9 && length2 >= i9 && str.charAt(length) == str2.charAt(length2)) {
            length--;
            length2--;
        }
        accessibilityEventF.setRemovedCount((length - i9) + 1);
        accessibilityEventF.setAddedCount((length2 - i9) + 1);
        return accessibilityEventF;
    }

    @TargetApi(28)
    private boolean v() {
        Activity activityC = u5.e.c(this.f12941a.getContext());
        if (activityC == null || activityC.getWindow() == null) {
            return false;
        }
        int i8 = activityC.getWindow().getAttributes().layoutInDisplayCutoutMode;
        return i8 == 2 || i8 == 0;
    }

    private Rect w(Rect rect) {
        Rect rect2 = new Rect(rect);
        int[] iArr = new int[2];
        this.f12941a.getLocationOnScreen(iArr);
        rect2.offset(iArr[0], iArr[1]);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h x(int i8) {
        h hVar = this.f12948h.get(Integer.valueOf(i8));
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h();
        hVar2.f12972b = i8;
        hVar2.f12971a = A + i8;
        this.f12948h.put(Integer.valueOf(i8), hVar2);
        return hVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l y(int i8) {
        l lVar = this.f12947g.get(Integer.valueOf(i8));
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(this);
        lVar2.f12979b = i8;
        this.f12947g.put(Integer.valueOf(i8), lVar2);
        return lVar2;
    }

    private l z() {
        return this.f12947g.get(0);
    }

    public boolean B() {
        return this.f12943c.isEnabled();
    }

    public boolean C() {
        return this.f12943c.isTouchExplorationEnabled();
    }

    public AccessibilityNodeInfo G(View view, int i8) {
        return AccessibilityNodeInfo.obtain(view, i8);
    }

    public boolean H(MotionEvent motionEvent) {
        if (!this.f12943c.isTouchExplorationEnabled() || this.f12947g.isEmpty()) {
            return false;
        }
        l lVarQ0 = z().q0(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f});
        if (lVarQ0 != null && lVarQ0.f12986i != -1) {
            return this.f12944d.onAccessibilityHoverEvent(lVarQ0.f12979b, motionEvent);
        }
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            A(motionEvent.getX(), motionEvent.getY());
        } else {
            if (motionEvent.getAction() != 10) {
                u4.b.a("flutter", "unexpected accessibility hover event: " + motionEvent);
                return false;
            }
            I();
        }
        return true;
    }

    public void N() {
        this.f12960t = true;
        this.f12945e.c();
        T(null);
        this.f12943c.removeAccessibilityStateChangeListener(this.f12962v);
        if (Build.VERSION.SDK_INT >= 19) {
            this.f12943c.removeTouchExplorationStateChangeListener(this.f12963w);
        }
        this.f12946f.unregisterContentObserver(this.f12964x);
        this.f12942b.g(null);
    }

    public void T(k kVar) {
        this.f12959s = kVar;
    }

    void V(ByteBuffer byteBuffer, String[] strArr) {
        while (byteBuffer.hasRemaining()) {
            h hVarX = x(byteBuffer.getInt());
            hVarX.f12973c = byteBuffer.getInt();
            int i8 = byteBuffer.getInt();
            String str = null;
            hVarX.f12974d = i8 == -1 ? null : strArr[i8];
            int i9 = byteBuffer.getInt();
            if (i9 != -1) {
                str = strArr[i9];
            }
            hVarX.f12975e = str;
        }
    }

    void W(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        l lVar;
        l lVar2;
        float f8;
        float f9;
        WindowInsets rootWindowInsets;
        View viewB;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.hasRemaining()) {
            l lVarY = y(byteBuffer.getInt());
            lVarY.x0(byteBuffer, strArr, byteBufferArr);
            if (!lVarY.p0(i.IS_HIDDEN)) {
                if (lVarY.p0(i.IS_FOCUSED)) {
                    this.f12953m = lVarY;
                }
                if (lVarY.B) {
                    arrayList.add(lVarY);
                }
                if (lVarY.f12986i != -1 && (viewB = this.f12945e.b(lVarY.f12986i)) != null) {
                    viewB.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        l lVarZ = z();
        ArrayList<l> arrayList2 = new ArrayList();
        if (lVarZ != null) {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 23) {
                if ((i8 >= 28 ? v() : true) && (rootWindowInsets = this.f12941a.getRootWindowInsets()) != null) {
                    if (!this.f12958r.equals(Integer.valueOf(rootWindowInsets.getSystemWindowInsetLeft()))) {
                        lVarZ.Y = true;
                        lVarZ.W = true;
                    }
                    this.f12958r = Integer.valueOf(rootWindowInsets.getSystemWindowInsetLeft());
                    Matrix.translateM(fArr, 0, r4.intValue(), 0.0f, 0.0f);
                }
            }
            lVarZ.w0(fArr, hashSet, false);
            lVarZ.c0(arrayList2);
        }
        l lVar3 = null;
        for (l lVar4 : arrayList2) {
            if (!this.f12956p.contains(Integer.valueOf(lVar4.f12979b))) {
                lVar3 = lVar4;
            }
        }
        if (lVar3 == null && arrayList2.size() > 0) {
            lVar3 = (l) arrayList2.get(arrayList2.size() - 1);
        }
        if (lVar3 != null && (lVar3.f12979b != this.f12957q || arrayList2.size() != this.f12956p.size())) {
            this.f12957q = lVar3.f12979b;
            J(lVar3);
        }
        this.f12956p.clear();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            this.f12956p.add(Integer.valueOf(((l) it.next()).f12979b));
        }
        Iterator<Map.Entry<Integer, l>> it2 = this.f12947g.entrySet().iterator();
        while (it2.hasNext()) {
            l value = it2.next().getValue();
            if (!hashSet.contains(value)) {
                X(value);
                it2.remove();
            }
        }
        R(0);
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            l lVar5 = (l) it3.next();
            if (lVar5.f0()) {
                AccessibilityEvent accessibilityEventF = F(lVar5.f12979b, 4096);
                float f10 = lVar5.f12989l;
                float f11 = lVar5.f12990m;
                if (Float.isInfinite(lVar5.f12990m)) {
                    if (f10 > 70000.0f) {
                        f10 = 70000.0f;
                    }
                    f11 = 100000.0f;
                }
                if (Float.isInfinite(lVar5.f12991n)) {
                    f8 = f11 + 100000.0f;
                    if (f10 < -70000.0f) {
                        f10 = -70000.0f;
                    }
                    f9 = f10 + 100000.0f;
                } else {
                    f8 = f11 - lVar5.f12991n;
                    f9 = f10 - lVar5.f12991n;
                }
                if (lVar5.m0(g.SCROLL_UP) || lVar5.m0(g.SCROLL_DOWN)) {
                    accessibilityEventF.setScrollY((int) f9);
                    accessibilityEventF.setMaxScrollY((int) f8);
                } else if (lVar5.m0(g.SCROLL_LEFT) || lVar5.m0(g.SCROLL_RIGHT)) {
                    accessibilityEventF.setScrollX((int) f9);
                    accessibilityEventF.setMaxScrollX((int) f8);
                }
                if (lVar5.f12987j > 0) {
                    accessibilityEventF.setItemCount(lVar5.f12987j);
                    accessibilityEventF.setFromIndex(lVar5.f12988k);
                    Iterator it4 = lVar5.S.iterator();
                    int i9 = 0;
                    while (it4.hasNext()) {
                        if (!((l) it4.next()).p0(i.IS_HIDDEN)) {
                            i9++;
                        }
                    }
                    accessibilityEventF.setToIndex((lVar5.f12988k + i9) - 1);
                }
                P(accessibilityEventF);
            }
            if (lVar5.p0(i.IS_LIVE_REGION) && lVar5.e0()) {
                R(lVar5.f12979b);
            }
            l lVar6 = this.f12949i;
            if (lVar6 != null && lVar6.f12979b == lVar5.f12979b) {
                i iVar = i.IS_SELECTED;
                if (!lVar5.n0(iVar) && lVar5.p0(iVar)) {
                    AccessibilityEvent accessibilityEventF2 = F(lVar5.f12979b, 4);
                    accessibilityEventF2.getText().add(lVar5.f12992o);
                    P(accessibilityEventF2);
                }
            }
            l lVar7 = this.f12953m;
            if (lVar7 != null && lVar7.f12979b == lVar5.f12979b && ((lVar2 = this.f12954n) == null || lVar2.f12979b != this.f12953m.f12979b)) {
                this.f12954n = this.f12953m;
                P(F(lVar5.f12979b, 8));
            } else if (this.f12953m == null) {
                this.f12954n = null;
            }
            l lVar8 = this.f12953m;
            if (lVar8 != null && lVar8.f12979b == lVar5.f12979b) {
                i iVar2 = i.IS_TEXT_FIELD;
                if (lVar5.n0(iVar2) && lVar5.p0(iVar2) && ((lVar = this.f12949i) == null || lVar.f12979b == this.f12953m.f12979b)) {
                    String str = lVar5.J != null ? lVar5.J : "";
                    String str2 = lVar5.f12994q != null ? lVar5.f12994q : "";
                    AccessibilityEvent accessibilityEventU = u(lVar5.f12979b, str, str2);
                    if (accessibilityEventU != null) {
                        P(accessibilityEventU);
                    }
                    if (lVar5.E != lVar5.f12984g || lVar5.F != lVar5.f12985h) {
                        AccessibilityEvent accessibilityEventF3 = F(lVar5.f12979b, 8192);
                        accessibilityEventF3.getText().add(str2);
                        accessibilityEventF3.setFromIndex(lVar5.f12984g);
                        accessibilityEventF3.setToIndex(lVar5.f12985h);
                        accessibilityEventF3.setItemCount(str2.length());
                        P(accessibilityEventF3);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0427 A[LOOP:0: B:237:0x0421->B:239:0x0427, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x044c  */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.accessibility.AccessibilityNodeInfo createAccessibilityNodeInfo(int r17) {
        /*
            Method dump skipped, instructions count: 1146
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.c.createAccessibilityNodeInfo(int):android.view.accessibility.AccessibilityNodeInfo");
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo findFocus(int i8) {
        l lVar;
        Integer num;
        int iIntValue;
        if (i8 == 1) {
            lVar = this.f12953m;
            if (lVar == null) {
                num = this.f12951k;
                if (num == null) {
                }
                iIntValue = num.intValue();
                return createAccessibilityNodeInfo(iIntValue);
            }
            iIntValue = lVar.f12979b;
            return createAccessibilityNodeInfo(iIntValue);
        }
        if (i8 != 2) {
            return null;
        }
        lVar = this.f12949i;
        if (lVar == null) {
            num = this.f12950j;
            if (num == null) {
                return null;
            }
            iIntValue = num.intValue();
            return createAccessibilityNodeInfo(iIntValue);
        }
        iIntValue = lVar.f12979b;
        return createAccessibilityNodeInfo(iIntValue);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i8, int i9, Bundle bundle) {
        int i10;
        if (i8 >= 65536) {
            boolean zPerformAction = this.f12944d.performAction(i8, i9, bundle);
            if (zPerformAction && i9 == 128) {
                this.f12950j = null;
            }
            return zPerformAction;
        }
        l lVar = this.f12947g.get(Integer.valueOf(i8));
        boolean z8 = false;
        if (lVar == null) {
            return false;
        }
        switch (i9) {
            case 16:
                this.f12942b.b(i8, g.TAP);
                return true;
            case 32:
                this.f12942b.b(i8, g.LONG_PRESS);
                return true;
            case 64:
                if (this.f12949i == null) {
                    this.f12941a.invalidate();
                }
                this.f12949i = lVar;
                this.f12942b.b(i8, g.DID_GAIN_ACCESSIBILITY_FOCUS);
                O(i8, 32768);
                if (lVar.o0(g.INCREASE) || lVar.o0(g.DECREASE)) {
                    O(i8, 4);
                }
                return true;
            case 128:
                l lVar2 = this.f12949i;
                if (lVar2 != null && lVar2.f12979b == i8) {
                    this.f12949i = null;
                }
                Integer num = this.f12950j;
                if (num != null && num.intValue() == i8) {
                    this.f12950j = null;
                }
                this.f12942b.b(i8, g.DID_LOSE_ACCESSIBILITY_FOCUS);
                O(i8, 65536);
                return true;
            case 256:
                if (Build.VERSION.SDK_INT < 18) {
                    return false;
                }
                return K(lVar, i8, bundle, true);
            case 512:
                if (Build.VERSION.SDK_INT < 18) {
                    return false;
                }
                return K(lVar, i8, bundle, false);
            case 4096:
                g gVar = g.SCROLL_UP;
                if (!lVar.o0(gVar)) {
                    gVar = g.SCROLL_LEFT;
                    if (!lVar.o0(gVar)) {
                        gVar = g.INCREASE;
                        if (!lVar.o0(gVar)) {
                            return false;
                        }
                        lVar.f12994q = lVar.f12996s;
                        lVar.f12995r = lVar.f12997t;
                        O(i8, 4);
                    }
                }
                this.f12942b.b(i8, gVar);
                return true;
            case 8192:
                g gVar2 = g.SCROLL_DOWN;
                if (!lVar.o0(gVar2)) {
                    gVar2 = g.SCROLL_RIGHT;
                    if (!lVar.o0(gVar2)) {
                        gVar2 = g.DECREASE;
                        if (!lVar.o0(gVar2)) {
                            return false;
                        }
                        lVar.f12994q = lVar.f12998u;
                        lVar.f12995r = lVar.f12999v;
                        O(i8, 4);
                    }
                }
                this.f12942b.b(i8, gVar2);
                return true;
            case 16384:
                this.f12942b.b(i8, g.COPY);
                return true;
            case 32768:
                this.f12942b.b(i8, g.PASTE);
                return true;
            case 65536:
                this.f12942b.b(i8, g.CUT);
                return true;
            case 131072:
                if (Build.VERSION.SDK_INT < 18) {
                    return false;
                }
                HashMap map = new HashMap();
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                    z8 = true;
                }
                if (z8) {
                    map.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                    i10 = bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT");
                } else {
                    map.put("base", Integer.valueOf(lVar.f12985h));
                    i10 = lVar.f12985h;
                }
                map.put("extent", Integer.valueOf(i10));
                this.f12942b.c(i8, g.SET_SELECTION, map);
                l lVar3 = this.f12947g.get(Integer.valueOf(i8));
                lVar3.f12984g = ((Integer) map.get("base")).intValue();
                lVar3.f12985h = ((Integer) map.get("extent")).intValue();
                return true;
            case 1048576:
                this.f12942b.b(i8, g.DISMISS);
                return true;
            case 2097152:
                if (Build.VERSION.SDK_INT < 21) {
                    return false;
                }
                return L(lVar, i8, bundle);
            case R.id.accessibilityActionShowOnScreen:
                this.f12942b.b(i8, g.SHOW_ON_SCREEN);
                return true;
            default:
                h hVar = this.f12948h.get(Integer.valueOf(i9 - A));
                if (hVar == null) {
                    return false;
                }
                this.f12942b.c(i8, g.CUSTOM_ACTION, Integer.valueOf(hVar.f12972b));
                return true;
        }
    }
}
