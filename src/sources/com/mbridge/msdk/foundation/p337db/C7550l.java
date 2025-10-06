package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.foundation.entity.C7595h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LoadTimeDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.l */
/* loaded from: classes3.dex */
public final class C7550l extends C7538a<C7595h> {

    /* renamed from: a */
    private static C7550l f20280a;

    private C7550l(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static synchronized C7550l m25360a(AbstractC7545g abstractC7545g) {
        C7550l c7550l;
        synchronized (C7550l.class) {
            if (f20280a == null) {
                f20280a = new C7550l(abstractC7545g);
            }
            c7550l = f20280a;
        }
        return c7550l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r1 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0025, code lost:
    
        if (r1 == null) goto L18;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int m25361a() {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            r1 = 0
            java.lang.String r2 = "select count(*) from load_stat"
            android.database.sqlite.SQLiteDatabase r3 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            android.database.Cursor r1 = r3.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            if (r1 == 0) goto L19
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
            if (r2 == 0) goto L19
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
        L19:
            if (r1 == 0) goto L28
        L1b:
            r1.close()     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L30
            goto L28
        L1f:
            r0 = move-exception
            goto L2a
        L21:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L28
            goto L1b
        L28:
            monitor-exit(r4)
            return r0
        L2a:
            if (r1 == 0) goto L2f
            r1.close()     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L30
        L2f:
            throw r0     // Catch: java.lang.Throwable -> L30
        L30:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7550l.m25361a():int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List<com.mbridge.msdk.foundation.entity.h>] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: a */
    public final synchronized List<C7595h> m25362a(int i2) {
        ?? r2;
        ArrayList arrayList;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = getReadableDatabase().rawQuery("select * from load_stat LIMIT " + i2, null);
                if (rawQuery != null) {
                    try {
                        try {
                            if (rawQuery.getCount() > 0) {
                                arrayList = new ArrayList();
                                int i3 = 0;
                                while (rawQuery.moveToNext() && i3 < i2) {
                                    try {
                                        i3++;
                                        int i4 = rawQuery.getInt(rawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_SOURCE_ID));
                                        String string = rawQuery.getString(rawQuery.getColumnIndex("time"));
                                        int i5 = rawQuery.getInt(rawQuery.getColumnIndex("adNum"));
                                        String string2 = rawQuery.getString(rawQuery.getColumnIndex("unitId"));
                                        int i6 = rawQuery.getInt(rawQuery.getColumnIndex("fb"));
                                        int i7 = rawQuery.getInt(rawQuery.getColumnIndex("timeout"));
                                        int i8 = rawQuery.getInt(rawQuery.getColumnIndex("network_type"));
                                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("network_type_str"));
                                        int i9 = rawQuery.getInt(rawQuery.getColumnIndex(CampaignEx.JSON_KEY_HB));
                                        C7595h c7595h = new C7595h(i4, string, i5, string2, i6, i7, i8);
                                        c7595h.m25502c(string3);
                                        c7595h.m25495a(i9);
                                        arrayList.add(c7595h);
                                        int i10 = rawQuery.getInt(rawQuery.getColumnIndex("id"));
                                        if (getWritableDatabase() != null) {
                                            getWritableDatabase().delete("load_stat", "id = ?", new String[]{i10 + ""});
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        cursor = rawQuery;
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused) {
                                            }
                                        }
                                        r2 = arrayList;
                                        return r2;
                                    }
                                }
                                r2 = arrayList;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r2 = rawQuery;
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        arrayList = null;
                    }
                }
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
            arrayList = null;
        }
        return r2;
    }

    /* renamed from: a */
    public final synchronized void m25363a(C7595h c7595h) {
        if (getWritableDatabase() == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("time", c7595h.m25500c());
        contentValues.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, Integer.valueOf(c7595h.m25497b()));
        contentValues.put("adNum", Integer.valueOf(c7595h.m25503d()));
        contentValues.put("unitId", c7595h.m25505e());
        contentValues.put("fb", Integer.valueOf(c7595h.m25506f()));
        contentValues.put(CampaignEx.JSON_KEY_HB, Integer.valueOf(c7595h.m25494a()));
        contentValues.put("timeout", Integer.valueOf(c7595h.m25507g()));
        contentValues.put("network_type", Integer.valueOf(c7595h.m25508h()));
        contentValues.put("network_type_str", c7595h.m25509i());
        getWritableDatabase().insert("load_stat", null, contentValues);
    }
}
