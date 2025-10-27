package io.flutter.plugin.editing;

import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import io.flutter.embedding.engine.systemchannels.n;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
class c extends SpannableStringBuilder {

    /* renamed from: g, reason: collision with root package name */
    private int f12626g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f12627h = 0;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList<b> f12628i = new ArrayList<>();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList<b> f12629j = new ArrayList<>();

    /* renamed from: k, reason: collision with root package name */
    private ArrayList<d> f12630k = new ArrayList<>();

    /* renamed from: l, reason: collision with root package name */
    private String f12631l;

    /* renamed from: m, reason: collision with root package name */
    private String f12632m;

    /* renamed from: n, reason: collision with root package name */
    private int f12633n;

    /* renamed from: o, reason: collision with root package name */
    private int f12634o;

    /* renamed from: p, reason: collision with root package name */
    private int f12635p;

    /* renamed from: q, reason: collision with root package name */
    private int f12636q;

    /* renamed from: r, reason: collision with root package name */
    private BaseInputConnection f12637r;

    class a extends BaseInputConnection {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Editable f12638a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, boolean z8, Editable editable) {
            super(view, z8);
            this.f12638a = editable;
        }

        @Override // android.view.inputmethod.BaseInputConnection
        public Editable getEditable() {
            return this.f12638a;
        }
    }

    interface b {
        void a(boolean z8, boolean z9, boolean z10);
    }

    public c(n.e eVar, View view) {
        this.f12637r = new a(view, true, this);
        if (eVar != null) {
            n(eVar);
        }
    }

    private void j(b bVar, boolean z8, boolean z9, boolean z10) {
        this.f12627h++;
        bVar.a(z8, z9, z10);
        this.f12627h--;
    }

    private void k(boolean z8, boolean z9, boolean z10) {
        if (z8 || z9 || z10) {
            Iterator<b> it = this.f12628i.iterator();
            while (it.hasNext()) {
                j(it.next(), z8, z9, z10);
            }
        }
    }

    public void a(b bVar) {
        ArrayList<b> arrayList;
        if (this.f12627h > 0) {
            u4.b.b("ListenableEditingState", "adding a listener " + bVar.toString() + " in a listener callback");
        }
        if (this.f12626g > 0) {
            u4.b.f("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            arrayList = this.f12629j;
        } else {
            arrayList = this.f12628i;
        }
        arrayList.add(bVar);
    }

    public void b() {
        this.f12626g++;
        if (this.f12627h > 0) {
            u4.b.b("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f12626g != 1 || this.f12628i.isEmpty()) {
            return;
        }
        this.f12632m = toString();
        this.f12633n = i();
        this.f12634o = h();
        this.f12635p = g();
        this.f12636q = f();
    }

    public void c() {
        this.f12630k.clear();
    }

    public void d() {
        int i8 = this.f12626g;
        if (i8 == 0) {
            u4.b.b("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        if (i8 == 1) {
            Iterator<b> it = this.f12629j.iterator();
            while (it.hasNext()) {
                j(it.next(), true, true, true);
            }
            if (!this.f12628i.isEmpty()) {
                u4.b.e("ListenableEditingState", "didFinishBatchEdit with " + String.valueOf(this.f12628i.size()) + " listener(s)");
                k(!toString().equals(this.f12632m), (this.f12633n == i() && this.f12634o == h()) ? false : true, (this.f12635p == g() && this.f12636q == f()) ? false : true);
            }
        }
        this.f12628i.addAll(this.f12629j);
        this.f12629j.clear();
        this.f12626g--;
    }

    public ArrayList<d> e() {
        ArrayList<d> arrayList = new ArrayList<>(this.f12630k);
        this.f12630k.clear();
        return arrayList;
    }

    public final int f() {
        return BaseInputConnection.getComposingSpanEnd(this);
    }

    public final int g() {
        return BaseInputConnection.getComposingSpanStart(this);
    }

    public final int h() {
        return Selection.getSelectionEnd(this);
    }

    public final int i() {
        return Selection.getSelectionStart(this);
    }

    public void l(b bVar) {
        if (this.f12627h > 0) {
            u4.b.b("ListenableEditingState", "removing a listener " + bVar.toString() + " in a listener callback");
        }
        this.f12628i.remove(bVar);
        if (this.f12626g > 0) {
            this.f12629j.remove(bVar);
        }
    }

    public void m(int i8, int i9) {
        if (i8 < 0 || i8 >= i9) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f12637r.setComposingRegion(i8, i9);
        }
    }

    public void n(n.e eVar) {
        b();
        replace(0, length(), (CharSequence) eVar.f12605a);
        if (eVar.c()) {
            Selection.setSelection(this, eVar.f12606b, eVar.f12607c);
        } else {
            Selection.removeSelection(this);
        }
        m(eVar.f12608d, eVar.f12609e);
        c();
        d();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i8, int i9, CharSequence charSequence, int i10, int i11) {
        boolean z8;
        boolean z9;
        if (this.f12627h > 0) {
            u4.b.b("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String string = toString();
        int i12 = i9 - i8;
        boolean z10 = i12 != i11 - i10;
        for (int i13 = 0; i13 < i12 && !z10; i13++) {
            z10 |= charAt(i8 + i13) != charSequence.charAt(i10 + i13);
        }
        if (z10) {
            this.f12631l = null;
        }
        int i14 = i();
        int iH = h();
        int iG = g();
        int iF = f();
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i8, i9, charSequence, i10, i11);
        boolean z11 = z10;
        this.f12630k.add(new d(string, i8, i9, charSequence, i(), h(), g(), f()));
        if (this.f12626g > 0) {
            return spannableStringBuilderReplace;
        }
        boolean z12 = (i() == i14 && h() == iH) ? false : true;
        if (g() == iG && f() == iF) {
            z8 = z11;
            z9 = false;
        } else {
            z8 = z11;
            z9 = true;
        }
        k(z8, z12, z9);
        return spannableStringBuilderReplace;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i8, int i9, int i10) {
        super.setSpan(obj, i8, i9, i10);
        this.f12630k.add(new d(toString(), i(), h(), g(), f()));
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public String toString() {
        String str = this.f12631l;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.f12631l = string;
        return string;
    }
}
