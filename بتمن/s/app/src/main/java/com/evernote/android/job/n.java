package com.evernote.android.job;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Pair;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class n implements DatabaseErrorHandler {

    /* renamed from: a, reason: collision with root package name */
    private static final o0.d f4381a = new o0.d("DatabaseErrorHandler");

    n() {
    }

    void a(Context context, File file) {
        context.deleteDatabase(file.getName());
    }

    @TargetApi(16)
    void b(File file) {
        SQLiteDatabase.deleteDatabase(file);
    }

    void c(String str) {
        if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
            return;
        }
        f4381a.d("deleting the database file: " + str);
        try {
            File file = new File(str);
            if (Build.VERSION.SDK_INT >= 16) {
                b(file);
            } else {
                a(h.r().k(), file);
            }
        } catch (Exception e8) {
            f4381a.m(e8, "delete failed: " + e8.getMessage(), new Object[0]);
        }
    }

    @Override // android.database.DatabaseErrorHandler
    public void onCorruption(SQLiteDatabase sQLiteDatabase) {
        f4381a.d("Corruption reported by sqlite on database: " + sQLiteDatabase.getPath());
        if (!sQLiteDatabase.isOpen()) {
            c(sQLiteDatabase.getPath());
            return;
        }
        List<Pair<String, String>> attachedDbs = null;
        try {
            try {
                attachedDbs = sQLiteDatabase.getAttachedDbs();
            } finally {
                if (attachedDbs != null) {
                    Iterator<Pair<String, String>> it = attachedDbs.iterator();
                    while (it.hasNext()) {
                        c((String) it.next().second);
                    }
                } else {
                    c(sQLiteDatabase.getPath());
                }
            }
        } catch (SQLiteException unused) {
        }
        try {
            sQLiteDatabase.close();
        } catch (SQLiteException unused2) {
        }
    }
}
