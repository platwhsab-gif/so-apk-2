package io.flutter.plugin.editing;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStructure;
import android.view.WindowInsets;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.engine.systemchannels.n;
import io.flutter.plugin.editing.c;
import java.util.HashMap;
import l5.m;

/* loaded from: classes.dex */
public class e implements c.b {

    /* renamed from: a, reason: collision with root package name */
    private final View f12648a;

    /* renamed from: b, reason: collision with root package name */
    private final InputMethodManager f12649b;

    /* renamed from: c, reason: collision with root package name */
    private final AutofillManager f12650c;

    /* renamed from: d, reason: collision with root package name */
    private final n f12651d;

    /* renamed from: e, reason: collision with root package name */
    private c f12652e = new c(c.a.NO_TARGET, 0);

    /* renamed from: f, reason: collision with root package name */
    private n.b f12653f;

    /* renamed from: g, reason: collision with root package name */
    private SparseArray<n.b> f12654g;

    /* renamed from: h, reason: collision with root package name */
    private io.flutter.plugin.editing.c f12655h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f12656i;

    /* renamed from: j, reason: collision with root package name */
    private InputConnection f12657j;

    /* renamed from: k, reason: collision with root package name */
    private m f12658k;

    /* renamed from: l, reason: collision with root package name */
    private Rect f12659l;

    /* renamed from: m, reason: collision with root package name */
    private ImeSyncDeferringInsetsCallback f12660m;

    /* renamed from: n, reason: collision with root package name */
    private n.e f12661n;

