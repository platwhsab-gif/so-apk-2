package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public abstract class v {

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f2302g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ ArrayList f2303h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ ArrayList f2304i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ ArrayList f2305j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ ArrayList f2306k;

        a(int i8, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f2302g = i8;
            this.f2303h = arrayList;
            this.f2304i = arrayList2;
            this.f2305j = arrayList3;
            this.f2306k = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i8 = 0; i8 < this.f2302g; i8++) {
                androidx.core.view.v.d0((View) this.f2303h.get(i8), (String) this.f2304i.get(i8));
                androidx.core.view.v.d0((View) this.f2305j.get(i8), (String) this.f2306k.get(i8));
            }
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f2308g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Map f2309h;

        b(ArrayList arrayList, Map map) {
            this.f2308g = arrayList;
            this.f2309h = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2308g.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) this.f2308g.get(i8);
                String strY = androidx.core.view.v.y(view);
                if (strY != null) {
                    androidx.core.view.v.d0(view, v.i(this.f2309h, strY));
                }
            }
        }
    }

    class c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f2311g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Map f2312h;

        c(ArrayList arrayList, Map map) {
            this.f2311g = arrayList;
            this.f2312h = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2311g.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) this.f2311g.get(i8);
                androidx.core.view.v.d0(view, (String) this.f2312h.get(androidx.core.view.v.y(view)));
            }
        }
    }

    protected static void d(List<View> list, View view) {
        int size = list.size();
        if (h(list, view, size)) {
            return;
        }
        if (androidx.core.view.v.y(view) != null) {
            list.add(view);
        }
        for (int i8 = size; i8 < list.size(); i8++) {
            View view2 = list.get(i8);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (!h(list, childAt, size) && androidx.core.view.v.y(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    private static boolean h(List<View> list, View view, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (list.get(i9) == view) {
                return true;
            }
        }
        return false;
    }

    static String i(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    protected static boolean l(List list) {
        return list == null || list.isEmpty();
    }

    public abstract void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract Object B(Object obj);

    public abstract void a(Object obj, View view);

    public abstract void b(Object obj, ArrayList<View> arrayList);

    public abstract void c(ViewGroup viewGroup, Object obj);

    public abstract boolean e(Object obj);

    void f(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            boolean z8 = view instanceof ViewGroup;
            View view2 = view;
            if (z8) {
                ViewGroup viewGroup = (ViewGroup) view;
                boolean zA = androidx.core.view.y.a(viewGroup);
                view2 = viewGroup;
                if (!zA) {
                    int childCount = viewGroup.getChildCount();
                    for (int i8 = 0; i8 < childCount; i8++) {
                        f(arrayList, viewGroup.getChildAt(i8));
                    }
                    return;
                }
            }
            arrayList.add(view2);
        }
    }

    public abstract Object g(Object obj);

    void j(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String strY = androidx.core.view.v.y(view);
            if (strY != null) {
                map.put(strY, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    j(map, viewGroup.getChildAt(i8));
                }
            }
        }
    }

    protected void k(View view, Rect rect) {
        if (androidx.core.view.v.D(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public abstract Object m(Object obj, Object obj2, Object obj3);

    public abstract Object n(Object obj, Object obj2, Object obj3);

    ArrayList<String> o(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view = arrayList.get(i8);
            arrayList2.add(androidx.core.view.v.y(view));
            androidx.core.view.v.d0(view, null);
        }
        return arrayList2;
    }

    public abstract void p(Object obj, View view);

    public abstract void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract void r(Object obj, View view, ArrayList<View> arrayList);

    void s(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        androidx.core.view.s.a(viewGroup, new c(arrayList, map));
    }

    public abstract void t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    public abstract void u(Object obj, Rect rect);

    public abstract void v(Object obj, View view);

    public void w(Fragment fragment, Object obj, t.b bVar, Runnable runnable) {
        runnable.run();
    }

    void x(View view, ArrayList<View> arrayList, Map<String, String> map) {
        androidx.core.view.s.a(view, new b(arrayList, map));
    }

    void y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = arrayList.get(i8);
            String strY = androidx.core.view.v.y(view2);
            arrayList4.add(strY);
            if (strY != null) {
                androidx.core.view.v.d0(view2, null);
                String str = map.get(strY);
                int i9 = 0;
                while (true) {
                    if (i9 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i9))) {
                        androidx.core.view.v.d0(arrayList2.get(i9), strY);
                        break;
                    }
                    i9++;
                }
            }
        }
        androidx.core.view.s.a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    public abstract void z(Object obj, View view, ArrayList<View> arrayList);
}
