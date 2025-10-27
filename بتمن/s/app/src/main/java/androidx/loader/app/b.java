package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import m.h;

/* loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* renamed from: c, reason: collision with root package name */
    static boolean f2341c = false;

    /* renamed from: a, reason: collision with root package name */
    private final LifecycleOwner f2342a;

    /* renamed from: b, reason: collision with root package name */
    private final C0034b f2343b;

    public static class a<D> extends MutableLiveData<D> {

        /* renamed from: a, reason: collision with root package name */
        private final int f2344a;

        /* renamed from: b, reason: collision with root package name */
        private final Bundle f2345b;

        /* renamed from: c, reason: collision with root package name */
        private final d0.a<D> f2346c;

        /* renamed from: d, reason: collision with root package name */
        private LifecycleOwner f2347d;

        d0.a<D> a(boolean z8) {
            if (b.f2341c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f2344a);
            printWriter.print(" mArgs=");
            printWriter.println(this.f2345b);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f2346c);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        void c() {
        }

        @Override // androidx.lifecycle.LiveData
        protected void onActive() {
            if (b.f2341c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        protected void onInactive() {
            if (b.f2341c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void removeObserver(Observer<? super D> observer) {
            super.removeObserver(observer);
            this.f2347d = null;
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        public void setValue(D d8) {
            super.setValue(d8);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f2344a);
            sb.append(" : ");
            w.b.a(this.f2346c, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0034b extends ViewModel {

        /* renamed from: c, reason: collision with root package name */
        private static final ViewModelProvider.Factory f2348c = new a();

        /* renamed from: a, reason: collision with root package name */
        private h<a> f2349a = new h<>();

        /* renamed from: b, reason: collision with root package name */
        private boolean f2350b = false;

        /* renamed from: androidx.loader.app.b$b$a */
        static class a implements ViewModelProvider.Factory {
            a() {
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends ViewModel> T create(Class<T> cls) {
                return new C0034b();
            }
        }

        C0034b() {
        }

        static C0034b b(ViewModelStore viewModelStore) {
            return (C0034b) new ViewModelProvider(viewModelStore, f2348c).get(C0034b.class);
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f2349a.m() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i8 = 0; i8 < this.f2349a.m(); i8++) {
                    a aVarN = this.f2349a.n(i8);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f2349a.j(i8));
                    printWriter.print(": ");
                    printWriter.println(aVarN.toString());
                    aVarN.b(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void c() {
            int iM = this.f2349a.m();
            for (int i8 = 0; i8 < iM; i8++) {
                this.f2349a.n(i8).c();
            }
        }

        @Override // androidx.lifecycle.ViewModel
        protected void onCleared() {
            super.onCleared();
            int iM = this.f2349a.m();
            for (int i8 = 0; i8 < iM; i8++) {
                this.f2349a.n(i8).a(true);
            }
            this.f2349a.d();
        }
    }

    b(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.f2342a = lifecycleOwner;
        this.f2343b = C0034b.b(viewModelStore);
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f2343b.a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f2343b.c();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        w.b.a(this.f2342a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
