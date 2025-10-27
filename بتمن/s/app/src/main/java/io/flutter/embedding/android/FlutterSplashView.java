package io.flutter.embedding.android;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import io.flutter.embedding.android.j;

/* loaded from: classes.dex */
final class FlutterSplashView extends FrameLayout {

    /* renamed from: p, reason: collision with root package name */
    private static String f12332p = "FlutterSplashView";

    /* renamed from: g, reason: collision with root package name */
    private q f12333g;

    /* renamed from: h, reason: collision with root package name */
    private j f12334h;

    /* renamed from: i, reason: collision with root package name */
    private View f12335i;

    /* renamed from: j, reason: collision with root package name */
    Bundle f12336j;

    /* renamed from: k, reason: collision with root package name */
    private String f12337k;

    /* renamed from: l, reason: collision with root package name */
    private String f12338l;

    /* renamed from: m, reason: collision with root package name */
    private final j.f f12339m;

    /* renamed from: n, reason: collision with root package name */
    private final h5.b f12340n;

    /* renamed from: o, reason: collision with root package name */
    private final Runnable f12341o;

    @Keep
    public static class SavedState extends View.BaseSavedState {
        public static Parcelable.Creator<SavedState> CREATOR = new a();
        private String previousCompletedSplashIsolate;
        private Bundle splashScreenState;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i8) {
                return new SavedState[i8];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.previousCompletedSplashIsolate = parcel.readString();
            this.splashScreenState = parcel.readBundle(getClass().getClassLoader());
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeString(this.previousCompletedSplashIsolate);
            parcel.writeBundle(this.splashScreenState);
        }
    }

    class a implements j.f {
        a() {
        }

        @Override // io.flutter.embedding.android.j.f
        public void a() {
        }

        @Override // io.flutter.embedding.android.j.f
        public void b(io.flutter.embedding.engine.a aVar) {
            FlutterSplashView.this.f12334h.u(this);
            FlutterSplashView flutterSplashView = FlutterSplashView.this;
            flutterSplashView.g(flutterSplashView.f12334h, FlutterSplashView.this.f12333g);
        }
    }

    class b implements h5.b {
        b() {
        }

        @Override // h5.b
        public void b() {
        }

        @Override // h5.b
        public void d() {
            if (FlutterSplashView.this.f12333g != null) {
                FlutterSplashView.this.k();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FlutterSplashView flutterSplashView = FlutterSplashView.this;
            flutterSplashView.removeView(flutterSplashView.f12335i);
            FlutterSplashView flutterSplashView2 = FlutterSplashView.this;
            flutterSplashView2.f12338l = flutterSplashView2.f12337k;
        }
    }

    public FlutterSplashView(Context context) {
        this(context, null, 0);
    }

    public FlutterSplashView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f12339m = new a();
        this.f12340n = new b();
        this.f12341o = new c();
        setSaveEnabled(true);
    }

    private boolean h() {
        j jVar = this.f12334h;
        if (jVar == null) {
            throw new IllegalStateException("Cannot determine if splash has completed when no FlutterView is set.");
        }
        if (jVar.t()) {
            return this.f12334h.getAttachedFlutterEngine().i().m() != null && this.f12334h.getAttachedFlutterEngine().i().m().equals(this.f12338l);
        }
        throw new IllegalStateException("Cannot determine if splash has completed when no FlutterEngine is attached to our FlutterView. This question depends on an isolate ID to differentiate Flutter experiences.");
    }

    private boolean i() {
        j jVar = this.f12334h;
        return (jVar == null || !jVar.t() || this.f12334h.r() || h()) ? false : true;
    }

    private boolean j() {
        q qVar;
        j jVar = this.f12334h;
        return jVar != null && jVar.t() && (qVar = this.f12333g) != null && qVar.b() && l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.f12337k = this.f12334h.getAttachedFlutterEngine().i().m();
        u4.b.e(f12332p, "Transitioning splash screen to a Flutter UI. Isolate: " + this.f12337k);
        this.f12333g.a(this.f12341o);
    }

    private boolean l() {
        j jVar = this.f12334h;
        if (jVar == null) {
            throw new IllegalStateException("Cannot determine if previous splash transition was interrupted when no FlutterView is set.");
        }
        if (jVar.t()) {
            return this.f12334h.r() && !h();
        }
        throw new IllegalStateException("Cannot determine if previous splash transition was interrupted when no FlutterEngine is attached to our FlutterView. This question depends on an isolate ID to differentiate Flutter experiences.");
    }

    public void g(j jVar, q qVar) {
        j jVar2 = this.f12334h;
        if (jVar2 != null) {
            jVar2.v(this.f12340n);
            removeView(this.f12334h);
        }
        View view = this.f12335i;
        if (view != null) {
            removeView(view);
        }
        this.f12334h = jVar;
        addView(jVar);
        this.f12333g = qVar;
        if (qVar != null) {
            if (i()) {
                u4.b.e(f12332p, "Showing splash screen UI.");
                View viewC = qVar.c(getContext(), this.f12336j);
                this.f12335i = viewC;
                addView(viewC);
                jVar.i(this.f12340n);
                return;
            }
            if (!j()) {
                if (jVar.t()) {
                    return;
                }
                u4.b.e(f12332p, "FlutterView is not yet attached to a FlutterEngine. Showing nothing until a FlutterEngine is attached.");
                jVar.h(this.f12339m);
                return;
            }
            u4.b.e(f12332p, "Showing an immediate splash transition to Flutter due to previously interrupted transition.");
            View viewC2 = qVar.c(getContext(), this.f12336j);
            this.f12335i = viewC2;
            addView(viewC2);
            k();
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f12338l = savedState.previousCompletedSplashIsolate;
        this.f12336j = savedState.splashScreenState;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.previousCompletedSplashIsolate = this.f12338l;
        q qVar = this.f12333g;
        savedState.splashScreenState = qVar != null ? qVar.d() : null;
        return savedState;
    }
}
