package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ak;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.net.URLEncoder;

/* compiled from: VideoReportDataDao.java */
/* loaded from: classes3.dex */
public class q extends a<com.mbridge.msdk.foundation.entity.n> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13466a = "com.mbridge.msdk.foundation.db.q";

    /* renamed from: b, reason: collision with root package name */
    private static q f13467b;

    private q(g gVar) {
        super(gVar);
    }

    public static synchronized q a(g gVar) {
        q qVar;
        synchronized (q.class) {
            if (f13467b == null) {
                f13467b = new q(gVar);
            }
            qVar = f13467b;
        }
        return qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0346 A[Catch: Exception -> 0x0352, all -> 0x0355, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0352, blocks: (B:40:0x0346, B:15:0x032f), top: B:5:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x034e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.List<com.mbridge.msdk.foundation.entity.n> a(java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.q.a(java.lang.String):java.util.List");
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int a() {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            r1 = 0
            java.lang.String r2 = "select count(*) from reward_report"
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.q.a():int");
    }

    public final synchronized long a(com.mbridge.msdk.foundation.entity.n nVar) {
        if (nVar != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(a.h.W, nVar.t());
                contentValues.put("networkType", Integer.valueOf(nVar.A()));
                contentValues.put("network_str", nVar.B());
                contentValues.put("isCompleteView", Integer.valueOf(nVar.C()));
                contentValues.put("watchedMillis", Integer.valueOf(nVar.u()));
                contentValues.put(MRAIDPresenter.VIDEO_LENGTH, Integer.valueOf(nVar.v()));
                if (!TextUtils.isEmpty(nVar.w())) {
                    contentValues.put("offerUrl", nVar.w());
                }
                if (!TextUtils.isEmpty(nVar.x())) {
                    contentValues.put("reason", URLEncoder.encode(nVar.x(), com.ironsource.sdk.constants.b.L));
                }
                contentValues.put("result", Integer.valueOf(nVar.D()));
                contentValues.put(IronSourceConstants.EVENTS_DURATION, nVar.y());
                contentValues.put("videoSize", Long.valueOf(nVar.z()));
                contentValues.put("type", nVar.h());
                String g2 = nVar.g();
                if (!TextUtils.isEmpty(g2)) {
                    contentValues.put(CampaignEx.ENDCARD_URL, g2);
                }
                String f2 = nVar.f();
                if (!TextUtils.isEmpty(f2)) {
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, f2);
                }
                String p2 = nVar.p();
                if (!TextUtils.isEmpty(p2)) {
                    contentValues.put("rid", p2);
                }
                String q2 = nVar.q();
                if (!TextUtils.isEmpty(q2)) {
                    contentValues.put("rid_n", q2);
                }
                String j2 = nVar.j();
                if (!TextUtils.isEmpty(j2)) {
                    contentValues.put("template_url", j2);
                }
                String e2 = nVar.e();
                if (!TextUtils.isEmpty(e2)) {
                    contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, e2);
                }
                String i2 = nVar.i();
                if (!TextUtils.isEmpty(i2)) {
                    contentValues.put("ad_type", URLEncoder.encode(i2, com.ironsource.sdk.constants.b.L));
                }
                contentValues.put("unitId", nVar.r());
                contentValues.put("campaignId", nVar.s());
                if ("2000039".equals(nVar.t())) {
                    String f3 = com.mbridge.msdk.foundation.entity.n.f(nVar);
                    if (ak.b(f3)) {
                        contentValues.put("h5_click_data", f3);
                    }
                }
                String a2 = nVar.a();
                if (!TextUtils.isEmpty(a2)) {
                    contentValues.put("resource_type", URLEncoder.encode(a2, com.ironsource.sdk.constants.b.L));
                }
                String b2 = nVar.b();
                if (!TextUtils.isEmpty(b2)) {
                    contentValues.put("device_id", URLEncoder.encode(b2, com.ironsource.sdk.constants.b.L));
                }
                String c2 = nVar.c();
                if (!TextUtils.isEmpty(c2)) {
                    contentValues.put("creative", URLEncoder.encode(c2, com.ironsource.sdk.constants.b.L));
                }
                contentValues.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(nVar.l()));
                return getWritableDatabase().insert("reward_report", null, contentValues);
            } catch (Exception e3) {
                e3.printStackTrace();
                aa.d(f13466a, e3.getMessage());
            }
        }
        return -1L;
    }
}
