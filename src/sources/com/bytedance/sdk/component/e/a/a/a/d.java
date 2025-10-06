package com.bytedance.sdk.component.e.a.a.a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.e.a.i;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: DatabaseHelper.java */
/* loaded from: classes2.dex */
public class d extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    final Context f3644a;

    public d(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f3644a = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            a(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        com.bytedance.sdk.component.e.a.c.c.a(IDatabaseHelper.TAG, "initDB........");
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.e.a.a.a.a.a.b(i.g().d().b()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.e.a.a.a.a.d.c(i.g().d().a()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.e.a.a.a.a.g.c(i.g().d().d()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.e.a.a.a.a.f.a(i.g().d().e()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.e.a.f.f.b());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        try {
            com.bytedance.sdk.component.e.a.c.c.a(IDatabaseHelper.TAG, "onUpgrade....Database version upgrade.....old:" + i2 + ",new:" + i3);
            if (i2 > i3) {
                b(sQLiteDatabase);
                a(sQLiteDatabase);
                com.bytedance.sdk.component.e.a.c.c.a(IDatabaseHelper.TAG, "onUpgrade...Reverse installation Database reset - create table.....");
            } else {
                a(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> c2 = c(sQLiteDatabase);
        if (c2 == null || c2.size() <= 0) {
            return;
        }
        Iterator<String> it = c2.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    private ArrayList<String> c(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (rawQuery != null) {
                while (rawQuery.moveToNext()) {
                    String string = rawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                rawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
