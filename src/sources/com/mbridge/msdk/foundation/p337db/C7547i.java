package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.out.Campaign;

/* compiled from: DailyPlayCapDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.i */
/* loaded from: classes3.dex */
public class C7547i extends C7538a<Campaign> {

    /* renamed from: a */
    private static final String f20276a = "com.mbridge.msdk.foundation.db.i";

    /* renamed from: b */
    private static C7547i f20277b;

    private C7547i(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static synchronized C7547i m25344a(AbstractC7545g abstractC7545g) {
        C7547i c7547i;
        synchronized (C7547i.class) {
            if (f20277b == null) {
                f20277b = new C7547i(abstractC7545g);
            }
            c7547i = f20277b;
        }
        return c7547i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if (r1 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r1 == null) goto L26;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m25348a(java.lang.String r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "SELECT * FROM dailyplaycap where unit_id ='"
            r1 = 0
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L65
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L65
            r3.append(r12)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "'"
            r3.append(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L65
            android.database.sqlite.SQLiteDatabase r3 = r11.getReadableDatabase()     // Catch: java.lang.Throwable -> L65
            android.database.Cursor r1 = r3.rawQuery(r0, r1)     // Catch: java.lang.Throwable -> L65
            if (r1 == 0) goto L5f
            int r0 = r1.getCount()     // Catch: java.lang.Throwable -> L65
            if (r0 <= 0) goto L5f
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L5f
            java.lang.String r0 = "first_insert_timestamp"
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L65
            long r3 = r1.getLong(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "play_time"
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L65
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L65
            long r5 = (long) r0     // Catch: java.lang.Throwable -> L65
            r7 = 0
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 == 0) goto L5f
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L65
            r9 = 86400000(0x5265c00, double:4.2687272E-316)
            long r7 = r7 - r9
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 <= 0) goto L56
            r11.m25345b(r12)     // Catch: java.lang.Throwable -> L65
            goto L5f
        L56:
            if (r13 <= 0) goto L5f
            long r12 = (long) r13
            int r0 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r0 < 0) goto L5f
            r12 = 1
            r2 = 1
        L5f:
            if (r1 == 0) goto L72
        L61:
            r1.close()     // Catch: java.lang.Throwable -> L72
            goto L72
        L65:
            r12 = move-exception
            java.lang.String r13 = com.mbridge.msdk.foundation.p337db.C7547i.f20276a     // Catch: java.lang.Throwable -> L73
            java.lang.String r12 = r12.getMessage()     // Catch: java.lang.Throwable -> L73
            com.mbridge.msdk.foundation.tools.C7712aa.m26195b(r13, r12)     // Catch: java.lang.Throwable -> L73
            if (r1 == 0) goto L72
            goto L61
        L72:
            return r2
        L73:
            r12 = move-exception
            if (r1 == 0) goto L79
            r1.close()     // Catch: java.lang.Throwable -> L79
        L79:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7547i.m25348a(java.lang.String, int):boolean");
    }

    /* renamed from: b */
    private synchronized void m25345b(String str) {
        try {
        } finally {
        }
        if (getWritableDatabase() == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("first_insert_timestamp", (Integer) 0);
        contentValues.put("play_time", (Integer) 0);
        getWritableDatabase().update("dailyplaycap", contentValues, "unit_id = '" + str + "'", null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c6, code lost:
    
        if (r3 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c8, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d2, code lost:
    
        if (r3 == null) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077 A[Catch: all -> 0x006a, Exception -> 0x006e, TryCatch #7 {Exception -> 0x006e, all -> 0x006a, blocks: (B:48:0x003e, B:50:0x0044, B:52:0x0065, B:19:0x0077, B:20:0x0080), top: B:47:0x003e }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m25347a(java.lang.String r19) {
        /*
            r18 = this;
            r0 = r19
            java.lang.String r1 = "unit_id = '"
            java.lang.String r2 = "SELECT * FROM dailyplaycap where unit_id ='"
            monitor-enter(r18)
            r3 = 0
            android.database.sqlite.SQLiteDatabase r4 = r18.getWritableDatabase()     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            if (r4 != 0) goto L10
            monitor-exit(r18)
            return
        L10:
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            r4.<init>()     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            boolean r7 = r18.m25346c(r19)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            r8 = 1
            if (r7 == 0) goto La6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            r7.<init>(r2)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            r7.append(r0)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            java.lang.String r2 = "'"
            r7.append(r2)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            android.database.sqlite.SQLiteDatabase r7 = r18.getReadableDatabase()     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            android.database.Cursor r2 = r7.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            r10 = 0
            if (r2 == 0) goto L71
            int r7 = r2.getCount()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            if (r7 <= 0) goto L71
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            java.lang.String r7 = "first_insert_timestamp"
            int r7 = r2.getColumnIndex(r7)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            long r12 = r2.getLong(r7)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            java.lang.String r7 = "play_time"
            int r7 = r2.getColumnIndex(r7)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            int r7 = r2.getInt(r7)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            long r14 = (long) r7     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            r16 = 86400000(0x5265c00, double:4.2687272E-316)
            long r16 = r5 - r16
            int r7 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r7 <= 0) goto L73
            r18.m25345b(r19)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            r14 = r10
            goto L73
        L6a:
            r0 = move-exception
            r3 = r2
            goto Ld7
        L6e:
            r0 = move-exception
            r3 = r2
            goto Lcf
        L71:
            r12 = r10
            r14 = r12
        L73:
            int r7 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r7 != 0) goto L80
            java.lang.String r7 = "first_insert_timestamp"
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            r4.put(r7, r5)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
        L80:
            java.lang.String r5 = "play_time"
            long r14 = r14 + r8
            java.lang.Long r6 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            r5.append(r0)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            java.lang.String r0 = "'"
            r5.append(r0)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            android.database.sqlite.SQLiteDatabase r1 = r18.getWritableDatabase()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            java.lang.String r5 = "dailyplaycap"
            r1.update(r5, r4, r0, r3)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6e
            r3 = r2
            goto Lc6
        La6:
            java.lang.String r1 = "first_insert_timestamp"
            java.lang.Long r2 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            r4.put(r1, r2)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            java.lang.String r1 = "play_time"
            java.lang.Long r2 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            r4.put(r1, r2)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            java.lang.String r1 = "unit_id"
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            android.database.sqlite.SQLiteDatabase r0 = r18.getWritableDatabase()     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
            java.lang.String r1 = "dailyplaycap"
            r0.insert(r1, r3, r4)     // Catch: java.lang.Throwable -> Lcc java.lang.Exception -> Lce
        Lc6:
            if (r3 == 0) goto Ld5
        Lc8:
            r3.close()     // Catch: java.lang.Throwable -> Ld5
            goto Ld5
        Lcc:
            r0 = move-exception
            goto Ld7
        Lce:
            r0 = move-exception
        Lcf:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Lcc
            if (r3 == 0) goto Ld5
            goto Lc8
        Ld5:
            monitor-exit(r18)
            return
        Ld7:
            if (r3 == 0) goto Ldc
            r3.close()     // Catch: java.lang.Throwable -> Ldc
        Ldc:
            throw r0     // Catch: java.lang.Throwable -> Ldd
        Ldd:
            r0 = move-exception
            r1 = r0
            monitor-exit(r18)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7547i.m25347a(java.lang.String):void");
    }

    /* renamed from: c */
    private synchronized boolean m25346c(String str) {
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT play_time FROM dailyplaycap WHERE unit_id='" + str + "'", null);
            if (rawQuery != null && rawQuery.getCount() > 0) {
                rawQuery.close();
                return true;
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
