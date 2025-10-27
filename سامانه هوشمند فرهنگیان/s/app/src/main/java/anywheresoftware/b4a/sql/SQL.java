package anywheresoftware.b4a.sql;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.collections.List;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

@BA.Version(1.5f)
@BA.ShortName("SQL")
/* loaded from: classes.dex */
public class SQL implements BA.CheckForReinitialize {
    private SQLiteDatabase db;
    private volatile ArrayList<Object[]> nonQueryStatementsList = new ArrayList<>();

    private static SQL cloneMe(SQL sql) {
        SQL ret = new SQL();
        ret.db = sql.db;
        ret.nonQueryStatementsList = sql.nonQueryStatementsList;
        return ret;
    }

    public void Initialize(String Dir, String FileName, boolean CreateIfNecessary) {
        this.db = SQLiteDatabase.openDatabase(new File(Dir, FileName).toString(), null, (CreateIfNecessary ? 268435456 : 0) | 16);
    }

    public static void LIBRARY_DOC() {
    }

    private void checkNull() {
        if (this.db == null) {
            throw new RuntimeException("Object should first be initialized.");
        }
    }

    @Override // anywheresoftware.b4a.BA.CheckForReinitialize
    public boolean IsInitialized() {
        if (this.db == null) {
            return false;
        }
        return this.db.isOpen();
    }

    public void ExecNonQuery(String Statement) throws SQLException {
        checkNull();
        this.db.execSQL(Statement);
    }

    public void ExecNonQuery2(String Statement, List Args) throws SQLException {
        SQLiteStatement s = this.db.compileStatement(Statement);
        try {
            int numArgs = !Args.IsInitialized() ? 0 : Args.getSize();
            for (int i = 0; i < numArgs; i++) {
                DatabaseUtils.bindObjectToProgram(s, i + 1, Args.Get(i));
            }
            s.execute();
        } finally {
            s.close();
        }
    }

    public void AddNonQueryToBatch(String Statement, List Args) {
        this.nonQueryStatementsList.add(new Object[]{Statement, Args});
    }

