package com.mbridge.msdk.foundation.p337db;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: BaseDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.a */
/* loaded from: classes3.dex */
public class C7538a<T> {
    protected AbstractC7545g mHelper;

    public C7538a(AbstractC7545g abstractC7545g) {
        this.mHelper = abstractC7545g;
    }

    protected synchronized SQLiteDatabase getReadableDatabase() {
        return this.mHelper.m25334a();
    }

    protected synchronized SQLiteDatabase getWritableDatabase() {
        return this.mHelper.m25337b();
    }
}
