package com.mbridge.msdk.interstitial.p357a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7594g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.interstitial.p358b.C7764a;
import com.mbridge.msdk.interstitial.p359c.C7765a;
import com.mbridge.msdk.interstitial.p360d.AbstractC7767b;
import com.mbridge.msdk.interstitial.p360d.C7766a;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.p312c.p314b.C7349a;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: IntersAdapter.java */
/* renamed from: com.mbridge.msdk.interstitial.a.a */
/* loaded from: classes3.dex */
public final class C7763a {

    /* renamed from: a */
    private Context f21318a;

    /* renamed from: b */
    private String f21319b;

    /* renamed from: c */
    private String f21320c;

    /* renamed from: d */
    private int f21321d;

    /* renamed from: e */
    private boolean f21322e;

    /* renamed from: f */
    private int f21323f;

    /* renamed from: g */
    private String f21324g;

    /* renamed from: h */
    private C7765a.a f21325h;

    /* renamed from: i */
    private C7356h f21326i;

    /* renamed from: j */
    private Handler f21327j;

    public C7763a(Context context, String str, String str2, String str3, boolean z) {
        this.f21318a = context;
        this.f21319b = str;
        this.f21320c = str2;
        this.f21324g = str3;
        this.f21322e = z;
        C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), str);
        this.f21326i = m24399e;
        if (m24399e == null) {
            this.f21326i = C7356h.m24422f(this.f21319b);
        }
        this.f21327j = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.interstitial.a.a.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    int i2 = message.what;
                    if (i2 != 3) {
                        if (i2 == 4 && C7763a.this.f21325h != null && message.obj != null && (message.obj instanceof String)) {
                            C7763a.this.f21325h.m26581b(C7763a.this.f21322e, (String) message.obj);
                        }
                    } else if (C7763a.this.f21325h != null && message.obj != null && (message.obj instanceof String)) {
                        C7763a.this.f21325h.m26580a(C7763a.this.f21322e, (String) message.obj);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        };
    }

    /* renamed from: a */
    public final CampaignEx m26542a() {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (TextUtils.isEmpty(this.f21319b)) {
            return null;
        }
        m26536e();
        List<CampaignEx> m26537f = m26537f();
        if (m26537f != null && m26537f.size() > 0) {
            for (int i2 = 0; i2 < m26537f.size(); i2++) {
                CampaignEx campaignEx = m26537f.get(i2);
                if (campaignEx != null && (!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || !TextUtils.isEmpty(campaignEx.getMraid()))) {
                    return campaignEx;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: b */
    public final void m26544b() {
        if (this.f21318a == null) {
            m26530b("context is null");
            return;
        }
        if (TextUtils.isEmpty(this.f21319b)) {
            m26530b("unitid is null");
            return;
        }
        C7356h c7356h = this.f21326i;
        if (c7356h == null) {
            m26530b("unitSetting is null please call load");
            return;
        }
        if (c7356h.m24443p() <= 0) {
            m26530b("controller don't request ad");
            return;
        }
        m26536e();
        List<CampaignEx> m26537f = m26537f();
        if (m26537f != null && m26537f.size() > 0) {
            CampaignEx campaignEx = m26537f.get(0);
            m26526a(campaignEx != null ? campaignEx.getRequestId() : "");
            return;
        }
        try {
            if (this.f21318a == null) {
                m26530b("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f21319b)) {
                m26530b("unitid is null");
                return;
            }
            if (this.f21326i == null) {
                m26530b("unitSetting is null please call load");
                return;
            }
            String m25239h = C7535b.m25216d().m25239h();
            String md5 = SameMD5.getMD5(C7535b.m25216d().m25239h() + C7535b.m25216d().m25241j());
            int i2 = this.f21322e ? 3 : 2;
            this.f21323f = 1;
            if (this.f21326i.m24444q() > 0) {
                this.f21323f = this.f21326i.m24444q();
            }
            int m24443p = this.f21326i.m24443p() > 0 ? this.f21326i.m24443p() : 1;
            String m25658a = C7608d.m25658a(this.f21319b, "interstitial");
            this.f21321d = m26539h();
            String m26541j = m26541j();
            if (TextUtils.isEmpty(this.f21324g)) {
                this.f21324g = "0";
            }
            C7663d c7663d = new C7663d();
            C7656b.m25819a(c7663d, "app_id", m25239h);
            C7656b.m25819a(c7663d, MBridgeConstans.PROPERTIES_UNIT_ID, this.f21319b);
            if (!TextUtils.isEmpty(this.f21320c)) {
                C7656b.m25819a(c7663d, MBridgeConstans.PLACEMENT_ID, this.f21320c);
            }
            C7656b.m25819a(c7663d, "sign", md5);
            C7656b.m25819a(c7663d, "category", this.f21324g);
            C7656b.m25819a(c7663d, "req_type", i2 + "");
            C7656b.m25819a(c7663d, "ad_num", m24443p + "");
            C7656b.m25819a(c7663d, "tnum", this.f21323f + "");
            C7656b.m25819a(c7663d, "only_impression", "1");
            C7656b.m25819a(c7663d, "ping_mode", "1");
            C7656b.m25819a(c7663d, C7663d.f20789b, m25658a);
            C7656b.m25819a(c7663d, C7663d.f20790c, m26533d());
            C7656b.m25819a(c7663d, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
            C7656b.m25819a(c7663d, C7663d.f20788a, m26541j);
            C7656b.m25819a(c7663d, "ad_type", "279");
            C7656b.m25819a(c7663d, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f21321d + "");
            String m26297h = C7717af.m26297h(this.f21319b);
            if (!TextUtils.isEmpty(m26297h)) {
                c7663d.m25843a("j", m26297h);
            }
            C7766a c7766a = new C7766a(this.f21318a);
            AbstractC7767b abstractC7767b = new AbstractC7767b() { // from class: com.mbridge.msdk.interstitial.a.a.2
                @Override // com.mbridge.msdk.interstitial.p360d.AbstractC7767b
                /* renamed from: a */
                public final void mo26547a(CampaignUnit campaignUnit) {
                    try {
                        C7763a.m26524a(C7763a.this, campaignUnit);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        C7763a.this.m26530b("can't show because unknow error");
                        C7763a.this.m26540i();
                    }
                }

                @Override // com.mbridge.msdk.interstitial.p360d.AbstractC7767b
                /* renamed from: a */
                public final void mo26546a(int i3, String str) {
                    C7712aa.m26198d("IntersAdapter", str);
                    C7763a.this.m26530b(str);
                    C7763a.this.m26540i();
                }
            };
            abstractC7767b.setUnitId(this.f21319b);
            abstractC7767b.setPlacementId(this.f21320c);
            abstractC7767b.setAdType(279);
            c7766a.choiceV3OrV5BySetting(1, c7663d, abstractC7767b, "");
        } catch (Exception e2) {
            e2.printStackTrace();
            m26530b("can't show because unknow error");
            m26540i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26526a(String str) {
        if (this.f21327j != null) {
            Message obtain = Message.obtain();
            obtain.obj = str;
            obtain.what = 3;
            this.f21327j.sendMessage(obtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26530b(String str) {
        try {
            if (this.f21327j != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 4;
                this.f21327j.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    private String m26533d() {
        String str;
        str = "";
        try {
            JSONArray m26255a = C7717af.m26255a(this.f21318a, this.f21319b);
            str = m26255a.length() > 0 ? C7717af.m26253a(m26255a) : "";
            C7712aa.m26195b("IntersAdapter", "get excludes:" + str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }

    /* renamed from: e */
    private void m26536e() {
        try {
            if (C7764a.m26548a() != null) {
                C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                if (m24393b == null) {
                    m24393b = C7354f.m24384a().m24392b();
                }
                C7764a.m26548a().m26550a(m24393b.m24263W() * 1000, this.f21319b);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f */
    private List<CampaignEx> m26537f() {
        try {
            if (C7764a.m26548a() != null) {
                return C7764a.m26548a().m26549a(this.f21319b, 1);
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public final void m26543a(C7765a.a aVar) {
        this.f21325h = aVar;
    }

    /* renamed from: a */
    private List<CampaignEx> m26523a(List<CampaignEx> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int m24444q = this.f21326i.m24444q();
                    for (int i2 = 0; i2 < list.size() && i2 < this.f21323f && arrayList.size() < m24444q; i2++) {
                        CampaignEx campaignEx = list.get(i2);
                        if ((campaignEx == null || campaignEx.getOfferType() != 1 || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && campaignEx != null && ((!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || campaignEx.isMraid()) && campaignEx.getOfferType() != 99)) {
                            if (C7717af.m26274b(campaignEx)) {
                                campaignEx.setRtinsType(C7717af.m26282c(this.f21318a, campaignEx.getPackageName()) ? 1 : 2);
                            }
                            if (campaignEx.getWtick() != 1 && C7717af.m26282c(this.f21318a, campaignEx.getPackageName())) {
                                if (C7717af.m26274b(campaignEx)) {
                                    arrayList.add(campaignEx);
                                } else {
                                    C7717af.m26260a(this.f21319b, campaignEx, C7604a.f20499w);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public List<CampaignEx> m26527b(List<CampaignEx> list) {
        File file;
        File file2;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = new ArrayList(list.size());
        for (CampaignEx campaignEx : list) {
            if (campaignEx.isMraid() && !TextUtils.isEmpty(campaignEx.getMraid())) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        String m25687b = C7614e.m25687b(EnumC7612c.MBRIDGE_700_HTML);
                        String md5 = SameMD5.getMD5(C7723al.m26321b(campaignEx.getMraid()));
                        if (TextUtils.isEmpty(md5)) {
                            md5 = String.valueOf(System.currentTimeMillis());
                        }
                        file2 = new File(m25687b, md5.concat(".html"));
                        fileOutputStream = new FileOutputStream(file2);
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    String m24215b = C7349a.m24210a().m24215b();
                    if (!TextUtils.isEmpty(m24215b)) {
                        sb.append("<script>");
                        sb.append(m24215b);
                        sb.append("</script>");
                    }
                    sb.append(campaignEx.getMraid());
                    fileOutputStream.write(sb.toString().getBytes());
                    fileOutputStream.flush();
                    campaignEx.setMraid(file2.getAbsolutePath());
                    C7698n.m26101a(campaignEx, "", this.f21319b, CampaignEx.CLICKMODE_ON);
                    try {
                        fileOutputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileOutputStream2 = fileOutputStream;
                    e.printStackTrace();
                    campaignEx.setMraid("");
                    C7698n.m26101a(campaignEx, e.getMessage(), this.f21319b, CampaignEx.CLICKMODE_ON);
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    file = new File(campaignEx.getMraid());
                    if (file.exists()) {
                    }
                    m26530b("mraid resource write fail");
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
                file = new File(campaignEx.getMraid());
                if (file.exists() || !file.isFile() || !file.canRead()) {
                    m26530b("mraid resource write fail");
                }
            }
            arrayList.add(campaignEx);
        }
        return arrayList;
    }

    /* renamed from: g */
    private int m26538g() {
        try {
            Map<String, Integer> map = C7765a.f21338d;
            int intValue = (TextUtils.isEmpty(this.f21319b) || map == null || !map.containsKey(this.f21319b)) ? 1 : map.get(this.f21319b).intValue();
            if (intValue <= 0) {
                return 1;
            }
            return intValue;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    /* renamed from: h */
    private int m26539h() {
        int i2 = 0;
        try {
            int m26554a = !TextUtils.isEmpty(this.f21319b) ? C7765a.m26554a(this.f21319b) : 0;
            if (m26554a <= m26538g()) {
                i2 = m26554a;
            }
            C7712aa.m26195b("IntersAdapter", "getCurrentOffset:" + i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m26540i() {
        try {
            if (TextUtils.isEmpty(this.f21319b)) {
                return;
            }
            C7765a.m26559a(this.f21319b, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: j */
    private String m26541j() {
        try {
            return !TextUtils.isEmpty(C7765a.f21336a) ? C7765a.f21336a : "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public final boolean m26545c() {
        return this.f21322e;
    }

    /* renamed from: a */
    static /* synthetic */ void m26524a(C7763a c7763a, CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
            c7763a.m26530b("no server ads available");
            return;
        }
        final ArrayList<CampaignEx> ads = campaignUnit.getAds();
        final List<CampaignEx> m26523a = c7763a.m26523a(ads);
        if (campaignUnit != null) {
            String sessionId = campaignUnit.getSessionId();
            if (!TextUtils.isEmpty(sessionId)) {
                C7712aa.m26195b("IntersAdapter", "onload sessionId:" + sessionId);
                C7765a.f21336a = sessionId;
            }
        }
        try {
            c7763a.f21321d += c7763a.f21323f;
            if (c7763a.f21321d > c7763a.m26538g()) {
                c7763a.f21321d = 0;
            }
            if (!TextUtils.isEmpty(c7763a.f21319b)) {
                C7765a.m26559a(c7763a.f21319b, c7763a.f21321d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        new Thread(new Runnable() { // from class: com.mbridge.msdk.interstitial.a.a.3
            @Override // java.lang.Runnable
            public final void run() {
                List list = m26523a;
                if (list == null || list.size() <= 0) {
                    C7763a.this.m26530b("no ads available");
                } else {
                    String str = C7763a.this.f21319b;
                    List m26527b = C7763a.this.m26527b((List<CampaignEx>) m26523a);
                    if (C7764a.m26548a() != null) {
                        C7764a m26548a = C7764a.m26548a();
                        try {
                            if (!TextUtils.isEmpty(str) && m26527b != null && m26527b.size() > 0) {
                                Iterator it = m26527b.iterator();
                                while (it.hasNext()) {
                                    m26548a.m26553b((CampaignEx) it.next(), str);
                                }
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    CampaignEx campaignEx = (CampaignEx) m26523a.get(0);
                    C7763a.this.m26526a(campaignEx != null ? campaignEx.getRequestId() : "");
                }
                C7549k.m25353a(C7546h.m25341a(C7763a.this.f21318a)).m25358b();
                List list2 = ads;
                if (list2 == null || list2.size() <= 0) {
                    return;
                }
                C7763a.m26529b(C7763a.this, ads);
            }
        }).start();
    }

    /* renamed from: b */
    static /* synthetic */ void m26529b(C7763a c7763a, List list) {
        if (c7763a.f21318a == null || list == null || list.size() == 0) {
            return;
        }
        C7549k m25353a = C7549k.m25353a(C7546h.m25341a(c7763a.f21318a));
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i2);
            if (campaignEx != null && m25353a != null && !m25353a.m25356a(campaignEx.getId())) {
                C7594g c7594g = new C7594g();
                c7594g.m25485a(campaignEx.getId());
                c7594g.m25483a(campaignEx.getFca());
                c7594g.m25487b(campaignEx.getFcb());
                c7594g.m25491d(0);
                c7594g.m25489c(0);
                c7594g.m25484a(System.currentTimeMillis());
                m25353a.m25355a(c7594g);
            }
        }
    }
}
