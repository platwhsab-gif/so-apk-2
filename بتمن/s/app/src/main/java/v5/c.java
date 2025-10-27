package v5;

import android.os.Bundle;

/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: l, reason: collision with root package name */
    private Integer f17916l;

    /* renamed from: m, reason: collision with root package name */
    private Integer f17917m;

    /* renamed from: n, reason: collision with root package name */
    private Integer f17918n;

    /* renamed from: g, reason: collision with root package name */
    private Boolean f17911g = null;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17912h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f17913i = false;

    /* renamed from: j, reason: collision with root package name */
    private int f17914j = 0;

    /* renamed from: k, reason: collision with root package name */
    private String f17915k = null;

    /* renamed from: o, reason: collision with root package name */
    private boolean f17919o = false;

    public Boolean a() {
        return this.f17911g;
    }

    public void b(int i8) {
        this.f17914j = i8;
    }

    public void c(Bundle bundle) {
        this.f17914j = bundle.getInt("VIDEO_PAUSED_POSITION", 0);
        this.f17913i = bundle.getBoolean("VIDEO_PAUSED", false);
        this.f17918n = Integer.valueOf(bundle.getInt("VIDEO_DURATION", 0));
        this.f17916l = Integer.valueOf(bundle.getInt("DONE_SECONDS", 0));
        this.f17917m = Integer.valueOf(bundle.getInt("DONE_PERCENTAGE", 0));
        this.f17912h = bundle.getBoolean("VIDEO_SEEN_COMPLETELY", false);
        this.f17911g = Boolean.valueOf(bundle.getBoolean("SHOW_DIALOG", false));
        this.f17915k = bundle.getString("VIDEO_URI");
        this.f17919o = bundle.getBoolean("VIDEO_SHOWN_ONCE", false);
    }

    public void d(Integer num) {
        this.f17917m = num;
    }

    public void e(String str) {
        this.f17915k = str;
    }

    public void f(boolean z8) {
        this.f17912h = z8;
    }

    public Bundle g(Bundle bundle) {
        Integer num = this.f17916l;
        if (num != null) {
            bundle.putInt("DONE_SECONDS", num.intValue());
        }
        Integer num2 = this.f17917m;
        if (num2 != null) {
            bundle.putInt("DONE_PERCENTAGE", num2.intValue());
        }
        Integer num3 = this.f17918n;
        if (num3 != null) {
            bundle.putInt("VIDEO_DURATION", num3.intValue());
        }
        Boolean bool = this.f17911g;
        if (bool != null) {
            bundle.putBoolean("SHOW_DIALOG", bool.booleanValue());
        }
        String str = this.f17915k;
        if (str != null) {
            bundle.putString("VIDEO_URI", str);
        }
        bundle.putBoolean("VIDEO_PAUSED", this.f17913i);
        bundle.putInt("VIDEO_PAUSED_POSITION", this.f17914j);
        bundle.putBoolean("VIDEO_SEEN_COMPLETELY", this.f17912h);
        bundle.putBoolean("VIDEO_SHOWN_ONCE", this.f17919o);
        return bundle;
    }

    public Integer h() {
        return this.f17918n;
    }

    public void i(Integer num) {
        this.f17916l = num;
    }

    public void j(boolean z8) {
        this.f17913i = z8;
    }

    public String k() {
        return this.f17915k;
    }

    public void l(Integer num) {
        this.f17918n = num;
    }

    public void m(boolean z8) {
        this.f17919o = z8;
    }

    public int n() {
        return this.f17914j;
    }

    public boolean o() {
        return this.f17912h;
    }

    public boolean p() {
        return this.f17913i;
    }

    public boolean q() {
        return this.f17919o;
    }
}
