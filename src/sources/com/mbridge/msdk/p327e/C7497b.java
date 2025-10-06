package com.mbridge.msdk.p327e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/* compiled from: Database.java */
/* renamed from: com.mbridge.msdk.e.b */
/* loaded from: classes3.dex */
final class C7497b extends SQLiteOpenHelper {

    /* renamed from: a */
    private final String f19955a;

    public C7497b(Context context, String str, String str2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.f19955a = str2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (C7520y.m25049a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(C7504i.f19977a, this.f19955a));
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "create table error", e2);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (C7520y.m25049a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(C7504i.f19978b, this.f19955a));
            sQLiteDatabase.execSQL(String.format(C7504i.f19977a, this.f19955a));
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "upgrade table error", e2);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (C7520y.m25049a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(C7504i.f19978b, this.f19955a));
            sQLiteDatabase.execSQL(String.format(C7504i.f19977a, this.f19955a));
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "downgrade table error", e2);
            }
        }
    }
}
