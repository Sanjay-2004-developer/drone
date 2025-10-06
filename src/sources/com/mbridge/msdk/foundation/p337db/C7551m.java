package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.database.Cursor;
import org.json.JSONObject;

/* compiled from: ReplaceTempDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.m */
/* loaded from: classes3.dex */
public final class C7551m extends C7538a {

    /* renamed from: a */
    private static String f20281a = "ReplaceTempDao";

    /* renamed from: b */
    private static C7551m f20282b;

    private C7551m(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static C7551m m25364a(AbstractC7545g abstractC7545g) {
        if (f20282b == null) {
            synchronized (C7544f.class) {
                if (f20282b == null) {
                    f20282b = new C7551m(abstractC7545g);
                }
            }
        }
        return f20282b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0069, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0066, code lost:
    
        if (r4 == null) goto L27;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject m25366a(java.lang.String r4) {
        /*
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "SELECT * FROM c_replace_temp WHERE d_key = '"
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r4 = "'"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            android.database.sqlite.SQLiteDatabase r0 = r3.getReadableDatabase()
            android.database.Cursor r4 = r0.rawQuery(r4, r1)
            if (r4 == 0) goto L4a
            int r0 = r4.getCount()     // Catch: java.lang.Throwable -> L48
            if (r0 <= 0) goto L4a
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
            r0.<init>()     // Catch: java.lang.Throwable -> L48
            r1 = r0
        L31:
            boolean r0 = r4.moveToNext()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L66
            java.lang.String r0 = "d_value"
            int r0 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Throwable -> L48
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L48
            r1 = r2
            goto L31
        L48:
            r0 = move-exception
            goto L50
        L4a:
            if (r4 == 0) goto L66
            r4.close()     // Catch: java.lang.Throwable -> L48
            goto L66
        L50:
            java.lang.String r2 = com.mbridge.msdk.foundation.p337db.C7551m.f20281a     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L5f
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r2, r0)     // Catch: java.lang.Throwable -> L5f
            if (r4 == 0) goto L69
        L5b:
            r4.close()
            goto L69
        L5f:
            r0 = move-exception
            if (r4 == 0) goto L65
            r4.close()
        L65:
            throw r0
        L66:
            if (r4 == 0) goto L69
            goto L5b
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7551m.m25366a(java.lang.String):org.json.JSONObject");
    }

    /* renamed from: a */
    public final void m25367a(String str, JSONObject jSONObject) {
        boolean z;
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("d_key", str);
            contentValues.put("d_value", jSONObject.toString());
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT d_value FROM c_replace_temp WHERE d_key='" + str + "'", null);
            if (rawQuery == null || rawQuery.getCount() <= 0) {
                if (rawQuery != null) {
                    rawQuery.close();
                }
                z = false;
            } else {
                rawQuery.close();
                z = true;
            }
            if (!z) {
                getWritableDatabase().insert("c_replace_temp", null, contentValues);
                return;
            }
            getWritableDatabase().update("c_replace_temp", contentValues, "d_key = '" + str + "'", null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject m25365a() {
        /*
            r7 = this;
            r0 = 604800000(0x240c8400, float:3.046947E-17)
            long r0 = (long) r0
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            android.database.sqlite.SQLiteDatabase r0 = r7.getWritableDatabase()     // Catch: java.lang.Exception -> L26
            if (r0 != 0) goto L10
            goto L2a
        L10:
            android.database.sqlite.SQLiteDatabase r0 = r7.getWritableDatabase()     // Catch: java.lang.Exception -> L26
            java.lang.String r1 = "c_replace_temp"
            java.lang.String r4 = "time<?"
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Exception -> L26
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L26
            r3 = 0
            r5[r3] = r2     // Catch: java.lang.Exception -> L26
            r0.delete(r1, r4, r5)     // Catch: java.lang.Exception -> L26
            goto L2a
        L26:
            r0 = move-exception
            r0.printStackTrace()
        L2a:
            java.lang.String r0 = "SELECT * FROM c_replace_temp"
            android.database.sqlite.SQLiteDatabase r1 = r7.getReadableDatabase()
            r2 = 0
            android.database.Cursor r0 = r1.rawQuery(r0, r2)
            if (r0 == 0) goto L6e
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L69
            if (r1 <= 0) goto L6e
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L69
            r1.<init>()     // Catch: java.lang.Throwable -> L69
        L42:
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L65
            java.lang.String r2 = "d_key"
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L67
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Throwable -> L67
            java.lang.String r3 = "d_value"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L67
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Throwable -> L67
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L67
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L67
            r1.put(r2, r4)     // Catch: java.lang.Throwable -> L67
            goto L42
        L65:
            r2 = r1
            goto L8a
        L67:
            r2 = move-exception
            goto L74
        L69:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
            goto L74
        L6e:
            if (r0 == 0) goto L8a
            r0.close()     // Catch: java.lang.Throwable -> L69
            goto L8a
        L74:
            java.lang.String r3 = com.mbridge.msdk.foundation.p337db.C7551m.f20281a     // Catch: java.lang.Throwable -> L83
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L83
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r3, r2)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L90
            r0.close()
            goto L90
        L83:
            r1 = move-exception
            if (r0 == 0) goto L89
            r0.close()
        L89:
            throw r1
        L8a:
            if (r0 == 0) goto L8f
            r0.close()
        L8f:
            r1 = r2
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7551m.m25365a():org.json.JSONObject");
    }
}
