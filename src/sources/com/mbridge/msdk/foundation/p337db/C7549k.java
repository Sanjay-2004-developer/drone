package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import com.mbridge.msdk.foundation.entity.C7594g;

/* compiled from: FrequenceDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.k */
/* loaded from: classes3.dex */
public final class C7549k extends C7538a<C7594g> {

    /* renamed from: a */
    private static C7549k f20279a;

    private C7549k(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static synchronized C7549k m25353a(AbstractC7545g abstractC7545g) {
        C7549k c7549k;
        synchronized (C7549k.class) {
            if (f20279a == null) {
                f20279a = new C7549k(abstractC7545g);
            }
            c7549k = f20279a;
        }
        return c7549k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0039, code lost:
    
        if (r0 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x004d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
    
        r0.close();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long[] m25357a() {
        /*
            r7 = this;
            java.lang.String r0 = "SELECT id FROM frequence WHERE fc_a<impression_count"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r7.getReadableDatabase()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L46
            android.database.Cursor r0 = r2.rawQuery(r0, r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L46
            if (r0 == 0) goto L39
            int r2 = r0.getCount()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            if (r2 <= 0) goto L39
            int r2 = r0.getCount()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            long[] r2 = new long[r2]     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r3 = 0
        L1a:
            boolean r4 = r0.moveToNext()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            if (r4 == 0) goto L2f
            java.lang.String r4 = "id"
            int r4 = r0.getColumnIndexOrThrow(r4)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            long r4 = r0.getLong(r4)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r2[r3] = r4     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            int r3 = r3 + 1
            goto L1a
        L2f:
            if (r0 == 0) goto L34
            r0.close()
        L34:
            return r2
        L35:
            r1 = move-exception
            goto L40
        L37:
            goto L48
        L39:
            if (r0 == 0) goto L4d
            goto L4a
        L3c:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
        L40:
            if (r0 == 0) goto L45
            r0.close()
        L45:
            throw r1
        L46:
            r0 = r1
        L48:
            if (r0 == 0) goto L4d
        L4a:
            r0.close()
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7549k.m25357a():long[]");
    }

    /* renamed from: b */
    public final synchronized void m25358b() {
        try {
            String str = "ts<" + (System.currentTimeMillis() - 86400000);
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("frequence", str, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:14:0x002a, B:20:0x0033, B:38:0x0048, B:39:0x004b, B:32:0x0050), top: B:4:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0048 A[Catch: all -> 0x004c, TRY_ENTER, TryCatch #4 {all -> 0x004c, blocks: (B:14:0x002a, B:20:0x0033, B:38:0x0048, B:39:0x004b, B:32:0x0050), top: B:4:0x0005 }] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean m25356a(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "SELECT id FROM frequence WHERE id='"
            monitor-enter(r5)
            r1 = 0
            r2 = 0
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L38
            r3.append(r6)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "'"
            r3.append(r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L38
            android.database.sqlite.SQLiteDatabase r3 = r5.getReadableDatabase()     // Catch: java.lang.Throwable -> L38
            android.database.Cursor r0 = r3.rawQuery(r0, r2)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L30
            int r2 = r0.getCount()     // Catch: java.lang.Throwable -> L43
            if (r2 <= 0) goto L30
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L2d
            r0.close()     // Catch: java.lang.Throwable -> L4c
        L2d:
            monitor-exit(r5)
            r6 = 1
            return r6
        L30:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L36
            r0.close()     // Catch: java.lang.Throwable -> L4c
        L36:
            monitor-exit(r5)
            return r1
        L38:
            r0 = move-exception
            r4 = r2
            r2 = r0
            r0 = r4
        L3c:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L43
            throw r2     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L41
        L3e:
            r6 = move-exception
            r2 = r0
            goto L46
        L41:
            r2 = r0
            goto L4e
        L43:
            r2 = move-exception
            goto L3c
        L45:
            r6 = move-exception
        L46:
            if (r2 == 0) goto L4b
            r2.close()     // Catch: java.lang.Throwable -> L4c
        L4b:
            throw r6     // Catch: java.lang.Throwable -> L4c
        L4c:
            r6 = move-exception
            goto L54
        L4e:
            if (r2 == 0) goto L56
            r2.close()     // Catch: java.lang.Throwable -> L4c
            goto L56
        L54:
            monitor-exit(r5)
            throw r6
        L56:
            monitor-exit(r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7549k.m25356a(java.lang.String):boolean");
    }

    /* renamed from: b */
    public final synchronized void m25359b(String str) {
        if (m25356a(str)) {
            String str2 = "UPDATE frequence Set impression_count=impression_count+1 WHERE id=" + str;
            if (getReadableDatabase() != null) {
                getReadableDatabase().execSQL(str2);
            }
        }
    }

    /* renamed from: b */
    private synchronized long m25354b(C7594g c7594g) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", c7594g.m25482a());
            contentValues.put("fc_a", Integer.valueOf(c7594g.m25486b()));
            contentValues.put("fc_b", Integer.valueOf(c7594g.m25488c()));
            contentValues.put("ts", Long.valueOf(c7594g.m25493f()));
            contentValues.put("impression_count", Integer.valueOf(c7594g.m25490d()));
            contentValues.put("click_count", Integer.valueOf(c7594g.m25492e()));
            contentValues.put("ts", Long.valueOf(c7594g.m25493f()));
            if (getWritableDatabase() == null) {
                return -1L;
            }
            return getWritableDatabase().insert("frequence", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public final synchronized void m25355a(C7594g c7594g) {
        if (!m25356a(c7594g.m25482a())) {
            m25354b(c7594g);
        }
    }
}
