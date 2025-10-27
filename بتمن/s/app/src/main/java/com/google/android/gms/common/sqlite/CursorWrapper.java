package com.google.android.gms.common.sqlite;

import android.database.AbstractWindowedCursor;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class CursorWrapper extends android.database.CursorWrapper implements CrossProcessCursor {

    /* renamed from: g, reason: collision with root package name */
    private AbstractWindowedCursor f6217g;

    @Override // android.database.CrossProcessCursor
    @KeepForSdk
    public void fillWindow(int i8, CursorWindow cursorWindow) {
        this.f6217g.fillWindow(i8, cursorWindow);
    }

    @Override // android.database.CrossProcessCursor
    @KeepForSdk
    public CursorWindow getWindow() {
        return this.f6217g.getWindow();
    }

    @Override // android.database.CursorWrapper
    public final /* synthetic */ Cursor getWrappedCursor() {
        return this.f6217g;
    }

    @Override // android.database.CrossProcessCursor
    public final boolean onMove(int i8, int i9) {
        return this.f6217g.onMove(i8, i9);
    }
}
