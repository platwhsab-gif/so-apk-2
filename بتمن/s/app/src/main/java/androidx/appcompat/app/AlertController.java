package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.i0;
import androidx.core.view.v;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* renamed from: a, reason: collision with root package name */
    private final Context f660a;

    /* renamed from: b, reason: collision with root package name */
    final d.b f661b;

    /* renamed from: c, reason: collision with root package name */
    private final Window f662c;

    /* renamed from: d, reason: collision with root package name */
    private final int f663d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f664e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f665f;

    /* renamed from: g, reason: collision with root package name */
    ListView f666g;

    /* renamed from: h, reason: collision with root package name */
    private View f667h;

    /* renamed from: i, reason: collision with root package name */
    private int f668i;

    /* renamed from: j, reason: collision with root package name */
    private int f669j;

    /* renamed from: k, reason: collision with root package name */
    private int f670k;

    /* renamed from: l, reason: collision with root package name */
    private int f671l;

    /* renamed from: m, reason: collision with root package name */
    private int f672m;

    /* renamed from: o, reason: collision with root package name */
    Button f674o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f675p;

    /* renamed from: q, reason: collision with root package name */
    Message f676q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f677r;

    /* renamed from: s, reason: collision with root package name */
    Button f678s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f679t;

    /* renamed from: u, reason: collision with root package name */
    Message f680u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f681v;

    /* renamed from: w, reason: collision with root package name */
    Button f682w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f683x;

    /* renamed from: y, reason: collision with root package name */
    Message f684y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f685z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f673n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    public static class RecycleListView extends ListView {

        /* renamed from: g, reason: collision with root package name */
        private final int f686g;

        /* renamed from: h, reason: collision with root package name */
        private final int f687h;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RecycleListView);
            this.f687h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f686g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RecycleListView_paddingTopNoTitle, -1);
        }

        public void a(boolean z8, boolean z9) {
            if (z9 && z8) {
                return;
            }
            setPadding(getPaddingLeft(), z8 ? getPaddingTop() : this.f686g, getPaddingRight(), z9 ? getPaddingBottom() : this.f687h);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message messageObtain = ((view != alertController.f674o || (message2 = alertController.f676q) == null) && (view != alertController.f678s || (message2 = alertController.f680u) == null)) ? (view != alertController.f682w || (message = alertController.f684y) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f661b).sendToTarget();
        }
    }

    class b implements NestedScrollView.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f689a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f690b;

        b(View view, View view2) {
            this.f689a = view;
            this.f690b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.b
        public void a(NestedScrollView nestedScrollView, int i8, int i9, int i10, int i11) {
            AlertController.f(nestedScrollView, this.f689a, this.f690b);
        }
    }

    class c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f692g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ View f693h;

        c(View view, View view2) {
            this.f692g = view;
            this.f693h = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.A, this.f692g, this.f693h);
        }
    }

    class d implements AbsListView.OnScrollListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f695a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f696b;

        d(View view, View view2) {
            this.f695a = view;
            this.f696b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i8, int i9, int i10) {
            AlertController.f(absListView, this.f695a, this.f696b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i8) {
        }
    }

    class e implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f698g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ View f699h;

        e(View view, View view2) {
            this.f698g = view;
            this.f699h = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.f666g, this.f698g, this.f699h);
        }
    }

    public static class f {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;
        public e O;

        /* renamed from: a, reason: collision with root package name */
        public final Context f701a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f702b;

        /* renamed from: d, reason: collision with root package name */
        public Drawable f704d;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f706f;

        /* renamed from: g, reason: collision with root package name */
        public View f707g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f708h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f709i;

        /* renamed from: j, reason: collision with root package name */
        public Drawable f710j;

        /* renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f711k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f712l;

        /* renamed from: m, reason: collision with root package name */
        public Drawable f713m;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f714n;

        /* renamed from: o, reason: collision with root package name */
        public CharSequence f715o;

        /* renamed from: p, reason: collision with root package name */
        public Drawable f716p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f717q;

        /* renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f719s;

        /* renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f720t;

        /* renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f721u;

        /* renamed from: v, reason: collision with root package name */
        public CharSequence[] f722v;

        /* renamed from: w, reason: collision with root package name */
        public ListAdapter f723w;

        /* renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f724x;

        /* renamed from: y, reason: collision with root package name */
        public int f725y;

        /* renamed from: z, reason: collision with root package name */
        public View f726z;

        /* renamed from: c, reason: collision with root package name */
        public int f703c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f705e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean P = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f718r = true;

        class a extends ArrayAdapter<CharSequence> {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ RecycleListView f727g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i8, int i9, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i8, i9, charSequenceArr);
                this.f727g = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i8, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i8, view, viewGroup);
                boolean[] zArr = f.this.F;
                if (zArr != null && zArr[i8]) {
                    this.f727g.setItemChecked(i8, true);
                }
                return view2;
            }
        }

        class b extends CursorAdapter {

            /* renamed from: g, reason: collision with root package name */
            private final int f729g;

            /* renamed from: h, reason: collision with root package name */
            private final int f730h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ RecycleListView f731i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ AlertController f732j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z8, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z8);
                this.f731i = recycleListView;
                this.f732j = alertController;
                Cursor cursor2 = getCursor();
                this.f729g = cursor2.getColumnIndexOrThrow(f.this.L);
                this.f730h = cursor2.getColumnIndexOrThrow(f.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(android.R.id.text1)).setText(cursor.getString(this.f729g));
                this.f731i.setItemChecked(cursor.getPosition(), cursor.getInt(this.f730h) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return f.this.f702b.inflate(this.f732j.M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ AlertController f734g;

            c(AlertController alertController) {
                this.f734g = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
                f.this.f724x.onClick(this.f734g.f661b, i8);
                if (f.this.H) {
                    return;
                }
                this.f734g.f661b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ RecycleListView f736g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ AlertController f737h;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f736g = recycleListView;
                this.f737h = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
                boolean[] zArr = f.this.F;
                if (zArr != null) {
                    zArr[i8] = this.f736g.isItemChecked(i8);
                }
                f.this.J.onClick(this.f737h.f661b, i8, this.f736g.isItemChecked(i8));
            }
        }

        public interface e {
            void a(ListView listView);
        }

        public f(Context context) {
            this.f701a = context;
            this.f702b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void b(androidx.appcompat.app.AlertController r11) {
            /*
                r10 = this;
                android.view.LayoutInflater r0 = r10.f702b
                int r1 = r11.L
                r2 = 0
                android.view.View r0 = r0.inflate(r1, r2)
                androidx.appcompat.app.AlertController$RecycleListView r0 = (androidx.appcompat.app.AlertController.RecycleListView) r0
                boolean r1 = r10.G
                r8 = 1
                if (r1 == 0) goto L35
                android.database.Cursor r1 = r10.K
                if (r1 != 0) goto L26
                androidx.appcompat.app.AlertController$f$a r9 = new androidx.appcompat.app.AlertController$f$a
                android.content.Context r3 = r10.f701a
                int r4 = r11.M
                r5 = 16908308(0x1020014, float:2.3877285E-38)
                java.lang.CharSequence[] r6 = r10.f722v
                r1 = r9
                r2 = r10
                r7 = r0
                r1.<init>(r3, r4, r5, r6, r7)
                goto L6b
            L26:
                androidx.appcompat.app.AlertController$f$b r9 = new androidx.appcompat.app.AlertController$f$b
                android.content.Context r3 = r10.f701a
                android.database.Cursor r4 = r10.K
                r5 = 0
                r1 = r9
                r2 = r10
                r6 = r0
                r7 = r11
                r1.<init>(r3, r4, r5, r6, r7)
                goto L6b
            L35:
                boolean r1 = r10.H
                if (r1 == 0) goto L3c
                int r1 = r11.N
                goto L3e
            L3c:
                int r1 = r11.O
            L3e:
                r4 = r1
                android.database.Cursor r1 = r10.K
                r2 = 16908308(0x1020014, float:2.3877285E-38)
                if (r1 == 0) goto L5d
                android.widget.SimpleCursorAdapter r9 = new android.widget.SimpleCursorAdapter
                android.content.Context r3 = r10.f701a
                android.database.Cursor r5 = r10.K
                java.lang.String[] r6 = new java.lang.String[r8]
                java.lang.String r1 = r10.L
                r7 = 0
                r6[r7] = r1
                int[] r1 = new int[r8]
                r1[r7] = r2
                r2 = r9
                r7 = r1
                r2.<init>(r3, r4, r5, r6, r7)
                goto L6b
            L5d:
                android.widget.ListAdapter r9 = r10.f723w
                if (r9 == 0) goto L62
                goto L6b
            L62:
                androidx.appcompat.app.AlertController$h r9 = new androidx.appcompat.app.AlertController$h
                android.content.Context r1 = r10.f701a
                java.lang.CharSequence[] r3 = r10.f722v
                r9.<init>(r1, r4, r2, r3)
            L6b:
                androidx.appcompat.app.AlertController$f$e r1 = r10.O
                if (r1 == 0) goto L72
                r1.a(r0)
            L72:
                r11.H = r9
                int r1 = r10.I
                r11.I = r1
                android.content.DialogInterface$OnClickListener r1 = r10.f724x
                if (r1 == 0) goto L85
                androidx.appcompat.app.AlertController$f$c r1 = new androidx.appcompat.app.AlertController$f$c
                r1.<init>(r11)
            L81:
                r0.setOnItemClickListener(r1)
                goto L8f
            L85:
                android.content.DialogInterface$OnMultiChoiceClickListener r1 = r10.J
                if (r1 == 0) goto L8f
                androidx.appcompat.app.AlertController$f$d r1 = new androidx.appcompat.app.AlertController$f$d
                r1.<init>(r0, r11)
                goto L81
            L8f:
                android.widget.AdapterView$OnItemSelectedListener r1 = r10.N
                if (r1 == 0) goto L96
                r0.setOnItemSelectedListener(r1)
            L96:
                boolean r1 = r10.H
                if (r1 == 0) goto L9e
                r0.setChoiceMode(r8)
                goto La6
            L9e:
                boolean r1 = r10.G
                if (r1 == 0) goto La6
                r1 = 2
                r0.setChoiceMode(r1)
            La6:
                r11.f666g = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertController.f.b(androidx.appcompat.app.AlertController):void");
        }

        public void a(AlertController alertController) {
            View view = this.f707g;
            if (view != null) {
                alertController.l(view);
            } else {
                CharSequence charSequence = this.f706f;
                if (charSequence != null) {
                    alertController.q(charSequence);
                }
                Drawable drawable = this.f704d;
                if (drawable != null) {
                    alertController.n(drawable);
                }
                int i8 = this.f703c;
                if (i8 != 0) {
                    alertController.m(i8);
                }
                int i9 = this.f705e;
                if (i9 != 0) {
                    alertController.m(alertController.c(i9));
                }
            }
            CharSequence charSequence2 = this.f708h;
            if (charSequence2 != null) {
                alertController.o(charSequence2);
            }
            CharSequence charSequence3 = this.f709i;
            if (charSequence3 != null || this.f710j != null) {
                alertController.k(-1, charSequence3, this.f711k, null, this.f710j);
            }
            CharSequence charSequence4 = this.f712l;
            if (charSequence4 != null || this.f713m != null) {
                alertController.k(-2, charSequence4, this.f714n, null, this.f713m);
            }
            CharSequence charSequence5 = this.f715o;
            if (charSequence5 != null || this.f716p != null) {
                alertController.k(-3, charSequence5, this.f717q, null, this.f716p);
            }
            if (this.f722v != null || this.K != null || this.f723w != null) {
                b(alertController);
            }
            View view2 = this.f726z;
            if (view2 != null) {
                if (this.E) {
                    alertController.t(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController.s(view2);
                    return;
                }
            }
            int i10 = this.f725y;
            if (i10 != 0) {
                alertController.r(i10);
            }
        }
    }

    private static final class g extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference<DialogInterface> f739a;

        public g(DialogInterface dialogInterface) {
            this.f739a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == -3 || i8 == -2 || i8 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f739a.get(), message.what);
            } else {
                if (i8 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class h extends ArrayAdapter<CharSequence> {
        public h(Context context, int i8, int i9, CharSequence[] charSequenceArr) {
            super(context, i8, i9, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i8) {
            return i8;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, d.b bVar, Window window) {
        this.f660a = context;
        this.f661b = bVar;
        this.f662c = window;
        this.R = new g(bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R.styleable.AlertDialog, R.attr.alertDialogStyle, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AlertDialog_android_layout, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AlertDialog_listLayout, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AlertDialog_listItemLayout, 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AlertDialog_showTitle, true);
        this.f663d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        bVar.f(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void f(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private ViewGroup i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int j() {
        int i8 = this.K;
        return (i8 != 0 && this.Q == 1) ? i8 : this.J;
    }

    private void p(ViewGroup viewGroup, View view, int i8, int i9) {
        View viewFindViewById = this.f662c.findViewById(R.id.scrollIndicatorUp);
        View viewFindViewById2 = this.f662c.findViewById(R.id.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT >= 23) {
            v.c0(view, i8, i9);
            if (viewFindViewById != null) {
                viewGroup.removeView(viewFindViewById);
            }
            if (viewFindViewById2 == null) {
                return;
            }
        } else {
            if (viewFindViewById != null && (i8 & 1) == 0) {
                viewGroup.removeView(viewFindViewById);
                viewFindViewById = null;
            }
            if (viewFindViewById2 != null && (i8 & 2) == 0) {
                viewGroup.removeView(viewFindViewById2);
                viewFindViewById2 = null;
            }
            if (viewFindViewById == null && viewFindViewById2 == null) {
                return;
            }
            if (this.f665f != null) {
                this.A.setOnScrollChangeListener(new b(viewFindViewById, viewFindViewById2));
                this.A.post(new c(viewFindViewById, viewFindViewById2));
                return;
            }
            ListView listView = this.f666g;
            if (listView != null) {
                listView.setOnScrollListener(new d(viewFindViewById, viewFindViewById2));
                this.f666g.post(new e(viewFindViewById, viewFindViewById2));
                return;
            } else {
                if (viewFindViewById != null) {
                    viewGroup.removeView(viewFindViewById);
                }
                if (viewFindViewById2 == null) {
                    return;
                }
            }
        }
        viewGroup.removeView(viewFindViewById2);
    }

    private void u(ViewGroup viewGroup) {
        int i8;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(android.R.id.button1);
        this.f674o = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f675p) && this.f677r == null) {
            this.f674o.setVisibility(8);
            i8 = 0;
        } else {
            this.f674o.setText(this.f675p);
            Drawable drawable = this.f677r;
            if (drawable != null) {
                int i9 = this.f663d;
                drawable.setBounds(0, 0, i9, i9);
                this.f674o.setCompoundDrawables(this.f677r, null, null, null);
            }
            this.f674o.setVisibility(0);
            i8 = 1;
        }
        Button button3 = (Button) viewGroup.findViewById(android.R.id.button2);
        this.f678s = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f679t) && this.f681v == null) {
            this.f678s.setVisibility(8);
        } else {
            this.f678s.setText(this.f679t);
            Drawable drawable2 = this.f681v;
            if (drawable2 != null) {
                int i10 = this.f663d;
                drawable2.setBounds(0, 0, i10, i10);
                this.f678s.setCompoundDrawables(this.f681v, null, null, null);
            }
            this.f678s.setVisibility(0);
            i8 |= 2;
        }
        Button button4 = (Button) viewGroup.findViewById(android.R.id.button3);
        this.f682w = button4;
        button4.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f683x) && this.f685z == null) {
            this.f682w.setVisibility(8);
        } else {
            this.f682w.setText(this.f683x);
            Drawable drawable3 = this.f685z;
            if (drawable3 != null) {
                int i11 = this.f663d;
                drawable3.setBounds(0, 0, i11, i11);
                this.f682w.setCompoundDrawables(this.f685z, null, null, null);
            }
            this.f682w.setVisibility(0);
            i8 |= 4;
        }
        if (z(this.f660a)) {
            if (i8 == 1) {
                button = this.f674o;
            } else if (i8 == 2) {
                button = this.f678s;
            } else if (i8 == 4) {
                button = this.f682w;
            }
            b(button);
        }
        if (i8 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f662c.findViewById(R.id.scrollView);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(android.R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f665f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f666g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f666g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void w(ViewGroup viewGroup) {
        View viewInflate = this.f667h;
        if (viewInflate == null) {
            viewInflate = this.f668i != 0 ? LayoutInflater.from(this.f660a).inflate(this.f668i, viewGroup, false) : null;
        }
        boolean z8 = viewInflate != null;
        if (!z8 || !a(viewInflate)) {
            this.f662c.setFlags(131072, 131072);
        }
        if (!z8) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f662c.findViewById(R.id.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f673n) {
            frameLayout.setPadding(this.f669j, this.f670k, this.f671l, this.f672m);
        }
        if (this.f666g != null) {
            ((LinearLayout.LayoutParams) ((i0.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void x(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f662c.findViewById(R.id.title_template).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f662c.findViewById(android.R.id.icon);
        if (!(!TextUtils.isEmpty(this.f664e)) || !this.P) {
            this.f662c.findViewById(R.id.title_template).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f662c.findViewById(R.id.alertTitle);
        this.E = textView;
        textView.setText(this.f664e);
        int i8 = this.B;
        if (i8 != 0) {
            this.D.setImageResource(i8);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.D.setImageDrawable(drawable);
        } else {
            this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
            this.D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f662c.findViewById(R.id.parentPanel);
        int i8 = R.id.topPanel;
        View viewFindViewById4 = viewFindViewById3.findViewById(i8);
        int i9 = R.id.contentPanel;
        View viewFindViewById5 = viewFindViewById3.findViewById(i9);
        int i10 = R.id.buttonPanel;
        View viewFindViewById6 = viewFindViewById3.findViewById(i10);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(R.id.customPanel);
        w(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i8);
        View viewFindViewById8 = viewGroup.findViewById(i9);
        View viewFindViewById9 = viewGroup.findViewById(i10);
        ViewGroup viewGroupI = i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupI2 = i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupI3 = i(viewFindViewById9, viewFindViewById6);
        v(viewGroupI2);
        u(viewGroupI3);
        x(viewGroupI);
        boolean z8 = viewGroup.getVisibility() != 8;
        boolean z9 = (viewGroupI == null || viewGroupI.getVisibility() == 8) ? 0 : 1;
        boolean z10 = (viewGroupI3 == null || viewGroupI3.getVisibility() == 8) ? false : true;
        if (!z10 && viewGroupI2 != null && (viewFindViewById2 = viewGroupI2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z9 != 0) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f665f == null && this.f666g == null) ? null : viewGroupI.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupI2 != null && (viewFindViewById = viewGroupI2.findViewById(R.id.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f666g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z9, z10);
        }
        if (!z8) {
            View view = this.f666g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                p(viewGroupI2, view, z9 | (z10 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f666g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i11 = this.I;
        if (i11 > -1) {
            listView2.setItemChecked(i11, true);
            listView2.setSelection(i11);
        }
    }

    private static boolean z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i8) {
        TypedValue typedValue = new TypedValue();
        this.f660a.getTheme().resolveAttribute(i8, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f666g;
    }

    public void e() {
        this.f661b.setContentView(j());
        y();
    }

    public boolean g(int i8, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.q(keyEvent);
    }

    public boolean h(int i8, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.q(keyEvent);
    }

    public void k(int i8, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i8, onClickListener);
        }
        if (i8 == -3) {
            this.f683x = charSequence;
            this.f684y = message;
            this.f685z = drawable;
        } else if (i8 == -2) {
            this.f679t = charSequence;
            this.f680u = message;
            this.f681v = drawable;
        } else {
            if (i8 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f675p = charSequence;
            this.f676q = message;
            this.f677r = drawable;
        }
    }

    public void l(View view) {
        this.G = view;
    }

    public void m(int i8) {
        this.C = null;
        this.B = i8;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i8 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            }
        }
    }

    public void n(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            }
        }
    }

    public void o(CharSequence charSequence) {
        this.f665f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(CharSequence charSequence) {
        this.f664e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(int i8) {
        this.f667h = null;
        this.f668i = i8;
        this.f673n = false;
    }

    public void s(View view) {
        this.f667h = view;
        this.f668i = 0;
        this.f673n = false;
    }

    public void t(View view, int i8, int i9, int i10, int i11) {
        this.f667h = view;
        this.f668i = 0;
        this.f673n = true;
        this.f669j = i8;
        this.f670k = i9;
        this.f671l = i10;
        this.f672m = i11;
    }
}
