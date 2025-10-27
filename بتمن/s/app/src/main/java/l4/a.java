package l4;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    final boolean f14282a;

    /* renamed from: b, reason: collision with root package name */
    final String f14283b;

    /* renamed from: c, reason: collision with root package name */
    final int f14284c;

    /* renamed from: d, reason: collision with root package name */
    final int f14285d;

    /* renamed from: e, reason: collision with root package name */
    SQLiteDatabase f14286e;

    /* renamed from: f, reason: collision with root package name */
    boolean f14287f;

    /* renamed from: l4.a$a, reason: collision with other inner class name */
    class C0170a implements DatabaseErrorHandler {
        C0170a() {
        }

        @Override // android.database.DatabaseErrorHandler
        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
        }
    }

    a(String str, int i8, boolean z8, int i9) {
        this.f14283b = str;
        this.f14282a = z8;
        this.f14284c = i8;
        this.f14285d = i9;
    }

    static void b(String str) {
        SQLiteDatabase.deleteDatabase(new File(str));
    }

    public void a() {
        this.f14286e.close();
    }

    public SQLiteDatabase c() {
        return this.f14286e;
    }

    String d() {
        return "[" + e() + "] ";
    }

    String e() {
        Thread threadCurrentThread = Thread.currentThread();
        return "" + this.f14284c + "," + threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
    }

    public SQLiteDatabase f() {
        return this.f14286e;
    }

    public void g() {
        this.f14286e = SQLiteDatabase.openDatabase(this.f14283b, null, 268435456);
    }

    public void h() {
        this.f14286e = SQLiteDatabase.openDatabase(this.f14283b, null, 1, new C0170a());
    }
}
