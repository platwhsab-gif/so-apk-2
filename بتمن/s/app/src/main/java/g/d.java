package g;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.appcompat.R;

/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    private int f11645a;

    /* renamed from: b, reason: collision with root package name */
    private Resources.Theme f11646b;

    /* renamed from: c, reason: collision with root package name */
    private LayoutInflater f11647c;

    /* renamed from: d, reason: collision with root package name */
    private Configuration f11648d;

    /* renamed from: e, reason: collision with root package name */
    private Resources f11649e;

    public d() {
        super(null);
    }

    public d(Context context, int i8) {
        super(context);
        this.f11645a = i8;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f11646b = theme;
    }

    private Resources b() {
        Resources resources;
        if (this.f11649e == null) {
            Configuration configuration = this.f11648d;
            if (configuration == null) {
                resources = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                resources = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources2 = super.getResources();
                Configuration configuration2 = new Configuration(resources2.getConfiguration());
                configuration2.updateFrom(this.f11648d);
                this.f11649e = new Resources(resources2.getAssets(), resources2.getDisplayMetrics(), configuration2);
            }
            this.f11649e = resources;
        }
        return this.f11649e;
    }

    private void d() {
        boolean z8 = this.f11646b == null;
        if (z8) {
            this.f11646b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f11646b.setTo(theme);
            }
        }
        e(this.f11646b, this.f11645a, z8);
    }

    public void a(Configuration configuration) {
        if (this.f11649e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f11648d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f11648d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f11645a;
    }

    protected void e(Resources.Theme theme, int i8, boolean z8) {
        theme.applyStyle(i8, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f11647c == null) {
            this.f11647c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f11647c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f11646b;
        if (theme != null) {
            return theme;
        }
        if (this.f11645a == 0) {
            this.f11645a = R.style.Theme_AppCompat_Light;
        }
        d();
        return this.f11646b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i8) {
        if (this.f11645a != i8) {
            this.f11645a = i8;
            d();
        }
    }
}
