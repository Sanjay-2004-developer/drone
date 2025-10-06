package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.C7600m;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.out.Campaign;

/* compiled from: VideoDao.java */
/* renamed from: com.mbridge.msdk.foundation.db.p */
/* loaded from: classes3.dex */
public final class C7554p extends C7538a<Campaign> {

    /* renamed from: a */
    private static C7554p f20285a;

    private C7554p(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    /* renamed from: a */
    public static synchronized C7554p m25381a(AbstractC7545g abstractC7545g) {
        C7554p c7554p;
        synchronized (C7554p.class) {
            if (f20285a == null) {
                f20285a = new C7554p(abstractC7545g);
            }
            c7554p = f20285a;
        }
        return c7554p;
    }

    /* renamed from: a */
    public final synchronized C7600m m25385a(String str) {
        C7600m c7600m;
        Cursor cursor = null;
        r2 = null;
        C7600m c7600m2 = null;
        cursor = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            try {
                Cursor rawQuery = getReadableDatabase().rawQuery("SELECT * FROM video WHERE video_url = '" + str + "'", null);
                if (rawQuery != null) {
                    try {
                        try {
                            if (rawQuery.getCount() > 0) {
                                c7600m = new C7600m();
                                while (rawQuery.moveToNext()) {
                                    try {
                                        c7600m.m25576a(rawQuery.getString(rawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));
                                        c7600m.m25578b(rawQuery.getInt(rawQuery.getColumnIndex("video_state")));
                                        c7600m.m25579b(rawQuery.getLong(rawQuery.getColumnIndex("pregeress_size")));
                                        c7600m.m25574a(rawQuery.getInt(rawQuery.getColumnIndex("total_size")));
                                        c7600m.m25580b(rawQuery.getString(rawQuery.getColumnIndex("video_path")));
                                        c7600m.m25575a(rawQuery.getLong(rawQuery.getColumnIndex("video_download_start")) * 1000);
                                    } catch (Exception e2) {
                                        e = e2;
                                        cursor = rawQuery;
                                        C7712aa.m26198d("VideoDao", e.getLocalizedMessage());
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused) {
                                            }
                                        }
                                        c7600m2 = c7600m;
                                        return c7600m2;
                                    }
                                }
                                c7600m2 = c7600m;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            c7600m = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = rawQuery;
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
            } catch (Exception e4) {
                e = e4;
                c7600m = null;
            }
            return c7600m2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
    
        if (r2 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009b, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        if (r2 == null) goto L28;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.mbridge.msdk.foundation.entity.C7600m m25386a(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r7 = "SELECT * FROM video"
            java.lang.String r0 = " WHERE video_url = '"
            monitor-enter(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> Lac
            r2 = 0
            if (r1 == 0) goto Le
            monitor-exit(r5)
            return r2
        Le:
            com.mbridge.msdk.foundation.entity.m r1 = new com.mbridge.msdk.foundation.entity.m     // Catch: java.lang.Throwable -> Lac
            r1.<init>()     // Catch: java.lang.Throwable -> Lac
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lac
            r3.<init>(r0)     // Catch: java.lang.Throwable -> Lac
            r3.append(r6)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r6 = "'"
            r3.append(r6)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> Lac
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lac
            r0.<init>(r7)     // Catch: java.lang.Throwable -> Lac
            r0.append(r6)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> Lac
            android.database.sqlite.SQLiteDatabase r7 = r5.getReadableDatabase()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            android.database.Cursor r2 = r7.rawQuery(r6, r2)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            if (r2 == 0) goto L99
            int r6 = r2.getCount()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            if (r6 <= 0) goto L99
        L40:
            boolean r6 = r2.moveToNext()     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            if (r6 == 0) goto L99
            java.lang.String r6 = "video_url"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = r2.getString(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.m25576a(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "video_state"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            int r6 = r2.getInt(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.m25578b(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "pregeress_size"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            long r6 = r2.getLong(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.m25579b(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "total_size"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            int r6 = r2.getInt(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.m25574a(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "video_path"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = r2.getString(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.m25580b(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "video_download_start"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            long r6 = r2.getLong(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r3 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r3
            r1.m25575a(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            goto L40
        L99:
            if (r2 == 0) goto Laa
        L9b:
            r2.close()     // Catch: java.lang.Exception -> Laa java.lang.Throwable -> Lac
            goto Laa
        L9f:
            r6 = move-exception
            if (r2 == 0) goto La5
            r2.close()     // Catch: java.lang.Exception -> La5 java.lang.Throwable -> Lac
        La5:
            throw r6     // Catch: java.lang.Throwable -> Lac
        La6:
            if (r2 == 0) goto Laa
            goto L9b
        Laa:
            monitor-exit(r5)
            return r1
        Lac:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p337db.C7554p.m25386a(java.lang.String, java.lang.String):com.mbridge.msdk.foundation.entity.m");
    }

    /* renamed from: b */
    public final synchronized void m25389b(String str) {
        String str2;
        try {
            str2 = "video_url = '" + str + "'";
        } catch (Exception unused) {
        }
        if (getWritableDatabase() == null) {
            return;
        }
        getWritableDatabase().delete("video", str2, null);
    }

    /* renamed from: a */
    public final synchronized void m25387a(String str, long j2) {
        if (j2 == 0) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("video_download_start", Long.valueOf(j2 / 1000));
            if (m25382b(str, "")) {
                getWritableDatabase().update("video", contentValues, "video_url = '" + str + "'", null);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final synchronized long m25383a(CampaignEx campaignEx, long j2, String str, int i2) {
        if (campaignEx == null) {
            return 0L;
        }
        try {
            if (getWritableDatabase() == null) {
                return -1L;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("unitid", campaignEx.getCampaignUnitId());
            contentValues.put("id", campaignEx.getId());
            contentValues.put("package_name", campaignEx.getPackageName());
            contentValues.put("app_name", campaignEx.getAppName());
            contentValues.put("app_desc", campaignEx.getAppDesc());
            contentValues.put(CampaignEx.JSON_KEY_APP_SIZE, campaignEx.getSize());
            contentValues.put(CampaignEx.JSON_KEY_IMAGE_SIZE, campaignEx.getImageSize());
            contentValues.put(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
            contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, campaignEx.getImageUrl());
            contentValues.put(CampaignEx.JSON_KEY_IMPRESSION_URL, campaignEx.getImpressionURL());
            contentValues.put(CampaignEx.JSON_KEY_NOTICE_URL, campaignEx.getNoticeUrl());
            contentValues.put(DownloadModel.DOWNLOAD_URL, campaignEx.getClickURL());
            contentValues.put("only_impression", campaignEx.getOnlyImpressionURL());
            contentValues.put("ts", Long.valueOf(campaignEx.getTimestamp()));
            contentValues.put("template", Integer.valueOf(campaignEx.getTemplate()));
            contentValues.put(CampaignEx.JSON_KEY_CLICK_MODE, campaignEx.getClick_mode());
            contentValues.put(CampaignEx.JSON_KEY_LANDING_TYPE, campaignEx.getLandingType());
            contentValues.put(CampaignEx.JSON_KEY_LINK_TYPE, Integer.valueOf(campaignEx.getLinkType()));
            contentValues.put("star", Double.valueOf(campaignEx.getRating()));
            contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval()));
            contentValues.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(campaignEx.getCacheLevel()));
            contentValues.put("adSource", Integer.valueOf(campaignEx.getType()));
            contentValues.put("ad_call", campaignEx.getAdCall());
            contentValues.put("fc_a", Integer.valueOf(campaignEx.getFca()));
            contentValues.put(CampaignEx.JSON_KEY_AD_URL_LIST, campaignEx.getAd_url_list());
            contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, campaignEx.getVideoUrlEncode());
            contentValues.put("total_size", Long.valueOf(j2));
            contentValues.put("video_state", Integer.valueOf(i2));
            contentValues.put("video_download_start", Long.valueOf(System.currentTimeMillis() / 1000));
            contentValues.put("ad_bid_token", campaignEx.getBidToken());
            if (!TextUtils.isEmpty(str)) {
                contentValues.put("video_path", str);
            }
            if (m25382b(campaignEx.getVideoUrlEncode(), campaignEx.getId())) {
                return 0L;
            }
            return getWritableDatabase().insert("video", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* renamed from: b */
    private synchronized boolean m25382b(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = "SELECT id FROM video WHERE video_url = '" + str + "'";
        } else {
            str3 = "SELECT id FROM video WHERE video_url = '" + str + "' AND id = " + str2;
        }
        Cursor rawQuery = getReadableDatabase().rawQuery(str3, null);
        if (rawQuery != null && rawQuery.getCount() > 0) {
            try {
                rawQuery.close();
            } catch (Exception unused) {
            }
            return true;
        }
        if (rawQuery != null) {
            try {
                rawQuery.close();
            } catch (Exception unused2) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public final synchronized long m25384a(String str, long j2, int i2) {
        int i3 = -1;
        if (getWritableDatabase() == null) {
            return -1;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("pregeress_size", Long.valueOf(j2));
        contentValues.put("video_state", Integer.valueOf(i2));
        if (m25382b(str, "")) {
            String str2 = "video_url = '" + str + "'";
            synchronized (new Object()) {
                i3 = getWritableDatabase().update("video", contentValues, str2, null);
            }
        }
        return i3;
    }

    /* renamed from: b */
    public final synchronized long m25388b(String str, long j2) {
        int i2 = -1;
        if (getWritableDatabase() == null) {
            return -1;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("total_size", Long.valueOf(j2));
        if (m25382b(str, "")) {
            String str2 = "video_url = '" + str + "'";
            synchronized (new Object()) {
                i2 = getWritableDatabase().update("video", contentValues, str2, null);
            }
        }
        return i2;
    }
}
