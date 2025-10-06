package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.foundation.entity.C7593f;

/* compiled from: FqInfoDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.j */
/* loaded from: classes3.dex */
public final class C7548j extends C7538a<C7593f> {

    /* renamed from: a */
    private static C7548j f20278a;

    private C7548j(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static synchronized C7548j m25349a(AbstractC7545g abstractC7545g) {
        C7548j c7548j;
        synchronized (C7548j.class) {
            if (f20278a == null) {
                f20278a = new C7548j(abstractC7545g);
            }
            c7548j = f20278a;
        }
        return c7548j;
    }

    /* renamed from: a */
    public final synchronized void m25351a(C7593f c7593f) {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (getWritableDatabase() == null) {
            return;
        }
        if (c7593f != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", c7593f.m25474a());
            contentValues.put("time", Long.valueOf(c7593f.m25481d()));
            contentValues.put("unitId", c7593f.m25478b());
            contentValues.put("type", Integer.valueOf(c7593f.m25480c()));
            if (m25350a(c7593f.m25478b(), c7593f.m25474a())) {
                getWritableDatabase().update("fq_info", contentValues, "id = " + c7593f.m25474a() + " AND unitId = " + c7593f.m25478b(), null);
            } else {
                getWritableDatabase().insert("fq_info", null, contentValues);
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m25350a(String str, String str2) {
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

    /* renamed from: a */
    public final synchronized void m25352a(String str) {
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
