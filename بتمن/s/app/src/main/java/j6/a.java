package j6;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import g6.l;
import g6.q;

/* loaded from: classes.dex */
class a extends SQLiteOpenHelper implements c {

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f13551g = {"_id", "url", "length", "mime"};

    a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        l.a(context);
    }

    private ContentValues e(q qVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", qVar.f11875a);
        contentValues.put("length", Long.valueOf(qVar.f11876b));
        contentValues.put("mime", qVar.f11877c);
        return contentValues;
    }

    private q f(Cursor cursor) {
        return new q(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    @Override // j6.c
    public void a(String str, q qVar) {
        l.e(str, qVar);
        boolean z8 = b(str) != null;
        ContentValues contentValuesE = e(qVar);
        if (z8) {
            getWritableDatabase().update("SourceInfo", contentValuesE, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, contentValuesE);
        }
    }

    @Override // j6.c
    public q b(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        l.a(str);
        q qVarF = null;
        try {
            cursorQuery = getReadableDatabase().query("SourceInfo", f13551g, "url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        qVarF = f(cursorQuery);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return qVarF;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        l.a(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }
}
