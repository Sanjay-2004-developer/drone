package com.mbridge.msdk.mbbanner.common.p365c;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbanner.common.p363a.C7789b;
import com.mbridge.msdk.mbbanner.common.p363a.C7790c;
import com.mbridge.msdk.mbbanner.common.p363a.C7791d;
import com.mbridge.msdk.mbbanner.common.p364b.C7796e;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7795d;
import com.mbridge.msdk.mbbanner.common.p367e.C7808a;
import com.mbridge.msdk.mbbanner.common.p368f.AbstractC7809a;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.common.util.C7810a;
import com.mbridge.msdk.videocommon.download.C8528g;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: BannerLoader.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.c.b */
/* loaded from: classes3.dex */
public class C7805b {

    /* renamed from: a */
    private static final String f21501a = "b";

    /* renamed from: b */
    private Context f21502b;

    /* renamed from: d */
    private C7790c f21504d;

    /* renamed from: e */
    private C7810a f21505e;

    /* renamed from: f */
    private InterfaceC7793b f21506f;

    /* renamed from: g */
    private InterfaceC7795d f21507g;

    /* renamed from: c */
    private int f21503c = 0;

    /* renamed from: h */
    private volatile boolean f21508h = false;

    /* renamed from: i */
    private Timer f21509i = new Timer();

    /* renamed from: j */
    private volatile List<String> f21510j = new ArrayList();

    /* renamed from: k */
    private volatile boolean f21511k = false;

    /* renamed from: l */
    private volatile boolean f21512l = false;

    /* renamed from: m */
    private volatile boolean f21513m = false;

    public C7805b(Context context, C7790c c7790c, InterfaceC7793b interfaceC7793b, C7810a c7810a) {
        this.f21502b = context.getApplicationContext();
        this.f21504d = c7790c;
        this.f21506f = interfaceC7793b;
        this.f21505e = c7810a;
    }

    /* renamed from: a */
    private void m26730a(String str) {
        if (this.f21513m) {
            return;
        }
        if ((this.f21511k || this.f21512l) && this.f21510j.size() == 0) {
            this.f21508h = true;
            this.f21513m = true;
            this.f21509i.cancel();
            this.f21505e.m26798a(this.f21506f, str);
            this.f21507g.mo26701a(str);
        }
    }

    /* renamed from: a */
    public final void m26739a(String str, int i2, String str2, boolean z, CampaignEx campaignEx) {
        if (!z) {
            this.f21509i.cancel();
            this.f21508h = true;
            this.f21505e.m26799a(this.f21506f, str, campaignEx);
            this.f21507g.mo26701a(str);
            return;
        }
        if (i2 == 1) {
            synchronized (this) {
                this.f21510j.remove(str2);
                if (this.f21510j.size() == 0) {
                    m26730a(str);
                }
            }
            return;
        }
        if (i2 == 2) {
            this.f21512l = true;
            m26730a(str);
        } else if (i2 == 3) {
            this.f21511k = true;
            m26730a(str);
        }
    }

