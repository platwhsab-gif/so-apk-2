package g;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.w0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final Class<?>[] f11663e;

    /* renamed from: f, reason: collision with root package name */
    static final Class<?>[] f11664f;

    /* renamed from: a, reason: collision with root package name */
    final Object[] f11665a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f11666b;

    /* renamed from: c, reason: collision with root package name */
    Context f11667c;

    /* renamed from: d, reason: collision with root package name */
    private Object f11668d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f11669c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        private Object f11670a;

        /* renamed from: b, reason: collision with root package name */
        private Method f11671b;

        public a(Object obj, String str) {
            this.f11670a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f11671b = cls.getMethod(str, f11669c);
            } catch (Exception e8) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e8);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f11671b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f11671b.invoke(this.f11670a, menuItem)).booleanValue();
                }
                this.f11671b.invoke(this.f11670a, menuItem);
                return true;
            } catch (Exception e8) {
                throw new RuntimeException(e8);
            }
        }
    }

    private class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a, reason: collision with root package name */
        private Menu f11672a;

        /* renamed from: b, reason: collision with root package name */
        private int f11673b;

        /* renamed from: c, reason: collision with root package name */
        private int f11674c;

        /* renamed from: d, reason: collision with root package name */
        private int f11675d;

        /* renamed from: e, reason: collision with root package name */
        private int f11676e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f11677f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f11678g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f11679h;

        /* renamed from: i, reason: collision with root package name */
        private int f11680i;

        /* renamed from: j, reason: collision with root package name */
        private int f11681j;

        /* renamed from: k, reason: collision with root package name */
        private CharSequence f11682k;

        /* renamed from: l, reason: collision with root package name */
        private CharSequence f11683l;

        /* renamed from: m, reason: collision with root package name */
        private int f11684m;

        /* renamed from: n, reason: collision with root package name */
        private char f11685n;

        /* renamed from: o, reason: collision with root package name */
        private int f11686o;

        /* renamed from: p, reason: collision with root package name */
        private char f11687p;

        /* renamed from: q, reason: collision with root package name */
        private int f11688q;

        /* renamed from: r, reason: collision with root package name */
        private int f11689r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f11690s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f11691t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f11692u;

        /* renamed from: v, reason: collision with root package name */
        private int f11693v;

        /* renamed from: w, reason: collision with root package name */
        private int f11694w;

        /* renamed from: x, reason: collision with root package name */
        private String f11695x;

        /* renamed from: y, reason: collision with root package name */
        private String f11696y;

        /* renamed from: z, reason: collision with root package name */
        private String f11697z;

        public b(Menu menu) {
            this.f11672a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f11667c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e8) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e8);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z8 = false;
            menuItem.setChecked(this.f11690s).setVisible(this.f11691t).setEnabled(this.f11692u).setCheckable(this.f11689r >= 1).setTitleCondensed(this.f11683l).setIcon(this.f11684m);
            int i8 = this.f11693v;
            if (i8 >= 0) {
                menuItem.setShowAsAction(i8);
            }
            if (this.f11697z != null) {
                if (g.this.f11667c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f11697z));
            }
            if (this.f11689r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof h.c) {
                    ((h.c) menuItem).h(true);
                }
            }
            String str = this.f11695x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f11663e, g.this.f11665a));
                z8 = true;
            }
            int i9 = this.f11694w;
            if (i9 > 0) {
                if (z8) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i9);
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                androidx.core.view.i.a(menuItem, bVar);
            }
            androidx.core.view.i.c(menuItem, this.B);
            androidx.core.view.i.g(menuItem, this.C);
            androidx.core.view.i.b(menuItem, this.f11685n, this.f11686o);
            androidx.core.view.i.f(menuItem, this.f11687p, this.f11688q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                androidx.core.view.i.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                androidx.core.view.i.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f11679h = true;
            i(this.f11672a.add(this.f11673b, this.f11680i, this.f11681j, this.f11682k));
        }

        public SubMenu b() {
            this.f11679h = true;
            SubMenu subMenuAddSubMenu = this.f11672a.addSubMenu(this.f11673b, this.f11680i, this.f11681j, this.f11682k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f11679h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f11667c.obtainStyledAttributes(attributeSet, R.styleable.MenuGroup);
            this.f11673b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MenuGroup_android_id, 0);
            this.f11674c = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_menuCategory, 0);
            this.f11675d = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_orderInCategory, 0);
            this.f11676e = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f11677f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_visible, true);
            this.f11678g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void g(AttributeSet attributeSet) {
            w0 w0VarT = w0.t(g.this.f11667c, attributeSet, R.styleable.MenuItem);
            this.f11680i = w0VarT.m(R.styleable.MenuItem_android_id, 0);
            this.f11681j = (w0VarT.j(R.styleable.MenuItem_android_menuCategory, this.f11674c) & (-65536)) | (w0VarT.j(R.styleable.MenuItem_android_orderInCategory, this.f11675d) & 65535);
            this.f11682k = w0VarT.o(R.styleable.MenuItem_android_title);
            this.f11683l = w0VarT.o(R.styleable.MenuItem_android_titleCondensed);
            this.f11684m = w0VarT.m(R.styleable.MenuItem_android_icon, 0);
            this.f11685n = c(w0VarT.n(R.styleable.MenuItem_android_alphabeticShortcut));
            this.f11686o = w0VarT.j(R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.f11687p = c(w0VarT.n(R.styleable.MenuItem_android_numericShortcut));
            this.f11688q = w0VarT.j(R.styleable.MenuItem_numericModifiers, 4096);
            int i8 = R.styleable.MenuItem_android_checkable;
            this.f11689r = w0VarT.r(i8) ? w0VarT.a(i8, false) : this.f11676e;
            this.f11690s = w0VarT.a(R.styleable.MenuItem_android_checked, false);
            this.f11691t = w0VarT.a(R.styleable.MenuItem_android_visible, this.f11677f);
            this.f11692u = w0VarT.a(R.styleable.MenuItem_android_enabled, this.f11678g);
            this.f11693v = w0VarT.j(R.styleable.MenuItem_showAsAction, -1);
            this.f11697z = w0VarT.n(R.styleable.MenuItem_android_onClick);
            this.f11694w = w0VarT.m(R.styleable.MenuItem_actionLayout, 0);
            this.f11695x = w0VarT.n(R.styleable.MenuItem_actionViewClass);
            String strN = w0VarT.n(R.styleable.MenuItem_actionProviderClass);
            this.f11696y = strN;
            boolean z8 = strN != null;
            if (z8 && this.f11694w == 0 && this.f11695x == null) {
                this.A = (androidx.core.view.b) e(strN, g.f11664f, g.this.f11666b);
            } else {
                if (z8) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = w0VarT.o(R.styleable.MenuItem_contentDescription);
            this.C = w0VarT.o(R.styleable.MenuItem_tooltipText);
            int i9 = R.styleable.MenuItem_iconTintMode;
            if (w0VarT.r(i9)) {
                this.E = e0.d(w0VarT.j(i9, -1), this.E);
            } else {
                this.E = null;
            }
            int i10 = R.styleable.MenuItem_iconTint;
            if (w0VarT.r(i10)) {
                this.D = w0VarT.c(i10);
            } else {
                this.D = null;
            }
            w0VarT.v();
            this.f11679h = false;
        }

        public void h() {
            this.f11673b = 0;
            this.f11674c = 0;
            this.f11675d = 0;
            this.f11676e = 0;
            this.f11677f = true;
            this.f11678g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f11663e = clsArr;
        f11664f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f11667c = context;
        Object[] objArr = {context};
        this.f11665a = objArr;
        this.f11666b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z8 = false;
        boolean z9 = false;
        while (!z8) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z9 && name2.equals(str)) {
                        str = null;
                        z9 = false;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            androidx.core.view.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z8 = true;
                    }
                }
            } else if (!z9) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z9 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f11668d == null) {
            this.f11668d = a(this.f11667c);
        }
        return this.f11668d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i8, Menu menu) {
        if (!(menu instanceof q.a)) {
            super.inflate(i8, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f11667c.getResources().getLayout(i8);
                    c(layout, Xml.asAttributeSet(layout), menu);
                } catch (IOException e8) {
                    throw new InflateException("Error inflating menu XML", e8);
                }
            } catch (XmlPullParserException e9) {
                throw new InflateException("Error inflating menu XML", e9);
            }
        } finally {
            if (layout != null) {
                layout.close();
            }
        }
    }
}