    public Object ExecNonQueryBatch(final BA ba, final String EventName) {
        final ArrayList<Object[]> myList = this.nonQueryStatementsList;
        this.nonQueryStatementsList = new ArrayList<>();
        final SQL ret = cloneMe(this);
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.sql.SQL.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (SQL.this.db) {
                    try {
                        SQL.this.BeginTransaction();
                        Iterator it = myList.iterator();
                        while (it.hasNext()) {
                            Object[] o = (Object[]) it.next();
                            SQL.this.ExecNonQuery2((String) o[0], (List) o[1]);
                        }
                        SQL.this.TransactionSuccessful();
                        SQL.this.EndTransaction();
                        ba.raiseEventFromDifferentThread(ret, SQL.this, 0, String.valueOf(EventName.toLowerCase(BA.cul)) + "_nonquerycomplete", true, new Object[]{true});
                    } catch (Exception e) {
                        SQL.this.EndTransaction();
                        e.printStackTrace();
                        ba.setLastException(e);
                        ba.raiseEventFromDifferentThread(ret, SQL.this, 0, String.valueOf(EventName.toLowerCase(BA.cul)) + "_nonquerycomplete", true, new Object[]{false});
                    }
                }
            }
        }, this, 1);
        return ret;
    }

    public Object ExecQueryAsync(final BA ba, final String EventName, final String Query, final List Args) {
        final SQL ret = cloneMe(this);
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.sql.SQL.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (SQL.this.db) {
                    try {
                        String[] s = (String[]) null;
                        if (Args != null && Args.IsInitialized()) {
                            s = new String[Args.getSize()];
                            for (int i = 0; i < s.length; i++) {
                                Object o = Args.Get(i);
                                s[i] = o == null ? null : String.valueOf(o);
                            }
                        }
                        Cursor c = SQL.this.ExecQuery2(Query, s);
                        ba.raiseEventFromDifferentThread(ret, SQL.this, 0, String.valueOf(EventName.toLowerCase(BA.cul)) + "_querycomplete", true, new Object[]{true, AbsObjectWrapper.ConvertToWrapper(new ResultSetWrapper(), c)});
                    } catch (Exception e) {
                        e.printStackTrace();
                        ba.setLastException(e);
                        ba.raiseEventFromDifferentThread(ret, SQL.this, 0, String.valueOf(EventName.toLowerCase(BA.cul)) + "_querycomplete", true, new Object[]{false, AbsObjectWrapper.ConvertToWrapper(new ResultSetWrapper(), null)});
                    }
                }
            }
        }, this, 0);
        return ret;
    }

    public Cursor ExecQuery(String Query) {
        checkNull();
        return ExecQuery2(Query, null);
    }

    public Cursor ExecQuery2(String Query, String[] StringArgs) {
        checkNull();
        return this.db.rawQuery(Query, StringArgs);
    }

    public String ExecQuerySingleResult(String Query) {
        return ExecQuerySingleResult2(Query, null);
    }

    public String ExecQuerySingleResult2(String Query, String[] StringArgs) {
        checkNull();
        Cursor cursor = this.db.rawQuery(Query, StringArgs);
        try {
            if (cursor.moveToFirst() && cursor.getColumnCount() != 0) {
                return cursor.getString(0);
            }
            cursor.close();
            return null;
        } finally {
            cursor.close();
        }
    }

    public void BeginTransaction() {
        checkNull();
        this.db.beginTransaction();
    }

    public void TransactionSuccessful() {
        this.db.setTransactionSuccessful();
    }

    public void EndTransaction() {
        this.db.endTransaction();
    }

    public void Close() {
        if (this.db != null && this.db.isOpen()) {
            this.db.close();
        }
    }

    @BA.ShortName("Cursor")
    public static class CursorWrapper extends AbsObjectWrapper<Cursor> {
        public int getPosition() {
            return getObject().getPosition();
        }

        public void setPosition(int Value) {
            getObject().moveToPosition(Value);
        }

        public String GetColumnName(int Index) {
            return getObject().getColumnName(Index);
        }

        public int getRowCount() {
            return getObject().getCount();
        }

        public int getColumnCount() {
            return getObject().getColumnCount();
        }

        public int GetInt2(int Index) {
            return getObject().getInt(Index);
        }

        public int GetInt(String ColumnName) {
            return getObject().getInt(getObject().getColumnIndexOrThrow(ColumnName));
        }

        public String GetString2(int Index) {
            return getObject().getString(Index);
        }

        public String GetString(String ColumnName) {
            return getObject().getString(getObject().getColumnIndexOrThrow(ColumnName));
        }

        public Long GetLong2(int Index) {
            return Long.valueOf(getObject().getLong(Index));
        }

        public Long GetLong(String ColumnName) {
            return Long.valueOf(getObject().getLong(getObject().getColumnIndexOrThrow(ColumnName)));
        }

        public Double GetDouble2(int Index) {
            return Double.valueOf(getObject().getDouble(Index));
        }

        public Double GetDouble(String ColumnName) {
            return Double.valueOf(getObject().getDouble(getObject().getColumnIndexOrThrow(ColumnName)));
        }

        public byte[] GetBlob(String ColumnName) {
            return getObject().getBlob(getObject().getColumnIndexOrThrow(ColumnName));
        }

        public byte[] GetBlob2(int Index) {
            return getObject().getBlob(Index);
        }

        public void Close() {
            getObject().close();
        }
    }

    @BA.ShortName("ResultSet")
    public static class ResultSetWrapper extends CursorWrapper {
        public boolean NextRow() {
            int position = getPosition() + 1;
            if (getRowCount() <= position) {
                return false;
            }
            setPosition(position);
            return true;
        }
    }
}