    /* renamed from: a */
    public final void m26740a(String str, String str2, final C7789b c7789b, InterfaceC7795d interfaceC7795d) {
        boolean z;
        try {
            this.f21507g = interfaceC7795d;
            AbstractC7809a abstractC7809a = new AbstractC7809a() { // from class: com.mbridge.msdk.mbbanner.common.c.b.2
                @Override // com.mbridge.msdk.mbbanner.common.p368f.AbstractC7809a
                /* renamed from: a */
                public final void mo26742a(CampaignUnit campaignUnit) {
                    try {
                        HashMap hashMap = new HashMap();
                        hashMap.put("result", "1");
                        campaignUnit.setLocalRequestId(c7789b.m26686e());
                        C7697m.m26065a().m26091a("2000126", campaignUnit.getAds(), hashMap);
                    } catch (Exception unused) {
                    }
                    try {
                        C7805b.this.f21505e.m26796a(C7805b.this.f21506f, campaignUnit, this.unitId);
                        C7805b.m26729a(C7805b.this, this.unitId, campaignUnit);
                    } catch (Exception e2) {
                        C7805b.this.f21505e.m26797a(C7805b.this.f21506f, new C7592e(3, e2.getMessage()), this.unitId, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.ads.get(0));
                        C7805b.this.f21507g.mo26701a(this.unitId);
                    }
                }

                @Override // com.mbridge.msdk.mbbanner.common.p368f.AbstractC7809a
                /* renamed from: a */
                public final void mo26741a(int i2, String str3) {
                    try {
                        String m26686e = c7789b.m26686e();
                        new HashMap().put("result", "2");
                        C7697m.m26065a().m26090a("2000126", m26686e, new HashMap());
                    } catch (Exception unused) {
                    }
                    C7805b.this.f21505e.m26797a(C7805b.this.f21506f, new C7592e(3, str3), this.unitId, null);
                    C7805b.this.f21507g.mo26701a(this.unitId);
                }
            };
            abstractC7809a.setUnitId(str2);
            abstractC7809a.setPlacementId(str);
            abstractC7809a.setAdType(296);
            C7808a c7808a = new C7808a(this.f21502b);
            this.f21503c = m26734b(str2);
            C7663d m26693a = C7791d.m26693a(false, this.f21502b, str2, this.f21504d.m26688a(), this.f21503c, c7789b);
            String m26297h = C7717af.m26297h(str2);
            if (!TextUtils.isEmpty(m26297h)) {
                m26693a.m25843a("j", m26297h);
            }
            String m26683c = c7789b.m26683c();
            if (TextUtils.isEmpty(m26683c)) {
                z = false;
            } else {
                abstractC7809a.m26794a(m26683c);
                z = true;
            }
            this.f21505e.m26800a(z);
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("auto_load", (c7789b.m26687f() ? 1 : 2) + "");
                C7697m.m26065a().m26090a("2000125", c7789b.m26686e(), hashMap);
            } catch (Exception unused) {
            }
            c7808a.choiceV3OrV5BySetting(1, m26693a, abstractC7809a, m26683c);
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f21505e.m26797a(this.f21506f, new C7592e(1, e2.getMessage()), str2, null);
            this.f21507g.mo26701a(str2);
        }
    }

    /* renamed from: a */
    private List<CampaignEx> m26728a(String str, CampaignUnit campaignUnit) {
        ArrayList arrayList = new ArrayList();
        if (campaignUnit != null) {
            try {
                if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    for (int i2 = 0; i2 < ads.size(); i2++) {
                        CampaignEx campaignEx = ads.get(i2);
                        if (campaignEx != null && campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getBannerUrl()) || !TextUtils.isEmpty(campaignEx.getBannerHtml()) || !TextUtils.isEmpty(campaignEx.getImageUrl()))) {
                            if (C7717af.m26274b(campaignEx)) {
                                campaignEx.setRtinsType(C7717af.m26282c(this.f21502b, campaignEx.getPackageName()) ? 1 : 2);
                            }
                            if (campaignEx.getWtick() != 1 && C7717af.m26282c(this.f21502b, campaignEx.getPackageName())) {
                                if (C7717af.m26274b(campaignEx)) {
                                    arrayList.add(campaignEx);
                                } else {
                                    C7717af.m26260a(str, campaignEx, C7604a.f20499w);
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

    /* renamed from: a */
    private void m26731a(String str, List<CampaignEx> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (CampaignEx campaignEx : list) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                this.f21510j.add(campaignEx.getImageUrl());
                C7617b.m25692a(this.f21502b).m25705a(campaignEx.getImageUrl(), new a(this, str, campaignEx));
            }
        }
    }

    /* compiled from: BannerLoader.java */
    /* renamed from: com.mbridge.msdk.mbbanner.common.c.b$a */
    private static class a implements InterfaceC7618c {

        /* renamed from: a */
        private C7805b f21521a;

        /* renamed from: b */
        private String f21522b;

        /* renamed from: c */
        private CampaignEx f21523c;

        public a(C7805b c7805b, String str, CampaignEx campaignEx) {
            this.f21521a = c7805b;
            this.f21522b = str;
            this.f21523c = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26195b(C7805b.f21501a, "DownloadImageListener campaign image success");
            }
            C7805b c7805b = this.f21521a;
            if (c7805b != null) {
                c7805b.m26739a(this.f21522b, 1, str, true, this.f21523c);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onFailedLoad(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26195b(C7805b.f21501a, "DownloadImageListener campaign image fail");
            }
            C7805b c7805b = this.f21521a;
            if (c7805b != null) {
                c7805b.m26739a(this.f21522b, 1, str2, false, this.f21523c);
            }
        }
    }

    /* renamed from: a */
    private String m26727a(String str, String str2, CampaignEx campaignEx) {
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
                        String m25687b = C7614e.m25687b(EnumC7612c.MBRIDGE_700_HTML);
                        String md5 = SameMD5.getMD5(C7723al.m26321b(str2));
                        if (TextUtils.isEmpty(md5)) {
                            md5 = String.valueOf(System.currentTimeMillis());
                        }
                        file2 = new File(m25687b, md5.concat(".html"));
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
                m26739a(str, 2, str2, false, campaignEx);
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
                m26739a(str, 2, str2, false, campaignEx);
            } else {
                m26739a(str, 2, str2, true, campaignEx);
            }
        }
        return str3;
    }

    /* renamed from: b */
    private int m26734b(String str) {
        try {
            int m26691b = this.f21504d.m26691b();
            if (m26691b > this.f21504d.m26692c()) {
                return 0;
            }
            return m26691b;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m26729a(C7805b c7805b, final String str, final CampaignUnit campaignUnit) {
        CampaignEx campaignEx = null;
        if (campaignUnit == null) {
            c7805b.f21505e.m26797a(c7805b.f21506f, new C7592e(3, "campaignUnit is NULL!"), str, null);
            c7805b.f21507g.mo26701a(str);
            return;
        }
        List<CampaignEx> m26728a = c7805b.m26728a(str, campaignUnit);
        new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.b.3
            @Override // java.lang.Runnable
            public final void run() {
                C7549k.m25353a(C7546h.m25341a(C7805b.this.f21502b)).m25358b();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 == null || campaignUnit2.getAds() == null || campaignUnit.getAds().size() <= 0) {
                    return;
                }
                BannerUtils.uisList(C7805b.this.f21502b, campaignUnit.getAds());
            }
        }).start();
        if (m26728a == null || m26728a.size() == 0) {
            C7592e c7592e = new C7592e(11, "Need show campaign list is NULL!");
            C7810a c7810a = c7805b.f21505e;
            InterfaceC7793b interfaceC7793b = c7805b.f21506f;
            if (campaignUnit.getAds() != null && campaignUnit.getAds().size() != 0) {
                campaignEx = campaignUnit.getAds().get(0);
            }
            c7810a.m26797a(interfaceC7793b, c7592e, str, campaignEx);
            c7805b.f21507g.mo26701a(str);
            try {
                C7810a c7810a2 = c7805b.f21505e;
                C7701q.m26138a(C7535b.m25216d().m25238g(), c7592e, str, c7810a2 != null ? c7810a2.m26801a() : false, campaignUnit);
                return;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        final CampaignEx campaignEx2 = m26728a.get(0);
        c7805b.f21509i.schedule(new TimerTask() { // from class: com.mbridge.msdk.mbbanner.common.c.b.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                if (C7805b.this.f21508h) {
                    return;
                }
                C7805b.this.f21508h = true;
                C7805b.this.m26739a(str, -1, "", false, campaignEx2);
            }
        }, 60000);
        c7805b.f21504d.m26690a(campaignUnit.getSessionId());
        int i2 = c7805b.f21503c;
        if (m26728a != null) {
            try {
                if (m26728a.size() > 0) {
                    i2 += m26728a.size();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (i2 > c7805b.f21504d.m26692c()) {
            i2 = 0;
        }
        if (C7722ak.m26318b(str)) {
            c7805b.f21504d.m26689a(i2);
        }
        String trim = campaignEx2.getBannerUrl().trim();
        if (TextUtils.isEmpty(trim)) {
            String trim2 = campaignEx2.getBannerHtml().trim();
            if (!TextUtils.isEmpty(trim2)) {
                String m26727a = c7805b.m26727a(str, trim2, campaignEx2);
                if (m26728a != null && m26728a.size() > 0) {
                    for (int i3 = 0; i3 < m26728a.size(); i3++) {
                        m26728a.get(i3).setBannerHtml(m26727a);
                        m26728a.get(i3).setHasMBTplMark(trim2.contains("<MBTPLMARK>"));
                    }
                }
            } else {
                c7805b.f21512l = true;
                c7805b.f21511k = true;
            }
        } else {
            if (!TextUtils.isEmpty(trim)) {
                C8528g.m28933a().m28937a(trim, new C7796e(c7805b, str, campaignEx2));
            }
            if (m26728a != null && m26728a.size() > 0) {
                for (int i4 = 0; i4 < m26728a.size(); i4++) {
                    m26728a.get(i4).setBannerUrl(campaignEx2.getBannerUrl());
                    m26728a.get(i4).setHasMBTplMark(true);
                }
            }
        }
        c7805b.m26731a(str, m26728a);
    }
}
