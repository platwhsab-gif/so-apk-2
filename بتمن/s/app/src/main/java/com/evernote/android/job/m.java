package com.evernote.android.job;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
class m {

    /* renamed from: h, reason: collision with root package name */
    private static final o0.d f4371h = new o0.d("JobStorage");

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f4372a;

    /* renamed from: b, reason: collision with root package name */
    private final b f4373b;

    /* renamed from: c, reason: collision with root package name */
    private AtomicInteger f4374c;

    /* renamed from: d, reason: collision with root package name */
    private final Set<String> f4375d;

    /* renamed from: e, reason: collision with root package name */
    private final c f4376e;

    /* renamed from: f, reason: collision with root package name */
    private SQLiteDatabase f4377f;

    /* renamed from: g, reason: collision with root package name */
    private final ReadWriteLock f4378g;

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            HashSet<String> hashSet;
            int i8;
            synchronized (m.this.f4375d) {
                hashSet = new HashSet(m.this.f4375d);
            }
            Iterator it = hashSet.iterator();
            while (true) {
                i8 = 0;
                if (!it.hasNext()) {
                    break;
                }
                try {
                    int i9 = Integer.parseInt((String) it.next());
                    if (m.this.q(null, i9)) {
                        it.remove();
                        m.f4371h.i("Deleted job %d which failed to delete earlier", Integer.valueOf(i9));
                    } else {
                        m.f4371h.e("Couldn't delete job %d which failed to delete earlier", Integer.valueOf(i9));
                    }
                } catch (NumberFormatException unused) {
                    it.remove();
                }
            }
            synchronized (m.this.f4375d) {
                m.this.f4375d.clear();
                if (hashSet.size() > 50) {
                    for (String str : hashSet) {
                        int i10 = i8 + 1;
                        if (i8 > 50) {
                            break;
                        }
                        m.this.f4375d.add(str);
                        i8 = i10;
                    }
                } else {
                    m.this.f4375d.addAll(hashSet);
                }
            }
        }
    }

    private class b extends LruCache<Integer, l> {
        public b() {
            super(30);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l create(Integer num) {
            return m.this.m(num.intValue(), true);
        }
    }

    private static final class c extends SQLiteOpenHelper {
        private c(Context context, String str) {
            super(context, str, null, 6, new n());
        }

        /* synthetic */ c(Context context, String str, a aVar) {
            this(context, str);
        }

        private void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL("create table jobs (_id integer primary key, tag text not null, startMs integer, endMs integer, backoffMs integer, backoffPolicy text not null, intervalMs integer, requirementsEnforced integer, requiresCharging integer, requiresDeviceIdle integer, exact integer, networkType text not null, extras text, numFailures integer, scheduledAt integer, started integer, flexMs integer, flexSupport integer, lastRun integer, transient integer, requiresBatteryNotLow integer, requiresStorageNotLow integer);");
        }

        private void b(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL("alter table jobs add column isTransient integer;");
        }

        private void e(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL("alter table jobs add column flexMs integer;");
            sQLiteDatabase.execSQL("alter table jobs add column flexSupport integer;");
            ContentValues contentValues = new ContentValues();
            long j8 = l.f4342j;
            contentValues.put("intervalMs", Long.valueOf(j8));
            sQLiteDatabase.update("jobs", contentValues, "intervalMs>0 AND intervalMs<" + j8, new String[0]);
            sQLiteDatabase.execSQL("update jobs set flexMs = intervalMs;");
        }

        private void f(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL("alter table jobs add column lastRun integer;");
        }

        private void h(SQLiteDatabase sQLiteDatabase) throws Throwable {
            StringBuilder sb;
            try {
                sQLiteDatabase.beginTransaction();
                try {
                    sQLiteDatabase.execSQL("create table jobs_new (_id integer primary key, tag text not null, startMs integer, endMs integer, backoffMs integer, backoffPolicy text not null, intervalMs integer, requirementsEnforced integer, requiresCharging integer, requiresDeviceIdle integer, exact integer, networkType text not null, extras text, numFailures integer, scheduledAt integer, started integer, flexMs integer, flexSupport integer, lastRun integer);");
                    sb = new StringBuilder();
                    sb.append("INSERT INTO ");
                    sb.append("jobs_new");
                    sb.append(" SELECT ");
                    sb.append("_id");
                    sb.append(",");
                    sb.append("tag");
                    sb.append(",");
                    sb.append("startMs");
                    sb.append(",");
                    sb.append("endMs");
                    sb.append(",");
                    sb.append("backoffMs");
                    sb.append(",");
                    sb.append("backoffPolicy");
                    sb.append(",");
                    sb.append("intervalMs");
                    sb.append(",");
                    sb.append("requirementsEnforced");
                    sb.append(",");
                    sb.append("requiresCharging");
                    sb.append(",");
                    sb.append("requiresDeviceIdle");
                    sb.append(",");
                    sb.append("exact");
                    sb.append(",");
                    sb.append("networkType");
                    sb.append(",");
                    sb.append("extras");
                    sb.append(",");
                    sb.append("numFailures");
                    sb.append(",");
                    sb.append("scheduledAt");
                    sb.append(",");
                    sb.append("isTransient");
                    sb.append(",");
                    sb.append("flexMs");
                    sb.append(",");
                    sb.append("flexSupport");
                    sb.append(",");
                    sb.append("lastRun");
                    sb.append(" FROM ");
                    sb.append("jobs");
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                sQLiteDatabase.execSQL(sb.toString());
                sQLiteDatabase.execSQL("DROP TABLE jobs");
                sQLiteDatabase.execSQL("ALTER TABLE jobs_new RENAME TO jobs");
                sQLiteDatabase.execSQL("alter table jobs add column transient integer;");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (Throwable th3) {
                th = th3;
                sQLiteDatabase.endTransaction();
                throw th;
            }
        }

        private void l(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL("alter table jobs add column requiresBatteryNotLow integer;");
            sQLiteDatabase.execSQL("alter table jobs add column requiresStorageNotLow integer;");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
            a(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) throws Throwable {
            while (i8 < i9) {
                if (i8 == 1) {
                    b(sQLiteDatabase);
                } else if (i8 == 2) {
                    e(sQLiteDatabase);
                } else if (i8 == 3) {
                    f(sQLiteDatabase);
                } else if (i8 == 4) {
                    h(sQLiteDatabase);
                } else {
                    if (i8 != 5) {
                        throw new IllegalStateException("not implemented");
                    }
                    l(sQLiteDatabase);
                }
                i8++;
            }
        }
    }

    public m(Context context) {
        this(context, "evernote_jobs.db");
    }

    public m(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("evernote_jobs", 0);
        this.f4372a = sharedPreferences;
        this.f4378g = new ReentrantReadWriteLock();
        this.f4373b = new b();
        this.f4376e = new c(context, str, null);
        Set<String> stringSet = sharedPreferences.getStringSet("FAILED_DELETE_IDS", new HashSet());
        this.f4375d = stringSet;
        if (stringSet.isEmpty()) {
            return;
        }
        s();
    }

    private void e(int i8) {
        synchronized (this.f4375d) {
            this.f4375d.add(String.valueOf(i8));
            this.f4372a.edit().putStringSet("FAILED_DELETE_IDS", this.f4375d).apply();
        }
    }

    private static void f(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    private static void g(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null || !d.g()) {
            return;
        }
        try {
            sQLiteDatabase.close();
        } catch (Exception unused) {
        }
    }

    private boolean h(int i8) {
        boolean z8;
        synchronized (this.f4375d) {
            z8 = !this.f4375d.isEmpty() && this.f4375d.contains(String.valueOf(i8));
        }
        return z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l m(int i8, boolean z8) throws Throwable {
        SQLiteDatabase sQLiteDatabaseK;
        Exception e8;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor2 = null;
        if (h(i8)) {
            return null;
        }
        String str = "_id=?";
        if (!z8) {
            try {
                str = "_id=? AND started<=0";
            } catch (Exception e9) {
                e8 = e9;
                sQLiteDatabase = null;
                cursor = null;
                try {
                    f4371h.g(e8, "could not load id %d", Integer.valueOf(i8));
                    f(cursor);
                    g(sQLiteDatabase);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabaseK = sQLiteDatabase;
                    cursor2 = cursor;
                    f(cursor2);
                    g(sQLiteDatabaseK);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabaseK = null;
                f(cursor2);
                g(sQLiteDatabaseK);
                throw th;
            }
        }
        String str2 = str;
        sQLiteDatabaseK = k();
        try {
            Cursor cursorQuery = sQLiteDatabaseK.query("jobs", null, str2, new String[]{String.valueOf(i8)}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        l lVarD = l.d(cursorQuery);
                        f(cursorQuery);
                        g(sQLiteDatabaseK);
                        return lVarD;
                    }
                } catch (Exception e10) {
                    sQLiteDatabase = sQLiteDatabaseK;
                    e8 = e10;
                    cursor = cursorQuery;
                    f4371h.g(e8, "could not load id %d", Integer.valueOf(i8));
                    f(cursor);
                    g(sQLiteDatabase);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    cursor2 = cursorQuery;
                    f(cursor2);
                    g(sQLiteDatabaseK);
                    throw th;
                }
            }
            f(cursorQuery);
            g(sQLiteDatabaseK);
        } catch (Exception e11) {
            cursor = null;
            sQLiteDatabase = sQLiteDatabaseK;
            e8 = e11;
        } catch (Throwable th4) {
            th = th4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(l lVar, int i8) {
        this.f4378g.writeLock().lock();
        SQLiteDatabase sQLiteDatabaseK = null;
        try {
            this.f4373b.remove(Integer.valueOf(i8));
            sQLiteDatabaseK = k();
            sQLiteDatabaseK.delete("jobs", "_id=?", new String[]{String.valueOf(i8)});
            return true;
        } catch (Exception e8) {
            f4371h.g(e8, "could not delete %d %s", Integer.valueOf(i8), lVar);
            e(i8);
            return false;
        } finally {
            g(sQLiteDatabaseK);
            this.f4378g.writeLock().unlock();
        }
    }

    private void r(l lVar) throws Throwable {
        SQLiteDatabase sQLiteDatabaseK;
        ContentValues contentValuesL = lVar.L();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseK = k();
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (sQLiteDatabaseK.insertWithOnConflict("jobs", null, contentValuesL, 5) < 0) {
                throw new SQLException("Couldn't insert job request into database");
            }
            g(sQLiteDatabaseK);
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = sQLiteDatabaseK;
            g(sQLiteDatabase);
            throw th;
        }
    }

    private void s() {
        new a("CleanupFinishedJobsThread").start();
    }

    private void u(l lVar) {
        this.f4373b.put(Integer.valueOf(lVar.m()), lVar);
    }

    public l i(int i8) {
        this.f4378g.readLock().lock();
        try {
            return this.f4373b.get(Integer.valueOf(i8));
        } finally {
            this.f4378g.readLock().unlock();
        }
    }

    public Set<l> j(String str, boolean z8) {
        SQLiteDatabase sQLiteDatabase;
        String str2;
        String[] strArr;
        HashSet hashSet = new HashSet();
        this.f4378g.readLock().lock();
        Cursor cursorQuery = null;
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = z8 ? null : "ifnull(started, 0)<=0";
                strArr = null;
            } else {
                str2 = (z8 ? "" : "ifnull(started, 0)<=0 AND ") + "tag=?";
                strArr = new String[]{str};
            }
            SQLiteDatabase sQLiteDatabaseK = k();
            try {
                cursorQuery = sQLiteDatabaseK.query("jobs", null, str2, strArr, null, null, null);
                HashMap map = new HashMap(this.f4373b.snapshot());
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    Integer numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")));
                    if (!h(numValueOf.intValue())) {
                        hashSet.add(map.containsKey(numValueOf) ? map.get(numValueOf) : l.d(cursorQuery));
                    }
                }
                f(cursorQuery);
                g(sQLiteDatabaseK);
            } catch (Exception e8) {
                sQLiteDatabase = sQLiteDatabaseK;
                e = e8;
                try {
                    f4371h.g(e, "could not load all jobs", new Object[0]);
                    f(cursorQuery);
                    g(sQLiteDatabase);
                    this.f4378g.readLock().unlock();
                    return hashSet;
                } catch (Throwable th) {
                    th = th;
                    f(cursorQuery);
                    g(sQLiteDatabase);
                    this.f4378g.readLock().unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                sQLiteDatabase = sQLiteDatabaseK;
                th = th2;
                f(cursorQuery);
                g(sQLiteDatabase);
                this.f4378g.readLock().unlock();
                throw th;
            }
        } catch (Exception e9) {
            e = e9;
            sQLiteDatabase = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = null;
        }
        this.f4378g.readLock().unlock();
        return hashSet;
    }

    SQLiteDatabase k() {
        SQLiteDatabase sQLiteDatabase = this.f4377f;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase;
        }
        try {
            return this.f4376e.getWritableDatabase();
        } catch (SQLiteCantOpenDatabaseException e8) {
            f4371h.f(e8);
            new n().c("evernote_jobs.db");
            return this.f4376e.getWritableDatabase();
        }
    }

    int l() throws Throwable {
        SQLiteDatabase sQLiteDatabaseK;
        int i8;
        Cursor cursorRawQuery = null;
        try {
            try {
                sQLiteDatabaseK = k();
            } catch (Exception e8) {
                e = e8;
                sQLiteDatabaseK = null;
            } catch (Throwable th) {
                th = th;
                f(null);
                g(null);
                throw th;
            }
            try {
                cursorRawQuery = sQLiteDatabaseK.rawQuery("SELECT MAX(_id) FROM jobs", null);
                i8 = (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) ? 0 : cursorRawQuery.getInt(0);
                f(cursorRawQuery);
                g(sQLiteDatabaseK);
            } catch (Exception e9) {
                e = e9;
                f4371h.f(e);
                f(cursorRawQuery);
                g(sQLiteDatabaseK);
                i8 = 0;
                return Math.max(d.c(), Math.max(i8, this.f4372a.getInt("JOB_ID_COUNTER_v2", 0)));
            }
            return Math.max(d.c(), Math.max(i8, this.f4372a.getInt("JOB_ID_COUNTER_v2", 0)));
        } catch (Throwable th2) {
            th = th2;
            f(null);
            g(null);
            throw th;
        }
    }

    public synchronized int n() {
        int iIncrementAndGet;
        if (this.f4374c == null) {
            this.f4374c = new AtomicInteger(l());
        }
        iIncrementAndGet = this.f4374c.incrementAndGet();
        int iC = d.c();
        if (iIncrementAndGet < iC || iIncrementAndGet >= 2147480000) {
            this.f4374c.set(iC);
            iIncrementAndGet = this.f4374c.incrementAndGet();
        }
        this.f4372a.edit().putInt("JOB_ID_COUNTER_v2", iIncrementAndGet).apply();
        return iIncrementAndGet;
    }

    public void o(l lVar) {
        this.f4378g.writeLock().lock();
        try {
            r(lVar);
            u(lVar);
        } finally {
            this.f4378g.writeLock().unlock();
        }
    }

    public void p(l lVar) {
        q(lVar, lVar.m());
    }

    public void t(l lVar, ContentValues contentValues) {
        this.f4378g.writeLock().lock();
        SQLiteDatabase sQLiteDatabaseK = null;
        try {
            try {
                u(lVar);
                sQLiteDatabaseK = k();
                sQLiteDatabaseK.update("jobs", contentValues, "_id=?", new String[]{String.valueOf(lVar.m())});
            } catch (Exception e8) {
                f4371h.g(e8, "could not update %s", lVar);
            }
        } finally {
            g(sQLiteDatabaseK);
            this.f4378g.writeLock().unlock();
        }
    }
}