    class a implements n.f {
        a() {
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void K() {
            e eVar = e.this;
            eVar.E(eVar.f12648a);
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void a(int i8, n.b bVar) {
            e.this.C(i8, bVar);
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void b(n.e eVar) {
            e eVar2 = e.this;
            eVar2.D(eVar2.f12648a, eVar);
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void c(String str, Bundle bundle) {
            e.this.A(str, bundle);
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void d(double d8, double d9, double[] dArr) {
            e.this.z(d8, d9, dArr);
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void e() {
            e.this.w();
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void f(boolean z8) {
            if (Build.VERSION.SDK_INT < 26 || e.this.f12650c == null) {
                return;
            }
            if (z8) {
                e.this.f12650c.commit();
            } else {
                e.this.f12650c.cancel();
            }
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void g() {
            e.this.m();
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void h(int i8) {
            e.this.B(i8);
        }

        @Override // io.flutter.embedding.engine.systemchannels.n.f
        public void i() {
            if (e.this.f12652e.f12667a == c.a.PLATFORM_VIEW) {
                e.this.x();
            } else {
                e eVar = e.this;
                eVar.s(eVar.f12648a);
            }
        }
    }

    class b implements d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f12663a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ double[] f12664b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ double[] f12665c;

        b(boolean z8, double[] dArr, double[] dArr2) {
            this.f12663a = z8;
            this.f12664b = dArr;
            this.f12665c = dArr2;
        }

        @Override // io.flutter.plugin.editing.e.d
        public void a(double d8, double d9) {
            double d10 = 1.0d;
            if (!this.f12663a) {
                double[] dArr = this.f12664b;
                d10 = 1.0d / (((dArr[3] * d8) + (dArr[7] * d9)) + dArr[15]);
            }
            double[] dArr2 = this.f12664b;
            double d11 = ((dArr2[0] * d8) + (dArr2[4] * d9) + dArr2[12]) * d10;
            double d12 = ((dArr2[1] * d8) + (dArr2[5] * d9) + dArr2[13]) * d10;
            double[] dArr3 = this.f12665c;
            if (d11 < dArr3[0]) {
                dArr3[0] = d11;
            } else if (d11 > dArr3[1]) {
                dArr3[1] = d11;
            }
            if (d12 < dArr3[2]) {
                dArr3[2] = d12;
            } else if (d12 > dArr3[3]) {
                dArr3[3] = d12;
            }
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        a f12667a;

        /* renamed from: b, reason: collision with root package name */
        int f12668b;

        enum a {
            NO_TARGET,
            FRAMEWORK_CLIENT,
            PLATFORM_VIEW
        }

        public c(a aVar, int i8) {
            this.f12667a = aVar;
            this.f12668b = i8;
        }
    }

    private interface d {
        void a(double d8, double d9);
    }

    @SuppressLint({"NewApi"})
    public e(View view, n nVar, m mVar) {
        this.f12648a = view;
        this.f12655h = new io.flutter.plugin.editing.c(null, view);
        this.f12649b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i8 = Build.VERSION.SDK_INT;
        this.f12650c = i8 >= 26 ? (AutofillManager) view.getContext().getSystemService(AutofillManager.class) : null;
        if (i8 >= 30) {
            int iNavigationBars = (view.getWindowSystemUiVisibility() & 2) == 0 ? 0 | WindowInsets.Type.navigationBars() : 0;
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view, (view.getWindowSystemUiVisibility() & 4) == 0 ? iNavigationBars | WindowInsets.Type.statusBars() : iNavigationBars, WindowInsets.Type.ime());
            this.f12660m = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
        }
        this.f12651d = nVar;
        nVar.m(new a());
        nVar.j();
        this.f12658k = mVar;
        mVar.v(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i8) {
        this.f12652e = new c(c.a.PLATFORM_VIEW, i8);
        this.f12657j = null;
    }

    private void F(n.b bVar) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (bVar == null || bVar.f12596j == null) {
            this.f12654g = null;
            return;
        }
        n.b[] bVarArr = bVar.f12597k;
        SparseArray<n.b> sparseArray = new SparseArray<>();
        this.f12654g = sparseArray;
        if (bVarArr == null) {
            sparseArray.put(bVar.f12596j.f12598a.hashCode(), bVar);
            return;
        }
        for (n.b bVar2 : bVarArr) {
            n.b.a aVar = bVar2.f12596j;
            if (aVar != null) {
                this.f12654g.put(aVar.f12598a.hashCode(), bVar2);
                this.f12650c.notifyValueChanged(this.f12648a, aVar.f12598a.hashCode(), AutofillValue.forText(aVar.f12600c.f12605a));
            }
        }
    }

    private boolean k() {
        n.c cVar;
        n.b bVar = this.f12653f;
        return bVar == null || (cVar = bVar.f12593g) == null || cVar.f12602a != n.g.NONE;
    }

    private static boolean n(n.e eVar, n.e eVar2) {
        int i8 = eVar.f12609e - eVar.f12608d;
        if (i8 != eVar2.f12609e - eVar2.f12608d) {
            return true;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (eVar.f12605a.charAt(eVar.f12608d + i9) != eVar2.f12605a.charAt(eVar2.f12608d + i9)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(View view) {
        x();
        this.f12649b.hideSoftInputFromWindow(view.getApplicationWindowToken(), 0);
    }

    private static int t(n.c cVar, boolean z8, boolean z9, boolean z10, boolean z11, n.d dVar) {
        n.g gVar = cVar.f12602a;
        if (gVar == n.g.DATETIME) {
            return 4;
        }
        if (gVar == n.g.NUMBER) {
            int i8 = cVar.f12603b ? 4098 : 2;
            return cVar.f12604c ? i8 | 8192 : i8;
        }
        if (gVar == n.g.PHONE) {
            return 3;
        }
        if (gVar == n.g.NONE) {
            return 0;
        }
        int i9 = 1;
        if (gVar == n.g.MULTILINE) {
            i9 = 131073;
        } else if (gVar == n.g.EMAIL_ADDRESS) {
            i9 = 33;
        } else if (gVar == n.g.URL) {
            i9 = 17;
        } else if (gVar == n.g.VISIBLE_PASSWORD) {
            i9 = 145;
        } else if (gVar == n.g.NAME) {
            i9 = 97;
        } else if (gVar == n.g.POSTAL_ADDRESS) {
            i9 = 113;
        }
        if (z8) {
            i9 = i9 | 524288 | 128;
        } else {
            if (z9) {
                i9 |= 32768;
            }
            if (!z10) {
                i9 |= 524288;
            }
        }
        return dVar == n.d.CHARACTERS ? i9 | 4096 : dVar == n.d.WORDS ? i9 | 8192 : dVar == n.d.SENTENCES ? i9 | 16384 : i9;
    }

    private boolean u() {
        return this.f12654g != null;
    }

    private void v(String str) {
        if (Build.VERSION.SDK_INT < 26 || this.f12650c == null || !u()) {
            return;
        }
        this.f12650c.notifyValueChanged(this.f12648a, this.f12653f.f12596j.f12598a.hashCode(), AutofillValue.forText(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (Build.VERSION.SDK_INT < 26 || this.f12650c == null || !u()) {
            return;
        }
        String str = this.f12653f.f12596j.f12598a;
        int[] iArr = new int[2];
        this.f12648a.getLocationOnScreen(iArr);
        Rect rect = new Rect(this.f12659l);
        rect.offset(iArr[0], iArr[1]);
        this.f12650c.notifyViewEntered(this.f12648a, str.hashCode(), rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        n.b bVar;
        if (Build.VERSION.SDK_INT < 26 || this.f12650c == null || (bVar = this.f12653f) == null || bVar.f12596j == null || !u()) {
            return;
        }
        this.f12650c.notifyViewExited(this.f12648a, this.f12653f.f12596j.f12598a.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(double d8, double d9, double[] dArr) {
        double[] dArr2 = new double[4];
        boolean z8 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d10 = dArr[12] / dArr[15];
        dArr2[1] = d10;
        dArr2[0] = d10;
        double d11 = dArr[13] / dArr[15];
        dArr2[3] = d11;
        dArr2[2] = d11;
        b bVar = new b(z8, dArr, dArr2);
        bVar.a(d8, 0.0d);
        bVar.a(d8, d9);
        bVar.a(0.0d, d9);
        Float fValueOf = Float.valueOf(this.f12648a.getContext().getResources().getDisplayMetrics().density);
        double d12 = dArr2[0];
        double dFloatValue = fValueOf.floatValue();
        Double.isNaN(dFloatValue);
        double d13 = dArr2[2];
        double dFloatValue2 = fValueOf.floatValue();
        Double.isNaN(dFloatValue2);
        int i8 = (int) (d13 * dFloatValue2);
        double d14 = dArr2[1];
        double dFloatValue3 = fValueOf.floatValue();
        Double.isNaN(dFloatValue3);
        int iCeil = (int) Math.ceil(d14 * dFloatValue3);
        double d15 = dArr2[3];
        double dFloatValue4 = fValueOf.floatValue();
        Double.isNaN(dFloatValue4);
        this.f12659l = new Rect((int) (d12 * dFloatValue), i8, iCeil, (int) Math.ceil(d15 * dFloatValue4));
    }

    public void A(String str, Bundle bundle) {
        this.f12649b.sendAppPrivateCommand(this.f12648a, str, bundle);
    }

    void C(int i8, n.b bVar) {
        x();
        this.f12653f = bVar;
        this.f12652e = k() ? new c(c.a.FRAMEWORK_CLIENT, i8) : new c(c.a.NO_TARGET, i8);
        this.f12655h.l(this);
        n.b.a aVar = bVar.f12596j;
        this.f12655h = new io.flutter.plugin.editing.c(aVar != null ? aVar.f12600c : null, this.f12648a);
        F(bVar);
        this.f12656i = true;
        this.f12659l = null;
        this.f12655h.a(this);
    }

    void D(View view, n.e eVar) {
        n.e eVar2;
        if (!this.f12656i && (eVar2 = this.f12661n) != null && eVar2.b()) {
            boolean zN = n(this.f12661n, eVar);
            this.f12656i = zN;
            if (zN) {
                u4.b.d("TextInputPlugin", "Composing region changed by the framework. Restarting the input method.");
            }
        }
        this.f12661n = eVar;
        this.f12655h.n(eVar);
        if (this.f12656i) {
            this.f12649b.restartInput(view);
            this.f12656i = false;
        }
    }

    void E(View view) {
        if (!k()) {
            s(view);
        } else {
            view.requestFocus();
            this.f12649b.showSoftInput(view, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    @Override // io.flutter.plugin.editing.c.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r9, boolean r10, boolean r11) {
        /*
            r8 = this;
            if (r9 == 0) goto Lb
            io.flutter.plugin.editing.c r9 = r8.f12655h
            java.lang.String r9 = r9.toString()
            r8.v(r9)
        Lb:
            io.flutter.plugin.editing.c r9 = r8.f12655h
            int r9 = r9.i()
            io.flutter.plugin.editing.c r10 = r8.f12655h
            int r10 = r10.h()
            io.flutter.plugin.editing.c r11 = r8.f12655h
            int r11 = r11.g()
            io.flutter.plugin.editing.c r0 = r8.f12655h
            int r7 = r0.f()
            io.flutter.plugin.editing.c r0 = r8.f12655h
            java.util.ArrayList r0 = r0.e()
            io.flutter.embedding.engine.systemchannels.n$e r1 = r8.f12661n
            if (r1 == 0) goto L52
            io.flutter.plugin.editing.c r1 = r8.f12655h
            java.lang.String r1 = r1.toString()
            io.flutter.embedding.engine.systemchannels.n$e r2 = r8.f12661n
            java.lang.String r2 = r2.f12605a
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L50
            io.flutter.embedding.engine.systemchannels.n$e r1 = r8.f12661n
            int r2 = r1.f12606b
            if (r9 != r2) goto L50
            int r2 = r1.f12607c
            if (r10 != r2) goto L50
            int r2 = r1.f12608d
            if (r11 != r2) goto L50
            int r1 = r1.f12609e
            if (r7 != r1) goto L50
            goto L52
        L50:
            r1 = 0
            goto L53
        L52:
            r1 = 1
        L53:
            if (r1 != 0) goto Lac
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "send EditingState to flutter: "
            r1.append(r2)
            io.flutter.plugin.editing.c r2 = r8.f12655h
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "TextInputPlugin"
            u4.b.e(r2, r1)
            io.flutter.embedding.engine.systemchannels.n$b r1 = r8.f12653f
            boolean r1 = r1.f12591e
            if (r1 == 0) goto L86
            io.flutter.embedding.engine.systemchannels.n r1 = r8.f12651d
            io.flutter.plugin.editing.e$c r2 = r8.f12652e
            int r2 = r2.f12668b
            r1.p(r2, r0)
            io.flutter.plugin.editing.c r0 = r8.f12655h
            r0.c()
            goto L99
        L86:
            io.flutter.embedding.engine.systemchannels.n r0 = r8.f12651d
            io.flutter.plugin.editing.e$c r1 = r8.f12652e
            int r1 = r1.f12668b
            io.flutter.plugin.editing.c r2 = r8.f12655h
            java.lang.String r2 = r2.toString()
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r7
            r0.o(r1, r2, r3, r4, r5, r6)
        L99:
            io.flutter.embedding.engine.systemchannels.n$e r6 = new io.flutter.embedding.engine.systemchannels.n$e
            io.flutter.plugin.editing.c r0 = r8.f12655h
            java.lang.String r1 = r0.toString()
            r0 = r6
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r8.f12661n = r6
            goto Lb1
        Lac:
            io.flutter.plugin.editing.c r9 = r8.f12655h
            r9.c()
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.e.a(boolean, boolean, boolean):void");
    }

    public void j(SparseArray<AutofillValue> sparseArray) {
        n.b.a aVar;
        n.b.a aVar2;
        if (Build.VERSION.SDK_INT >= 26 && (aVar = this.f12653f.f12596j) != null) {
            HashMap<String, n.e> map = new HashMap<>();
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                n.b bVar = this.f12654g.get(sparseArray.keyAt(i8));
                if (bVar != null && (aVar2 = bVar.f12596j) != null) {
                    String string = sparseArray.valueAt(i8).getTextValue().toString();
                    n.e eVar = new n.e(string, string.length(), string.length(), -1, -1);
                    if (aVar2.f12598a.equals(aVar.f12598a)) {
                        this.f12655h.n(eVar);
                    } else {
                        map.put(aVar2.f12598a, eVar);
                    }
                }
            }
            this.f12651d.q(this.f12652e.f12668b, map);
        }
    }

    public void l(int i8) {
        c cVar = this.f12652e;
        if (cVar.f12667a == c.a.PLATFORM_VIEW && cVar.f12668b == i8) {
            this.f12652e = new c(c.a.NO_TARGET, 0);
            x();
            this.f12649b.hideSoftInputFromWindow(this.f12648a.getApplicationWindowToken(), 0);
            this.f12649b.restartInput(this.f12648a);
            this.f12656i = false;
        }
    }

    void m() {
        this.f12655h.l(this);
        x();
        F(null);
        this.f12652e = new c(c.a.NO_TARGET, 0);
        this.f12659l = null;
    }

    public InputConnection o(View view, io.flutter.embedding.android.m mVar, EditorInfo editorInfo) {
        c.a aVar = this.f12652e.f12667a;
        if (aVar == c.a.NO_TARGET) {
            this.f12657j = null;
            return null;
        }
        if (aVar == c.a.PLATFORM_VIEW) {
            return null;
        }
        n.b bVar = this.f12653f;
        int iT = t(bVar.f12593g, bVar.f12587a, bVar.f12588b, bVar.f12589c, bVar.f12590d, bVar.f12592f);
        editorInfo.inputType = iT;
        editorInfo.imeOptions = 33554432;
        if (Build.VERSION.SDK_INT >= 26 && !this.f12653f.f12590d) {
            editorInfo.imeOptions = 33554432 | 16777216;
        }
        Integer num = this.f12653f.f12594h;
        int iIntValue = num == null ? (iT & 131072) != 0 ? 1 : 6 : num.intValue();
        String str = this.f12653f.f12595i;
        if (str != null) {
            editorInfo.actionLabel = str;
            editorInfo.actionId = iIntValue;
        }
        editorInfo.imeOptions = iIntValue | editorInfo.imeOptions;
        io.flutter.plugin.editing.b bVar2 = new io.flutter.plugin.editing.b(view, this.f12652e.f12668b, this.f12651d, mVar, this.f12655h, editorInfo);
        editorInfo.initialSelStart = this.f12655h.i();
        editorInfo.initialSelEnd = this.f12655h.h();
        this.f12657j = bVar2;
        return bVar2;
    }

    @SuppressLint({"NewApi"})
    public void p() {
        this.f12658k.D();
        this.f12651d.m(null);
        x();
        this.f12655h.l(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f12660m;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public InputMethodManager q() {
        return this.f12649b;
    }

    public boolean r(KeyEvent keyEvent) {
        InputConnection inputConnection;
        if (!q().isAcceptingText() || (inputConnection = this.f12657j) == null) {
            return false;
        }
        return inputConnection instanceof io.flutter.plugin.editing.b ? ((io.flutter.plugin.editing.b) inputConnection).f(keyEvent) : inputConnection.sendKeyEvent(keyEvent);
    }

    public void y(ViewStructure viewStructure, int i8) {
        ViewStructure viewStructure2;
        CharSequence charSequence;
        Rect rect;
        if (Build.VERSION.SDK_INT < 26 || !u()) {
            return;
        }
        String str = this.f12653f.f12596j.f12598a;
        AutofillId autofillId = viewStructure.getAutofillId();
        for (int i9 = 0; i9 < this.f12654g.size(); i9++) {
            int iKeyAt = this.f12654g.keyAt(i9);
            n.b.a aVar = this.f12654g.valueAt(i9).f12596j;
            if (aVar != null) {
                viewStructure.addChildCount(1);
                ViewStructure viewStructureNewChild = viewStructure.newChild(i9);
                viewStructureNewChild.setAutofillId(autofillId, iKeyAt);
                viewStructureNewChild.setAutofillHints(aVar.f12599b);
                viewStructureNewChild.setAutofillType(1);
                viewStructureNewChild.setVisibility(0);
                String str2 = aVar.f12601d;
                if (str2 != null) {
                    viewStructureNewChild.setHint(str2);
                }
                if (str.hashCode() != iKeyAt || (rect = this.f12659l) == null) {
                    viewStructure2 = viewStructureNewChild;
                    viewStructure2.setDimens(0, 0, 0, 0, 1, 1);
                    charSequence = aVar.f12600c.f12605a;
                } else {
                    viewStructure2 = viewStructureNewChild;
                    viewStructureNewChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), this.f12659l.height());
                    charSequence = this.f12655h;
                }
                viewStructure2.setAutofillValue(AutofillValue.forText(charSequence));
            }
        }
    }
}
