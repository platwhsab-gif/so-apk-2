package y3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public SQLiteDatabase f19128a;

    /* renamed from: b, reason: collision with root package name */
    private a f19129b;

    /* renamed from: c, reason: collision with root package name */
    private Context f19130c;

    public d(Context context) {
        this.f19129b = a.a(context);
        this.f19130c = context;
        SQLiteDatabase sQLiteDatabase = this.f19128a;
        if (sQLiteDatabase == null || !(sQLiteDatabase == null || sQLiteDatabase.isOpen())) {
            this.f19128a = this.f19129b.getWritableDatabase();
        }
    }

    public final long a(g4.d dVar, String str) {
        String strI;
        if (dVar == null) {
            return 0L;
        }
        this.f19128a.beginTransaction();
        for (int i8 = 0; i8 < dVar.size(); i8++) {
            try {
                strI = dVar.j(i8).i().toString();
            } catch (ClassCastException unused) {
                strI = dVar.i(i8);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("col_json", strI);
            contentValues.put("col_type", str);
            if (this.f19128a.insert("_collection_data", null, contentValues) == -1) {
                f.p("Insert Transaction: Inserting data to CollectionDB failed.", new com.pushpole.sdk.internal.log.c("collection-type", str, "Data", strI));
            } else {
                c(strI.getBytes().length);
            }
        }
        this.f19128a.setTransactionSuccessful();
        this.f19128a.endTransaction();
        return 1L;
    }

    public final Map<String, g4.d> b() {
        Cursor cursorRawQuery = this.f19128a.rawQuery("select * from _collection_data", null);
        new j();
        HashMap map = new HashMap();
        try {
            if (!cursorRawQuery.moveToFirst()) {
                return map;
            }
            for (int i8 = 0; i8 < cursorRawQuery.getCount(); i8++) {
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("col_json"));
                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("col_type"));
                if (!map.containsKey(string2)) {
                    map.put(string2, new g4.d());
                }
                try {
                    ((g4.d) map.get(string2)).add(j.d(string));
                } catch (g4.a unused) {
                    ((g4.d) map.get(string2)).add(string);
                }
                cursorRawQuery.moveToNext();
            }
            return map;
        } finally {
            cursorRawQuery.close();
        }
    }

    public final void c(int i8) {
        b.e(this.f19130c).i("_$_sch_total_size", i8 + b.e(this.f19130c).a("_$_sch_total_size", 0));
    }
}
