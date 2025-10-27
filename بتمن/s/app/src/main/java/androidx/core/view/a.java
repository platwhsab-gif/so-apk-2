package androidx.core.view;

import android.os.Build;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import x.b;

/* loaded from: classes.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f1756c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f1757a;

    /* renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f1758b;

    /* renamed from: androidx.core.view.a$a, reason: collision with other inner class name */
    static final class C0027a extends View.AccessibilityDelegate {

        /* renamed from: a, reason: collision with root package name */
        final a f1759a;

        C0027a(a aVar) {
            this.f1759a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f1759a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            x.c cVarB = this.f1759a.b(view);
            if (cVarB != null) {
                return (AccessibilityNodeProvider) cVarB.a();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1759a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            x.b bVarP = x.b.P(accessibilityNodeInfo);
            bVarP.L(v.F(view));
            bVarP.J(v.C(view));
            bVarP.K(v.m(view));
            bVarP.N(v.x(view));
            this.f1759a.g(view, bVarP);
            bVarP.c(accessibilityNodeInfo.getText(), view);
            List<b.a> listC = a.c(view);
            for (int i8 = 0; i8 < listC.size(); i8++) {
                bVarP.a(listC.get(i8));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1759a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f1759a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i8, Bundle bundle) {
            return this.f1759a.j(view, i8, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i8) {
            this.f1759a.l(view, i8);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f1759a.m(view, accessibilityEvent);
        }
    }

    public a() {
        this(f1756c);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f1757a = accessibilityDelegate;
        this.f1758b = new C0027a(this);
    }

    static List<b.a> c(View view) {
        List<b.a> list = (List) view.getTag(R.id.tag_accessibility_actions);
        return list == null ? Collections.emptyList() : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrL = x.b.l(view.createAccessibilityNodeInfo().getText());
            for (int i8 = 0; clickableSpanArrL != null && i8 < clickableSpanArrL.length; i8++) {
                if (clickableSpan.equals(clickableSpanArrL[i8])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i8, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i8)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f1757a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public x.c b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = this.f1757a.getAccessibilityNodeProvider(view)) == null) {
            return null;
        }
        return new x.c(accessibilityNodeProvider);
    }

    View.AccessibilityDelegate d() {
        return this.f1758b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f1757a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, x.b bVar) {
        this.f1757a.onInitializeAccessibilityNodeInfo(view, bVar.O());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f1757a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f1757a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i8, Bundle bundle) {
        List<b.a> listC = c(view);
        boolean zPerformAccessibilityAction = false;
        int i9 = 0;
        while (true) {
            if (i9 >= listC.size()) {
                break;
            }
            b.a aVar = listC.get(i9);
            if (aVar.a() == i8) {
                zPerformAccessibilityAction = aVar.c(view, bundle);
                break;
            }
            i9++;
        }
        if (!zPerformAccessibilityAction && Build.VERSION.SDK_INT >= 16) {
            zPerformAccessibilityAction = this.f1757a.performAccessibilityAction(view, i8, bundle);
        }
        return (zPerformAccessibilityAction || i8 != R.id.accessibility_action_clickable_span) ? zPerformAccessibilityAction : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i8) {
        this.f1757a.sendAccessibilityEvent(view, i8);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f1757a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
