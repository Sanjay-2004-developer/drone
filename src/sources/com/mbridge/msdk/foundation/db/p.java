package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.Campaign;

/* compiled from: VideoDao.java */
/* loaded from: classes3.dex */
public final class p extends a<Campaign> {

    /* renamed from: a, reason: collision with root package name */
    private static p f13465a;

    private p(g gVar) {
        super(gVar);
    }

    public static synchronized p a(g gVar) {
        p pVar;
        synchronized (p.class) {
            if (f13465a == null) {
                f13465a = new p(gVar);
            }
            pVar = f13465a;
        }
        return pVar;
    }

    public final synchronized com.mbridge.msdk.foundation.entity.m a(String str) {
        com.mbridge.msdk.foundation.entity.m mVar;
        Cursor cursor = null;
        r2 = null;
        com.mbridge.msdk.foundation.entity.m mVar2 = null;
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
                                mVar = new com.mbridge.msdk.foundation.entity.m();
                                while (rawQuery.moveToNext()) {
                                    try {
                                        mVar.a(rawQuery.getString(rawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));
                                        mVar.b(rawQuery.getInt(rawQuery.getColumnIndex("video_state")));
                                        mVar.b(rawQuery.getLong(rawQuery.getColumnIndex("pregeress_size")));
                                        mVar.a(rawQuery.getInt(rawQuery.getColumnIndex("total_size")));
                                        mVar.b(rawQuery.getString(rawQuery.getColumnIndex("video_path")));
                                        mVar.a(rawQuery.getLong(rawQuery.getColumnIndex("video_download_start")) * 1000);
                                    } catch (Exception e2) {
                                        e = e2;
                                        cursor = rawQuery;
                                        aa.d("VideoDao", e.getLocalizedMessage());
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused) {
                                            }
                                        }
                                        mVar2 = mVar;
                                        return mVar2;
                                    }
                                }
                                mVar2 = mVar;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            mVar = null;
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
                mVar = null;
            }
            return mVar2;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.mbridge.msdk.foundation.entity.m a(java.lang.String r6, java.lang.String r7) {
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
            r1.a(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "video_state"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            int r6 = r2.getInt(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.b(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "pregeress_size"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            long r6 = r2.getLong(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.b(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "total_size"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            int r6 = r2.getInt(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.a(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "video_path"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = r2.getString(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r1.b(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            java.lang.String r6 = "video_download_start"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            long r6 = r2.getLong(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
            r3 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r3
            r1.a(r6)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La6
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.p.a(java.lang.String, java.lang.String):com.mbridge.msdk.foundation.entity.m");
    }

    public final synchronized void b(String str) {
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

    public final synchronized void a(String str, long j2) {
        if (j2 == 0) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("video_download_start", Long.valueOf(j2 / 1000));
            if (b(str, "")) {
                getWritableDatabase().update("video", contentValues, "video_url = '" + str + "'", null);
            }
        } catch (Exception unused) {
        }
    }

    public final synchronized long a(CampaignEx campaignEx, long j2, String str, int i2) {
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
            if (b(campaignEx.getVideoUrlEncode(), campaignEx.getId())) {
                return 0L;
            }
            return getWritableDatabase().insert("video", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    private synchronized boolean b(String str, String str2) {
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

    public final synchronized long a(String str, long j2, int i2) {
        int i3 = -1;
        if (getWritableDatabase() == null) {
            return -1;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("pregeress_size", Long.valueOf(j2));
        contentValues.put("video_state", Integer.valueOf(i2));
        if (b(str, "")) {
            String str2 = "video_url = '" + str + "'";
            synchronized (new Object()) {
                i3 = getWritableDatabase().update("video", contentValues, str2, null);
            }
        }
        return i3;
    }

    public final synchronized long b(String str, long j2) {
        int i2 = -1;
        if (getWritableDatabase() == null) {
            return -1;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("total_size", Long.valueOf(j2));
        if (b(str, "")) {
            String str2 = "video_url = '" + str + "'";
            synchronized (new Object()) {
                i2 = getWritableDatabase().update("video", contentValues, str2, null);
            }
        }
        return i2;
    }
}
