package com.mbridge.msdk.mbbanner.common.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.mbbanner.common.b.d;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.videocommon.download.g;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: BannerLoader.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14570a = "b";

    /* renamed from: b, reason: collision with root package name */
    private Context f14571b;

    /* renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.a.c f14573d;

    /* renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.util.a f14574e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.b.b f14575f;

    /* renamed from: g, reason: collision with root package name */
    private d f14576g;

    /* renamed from: c, reason: collision with root package name */
    private int f14572c = 0;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f14577h = false;

    /* renamed from: i, reason: collision with root package name */
    private Timer f14578i = new Timer();

    /* renamed from: j, reason: collision with root package name */
    private volatile List<String> f14579j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f14580k = false;

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f14581l = false;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f14582m = false;

    public b(Context context, com.mbridge.msdk.mbbanner.common.a.c cVar, com.mbridge.msdk.mbbanner.common.b.b bVar, com.mbridge.msdk.mbbanner.common.util.a aVar) {
        this.f14571b = context.getApplicationContext();
        this.f14573d = cVar;
        this.f14575f = bVar;
        this.f14574e = aVar;
    }

    private void a(String str) {
        if (this.f14582m) {
            return;
        }
        if ((this.f14580k || this.f14581l) && this.f14579j.size() == 0) {
            this.f14577h = true;
            this.f14582m = true;
            this.f14578i.cancel();
            this.f14574e.a(this.f14575f, str);
            this.f14576g.a(str);
        }
    }

    public final void a(String str, int i2, String str2, boolean z, CampaignEx campaignEx) {
        if (!z) {
            this.f14578i.cancel();
            this.f14577h = true;
            this.f14574e.a(this.f14575f, str, campaignEx);
            this.f14576g.a(str);
            return;
        }
        if (i2 == 1) {
            synchronized (this) {
                this.f14579j.remove(str2);
                if (this.f14579j.size() == 0) {
                    a(str);
                }
            }
            return;
        }
        if (i2 == 2) {
            this.f14581l = true;
            a(str);
        } else if (i2 == 3) {
            this.f14580k = true;
            a(str);
        }
    }

    public final void a(String str, String str2, final com.mbridge.msdk.mbbanner.common.a.b bVar, d dVar) {
        boolean z;
        try {
            this.f14576g = dVar;
            com.mbridge.msdk.mbbanner.common.f.a aVar = new com.mbridge.msdk.mbbanner.common.f.a() { // from class: com.mbridge.msdk.mbbanner.common.c.b.2
                @Override // com.mbridge.msdk.mbbanner.common.f.a
                public final void a(CampaignUnit campaignUnit) {
                    try {
                        HashMap hashMap = new HashMap();
                        hashMap.put("result", "1");
                        campaignUnit.setLocalRequestId(bVar.e());
                        m.a().a("2000126", campaignUnit.getAds(), hashMap);
                    } catch (Exception unused) {
                    }
                    try {
                        b.this.f14574e.a(b.this.f14575f, campaignUnit, this.unitId);
                        b.a(b.this, this.unitId, campaignUnit);
                    } catch (Exception e2) {
                        b.this.f14574e.a(b.this.f14575f, new e(3, e2.getMessage()), this.unitId, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.ads.get(0));
                        b.this.f14576g.a(this.unitId);
                    }
                }

                @Override // com.mbridge.msdk.mbbanner.common.f.a
                public final void a(int i2, String str3) {
                    try {
                        String e2 = bVar.e();
                        new HashMap().put("result", "2");
                        m.a().a("2000126", e2, new HashMap());
                    } catch (Exception unused) {
                    }
                    b.this.f14574e.a(b.this.f14575f, new e(3, str3), this.unitId, null);
                    b.this.f14576g.a(this.unitId);
                }
            };
            aVar.setUnitId(str2);
            aVar.setPlacementId(str);
            aVar.setAdType(296);
            com.mbridge.msdk.mbbanner.common.e.a aVar2 = new com.mbridge.msdk.mbbanner.common.e.a(this.f14571b);
            this.f14572c = b(str2);
            com.mbridge.msdk.foundation.same.net.h.d a2 = com.mbridge.msdk.mbbanner.common.a.d.a(false, this.f14571b, str2, this.f14573d.a(), this.f14572c, bVar);
            String h2 = af.h(str2);
            if (!TextUtils.isEmpty(h2)) {
                a2.a("j", h2);
            }
            String c2 = bVar.c();
            if (TextUtils.isEmpty(c2)) {
                z = false;
            } else {
                aVar.a(c2);
                z = true;
            }
            this.f14574e.a(z);
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("auto_load", (bVar.f() ? 1 : 2) + "");
                m.a().a("2000125", bVar.e(), hashMap);
            } catch (Exception unused) {
            }
            aVar2.choiceV3OrV5BySetting(1, a2, aVar, c2);
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f14574e.a(this.f14575f, new e(1, e2.getMessage()), str2, null);
            this.f14576g.a(str2);
        }
    }

    private List<CampaignEx> a(String str, CampaignUnit campaignUnit) {
        ArrayList arrayList = new ArrayList();
        if (campaignUnit != null) {
            try {
                if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    for (int i2 = 0; i2 < ads.size(); i2++) {
                        CampaignEx campaignEx = ads.get(i2);
                        if (campaignEx != null && campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getBannerUrl()) || !TextUtils.isEmpty(campaignEx.getBannerHtml()) || !TextUtils.isEmpty(campaignEx.getImageUrl()))) {
                            if (af.b(campaignEx)) {
                                campaignEx.setRtinsType(af.c(this.f14571b, campaignEx.getPackageName()) ? 1 : 2);
                            }
                            if (campaignEx.getWtick() != 1 && af.c(this.f14571b, campaignEx.getPackageName())) {
                                if (af.b(campaignEx)) {
                                    arrayList.add(campaignEx);
                                } else {
                                    af.a(str, campaignEx, com.mbridge.msdk.foundation.same.a.w);
                                }
                            }
                            arrayList.add(campaignEx);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    private void a(String str, List<CampaignEx> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (CampaignEx campaignEx : list) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                this.f14579j.add(campaignEx.getImageUrl());
                com.mbridge.msdk.foundation.same.c.b.a(this.f14571b).a(campaignEx.getImageUrl(), new a(this, str, campaignEx));
            }
        }
    }

    /* compiled from: BannerLoader.java */
    private static class a implements com.mbridge.msdk.foundation.same.c.c {

        /* renamed from: a, reason: collision with root package name */
        private b f14590a;

        /* renamed from: b, reason: collision with root package name */
        private String f14591b;

        /* renamed from: c, reason: collision with root package name */
        private CampaignEx f14592c;

        public a(b bVar, String str, CampaignEx campaignEx) {
            this.f14590a = bVar;
            this.f14591b = str;
            this.f14592c = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            if (MBridgeConstans.DEBUG) {
                aa.b(b.f14570a, "DownloadImageListener campaign image success");
            }
            b bVar = this.f14590a;
            if (bVar != null) {
                bVar.a(this.f14591b, 1, str, true, this.f14592c);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onFailedLoad(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                aa.b(b.f14570a, "DownloadImageListener campaign image fail");
            }
            b bVar = this.f14590a;
            if (bVar != null) {
                bVar.a(this.f14591b, 1, str2, false, this.f14592c);
            }
        }
    }

    private String a(String str, String str2, CampaignEx campaignEx) {
        Throwable th;
        File file;
        File file2;
        FileOutputStream fileOutputStream;
        String str3 = "";
        if (!TextUtils.isEmpty(str2)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        String b2 = com.mbridge.msdk.foundation.same.b.e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_HTML);
                        String md5 = SameMD5.getMD5(al.b(str2));
                        if (TextUtils.isEmpty(md5)) {
                            md5 = String.valueOf(System.currentTimeMillis());
                        }
                        file2 = new File(b2, md5.concat(".html"));
                        Uri.parse(str2).getPath();
                        fileOutputStream = new FileOutputStream(file2);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                fileOutputStream.write(str2.getBytes());
                fileOutputStream.flush();
                str3 = file2.getAbsolutePath();
                fileOutputStream.close();
            } catch (Exception e4) {
                e = e4;
                fileOutputStream2 = fileOutputStream;
                e.printStackTrace();
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                file = new File(str3);
                if (file.exists()) {
                }
                a(str, 2, str2, false, campaignEx);
                return str3;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                        throw th;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        throw th;
                    }
                }
                throw th;
            }
            file = new File(str3);
            if (file.exists() || !file.isFile() || !file.canRead()) {
                a(str, 2, str2, false, campaignEx);
            } else {
                a(str, 2, str2, true, campaignEx);
            }
        }
        return str3;
    }

    private int b(String str) {
        try {
            int b2 = this.f14573d.b();
            if (b2 > this.f14573d.c()) {
                return 0;
            }
            return b2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    static /* synthetic */ void a(b bVar, final String str, final CampaignUnit campaignUnit) {
        CampaignEx campaignEx = null;
        if (campaignUnit == null) {
            bVar.f14574e.a(bVar.f14575f, new e(3, "campaignUnit is NULL!"), str, null);
            bVar.f14576g.a(str);
            return;
        }
        List<CampaignEx> a2 = bVar.a(str, campaignUnit);
        new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.b.3
            @Override // java.lang.Runnable
            public final void run() {
                k.a(h.a(b.this.f14571b)).b();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 == null || campaignUnit2.getAds() == null || campaignUnit.getAds().size() <= 0) {
                    return;
                }
                BannerUtils.uisList(b.this.f14571b, campaignUnit.getAds());
            }
        }).start();
        if (a2 == null || a2.size() == 0) {
            e eVar = new e(11, "Need show campaign list is NULL!");
            com.mbridge.msdk.mbbanner.common.util.a aVar = bVar.f14574e;
            com.mbridge.msdk.mbbanner.common.b.b bVar2 = bVar.f14575f;
            if (campaignUnit.getAds() != null && campaignUnit.getAds().size() != 0) {
                campaignEx = campaignUnit.getAds().get(0);
            }
            aVar.a(bVar2, eVar, str, campaignEx);
            bVar.f14576g.a(str);
            try {
                com.mbridge.msdk.mbbanner.common.util.a aVar2 = bVar.f14574e;
                q.a(com.mbridge.msdk.foundation.controller.b.d().g(), eVar, str, aVar2 != null ? aVar2.a() : false, campaignUnit);
                return;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        final CampaignEx campaignEx2 = a2.get(0);
        bVar.f14578i.schedule(new TimerTask() { // from class: com.mbridge.msdk.mbbanner.common.c.b.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                if (b.this.f14577h) {
                    return;
                }
                b.this.f14577h = true;
                b.this.a(str, -1, "", false, campaignEx2);
            }
        }, 60000);
        bVar.f14573d.a(campaignUnit.getSessionId());
        int i2 = bVar.f14572c;
        if (a2 != null) {
            try {
                if (a2.size() > 0) {
                    i2 += a2.size();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (i2 > bVar.f14573d.c()) {
            i2 = 0;
        }
        if (ak.b(str)) {
            bVar.f14573d.a(i2);
        }
        String trim = campaignEx2.getBannerUrl().trim();
        if (TextUtils.isEmpty(trim)) {
            String trim2 = campaignEx2.getBannerHtml().trim();
            if (!TextUtils.isEmpty(trim2)) {
                String a3 = bVar.a(str, trim2, campaignEx2);
                if (a2 != null && a2.size() > 0) {
                    for (int i3 = 0; i3 < a2.size(); i3++) {
                        a2.get(i3).setBannerHtml(a3);
                        a2.get(i3).setHasMBTplMark(trim2.contains("<MBTPLMARK>"));
                    }
                }
            } else {
                bVar.f14581l = true;
                bVar.f14580k = true;
            }
        } else {
            if (!TextUtils.isEmpty(trim)) {
                g.a().a(trim, new com.mbridge.msdk.mbbanner.common.b.e(bVar, str, campaignEx2));
            }
            if (a2 != null && a2.size() > 0) {
                for (int i4 = 0; i4 < a2.size(); i4++) {
                    a2.get(i4).setBannerUrl(campaignEx2.getBannerUrl());
                    a2.get(i4).setHasMBTplMark(true);
                }
            }
        }
        bVar.a(str, a2);
    }
}
