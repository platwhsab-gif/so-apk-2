package y3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import g4.o;
import java.util.Date;
import u3.g;

/* loaded from: classes.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    private static volatile c f19124d;

    /* renamed from: a, reason: collision with root package name */
    public SQLiteDatabase f19125a;

    /* renamed from: b, reason: collision with root package name */
    private a f19126b;

    /* renamed from: c, reason: collision with root package name */
    private Context f19127c;

    private c(Context context) throws SQLException {
        this.f19126b = a.a(context);
        f();
    }

    private long c(String str, int i8, String str2, long j8) {
        if (h(str)) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("gcm_msg_id", str);
        contentValues.put("msg_type", Integer.valueOf(i8));
        contentValues.put("msg_create_date", str2);
        contentValues.put("msg_create_time", Long.valueOf(j8));
        try {
            long jInsertOrThrow = this.f19125a.insertOrThrow("_upstream_n_notif_table", null, contentValues);
            if (jInsertOrThrow == -1) {
                f.h("Inserting notification messageId to android sqlite DB failed.", new Object[0]);
            }
            return jInsertOrThrow;
        } catch (SQLException e8) {
            f.q("Error when inserting notification messageId to android sqlite DB: " + e8.getMessage(), e8);
            return -1L;
        }
    }

    public static c e(Context context) {
        if (f19124d == null) {
            synchronized (c.class) {
                if (f19124d == null) {
                    c cVar = new c(context);
                    f19124d = cVar;
                    cVar.f19127c = context.getApplicationContext();
                }
            }
        }
        return f19124d;
    }

    private static String j() {
        return o.a(new Date(), "yyyy-MM-dd");
    }

    public final long a(j jVar, String str) {
        if (h(str)) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("gcm_msg_id", str);
        contentValues.put("msg_type", Integer.valueOf(g.a.REFACTORED_UPSTREAM.f17074k));
        contentValues.put("msg_create_date", j());
        contentValues.put("msg_create_time", Long.valueOf(new Date().getTime()));
        contentValues.put("msg_data", jVar.i().toString());
        try {
            long jInsertOrThrow = this.f19125a.insertOrThrow("_upstream_n_notif_table", null, contentValues);
            if (jInsertOrThrow == -1) {
                f.h("Inserting message to android sqlite DB failed.", new Object[0]);
            }
            return jInsertOrThrow;
        } catch (SQLException e8) {
            f.q("Inserting message errored: " + e8.getMessage(), e8);
            return -1L;
        }
    }

    public final long b(String str, int i8) {
        return c(str, i8, j(), new Date().getTime());
    }

    public final long d(g gVar) {
        if (h(gVar.f16446a)) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("gcm_msg_id", gVar.f16446a);
        if (gVar.c() != null) {
            contentValues.put("msg_type", Integer.valueOf(gVar.c().f17074k));
        }
        contentValues.put("msg_create_date", j());
        contentValues.put("msg_create_time", Long.valueOf(new Date().getTime()));
        contentValues.put("msg_data", gVar.b().i().toString());
        try {
            long jInsertOrThrow = this.f19125a.insertOrThrow("_upstream_n_notif_table", null, contentValues);
            if (jInsertOrThrow == -1) {
                f.h("Inserting message to android sqlite DB failed.", new Object[0]);
            }
            return jInsertOrThrow;
        } catch (SQLException e8) {
            f.q("Inserting message errored: " + e8.getMessage(), e8);
            return -1L;
        }
    }

    public final void f() throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f19125a;
        if (sQLiteDatabase == null || !(sQLiteDatabase == null || sQLiteDatabase.isOpen())) {
            this.f19125a = this.f19126b.getWritableDatabase();
        }
    }

    public final void g(long j8) {
        Cursor cursorRawQuery = this.f19125a.rawQuery("SELECT * FROM _upstream_n_notif_table t WHERE t.msg_create_time < ".concat(String.valueOf(j8)), null);
        com.pushpole.sdk.internal.log.c cVar = new com.pushpole.sdk.internal.log.c();
        int i8 = 0;
        while (cursorRawQuery.moveToNext()) {
            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("msg_data"));
            if (string != null && string.contains(Constants.a("\u0080x\u0086\u0086tzxr|w"))) {
                try {
                    j jVarD = j.d(string);
                    if (jVarD != null && !jVarD.isEmpty()) {
                        jVarD.n(Constants.a("\u0086x\u0081w|\u0081zr\u0085x\u0087\u0085\u008c"), jVarD.c(Constants.a("\u0086x\u0081w|\u0081zr\u0085x\u0087\u0085\u008c"), 0) + 1);
                        w3.a.b(jVarD, this.f19127c);
                        f.g("Retry sending upstream message", new com.pushpole.sdk.internal.log.c("message", string));
                    }
                } catch (g4.a unused) {
                }
            }
            cVar.b("msg #".concat(String.valueOf(i8)), string);
            i8++;
        }
        if (i8 > 0) {
            f.p("List and Content of outdated upstream messages: ", cVar);
        }
        cursorRawQuery.close();
    }

    public final boolean h(String str) {
        Cursor cursorRawQuery = this.f19125a.rawQuery("SELECT * FROM _upstream_n_notif_table t WHERE t.gcm_msg_id = '" + str + "'", null);
        boolean zMoveToFirst = cursorRawQuery.moveToFirst();
        cursorRawQuery.close();
        return zMoveToFirst;
    }

    public final j i(String str) {
        j jVarD = null;
        Cursor cursorRawQuery = this.f19125a.rawQuery("SELECT * FROM _upstream_n_notif_table t WHERE t.gcm_msg_id = '" + str + "'", null);
        if (cursorRawQuery.moveToFirst()) {
            try {
                jVarD = j.d(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("msg_data")));
            } catch (Exception unused) {
            }
        }
        cursorRawQuery.close();
        return jVarD;
    }

    public final int k(String str) {
        int iDelete = this.f19125a.delete("_upstream_n_notif_table", "gcm_msg_id = ? ", new String[]{str});
        if (iDelete != 1) {
            f.h("Removing MessageId=" + str + " from android sqlite DB affected " + iDelete + " rows", new Object[0]);
        }
        return iDelete;
    }
}
