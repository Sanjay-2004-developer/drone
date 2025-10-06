package com.bytedance.sdk.component.p189e.p190a.p191a.p192a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2418a;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2421d;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2423f;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2424g;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p204f.C2476f;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: DatabaseHelper.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.d */
/* loaded from: classes2.dex */
public class C2427d extends SQLiteOpenHelper {

    /* renamed from: a */
    final Context f8300a;

    public C2427d(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f8300a = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            m12831a(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m12831a(SQLiteDatabase sQLiteDatabase) {
        C2457c.m13042a(IDatabaseHelper.TAG, "initDB........");
        sQLiteDatabase.execSQL(C2418a.m12788b(C2480i.m13173g().m13189d().mo12836b()));
        sQLiteDatabase.execSQL(C2421d.m12804c(C2480i.m13173g().m13189d().mo12835a()));
        sQLiteDatabase.execSQL(C2424g.m12810c(C2480i.m13173g().m13189d().mo12838d()));
        sQLiteDatabase.execSQL(C2423f.m12807a(C2480i.m13173g().m13189d().mo12839e()));
        sQLiteDatabase.execSQL(C2476f.m13158b());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        try {
            C2457c.m13042a(IDatabaseHelper.TAG, "onUpgrade....Database version upgrade.....old:" + i2 + ",new:" + i3);
            if (i2 > i3) {
                m12832b(sQLiteDatabase);
                m12831a(sQLiteDatabase);
                C2457c.m13042a(IDatabaseHelper.TAG, "onUpgrade...Reverse installation Database reset - create table.....");
            } else {
                m12831a(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private void m12832b(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> m12833c = m12833c(sQLiteDatabase);
        if (m12833c == null || m12833c.size() <= 0) {
            return;
        }
        Iterator<String> it = m12833c.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    /* renamed from: c */
    private ArrayList<String> m12833c(SQLiteDatabase sQLiteDatabase) {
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
