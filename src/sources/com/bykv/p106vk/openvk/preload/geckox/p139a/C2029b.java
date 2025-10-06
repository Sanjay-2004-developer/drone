package com.bykv.p106vk.openvk.preload.geckox.p139a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2093a;
import com.bykv.p106vk.openvk.preload.geckox.utils.CloseableUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AbandonChannelSQLiteHelper.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.a.b */
/* loaded from: classes.dex */
public class C2029b extends SQLiteOpenHelper {

    /* renamed from: a */
    private static volatile C2029b f6593a;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    private C2029b(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* renamed from: a */
    public static C2029b m10953a(Context context) {
        String m11056c;
        if (f6593a == null) {
            synchronized (C2029b.class) {
                if (f6593a == null) {
                    Context applicationContext = context.getApplicationContext();
                    StringBuilder sb = new StringBuilder("geckox_clean_statistic");
                    if (!TextUtils.isEmpty(C2093a.f6777a)) {
                        m11056c = C2093a.f6777a;
                    } else {
                        String m11052a = C2093a.m11052a();
                        C2093a.f6777a = m11052a;
                        if (!TextUtils.isEmpty(m11052a)) {
                            m11056c = C2093a.f6777a;
                        } else {
                            String m11054b = C2093a.m11054b();
                            C2093a.f6777a = m11054b;
                            if (!TextUtils.isEmpty(m11054b)) {
                                m11056c = C2093a.f6777a;
                            } else {
                                m11056c = C2093a.m11056c(context);
                                C2093a.f6777a = m11056c;
                            }
                        }
                    }
                    sb.append(m11056c);
                    sb.append(".db");
                    f6593a = new C2029b(applicationContext, sb.toString());
                }
            }
        }
        return f6593a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists geckox_clean_statistic (id integer primary key autoincrement,access_key text,channel text,clean_type integer,status integer,pkg_id integer,err_code integer,clean_strategy integer,clean_duration integer,err_msg text)");
    }

    /* renamed from: a */
    final void m10955a(String str, String str2, int i2, int i3, long j2, int i4, String str3, long j3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("access_key", str);
        contentValues.put("channel", str2);
        contentValues.put("clean_type", Integer.valueOf(i2));
        contentValues.put("status", Integer.valueOf(i3));
        contentValues.put("pkg_id", Long.valueOf(j2));
        contentValues.put("err_code", Integer.valueOf(i4));
        contentValues.put("err_msg", str3);
        contentValues.put("clean_duration", Long.valueOf(j3));
        contentValues.put("clean_strategy", (Integer) 1);
        try {
            getWritableDatabase().insert("geckox_clean_statistic", null, contentValues);
        } catch (Exception e2) {
            C2081b.m11021a("clean-channel", "insert failed", e2);
        }
    }

    /* renamed from: a */
    public final List<StatisticModel.PackageStatisticModel> m10954a() {
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            cursor = getWritableDatabase().query("geckox_clean_statistic", null, null, null, null, null, null);
        } catch (Exception e2) {
            e = e2;
        }
        if (cursor == null) {
            return arrayList;
        }
        while (cursor.moveToNext()) {
            try {
                String string = cursor.getString(cursor.getColumnIndex("access_key"));
                String string2 = cursor.getString(cursor.getColumnIndex("channel"));
                int i2 = cursor.getInt(cursor.getColumnIndex("clean_type"));
                int i3 = cursor.getInt(cursor.getColumnIndex("status"));
                long j2 = cursor.getInt(cursor.getColumnIndex("pkg_id"));
                int i4 = cursor.getInt(cursor.getColumnIndex("err_code"));
                String string3 = cursor.getString(cursor.getColumnIndex("err_msg"));
                int i5 = cursor.getInt(cursor.getColumnIndex("clean_strategy"));
                long j3 = cursor.getLong(cursor.getColumnIndex("clean_duration"));
                StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                packageStatisticModel.accessKey = string;
                packageStatisticModel.channel = string2;
                packageStatisticModel.statsType = Integer.valueOf(i3);
                packageStatisticModel.f6734id = Long.valueOf(j2);
                packageStatisticModel.errCode = i4 == 0 ? null : String.valueOf(i4);
                packageStatisticModel.errMsg = string3;
                packageStatisticModel.cleanType = Integer.valueOf(i2);
                packageStatisticModel.cleanDuration = Long.valueOf(j3);
                packageStatisticModel.cleanStrategy = Integer.valueOf(i5);
                arrayList.add(packageStatisticModel);
            } catch (Exception e3) {
                e = e3;
                cursor2 = cursor;
                C2081b.m11021a("clean-channel", "get all statistic failed!", e);
                cursor = cursor2;
                CloseableUtils.close(cursor);
                return arrayList;
            }
        }
        getWritableDatabase().delete("geckox_clean_statistic", null, null);
        CloseableUtils.close(cursor);
        return arrayList;
    }
}
