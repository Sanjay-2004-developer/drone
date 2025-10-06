package com.mbridge.msdk.interstitial.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.g;
import com.mbridge.msdk.foundation.same.a.d;
import com.mbridge.msdk.foundation.same.b.c;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.interstitial.c.a;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: IntersAdapter.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f14391a;

    /* renamed from: b, reason: collision with root package name */
    private String f14392b;

    /* renamed from: c, reason: collision with root package name */
    private String f14393c;

    /* renamed from: d, reason: collision with root package name */
    private int f14394d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14395e;

    /* renamed from: f, reason: collision with root package name */
    private int f14396f;

    /* renamed from: g, reason: collision with root package name */
    private String f14397g;

    /* renamed from: h, reason: collision with root package name */
    private a.C0272a f14398h;

    /* renamed from: i, reason: collision with root package name */
    private h f14399i;

    /* renamed from: j, reason: collision with root package name */
    private Handler f14400j;

    public a(Context context, String str, String str2, String str3, boolean z) {
        this.f14391a = context;
        this.f14392b = str;
        this.f14393c = str2;
        this.f14397g = str3;
        this.f14395e = z;
        h e2 = f.a().e(b.d().h(), str);
        this.f14399i = e2;
        if (e2 == null) {
            this.f14399i = h.f(this.f14392b);
        }
        this.f14400j = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.interstitial.a.a.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    int i2 = message.what;
                    if (i2 != 3) {
                        if (i2 == 4 && a.this.f14398h != null && message.obj != null && (message.obj instanceof String)) {
                            a.this.f14398h.b(a.this.f14395e, (String) message.obj);
                        }
                    } else if (a.this.f14398h != null && message.obj != null && (message.obj instanceof String)) {
                        a.this.f14398h.a(a.this.f14395e, (String) message.obj);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        };
    }

    public final CampaignEx a() {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (TextUtils.isEmpty(this.f14392b)) {
            return null;
        }
        e();
        List<CampaignEx> f2 = f();
        if (f2 != null && f2.size() > 0) {
            for (int i2 = 0; i2 < f2.size(); i2++) {
                CampaignEx campaignEx = f2.get(i2);
                if (campaignEx != null && (!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || !TextUtils.isEmpty(campaignEx.getMraid()))) {
                    return campaignEx;
                }
            }
            return null;
        }
        return null;
    }

    public final void b() {
        if (this.f14391a == null) {
            b("context is null");
            return;
        }
        if (TextUtils.isEmpty(this.f14392b)) {
            b("unitid is null");
            return;
        }
        h hVar = this.f14399i;
        if (hVar == null) {
            b("unitSetting is null please call load");
            return;
        }
        if (hVar.p() <= 0) {
            b("controller don't request ad");
            return;
        }
        e();
        List<CampaignEx> f2 = f();
        if (f2 != null && f2.size() > 0) {
            CampaignEx campaignEx = f2.get(0);
            a(campaignEx != null ? campaignEx.getRequestId() : "");
            return;
        }
        try {
            if (this.f14391a == null) {
                b("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f14392b)) {
                b("unitid is null");
                return;
            }
            if (this.f14399i == null) {
                b("unitSetting is null please call load");
                return;
            }
            String h2 = b.d().h();
            String md5 = SameMD5.getMD5(b.d().h() + b.d().j());
            int i2 = this.f14395e ? 3 : 2;
            this.f14396f = 1;
            if (this.f14399i.q() > 0) {
                this.f14396f = this.f14399i.q();
            }
            int p2 = this.f14399i.p() > 0 ? this.f14399i.p() : 1;
            String a2 = d.a(this.f14392b, "interstitial");
            this.f14394d = h();
            String j2 = j();
            if (TextUtils.isEmpty(this.f14397g)) {
                this.f14397g = "0";
            }
            com.mbridge.msdk.foundation.same.net.h.d dVar = new com.mbridge.msdk.foundation.same.net.h.d();
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "app_id", h2);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PROPERTIES_UNIT_ID, this.f14392b);
            if (!TextUtils.isEmpty(this.f14393c)) {
                com.mbridge.msdk.foundation.same.net.g.b.a(dVar, MBridgeConstans.PLACEMENT_ID, this.f14393c);
            }
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "sign", md5);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "category", this.f14397g);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "req_type", i2 + "");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_num", p2 + "");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "tnum", this.f14396f + "");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "only_impression", "1");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ping_mode", "1");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13887b, a2);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13888c, d());
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, com.mbridge.msdk.foundation.same.net.h.d.f13886a, j2);
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, "ad_type", "279");
            com.mbridge.msdk.foundation.same.net.g.b.a(dVar, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f14394d + "");
            String h3 = af.h(this.f14392b);
            if (!TextUtils.isEmpty(h3)) {
                dVar.a("j", h3);
            }
            com.mbridge.msdk.interstitial.d.a aVar = new com.mbridge.msdk.interstitial.d.a(this.f14391a);
            com.mbridge.msdk.interstitial.d.b bVar = new com.mbridge.msdk.interstitial.d.b() { // from class: com.mbridge.msdk.interstitial.a.a.2
                @Override // com.mbridge.msdk.interstitial.d.b
                public final void a(CampaignUnit campaignUnit) {
                    try {
                        a.a(a.this, campaignUnit);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        a.this.b("can't show because unknow error");
                        a.this.i();
                    }
                }

                @Override // com.mbridge.msdk.interstitial.d.b
                public final void a(int i3, String str) {
                    aa.d("IntersAdapter", str);
                    a.this.b(str);
                    a.this.i();
                }
            };
            bVar.setUnitId(this.f14392b);
            bVar.setPlacementId(this.f14393c);
            bVar.setAdType(279);
            aVar.choiceV3OrV5BySetting(1, dVar, bVar, "");
        } catch (Exception e2) {
            e2.printStackTrace();
            b("can't show because unknow error");
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f14400j != null) {
            Message obtain = Message.obtain();
            obtain.obj = str;
            obtain.what = 3;
            this.f14400j.sendMessage(obtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            if (this.f14400j != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 4;
                this.f14400j.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String d() {
        String str;
        str = "";
        try {
            JSONArray a2 = af.a(this.f14391a, this.f14392b);
            str = a2.length() > 0 ? af.a(a2) : "";
            aa.b("IntersAdapter", "get excludes:" + str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }

    private void e() {
        try {
            if (com.mbridge.msdk.interstitial.b.a.a() != null) {
                e b2 = f.a().b(b.d().h());
                if (b2 == null) {
                    b2 = f.a().b();
                }
                com.mbridge.msdk.interstitial.b.a.a().a(b2.W() * 1000, this.f14392b);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private List<CampaignEx> f() {
        try {
            if (com.mbridge.msdk.interstitial.b.a.a() != null) {
                return com.mbridge.msdk.interstitial.b.a.a().a(this.f14392b, 1);
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void a(a.C0272a c0272a) {
        this.f14398h = c0272a;
    }

    private List<CampaignEx> a(List<CampaignEx> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int q2 = this.f14399i.q();
                    for (int i2 = 0; i2 < list.size() && i2 < this.f14396f && arrayList.size() < q2; i2++) {
                        CampaignEx campaignEx = list.get(i2);
                        if ((campaignEx == null || campaignEx.getOfferType() != 1 || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && campaignEx != null && ((!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || campaignEx.isMraid()) && campaignEx.getOfferType() != 99)) {
                            if (af.b(campaignEx)) {
                                campaignEx.setRtinsType(af.c(this.f14391a, campaignEx.getPackageName()) ? 1 : 2);
                            }
                            if (campaignEx.getWtick() != 1 && af.c(this.f14391a, campaignEx.getPackageName())) {
                                if (af.b(campaignEx)) {
                                    arrayList.add(campaignEx);
                                } else {
                                    af.a(this.f14392b, campaignEx, com.mbridge.msdk.foundation.same.a.w);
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
    public List<CampaignEx> b(List<CampaignEx> list) {
        File file;
        File file2;
        FileOutputStream fileOutputStream;
        ArrayList arrayList = new ArrayList(list.size());
        for (CampaignEx campaignEx : list) {
            if (campaignEx.isMraid() && !TextUtils.isEmpty(campaignEx.getMraid())) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        String b2 = com.mbridge.msdk.foundation.same.b.e.b(c.MBRIDGE_700_HTML);
                        String md5 = SameMD5.getMD5(al.b(campaignEx.getMraid()));
                        if (TextUtils.isEmpty(md5)) {
                            md5 = String.valueOf(System.currentTimeMillis());
                        }
                        file2 = new File(b2, md5.concat(".html"));
                        fileOutputStream = new FileOutputStream(file2);
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    String b3 = com.mbridge.msdk.c.b.a.a().b();
                    if (!TextUtils.isEmpty(b3)) {
                        sb.append("<script>");
                        sb.append(b3);
                        sb.append("</script>");
                    }
                    sb.append(campaignEx.getMraid());
                    fileOutputStream.write(sb.toString().getBytes());
                    fileOutputStream.flush();
                    campaignEx.setMraid(file2.getAbsolutePath());
                    n.a(campaignEx, "", this.f14392b, CampaignEx.CLICKMODE_ON);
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
                    n.a(campaignEx, e.getMessage(), this.f14392b, CampaignEx.CLICKMODE_ON);
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    file = new File(campaignEx.getMraid());
                    if (file.exists()) {
                    }
                    b("mraid resource write fail");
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
                    b("mraid resource write fail");
                }
            }
            arrayList.add(campaignEx);
        }
        return arrayList;
    }

    private int g() {
        try {
            Map<String, Integer> map = com.mbridge.msdk.interstitial.c.a.f14411d;
            int intValue = (TextUtils.isEmpty(this.f14392b) || map == null || !map.containsKey(this.f14392b)) ? 1 : map.get(this.f14392b).intValue();
            if (intValue <= 0) {
                return 1;
            }
            return intValue;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    private int h() {
        int i2 = 0;
        try {
            int a2 = !TextUtils.isEmpty(this.f14392b) ? com.mbridge.msdk.interstitial.c.a.a(this.f14392b) : 0;
            if (a2 <= g()) {
                i2 = a2;
            }
            aa.b("IntersAdapter", "getCurrentOffset:" + i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        try {
            if (TextUtils.isEmpty(this.f14392b)) {
                return;
            }
            com.mbridge.msdk.interstitial.c.a.a(this.f14392b, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String j() {
        try {
            return !TextUtils.isEmpty(com.mbridge.msdk.interstitial.c.a.f14409a) ? com.mbridge.msdk.interstitial.c.a.f14409a : "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public final boolean c() {
        return this.f14395e;
    }

    static /* synthetic */ void a(a aVar, CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
            aVar.b("no server ads available");
            return;
        }
        final ArrayList<CampaignEx> ads = campaignUnit.getAds();
        final List<CampaignEx> a2 = aVar.a(ads);
        if (campaignUnit != null) {
            String sessionId = campaignUnit.getSessionId();
            if (!TextUtils.isEmpty(sessionId)) {
                aa.b("IntersAdapter", "onload sessionId:" + sessionId);
                com.mbridge.msdk.interstitial.c.a.f14409a = sessionId;
            }
        }
        try {
            aVar.f14394d += aVar.f14396f;
            if (aVar.f14394d > aVar.g()) {
                aVar.f14394d = 0;
            }
            if (!TextUtils.isEmpty(aVar.f14392b)) {
                com.mbridge.msdk.interstitial.c.a.a(aVar.f14392b, aVar.f14394d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        new Thread(new Runnable() { // from class: com.mbridge.msdk.interstitial.a.a.3
            @Override // java.lang.Runnable
            public final void run() {
                List list = a2;
                if (list == null || list.size() <= 0) {
                    a.this.b("no ads available");
                } else {
                    String str = a.this.f14392b;
                    List b2 = a.this.b((List<CampaignEx>) a2);
                    if (com.mbridge.msdk.interstitial.b.a.a() != null) {
                        com.mbridge.msdk.interstitial.b.a a3 = com.mbridge.msdk.interstitial.b.a.a();
                        try {
                            if (!TextUtils.isEmpty(str) && b2 != null && b2.size() > 0) {
                                Iterator it = b2.iterator();
                                while (it.hasNext()) {
                                    a3.b((CampaignEx) it.next(), str);
                                }
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    CampaignEx campaignEx = (CampaignEx) a2.get(0);
                    a.this.a(campaignEx != null ? campaignEx.getRequestId() : "");
                }
                k.a(com.mbridge.msdk.foundation.db.h.a(a.this.f14391a)).b();
                List list2 = ads;
                if (list2 == null || list2.size() <= 0) {
                    return;
                }
                a.b(a.this, ads);
            }
        }).start();
    }

    static /* synthetic */ void b(a aVar, List list) {
        if (aVar.f14391a == null || list == null || list.size() == 0) {
            return;
        }
        k a2 = k.a(com.mbridge.msdk.foundation.db.h.a(aVar.f14391a));
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i2);
            if (campaignEx != null && a2 != null && !a2.a(campaignEx.getId())) {
                g gVar = new g();
                gVar.a(campaignEx.getId());
                gVar.a(campaignEx.getFca());
                gVar.b(campaignEx.getFcb());
                gVar.d(0);
                gVar.c(0);
                gVar.a(System.currentTimeMillis());
                a2.a(gVar);
            }
        }
    }
}
