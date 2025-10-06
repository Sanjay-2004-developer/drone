package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.net.URLEncoder;

/* compiled from: VideoReportDataDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.q */
/* loaded from: classes3.dex */
public class C7555q extends C7538a<C7601n> {

    /* renamed from: a */
    private static final String f20286a = "com.mbridge.msdk.foundation.db.q";

    /* renamed from: b */
    private static C7555q f20287b;

    private C7555q(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static synchronized C7555q m25390a(AbstractC7545g abstractC7545g) {
        C7555q c7555q;
        synchronized (C7555q.class) {
            if (f20287b == null) {
                f20287b = new C7555q(abstractC7545g);
            }
            c7555q = f20287b;
        }
        return c7555q;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0346 A[Catch: Exception -> 0x0352, all -> 0x0355, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0352, blocks: (B:40:0x0346, B:15:0x032f), top: B:5:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x034e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.List<com.mbridge.msdk.foundation.entity.C7601n> m25393a(java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7555q.m25393a(java.lang.String):java.util.List");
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
    public final synchronized int m25391a() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7555q.m25391a():int");
    }

    /* renamed from: a */
    public final synchronized long m25392a(C7601n c7601n) {
        if (c7601n != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(C7198a.h.f17580W, c7601n.m25645t());
                contentValues.put("networkType", Integer.valueOf(c7601n.m25598A()));
                contentValues.put("network_str", c7601n.m25599B());
                contentValues.put("isCompleteView", Integer.valueOf(c7601n.m25600C()));
                contentValues.put("watchedMillis", Integer.valueOf(c7601n.m25647u()));
                contentValues.put(MRAIDPresenter.VIDEO_LENGTH, Integer.valueOf(c7601n.m25649v()));
                if (!TextUtils.isEmpty(c7601n.m25651w())) {
                    contentValues.put("offerUrl", c7601n.m25651w());
                }
                if (!TextUtils.isEmpty(c7601n.m25652x())) {
                    contentValues.put("reason", URLEncoder.encode(c7601n.m25652x(), C7199b.f17716L));
                }
                contentValues.put("result", Integer.valueOf(c7601n.m25601D()));
                contentValues.put(IronSourceConstants.EVENTS_DURATION, c7601n.m25653y());
                contentValues.put("videoSize", Long.valueOf(c7601n.m25654z()));
                contentValues.put("type", c7601n.m25621h());
                String m25619g = c7601n.m25619g();
                if (!TextUtils.isEmpty(m25619g)) {
                    contentValues.put(CampaignEx.ENDCARD_URL, m25619g);
                }
                String m25617f = c7601n.m25617f();
                if (!TextUtils.isEmpty(m25617f)) {
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, m25617f);
                }
                String m25637p = c7601n.m25637p();
                if (!TextUtils.isEmpty(m25637p)) {
                    contentValues.put("rid", m25637p);
                }
                String m25639q = c7601n.m25639q();
                if (!TextUtils.isEmpty(m25639q)) {
                    contentValues.put("rid_n", m25639q);
                }
                String m25625j = c7601n.m25625j();
                if (!TextUtils.isEmpty(m25625j)) {
                    contentValues.put("template_url", m25625j);
                }
                String m25614e = c7601n.m25614e();
                if (!TextUtils.isEmpty(m25614e)) {
                    contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, m25614e);
                }
                String m25623i = c7601n.m25623i();
                if (!TextUtils.isEmpty(m25623i)) {
                    contentValues.put("ad_type", URLEncoder.encode(m25623i, C7199b.f17716L));
                }
                contentValues.put("unitId", c7601n.m25641r());
                contentValues.put("campaignId", c7601n.m25643s());
                if ("2000039".equals(c7601n.m25645t())) {
                    String m25594f = C7601n.m25594f(c7601n);
                    if (C7722ak.m26318b(m25594f)) {
                        contentValues.put("h5_click_data", m25594f);
                    }
                }
                String m25602a = c7601n.m25602a();
                if (!TextUtils.isEmpty(m25602a)) {
                    contentValues.put("resource_type", URLEncoder.encode(m25602a, C7199b.f17716L));
                }
                String m25605b = c7601n.m25605b();
                if (!TextUtils.isEmpty(m25605b)) {
                    contentValues.put("device_id", URLEncoder.encode(m25605b, C7199b.f17716L));
                }
                String m25608c = c7601n.m25608c();
                if (!TextUtils.isEmpty(m25608c)) {
                    contentValues.put("creative", URLEncoder.encode(m25608c, C7199b.f17716L));
                }
                contentValues.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(c7601n.m25629l()));
                return getWritableDatabase().insert("reward_report", null, contentValues);
            } catch (Exception e2) {
                e2.printStackTrace();
                C7712aa.m26198d(f20286a, e2.getMessage());
            }
        }
        return -1L;
    }
}
