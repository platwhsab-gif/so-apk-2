package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GlideException extends Exception {

    /* renamed from: m, reason: collision with root package name */
    private static final StackTraceElement[] f3464m = new StackTraceElement[0];

    /* renamed from: g, reason: collision with root package name */
    private final List<Throwable> f3465g;

    /* renamed from: h, reason: collision with root package name */
    private Key f3466h;

    /* renamed from: i, reason: collision with root package name */
    private DataSource f3467i;

    /* renamed from: j, reason: collision with root package name */
    private Class<?> f3468j;

    /* renamed from: k, reason: collision with root package name */
    private String f3469k;

    /* renamed from: l, reason: collision with root package name */
    private Exception f3470l;

    private static final class a implements Appendable {

        /* renamed from: g, reason: collision with root package name */
        private final Appendable f3471g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f3472h = true;

        a(Appendable appendable) {
            this.f3471g = appendable;
        }

        private CharSequence a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c8) throws IOException {
            if (this.f3472h) {
                this.f3472h = false;
                this.f3471g.append("  ");
            }
            this.f3472h = c8 == '\n';
            this.f3471g.append(c8);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) throws IOException {
            CharSequence charSequenceA = a(charSequence);
            return append(charSequenceA, 0, charSequenceA.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i8, int i9) throws IOException {
            CharSequence charSequenceA = a(charSequence);
            boolean z8 = false;
            if (this.f3472h) {
                this.f3472h = false;
                this.f3471g.append("  ");
            }
            if (charSequenceA.length() > 0 && charSequenceA.charAt(i9 - 1) == '\n') {
                z8 = true;
            }
            this.f3472h = z8;
            this.f3471g.append(charSequenceA, i8, i9);
            return this;
        }
    }

    public GlideException(String str) {
        this(str, (List<Throwable>) Collections.emptyList());
    }

    public GlideException(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    public GlideException(String str, List<Throwable> list) {
        this.f3469k = str;
        setStackTrace(f3464m);
        this.f3465g = list;
    }

    private void a(Throwable th, List<Throwable> list) {
        if (!(th instanceof GlideException)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((GlideException) th).e().iterator();
        while (it.hasNext()) {
            a(it.next(), list);
        }
    }

    private static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e8) {
            throw new RuntimeException(e8);
        }
    }

    private static void c(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            int i9 = i8 + 1;
            appendable.append("Cause (").append(String.valueOf(i9)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i8);
            if (th instanceof GlideException) {
                ((GlideException) th).h(appendable);
            } else {
                d(th, appendable);
            }
            i8 = i9;
        }
    }

    private static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    private void h(Appendable appendable) {
        d(this, appendable);
        b(e(), new a(appendable));
    }

    public List<Throwable> e() {
        return this.f3465g;
    }

    public List<Throwable> f() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public void g(String str) {
        List<Throwable> listF = f();
        int size = listF.size();
        int i8 = 0;
        while (i8 < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i9 = i8 + 1;
            sb.append(i9);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), listF.get(i8));
            i8 = i9;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f3469k);
        sb.append(this.f3468j != null ? ", " + this.f3468j : "");
        sb.append(this.f3467i != null ? ", " + this.f3467i : "");
        sb.append(this.f3466h != null ? ", " + this.f3466h : "");
        List<Throwable> listF = f();
        if (listF.isEmpty()) {
            return sb.toString();
        }
        if (listF.size() == 1) {
            str = "\nThere was 1 root cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(listF.size());
            str = " root causes:";
        }
        sb.append(str);
        for (Throwable th : listF) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    void i(Key key, DataSource dataSource) {
        j(key, dataSource, null);
    }

    void j(Key key, DataSource dataSource, Class<?> cls) {
        this.f3466h = key;
        this.f3467i = dataSource;
        this.f3468j = cls;
    }

    public void k(Exception exc) {
        this.f3470l = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        h(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        h(printWriter);
    }
}
