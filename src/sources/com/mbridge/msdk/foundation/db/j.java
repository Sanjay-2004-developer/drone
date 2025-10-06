package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;

/* compiled from: FqInfoDao.java */
/* loaded from: classes3.dex */
public final class j extends a<com.mbridge.msdk.foundation.entity.f> {

    /* renamed from: a, reason: collision with root package name */
    private static j f13458a;

    private j(g gVar) {
        super(gVar);
    }

    public static synchronized j a(g gVar) {
        j jVar;
        synchronized (j.class) {
            if (f13458a == null) {
                f13458a = new j(gVar);
            }
            jVar = f13458a;
        }
        return jVar;
    }

    public final synchronized void a(com.mbridge.msdk.foundation.entity.f fVar) {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (getWritableDatabase() == null) {
            return;
        }
        if (fVar != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", fVar.a());
            contentValues.put("time", Long.valueOf(fVar.d()));
            contentValues.put("unitId", fVar.b());
            contentValues.put("type", Integer.valueOf(fVar.c()));
            if (a(fVar.b(), fVar.a())) {
                getWritableDatabase().update("fq_info", contentValues, "id = " + fVar.a() + " AND unitId = " + fVar.b(), null);
            } else {
                getWritableDatabase().insert("fq_info", null, contentValues);
            }
        }
    }

    private synchronized boolean a(String str, String str2) {
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("select id from fq_info where unitId='" + str + "' and id='" + str2 + "'", null);
            if (rawQuery != null && rawQuery.getCount() > 0) {
                rawQuery.close();
                return true;
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final synchronized void a(String str) {
        try {
            String str2 = "time<" + (System.currentTimeMillis() - 86400000) + " and unitId=?";
            String[] strArr = {str};
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("fq_info", str2, strArr);
            }
        } catch (Exception unused) {
        }
    }
}
