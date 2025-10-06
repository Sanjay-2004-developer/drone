package com.mbridge.msdk.foundation.p337db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* compiled from: CommonAbsDBHelper.java */
/* renamed from: com.mbridge.msdk.foundation.db.g */
/* loaded from: classes3.dex */
public abstract class AbstractC7545g {

    /* renamed from: a */
    private a f20273a;

    /* renamed from: a */
    protected abstract void mo25335a(SQLiteDatabase sQLiteDatabase);

    /* renamed from: a */
    protected abstract void mo25336a(SQLiteDatabase sQLiteDatabase, int i2, int i3);

    /* renamed from: b */
    protected abstract void mo25338b(SQLiteDatabase sQLiteDatabase, int i2, int i3);

    /* renamed from: c */
    protected abstract String mo25339c();

    /* renamed from: d */
    protected abstract int mo25340d();

    public AbstractC7545g(Context context) {
        this.f20273a = new a(context, mo25339c(), mo25340d());
    }

    /* renamed from: a */
    public final SQLiteDatabase m25334a() {
        return this.f20273a.getReadableDatabase();
    }

    /* renamed from: b */
    public final synchronized SQLiteDatabase m25337b() {
        SQLiteDatabase sQLiteDatabase;
        try {
            sQLiteDatabase = this.f20273a.getWritableDatabase();
        } catch (Exception unused) {
            sQLiteDatabase = null;
        }
        return sQLiteDatabase;
    }

    /* compiled from: CommonAbsDBHelper.java */
    /* renamed from: com.mbridge.msdk.foundation.db.g$a */
    private class a extends SQLiteOpenHelper {
        public a(Context context, String str, int i2) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, i2);
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("DatabaseOpenHelper", "数据库： name :" + str + "  " + i2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("DatabaseOpenHelper", "数据库创建了");
            }
            AbstractC7545g.this.mo25335a(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("DatabaseOpenHelper", "数据库升级了");
            }
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || sQLiteDatabase.isReadOnly()) {
                return;
            }
            try {
                AbstractC7545g.this.mo25336a(sQLiteDatabase, i2, i3);
            } catch (Exception unused) {
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            AbstractC7545g.this.mo25338b(sQLiteDatabase, i2, i3);
        }
    }
}
