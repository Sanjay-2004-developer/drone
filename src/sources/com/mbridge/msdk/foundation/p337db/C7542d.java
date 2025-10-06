package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7718ag;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;

/* compiled from: CampaignClickDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.d */
/* loaded from: classes3.dex */
public class C7542d extends C7538a<JumpLoaderResult> {

    /* renamed from: a */
    public static final String f20249a = "d";

    /* renamed from: b */
    private static C7542d f20250b;

    private C7542d(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static synchronized C7542d m25284a(AbstractC7545g abstractC7545g) {
        C7542d c7542d;
        synchronized (C7542d.class) {
            if (f20250b == null) {
                f20250b = new C7542d(abstractC7545g);
            }
            c7542d = f20250b;
        }
        return c7542d;
    }

    /* renamed from: a */
    public final synchronized void m25287a() {
        try {
            getWritableDatabase().delete("campaignclick", " ( " + System.currentTimeMillis() + " - ts) > cti", null);
        } catch (Exception e2) {
            C7712aa.m26198d(f20249a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public final synchronized long m25286a(CampaignEx campaignEx, String str) {
        if (campaignEx == null) {
            return 0L;
        }
        try {
            String m26313a = C7718ag.m26313a(campaignEx.getJumpResult());
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", campaignEx.getId());
            contentValues.put("unitid", str);
            contentValues.put("result", m26313a);
            contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval() * 1000));
            contentValues.put("package_name", campaignEx.getPackageName());
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            contentValues.put("ts", Long.valueOf(System.currentTimeMillis()));
            if (m24393b != null && m24393b.m24286ab() > 0) {
                contentValues.put("cpei", Integer.valueOf(m24393b.m24286ab() * 1000));
            }
            if (m24393b != null && m24393b.m24287ac() > 0) {
                contentValues.put("cpoci", Integer.valueOf(m24393b.m24287ac() * 1000));
            }
            if (m25285c(campaignEx.getId(), str)) {
                String str2 = "id = " + campaignEx.getId() + " AND unitid = " + str;
                if (getWritableDatabase() == null) {
                    return -1L;
                }
                return getWritableDatabase().update("campaignclick", contentValues, str2, null);
            }
            return getWritableDatabase().insert("campaignclick", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public final synchronized boolean m25288a(String str, String str2) {
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT id FROM campaignclick WHERE id='" + str + "' AND unitid='" + str2 + "' AND cti + ts > " + System.currentTimeMillis(), null);
            if (rawQuery != null && rawQuery.getCount() > 0) {
                rawQuery.close();
                return true;
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            return false;
        } catch (Exception e2) {
            C7712aa.m26198d(f20249a, e2.getMessage());
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (r11 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0049, code lost:
    
        if (r11 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x004b, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005a, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f A[Catch: all -> 0x0063, TRY_ENTER, TryCatch #0 {, blocks: (B:20:0x0042, B:7:0x004b, B:31:0x005f, B:32:0x0062), top: B:3:0x0002 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.mbridge.msdk.click.entity.JumpLoaderResult m25289b(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.getReadableDatabase()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            java.lang.String r2 = "campaignclick"
            r3 = 0
            java.lang.String r4 = "id=? AND unitid=?"
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r6 = 0
            r5[r6] = r11     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r11 = 1
            r5[r11] = r12     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            if (r11 == 0) goto L49
            int r12 = r11.getCount()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5b
            if (r12 <= 0) goto L49
            boolean r12 = r11.moveToFirst()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5b
            if (r12 == 0) goto L49
            java.lang.String r12 = "result"
            int r12 = r11.getColumnIndex(r12)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5b
            java.lang.String r12 = r11.getString(r12)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5b
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5b
            if (r1 != 0) goto L49
            java.lang.Object r12 = com.mbridge.msdk.foundation.tools.C7718ag.m26312a(r12)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5b
            com.mbridge.msdk.click.entity.JumpLoaderResult r12 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r12     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L5b
            if (r11 == 0) goto L45
            r11.close()     // Catch: java.lang.Throwable -> L63
        L45:
            monitor-exit(r10)
            return r12
        L47:
            r12 = move-exception
            goto L53
        L49:
            if (r11 == 0) goto L59
        L4b:
            r11.close()     // Catch: java.lang.Throwable -> L63
            goto L59
        L4f:
            r12 = move-exception
            goto L5d
        L51:
            r12 = move-exception
            r11 = r0
        L53:
            r12.printStackTrace()     // Catch: java.lang.Throwable -> L5b
            if (r11 == 0) goto L59
            goto L4b
        L59:
            monitor-exit(r10)
            return r0
        L5b:
            r12 = move-exception
            r0 = r11
        L5d:
            if (r0 == 0) goto L62
            r0.close()     // Catch: java.lang.Throwable -> L63
        L62:
            throw r12     // Catch: java.lang.Throwable -> L63
        L63:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7542d.m25289b(java.lang.String, java.lang.String):com.mbridge.msdk.click.entity.JumpLoaderResult");
    }

    /* renamed from: c */
    private synchronized boolean m25285c(String str, String str2) {
        Cursor rawQuery = getReadableDatabase().rawQuery("SELECT id FROM campaignclick WHERE id='" + str + "' AND unitid= '" + str2 + "'", null);
        if (rawQuery != null && rawQuery.getCount() > 0) {
            rawQuery.close();
            return true;
        }
        if (rawQuery != null) {
            rawQuery.close();
        }
        return false;
    }
}
