package com.adcolony.sdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.adcolony.sdk.C0666e0;

/* renamed from: com.adcolony.sdk.p */
/* loaded from: classes.dex */
class C0690p {
    /* renamed from: a */
    static void m778a(String str, ContentValues contentValues, SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    sQLiteDatabase.insertOrThrow(str, null, contentValues);
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Throwable th) {
                    new C0666e0.a().m427a("Error on insert to " + str + ", db version:").m425a(sQLiteDatabase.getVersion()).m427a(". Values: " + contentValues.toString() + " caused: ").m427a(th.toString()).m428a(C0666e0.f464i);
                    return;
                }
            } catch (SQLException e2) {
                new C0666e0.a().m427a("Exception on insert to " + str + ", db version:").m425a(sQLiteDatabase.getVersion()).m427a(". Values: " + contentValues.toString() + " caused: ").m427a(e2.toString()).m428a(C0666e0.f462g);
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable th2) {
            sQLiteDatabase.endTransaction();
            throw th2;
        }
    }

    /* renamed from: a */
    static void m777a(int i2, long j2, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    if (str == null) {
                        str = "rowid";
                        j2 = -1;
                    }
                    if (i2 >= 0) {
                        Cursor rawQuery = sQLiteDatabase.rawQuery("select " + str + " from " + str2 + " order by " + str + " desc limit 1 offset " + i2, null);
                        if (rawQuery.moveToFirst()) {
                            j2 = Math.max(j2, rawQuery.getLong(0));
                        }
                        rawQuery.close();
                    }
                    if (j2 >= 0) {
                        sQLiteDatabase.execSQL("delete from " + str2 + " where " + str + " <= " + j2);
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (SQLException e2) {
                    new C0666e0.a().m427a("Exception on deleting excessive rows:").m427a(e2.toString()).m428a(C0666e0.f462g);
                }
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                sQLiteDatabase.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            new C0666e0.a().m427a("Error on deleting excessive rows:").m427a(th2.toString()).m428a(C0666e0.f464i);
        }
    }
}
