package com.mbridge.msdk.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/* compiled from: Database.java */
/* loaded from: classes3.dex */
final class b extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private final String f13146a;

    public b(Context context, String str, String str2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.f13146a = str2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (y.a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(i.f13168a, this.f13146a));
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "create table error", e2);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (y.a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(i.f13169b, this.f13146a));
            sQLiteDatabase.execSQL(String.format(i.f13168a, this.f13146a));
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "upgrade table error", e2);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (y.a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(String.format(i.f13169b, this.f13146a));
            sQLiteDatabase.execSQL(String.format(i.f13168a, this.f13146a));
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "downgrade table error", e2);
            }
        }
    }
}
