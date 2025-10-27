package x;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x.e;

/* loaded from: classes.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    private static int f18369d;

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f18370a;

    /* renamed from: b, reason: collision with root package name */
    public int f18371b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f18372c = -1;

    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;

        /* renamed from: e, reason: collision with root package name */
        public static final a f18373e = new a(1, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f18374f = new a(2, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f18375g = new a(4, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f18376h = new a(8, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f18377i = new a(16, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f18378j = new a(32, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f18379k = new a(64, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f18380l = new a(128, null);

        /* renamed from: m, reason: collision with root package name */
        public static final a f18381m = new a(256, null, e.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f18382n = new a(512, null, e.b.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f18383o = new a(1024, null, e.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f18384p = new a(2048, null, e.c.class);

        /* renamed from: q, reason: collision with root package name */
        public static final a f18385q = new a(4096, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f18386r = new a(8192, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f18387s = new a(16384, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f18388t = new a(32768, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f18389u = new a(65536, null);

        /* renamed from: v, reason: collision with root package name */
        public static final a f18390v = new a(131072, null, e.g.class);

        /* renamed from: w, reason: collision with root package name */
        public static final a f18391w = new a(262144, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f18392x = new a(524288, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f18393y = new a(1048576, null);

        /* renamed from: z, reason: collision with root package name */
        public static final a f18394z = new a(2097152, null, e.h.class);

        /* renamed from: a, reason: collision with root package name */
        final Object f18395a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18396b;

        /* renamed from: c, reason: collision with root package name */
        private final Class<? extends e.a> f18397c;

        /* renamed from: d, reason: collision with root package name */
        protected final e f18398d;

        static {
            int i8 = Build.VERSION.SDK_INT;
            A = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null, null);
            B = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, null, e.C0220e.class);
            C = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null, null);
            D = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null, null);
            E = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null, null);
            F = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null, null);
            G = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            H = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            I = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            J = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            K = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null, null);
            L = new a(i8 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, e.f.class);
            M = new a(i8 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, e.d.class);
            N = new a(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            O = new a(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            P = new a(i8 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            Q = new a(i8 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        }

        public a(int i8, CharSequence charSequence) {
            this(null, i8, charSequence, null, null);
        }

        private a(int i8, CharSequence charSequence, Class<? extends e.a> cls) {
            this(null, i8, charSequence, null, cls);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        a(Object obj, int i8, CharSequence charSequence, e eVar, Class<? extends e.a> cls) {
            this.f18396b = i8;
            this.f18398d = eVar;
            if (Build.VERSION.SDK_INT >= 21 && obj == null) {
                obj = new AccessibilityNodeInfo.AccessibilityAction(i8, charSequence);
            }
            this.f18395a = obj;
            this.f18397c = cls;
        }

        public int a() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f18395a).getId();
            }
            return 0;
        }

        public CharSequence b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f18395a).getLabel();
            }
            return null;
        }

        public boolean c(View view, Bundle bundle) {
            if (this.f18398d == null) {
                return false;
            }
            e.a aVar = null;
            Class<? extends e.a> cls = this.f18397c;
            if (cls != null) {
                try {
                    e.a aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    try {
                        aVarNewInstance.a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception e8) {
                        e = e8;
                        aVar = aVarNewInstance;
                        Class<? extends e.a> cls2 = this.f18397c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                        return this.f18398d.a(view, aVar);
                    }
                } catch (Exception e9) {
                    e = e9;
                }
            }
            return this.f18398d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = this.f18395a;
            Object obj3 = ((a) obj).f18395a;
            return obj2 == null ? obj3 == null : obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f18395a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    }

    private b(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f18370a = accessibilityNodeInfo;
    }

    private void G(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayQ = q(view);
        if (sparseArrayQ != null) {
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < sparseArrayQ.size(); i8++) {
                if (sparseArrayQ.valueAt(i8).get() == null) {
                    arrayList.add(Integer.valueOf(i8));
                }
            }
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                sparseArrayQ.remove(((Integer) arrayList.get(i9)).intValue());
            }
        }
    }

    private void H(int i8, boolean z8) {
        Bundle bundleN = n();
        if (bundleN != null) {
            int i9 = bundleN.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (i8 ^ (-1));
            if (!z8) {
                i8 = 0;
            }
            bundleN.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i8 | i9);
        }
    }

    public static b P(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new b(accessibilityNodeInfo);
    }

    private void b(ClickableSpan clickableSpan, Spanned spanned, int i8) {
        e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i8));
    }

    private void d() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f18370a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f18370a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f18370a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f18370a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    private List<Integer> e(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f18370a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f18370a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private static String g(int i8) {
        if (i8 == 1) {
            return "ACTION_FOCUS";
        }
        if (i8 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i8) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionImeEnter:
                return "ACTION_IME_ENTER";
            default:
                switch (i8) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i8) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    public static ClickableSpan[] l(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray<WeakReference<ClickableSpan>> o(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayQ = q(view);
        if (sparseArrayQ != null) {
            return sparseArrayQ;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(androidx.core.R.id.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    private SparseArray<WeakReference<ClickableSpan>> q(View view) {
        return (SparseArray) view.getTag(androidx.core.R.id.tag_accessibility_clickable_spans);
    }

    private boolean t() {
        return !e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int u(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                if (clickableSpan.equals(sparseArray.valueAt(i8).get())) {
                    return sparseArray.keyAt(i8);
                }
            }
        }
        int i9 = f18369d;
        f18369d = i9 + 1;
        return i9;
    }

    public boolean A() {
        return this.f18370a.isFocused();
    }

    public boolean B() {
        return this.f18370a.isLongClickable();
    }

    public boolean C() {
        return this.f18370a.isPassword();
    }

    public boolean D() {
        return this.f18370a.isScrollable();
    }

    public boolean E() {
        return this.f18370a.isSelected();
    }

    public boolean F(int i8, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f18370a.performAction(i8, bundle);
        }
        return false;
    }

    public void I(CharSequence charSequence) {
        this.f18370a.setClassName(charSequence);
    }

    public void J(boolean z8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f18370a.setHeading(z8);
        } else {
            H(2, z8);
        }
    }

    public void K(CharSequence charSequence) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            this.f18370a.setPaneTitle(charSequence);
        } else if (i8 >= 19) {
            this.f18370a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void L(boolean z8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f18370a.setScreenReaderFocusable(z8);
        } else {
            H(1, z8);
        }
    }

    public void M(boolean z8) {
        this.f18370a.setScrollable(z8);
    }

    public void N(CharSequence charSequence) {
        if (t.a.b()) {
            this.f18370a.setStateDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f18370a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public AccessibilityNodeInfo O() {
        return this.f18370a;
    }

    public void a(a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f18370a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f18395a);
        }
    }

    public void c(CharSequence charSequence, View view) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 19 || i8 >= 26) {
            return;
        }
        d();
        G(view);
        ClickableSpan[] clickableSpanArrL = l(charSequence);
        if (clickableSpanArrL == null || clickableSpanArrL.length <= 0) {
            return;
        }
        n().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", androidx.core.R.id.accessibility_action_clickable_span);
        SparseArray<WeakReference<ClickableSpan>> sparseArrayO = o(view);
        for (int i9 = 0; i9 < clickableSpanArrL.length; i9++) {
            int iU = u(clickableSpanArrL[i9], sparseArrayO);
            sparseArrayO.put(iU, new WeakReference<>(clickableSpanArrL[i9]));
            b(clickableSpanArrL[i9], (Spanned) charSequence, iU);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f18370a;
        if (accessibilityNodeInfo == null) {
            if (bVar.f18370a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(bVar.f18370a)) {
            return false;
        }
        return this.f18372c == bVar.f18372c && this.f18371b == bVar.f18371b;
    }

    public List<a> f() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f18370a.getActionList() : null;
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(new a(actionList.get(i8)));
        }
        return arrayList;
    }

    public int h() {
        return this.f18370a.getActions();
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f18370a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    public void i(Rect rect) {
        this.f18370a.getBoundsInParent(rect);
    }

    public void j(Rect rect) {
        this.f18370a.getBoundsInScreen(rect);
    }

    public CharSequence k() {
        return this.f18370a.getClassName();
    }

    public CharSequence m() {
        return this.f18370a.getContentDescription();
    }

    public Bundle n() {
        return Build.VERSION.SDK_INT >= 19 ? this.f18370a.getExtras() : new Bundle();
    }

    public CharSequence p() {
        return this.f18370a.getPackageName();
    }

    public CharSequence r() {
        if (!t()) {
            return this.f18370a.getText();
        }
        List<Integer> listE = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listE2 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listE3 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listE4 = e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f18370a.getText(), 0, this.f18370a.getText().length()));
        for (int i8 = 0; i8 < listE.size(); i8++) {
            spannableString.setSpan(new x.a(listE4.get(i8).intValue(), this, n().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listE.get(i8).intValue(), listE2.get(i8).intValue(), listE3.get(i8).intValue());
        }
        return spannableString;
    }

    public String s() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f18370a.getViewIdResourceName();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        i(rect);
        sb.append("; boundsInParent: " + rect);
        j(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(p());
        sb.append("; className: ");
        sb.append(k());
        sb.append("; text: ");
        sb.append(r());
        sb.append("; contentDescription: ");
        sb.append(m());
        sb.append("; viewId: ");
        sb.append(s());
        sb.append("; checkable: ");
        sb.append(v());
        sb.append("; checked: ");
        sb.append(w());
        sb.append("; focusable: ");
        sb.append(z());
        sb.append("; focused: ");
        sb.append(A());
        sb.append("; selected: ");
        sb.append(E());
        sb.append("; clickable: ");
        sb.append(x());
        sb.append("; longClickable: ");
        sb.append(B());
        sb.append("; enabled: ");
        sb.append(y());
        sb.append("; password: ");
        sb.append(C());
        sb.append("; scrollable: " + D());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<a> listF = f();
            for (int i8 = 0; i8 < listF.size(); i8++) {
                a aVar = listF.get(i8);
                String strG = g(aVar.a());
                if (strG.equals("ACTION_UNKNOWN") && aVar.b() != null) {
                    strG = aVar.b().toString();
                }
                sb.append(strG);
                if (i8 != listF.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int iH = h();
            while (iH != 0) {
                int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(iH);
                iH &= iNumberOfTrailingZeros ^ (-1);
                sb.append(g(iNumberOfTrailingZeros));
                if (iH != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean v() {
        return this.f18370a.isCheckable();
    }

    public boolean w() {
        return this.f18370a.isChecked();
    }

    public boolean x() {
        return this.f18370a.isClickable();
    }

    public boolean y() {
        return this.f18370a.isEnabled();
    }

    public boolean z() {
        return this.f18370a.isFocusable();
    }
}
