package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends i0 implements g.c {

    /* renamed from: w0, reason: collision with root package name */
    static final n f1179w0;
    final ImageView A;
    final ImageView B;
    final ImageView C;
    private final View D;
    private o E;
    private Rect F;
    private Rect G;
    private int[] H;
    private int[] I;
    private final ImageView J;
    private final Drawable K;
    private final int L;
    private final int M;
    private final Intent N;
    private final Intent O;
    private final CharSequence P;
    private l Q;
    private k R;
    View.OnFocusChangeListener S;
    private m T;
    private View.OnClickListener U;
    private boolean V;
    private boolean W;

    /* renamed from: a0, reason: collision with root package name */
    z.a f1180a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f1181b0;

    /* renamed from: c0, reason: collision with root package name */
    private CharSequence f1182c0;

    /* renamed from: d0, reason: collision with root package name */
    private boolean f1183d0;

    /* renamed from: e0, reason: collision with root package name */
    private boolean f1184e0;

    /* renamed from: f0, reason: collision with root package name */
    private int f1185f0;

    /* renamed from: g0, reason: collision with root package name */
    private boolean f1186g0;

    /* renamed from: h0, reason: collision with root package name */
    private CharSequence f1187h0;

    /* renamed from: i0, reason: collision with root package name */
    private CharSequence f1188i0;

    /* renamed from: j0, reason: collision with root package name */
    private boolean f1189j0;

    /* renamed from: k0, reason: collision with root package name */
    private int f1190k0;

    /* renamed from: l0, reason: collision with root package name */
    SearchableInfo f1191l0;

    /* renamed from: m0, reason: collision with root package name */
    private Bundle f1192m0;

    /* renamed from: n0, reason: collision with root package name */
    private final Runnable f1193n0;

    /* renamed from: o0, reason: collision with root package name */
    private Runnable f1194o0;

    /* renamed from: p0, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f1195p0;

    /* renamed from: q0, reason: collision with root package name */
    private final View.OnClickListener f1196q0;

    /* renamed from: r0, reason: collision with root package name */
    View.OnKeyListener f1197r0;

    /* renamed from: s0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f1198s0;

    /* renamed from: t0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f1199t0;

    /* renamed from: u0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f1200u0;

    /* renamed from: v, reason: collision with root package name */
    final SearchAutoComplete f1201v;

    /* renamed from: v0, reason: collision with root package name */
    private TextWatcher f1202v0;

    /* renamed from: w, reason: collision with root package name */
    private final View f1203w;

    /* renamed from: x, reason: collision with root package name */
    private final View f1204x;

    /* renamed from: y, reason: collision with root package name */
    private final View f1205y;

    /* renamed from: z, reason: collision with root package name */
    final ImageView f1206z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: i, reason: collision with root package name */
        boolean f1207i;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i8) {
                return new SavedState[i8];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1207i = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1207i + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeValue(Boolean.valueOf(this.f1207i));
        }
    }

    public static class SearchAutoComplete extends androidx.appcompat.widget.d {

        /* renamed from: j, reason: collision with root package name */
        private int f1208j;

        /* renamed from: k, reason: collision with root package name */
        private SearchView f1209k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f1210l;

        /* renamed from: m, reason: collision with root package name */
        final Runnable f1211m;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.c();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i8) {
            super(context, attributeSet, i8);
            this.f1211m = new a();
            this.f1208j = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i8 = configuration.screenWidthDp;
            int i9 = configuration.screenHeightDp;
            if (i8 >= 960 && i9 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i8 < 600) {
                return (i8 < 640 || i9 < 480) ? 160 : 192;
            }
            return 192;
        }

        void a() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f1179w0.c(this);
                return;
            }
            setInputMethodMode(1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean b() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void c() {
            if (this.f1210l) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1210l = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1208j <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1210l) {
                removeCallbacks(this.f1211m);
                post(this.f1211m);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z8, int i8, Rect rect) {
            super.onFocusChanged(z8, i8, rect);
            this.f1209k.X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i8, KeyEvent keyEvent) {
            if (i8 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1209k.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i8, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z8) {
            super.onWindowFocusChanged(z8);
            if (z8 && this.f1209k.hasFocus() && getVisibility() == 0) {
                this.f1210l = true;
                if (SearchView.K(getContext())) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z8) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z8) {
                this.f1210l = false;
                removeCallbacks(this.f1211m);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1210l = true;
                    return;
                }
                this.f1210l = false;
                removeCallbacks(this.f1211m);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f1209k = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i8) {
            super.setThreshold(i8);
            this.f1208j = i8;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
            SearchView.this.W(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.d0();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.a aVar = SearchView.this.f1180a0;
            if (aVar instanceof q0) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z8) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.S;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z8);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            SearchView.this.z();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1206z) {
                searchView.T();
                return;
            }
            if (view == searchView.B) {
                searchView.P();
                return;
            }
            if (view == searchView.A) {
                searchView.U();
            } else if (view == searchView.C) {
                searchView.Y();
            } else if (view == searchView.f1201v) {
                searchView.F();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f1191l0 == null) {
                return false;
            }
            if (searchView.f1201v.isPopupShowing() && SearchView.this.f1201v.getListSelection() != -1) {
                return SearchView.this.V(view, i8, keyEvent);
            }
            if (SearchView.this.f1201v.b() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i8 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.N(0, null, searchView2.f1201v.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
            SearchView.this.U();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
            SearchView.this.Q(i8, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i8, long j8) {
            SearchView.this.R(i8);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public interface k {
        boolean a();
    }

    public interface l {
        boolean a(String str);

        boolean b(String str);
    }

    public interface m {
        boolean a(int i8);

        boolean b(int i8);
    }

    private static class n {

        /* renamed from: a, reason: collision with root package name */
        private Method f1223a;

        /* renamed from: b, reason: collision with root package name */
        private Method f1224b;

        /* renamed from: c, reason: collision with root package name */
        private Method f1225c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        n() throws SecurityException {
            this.f1223a = null;
            this.f1224b = null;
            this.f1225c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1223a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1224b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1225c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1224b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1223a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1225c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    private static class o extends TouchDelegate {

        /* renamed from: a, reason: collision with root package name */
        private final View f1226a;

        /* renamed from: b, reason: collision with root package name */
        private final Rect f1227b;

        /* renamed from: c, reason: collision with root package name */
        private final Rect f1228c;

        /* renamed from: d, reason: collision with root package name */
        private final Rect f1229d;

        /* renamed from: e, reason: collision with root package name */
        private final int f1230e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f1231f;

        public o(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1230e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1227b = new Rect();
            this.f1229d = new Rect();
            this.f1228c = new Rect();
            a(rect, rect2);
            this.f1226a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1227b.set(rect);
            this.f1229d.set(rect);
            Rect rect3 = this.f1229d;
            int i8 = this.f1230e;
            rect3.inset(-i8, -i8);
            this.f1228c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z8;
            float width;
            int height;
            boolean z9;
            int x8 = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z10 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z9 = this.f1231f;
                    if (z9 && !this.f1229d.contains(x8, y8)) {
                        z10 = z9;
                        z8 = false;
                    }
                } else {
                    if (action == 3) {
                        z9 = this.f1231f;
                        this.f1231f = false;
                    }
                    z8 = true;
                    z10 = false;
                }
                z10 = z9;
                z8 = true;
            } else {
                if (this.f1227b.contains(x8, y8)) {
                    this.f1231f = true;
                    z8 = true;
                }
                z8 = true;
                z10 = false;
            }
            if (!z10) {
                return false;
            }
            if (!z8 || this.f1228c.contains(x8, y8)) {
                Rect rect = this.f1228c;
                width = x8 - rect.left;
                height = y8 - rect.top;
            } else {
                width = this.f1226a.getWidth() / 2;
                height = this.f1226a.getHeight() / 2;
            }
            motionEvent.setLocation(width, height);
            return this.f1226a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f1179w0 = Build.VERSION.SDK_INT < 29 ? new n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.F = new Rect();
        this.G = new Rect();
        this.H = new int[2];
        this.I = new int[2];
        this.f1193n0 = new b();
        this.f1194o0 = new c();
        this.f1195p0 = new WeakHashMap<>();
        f fVar = new f();
        this.f1196q0 = fVar;
        this.f1197r0 = new g();
        h hVar = new h();
        this.f1198s0 = hVar;
        i iVar = new i();
        this.f1199t0 = iVar;
        j jVar = new j();
        this.f1200u0 = jVar;
        this.f1202v0 = new a();
        w0 w0VarU = w0.u(context, attributeSet, R.styleable.SearchView, i8, 0);
        LayoutInflater.from(context).inflate(w0VarU.m(R.styleable.SearchView_layout, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f1201v = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1203w = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f1204x = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f1205y = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f1206z = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.A = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.B = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.C = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.J = imageView5;
        androidx.core.view.v.U(viewFindViewById, w0VarU.f(R.styleable.SearchView_queryBackground));
        androidx.core.view.v.U(viewFindViewById2, w0VarU.f(R.styleable.SearchView_submitBackground));
        int i9 = R.styleable.SearchView_searchIcon;
        imageView.setImageDrawable(w0VarU.f(i9));
        imageView2.setImageDrawable(w0VarU.f(R.styleable.SearchView_goIcon));
        imageView3.setImageDrawable(w0VarU.f(R.styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(w0VarU.f(R.styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(w0VarU.f(i9));
        this.K = w0VarU.f(R.styleable.SearchView_searchHintIcon);
        y0.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.L = w0VarU.m(R.styleable.SearchView_suggestionRowLayout, R.layout.abc_search_dropdown_item_icons_2line);
        this.M = w0VarU.m(R.styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f1202v0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f1197r0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(w0VarU.a(R.styleable.SearchView_iconifiedByDefault, true));
        int iE = w0VarU.e(R.styleable.SearchView_android_maxWidth, -1);
        if (iE != -1) {
            setMaxWidth(iE);
        }
        this.P = w0VarU.o(R.styleable.SearchView_defaultQueryHint);
        this.f1182c0 = w0VarU.o(R.styleable.SearchView_queryHint);
        int iJ = w0VarU.j(R.styleable.SearchView_android_imeOptions, -1);
        if (iJ != -1) {
            setImeOptions(iJ);
        }
        int iJ2 = w0VarU.j(R.styleable.SearchView_android_inputType, -1);
        if (iJ2 != -1) {
            setInputType(iJ2);
        }
        setFocusable(w0VarU.a(R.styleable.SearchView_android_focusable, true));
        w0VarU.v();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.N = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.O = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.D = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        i0(this.V);
        e0();
    }

    private Intent A(String str, Uri uri, String str2, String str3, int i8, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1188i0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1192m0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i8 != 0) {
            intent.putExtra("action_key", i8);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1191l0.getSearchActivity());
        return intent;
    }

    private Intent B(Cursor cursor, int i8, String str) {
        int position;
        String strO;
        try {
            String strO2 = q0.o(cursor, "suggest_intent_action");
            if (strO2 == null) {
                strO2 = this.f1191l0.getSuggestIntentAction();
            }
            if (strO2 == null) {
                strO2 = "android.intent.action.SEARCH";
            }
            String str2 = strO2;
            String strO3 = q0.o(cursor, "suggest_intent_data");
            if (strO3 == null) {
                strO3 = this.f1191l0.getSuggestIntentData();
            }
            if (strO3 != null && (strO = q0.o(cursor, "suggest_intent_data_id")) != null) {
                strO3 = strO3 + "/" + Uri.encode(strO);
            }
            return A(str2, strO3 == null ? null : Uri.parse(strO3), q0.o(cursor, "suggest_intent_extra_data"), q0.o(cursor, "suggest_intent_query"), i8, str);
        } catch (RuntimeException e8) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e8);
            return null;
        }
    }

    private Intent C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1192m0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void E() {
        this.f1201v.dismissDropDown();
    }

    private void G(View view, Rect rect) {
        view.getLocationInWindow(this.H);
        getLocationInWindow(this.I);
        int[] iArr = this.H;
        int i8 = iArr[1];
        int[] iArr2 = this.I;
        int i9 = i8 - iArr2[1];
        int i10 = iArr[0] - iArr2[0];
        rect.set(i10, i9, view.getWidth() + i10, view.getHeight() + i9);
    }

    private CharSequence H(CharSequence charSequence) {
        if (!this.V || this.K == null) {
            return charSequence;
        }
        double textSize = this.f1201v.getTextSize();
        Double.isNaN(textSize);
        int i8 = (int) (textSize * 1.25d);
        this.K.setBounds(0, 0, i8, i8);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.K), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean I() {
        SearchableInfo searchableInfo = this.f1191l0;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = null;
        if (this.f1191l0.getVoiceSearchLaunchWebSearch()) {
            intent = this.N;
        } else if (this.f1191l0.getVoiceSearchLaunchRecognizer()) {
            intent = this.O;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    static boolean K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean L() {
        return (this.f1181b0 || this.f1186g0) && !J();
    }

    private void M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e8) {
            Log.e("SearchView", "Failed launch activity: " + intent, e8);
        }
    }

    private boolean O(int i8, int i9, String str) {
        Cursor cursorB = this.f1180a0.b();
        if (cursorB == null || !cursorB.moveToPosition(i8)) {
            return false;
        }
        M(B(cursorB, i9, str));
        return true;
    }

    private void Z() {
        post(this.f1193n0);
    }

    private void a0(int i8) {
        CharSequence charSequenceC;
        Editable text = this.f1201v.getText();
        Cursor cursorB = this.f1180a0.b();
        if (cursorB == null) {
            return;
        }
        if (!cursorB.moveToPosition(i8) || (charSequenceC = this.f1180a0.c(cursorB)) == null) {
            setQuery(text);
        } else {
            setQuery(charSequenceC);
        }
    }

    private void c0() {
        boolean z8 = true;
        boolean z9 = !TextUtils.isEmpty(this.f1201v.getText());
        if (!z9 && (!this.V || this.f1189j0)) {
            z8 = false;
        }
        this.B.setVisibility(z8 ? 0 : 8);
        Drawable drawable = this.B.getDrawable();
        if (drawable != null) {
            drawable.setState(z9 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void e0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1201v;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(H(queryHint));
    }

    private void f0() {
        this.f1201v.setThreshold(this.f1191l0.getSuggestThreshold());
        this.f1201v.setImeOptions(this.f1191l0.getImeOptions());
        int inputType = this.f1191l0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1191l0.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.f1201v.setInputType(inputType);
        z.a aVar = this.f1180a0;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f1191l0.getSuggestAuthority() != null) {
            q0 q0Var = new q0(getContext(), this, this.f1191l0, this.f1195p0);
            this.f1180a0 = q0Var;
            this.f1201v.setAdapter(q0Var);
            ((q0) this.f1180a0).x(this.f1183d0 ? 2 : 1);
        }
    }

    private void g0() {
        this.f1205y.setVisibility((L() && (this.A.getVisibility() == 0 || this.C.getVisibility() == 0)) ? 0 : 8);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void h0(boolean z8) {
        this.A.setVisibility((this.f1181b0 && L() && hasFocus() && (z8 || !this.f1186g0)) ? 0 : 8);
    }

    private void i0(boolean z8) {
        this.W = z8;
        int i8 = z8 ? 0 : 8;
        boolean z9 = !TextUtils.isEmpty(this.f1201v.getText());
        this.f1206z.setVisibility(i8);
        h0(z9);
        this.f1203w.setVisibility(z8 ? 8 : 0);
        this.J.setVisibility((this.J.getDrawable() == null || this.V) ? 8 : 0);
        c0();
        j0(!z9);
        g0();
    }

    private void j0(boolean z8) {
        int i8 = 8;
        if (this.f1186g0 && !J() && z8) {
            this.A.setVisibility(8);
            i8 = 0;
        }
        this.C.setVisibility(i8);
    }

    private void setQuery(CharSequence charSequence) {
        this.f1201v.setText(charSequence);
        this.f1201v.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void F() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1201v.refreshAutoCompleteResults();
            return;
        }
        n nVar = f1179w0;
        nVar.b(this.f1201v);
        nVar.a(this.f1201v);
    }

    public boolean J() {
        return this.W;
    }

    void N(int i8, String str, String str2) {
        getContext().startActivity(A("android.intent.action.SEARCH", null, null, str2, i8, str));
    }

    void P() {
        if (!TextUtils.isEmpty(this.f1201v.getText())) {
            this.f1201v.setText("");
            this.f1201v.requestFocus();
            this.f1201v.setImeVisibility(true);
        } else if (this.V) {
            k kVar = this.R;
            if (kVar == null || !kVar.a()) {
                clearFocus();
                i0(true);
            }
        }
    }

    boolean Q(int i8, int i9, String str) {
        m mVar = this.T;
        if (mVar != null && mVar.b(i8)) {
            return false;
        }
        O(i8, 0, null);
        this.f1201v.setImeVisibility(false);
        E();
        return true;
    }

    boolean R(int i8) {
        m mVar = this.T;
        if (mVar != null && mVar.a(i8)) {
            return false;
        }
        a0(i8);
        return true;
    }

    void S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void T() {
        i0(false);
        this.f1201v.requestFocus();
        this.f1201v.setImeVisibility(true);
        View.OnClickListener onClickListener = this.U;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void U() {
        Editable text = this.f1201v.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        l lVar = this.Q;
        if (lVar == null || !lVar.b(text.toString())) {
            if (this.f1191l0 != null) {
                N(0, null, text.toString());
            }
            this.f1201v.setImeVisibility(false);
            E();
        }
    }

    boolean V(View view, int i8, KeyEvent keyEvent) {
        if (this.f1191l0 != null && this.f1180a0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i8 == 66 || i8 == 84 || i8 == 61) {
                return Q(this.f1201v.getListSelection(), 0, null);
            }
            if (i8 == 21 || i8 == 22) {
                this.f1201v.setSelection(i8 == 21 ? 0 : this.f1201v.length());
                this.f1201v.setListSelection(0);
                this.f1201v.clearListSelection();
                this.f1201v.a();
                return true;
            }
            if (i8 == 19) {
                this.f1201v.getListSelection();
                return false;
            }
        }
        return false;
    }

    void W(CharSequence charSequence) {
        Editable text = this.f1201v.getText();
        this.f1188i0 = text;
        boolean z8 = !TextUtils.isEmpty(text);
        h0(z8);
        j0(!z8);
        c0();
        g0();
        if (this.Q != null && !TextUtils.equals(charSequence, this.f1187h0)) {
            this.Q.a(charSequence.toString());
        }
        this.f1187h0 = charSequence.toString();
    }

    void X() {
        i0(J());
        Z();
        if (this.f1201v.hasFocus()) {
            F();
        }
    }

    void Y() {
        Intent intentC;
        SearchableInfo searchableInfo = this.f1191l0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                intentC = D(this.N, searchableInfo);
            } else if (!searchableInfo.getVoiceSearchLaunchRecognizer()) {
                return;
            } else {
                intentC = C(this.O, searchableInfo);
            }
            getContext().startActivity(intentC);
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    public void b0(CharSequence charSequence, boolean z8) {
        this.f1201v.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1201v;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1188i0 = charSequence;
        }
        if (!z8 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        U();
    }

    @Override // g.c
    public void c() {
        if (this.f1189j0) {
            return;
        }
        this.f1189j0 = true;
        int imeOptions = this.f1201v.getImeOptions();
        this.f1190k0 = imeOptions;
        this.f1201v.setImeOptions(imeOptions | 33554432);
        this.f1201v.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1184e0 = true;
        super.clearFocus();
        this.f1201v.clearFocus();
        this.f1201v.setImeVisibility(false);
        this.f1184e0 = false;
    }

    @Override // g.c
    public void d() {
        b0("", false);
        clearFocus();
        i0(true);
        this.f1201v.setImeOptions(this.f1190k0);
        this.f1189j0 = false;
    }

    void d0() {
        int[] iArr = this.f1201v.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1204x.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1205y.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f1201v.getImeOptions();
    }

    public int getInputType() {
        return this.f1201v.getInputType();
    }

    public int getMaxWidth() {
        return this.f1185f0;
    }

    public CharSequence getQuery() {
        return this.f1201v.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1182c0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1191l0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.P : getContext().getText(this.f1191l0.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.M;
    }

    int getSuggestionRowLayout() {
        return this.L;
    }

    public z.a getSuggestionsAdapter() {
        return this.f1180a0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f1193n0);
        post(this.f1194o0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.i0, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        if (z8) {
            G(this.f1201v, this.F);
            Rect rect = this.G;
            Rect rect2 = this.F;
            rect.set(rect2.left, 0, rect2.right, i11 - i9);
            o oVar = this.E;
            if (oVar != null) {
                oVar.a(this.G, this.F);
                return;
            }
            o oVar2 = new o(this.G, this.F, this.f1201v);
            this.E = oVar2;
            setTouchDelegate(oVar2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    @Override // androidx.appcompat.widget.i0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            boolean r0 = r3.J()
            if (r0 == 0) goto La
            super.onMeasure(r4, r5)
            return
        La:
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r1) goto L2c
            if (r0 == 0) goto L22
            if (r0 == r2) goto L1d
            goto L39
        L1d:
            int r0 = r3.f1185f0
            if (r0 <= 0) goto L39
            goto L30
        L22:
            int r4 = r3.f1185f0
            if (r4 <= 0) goto L27
            goto L39
        L27:
            int r4 = r3.getPreferredWidth()
            goto L39
        L2c:
            int r0 = r3.f1185f0
            if (r0 <= 0) goto L31
        L30:
            goto L35
        L31:
            int r0 = r3.getPreferredWidth()
        L35:
            int r4 = java.lang.Math.min(r0, r4)
        L39:
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            if (r0 == r1) goto L4b
            if (r0 == 0) goto L46
            goto L53
        L46:
            int r5 = r3.getPreferredHeight()
            goto L53
        L4b:
            int r0 = r3.getPreferredHeight()
            int r5 = java.lang.Math.min(r0, r5)
        L53:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r2)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r2)
            super.onMeasure(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        i0(savedState.f1207i);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1207i = J();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z8) {
        super.onWindowFocusChanged(z8);
        Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i8, Rect rect) {
        if (this.f1184e0 || !isFocusable()) {
            return false;
        }
        if (J()) {
            return super.requestFocus(i8, rect);
        }
        boolean zRequestFocus = this.f1201v.requestFocus(i8, rect);
        if (zRequestFocus) {
            i0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f1192m0 = bundle;
    }

    public void setIconified(boolean z8) {
        if (z8) {
            P();
        } else {
            T();
        }
    }

    public void setIconifiedByDefault(boolean z8) {
        if (this.V == z8) {
            return;
        }
        this.V = z8;
        i0(z8);
        e0();
    }

    public void setImeOptions(int i8) {
        this.f1201v.setImeOptions(i8);
    }

    public void setInputType(int i8) {
        this.f1201v.setInputType(i8);
    }

    public void setMaxWidth(int i8) {
        this.f1185f0 = i8;
        requestLayout();
    }

    public void setOnCloseListener(k kVar) {
        this.R = kVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.S = onFocusChangeListener;
    }

    public void setOnQueryTextListener(l lVar) {
        this.Q = lVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.U = onClickListener;
    }

    public void setOnSuggestionListener(m mVar) {
        this.T = mVar;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f1182c0 = charSequence;
        e0();
    }

    public void setQueryRefinementEnabled(boolean z8) {
        this.f1183d0 = z8;
        z.a aVar = this.f1180a0;
        if (aVar instanceof q0) {
            ((q0) aVar).x(z8 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1191l0 = searchableInfo;
        if (searchableInfo != null) {
            f0();
            e0();
        }
        boolean zI = I();
        this.f1186g0 = zI;
        if (zI) {
            this.f1201v.setPrivateImeOptions("nm");
        }
        i0(J());
    }

    public void setSubmitButtonEnabled(boolean z8) {
        this.f1181b0 = z8;
        i0(J());
    }

    public void setSuggestionsAdapter(z.a aVar) {
        this.f1180a0 = aVar;
        this.f1201v.setAdapter(aVar);
    }

    void z() {
        if (this.D.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1204x.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = c1.b(this);
            int dimensionPixelSize = this.V ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f1201v.getDropDownBackground().getPadding(rect);
            int i8 = rect.left;
            this.f1201v.setDropDownHorizontalOffset(zB ? -i8 : paddingLeft - (i8 + dimensionPixelSize));
            this.f1201v.setDropDownWidth((((this.D.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
