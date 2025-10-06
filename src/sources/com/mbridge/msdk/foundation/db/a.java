package com.mbridge.msdk.foundation.db;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: BaseDao.java */
/* loaded from: classes3.dex */
public class a<T> {
    protected g mHelper;

    public a(g gVar) {
        this.mHelper = gVar;
    }

    protected synchronized SQLiteDatabase getReadableDatabase() {
        return this.mHelper.a();
    }

    protected synchronized SQLiteDatabase getWritableDatabase() {
        return this.mHelper.b();
    }
}
