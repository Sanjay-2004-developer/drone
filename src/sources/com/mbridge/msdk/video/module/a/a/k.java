package com.mbridge.msdk.video.module.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.w;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StatisticsOnNotifyListener.java */
/* loaded from: classes4.dex */
public class k extends f {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f16435a;

    /* renamed from: b, reason: collision with root package name */
    protected CampaignEx f16436b;

    /* renamed from: c, reason: collision with root package name */
    protected List<CampaignEx> f16437c;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f16438d;

    /* renamed from: e, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.download.a f16439e;

    /* renamed from: f, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.b.c f16440f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16441g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16442h;

    /* renamed from: i, reason: collision with root package name */
    protected com.mbridge.msdk.video.module.a.a f16443i;

    /* renamed from: j, reason: collision with root package name */
    protected int f16444j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f16445k = false;

    /* renamed from: l, reason: collision with root package name */
    private boolean f16446l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f16447m = false;

    public final void a(CampaignEx campaignEx) {
        this.f16436b = campaignEx;
    }

    public final void a(List<CampaignEx> list) {
        this.f16437c = list;
    }

    public k(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.b.c cVar, String str, String str2, com.mbridge.msdk.video.module.a.a aVar2, int i2, boolean z) {
        this.f16438d = false;
        this.f16443i = new f();
        this.f16444j = 1;
        if (!z && campaignEx != null && ak.b(str2) && aVar != null && aVar2 != null) {
            this.f16436b = campaignEx;
            this.f16442h = str;
            this.f16441g = str2;
            this.f16439e = aVar;
            this.f16440f = cVar;
            this.f16443i = aVar2;
            this.f16435a = true;
            this.f16444j = i2;
            this.f16438d = false;
            return;
        }
        if (!z || campaignEx == null || !ak.b(str2) || aVar2 == null) {
            return;
        }
        this.f16436b = campaignEx;
        this.f16442h = str;
        this.f16441g = str2;
        this.f16439e = aVar;
        this.f16440f = cVar;
        this.f16443i = aVar2;
        this.f16435a = true;
        this.f16444j = i2;
        this.f16438d = true;
    }

    @Override // com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public void a(int i2, Object obj) {
        super.a(i2, obj);
        this.f16443i.a(i2, obj);
    }

    public final void a(int i2) {
        if (this.f16436b != null) {
            if (i2 == 1 || i2 == 2) {
                com.mbridge.msdk.video.module.b.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b, i2, this.f16444j);
            }
        }
    }

    public final void a() {
        if (!this.f16435a || this.f16436b == null) {
            return;
        }
        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("2000061", this.f16436b.getId(), this.f16436b.getRequestId(), this.f16436b.getRequestIdNotice(), this.f16441g, w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
        nVar.b(this.f16436b.isMraid() ? com.mbridge.msdk.foundation.entity.n.f13601a : com.mbridge.msdk.foundation.entity.n.f13602b);
        com.mbridge.msdk.foundation.same.report.n.b(nVar, com.mbridge.msdk.foundation.controller.b.d().g(), this.f16441g);
    }

    public final void a(int i2, String str) {
        if (this.f16436b != null) {
            com.mbridge.msdk.foundation.same.report.n.c(new com.mbridge.msdk.foundation.entity.n("2000062", this.f16436b.getId(), this.f16436b.getRequestId(), this.f16436b.getRequestIdNotice(), this.f16441g, w.r(com.mbridge.msdk.foundation.controller.b.d().g()), i2, str), com.mbridge.msdk.foundation.controller.b.d().g(), this.f16441g);
        }
    }

    public final void b(int i2) {
        CampaignEx campaignEx = this.f16436b;
        if (campaignEx != null) {
            String noticeUrl = campaignEx.getNoticeUrl();
            if (TextUtils.isEmpty(noticeUrl)) {
                return;
            }
            if (i2 == 1 || i2 == 2) {
                if (!noticeUrl.contains("endscreen_type")) {
                    StringBuilder sb = new StringBuilder(noticeUrl);
                    if (noticeUrl.contains("?")) {
                        sb.append("&endscreen_type=");
                        sb.append(i2);
                    } else {
                        sb.append("?endscreen_type=");
                        sb.append(i2);
                    }
                    noticeUrl = sb.toString();
                } else if (i2 == 2) {
                    if (noticeUrl.contains("endscreen_type=1")) {
                        noticeUrl = noticeUrl.replace("endscreen_type=1", "endscreen_type=2");
                    }
                } else if (noticeUrl.contains("endscreen_type=2")) {
                    noticeUrl = noticeUrl.replace("endscreen_type=2", "endscreen_type=1");
                }
                this.f16436b.setNoticeUrl(noticeUrl);
            }
        }
    }

    public final void b() {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!k.this.f16435a || k.this.f16436b == null || !ak.b(k.this.f16441g) || com.mbridge.msdk.foundation.controller.b.d().g() == null) {
                        return;
                    }
                    com.mbridge.msdk.foundation.db.j a2 = com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                    com.mbridge.msdk.foundation.entity.f fVar = new com.mbridge.msdk.foundation.entity.f();
                    fVar.a(System.currentTimeMillis());
                    fVar.b(k.this.f16441g);
                    fVar.a(k.this.f16436b.getId());
                    a2.a(fVar);
                } catch (Throwable th) {
                    aa.b("NotifyListener", th.getMessage(), th);
                }
            }
        };
        com.mbridge.msdk.foundation.controller.c.a();
        com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
    }

    public final void c() {
        try {
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (k.this.f16435a && k.this.f16436b != null && ak.b(k.this.f16441g)) {
                            com.mbridge.msdk.videocommon.a.a.a().a(k.this.f16436b, k.this.f16441g);
                        }
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                        }
                    }
                    try {
                        com.mbridge.msdk.videocommon.a.a.a().c(k.this.f16442h, k.this.f16436b.getAdType());
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    } catch (Throwable th) {
                        aa.a("NotifyListener", th.getMessage());
                    }
                }
            };
            com.mbridge.msdk.foundation.controller.c.a();
            com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
        } catch (Throwable th) {
            aa.b("NotifyListener", th.getMessage(), th);
        }
    }

    protected final void d() {
        com.mbridge.msdk.videocommon.download.a aVar = this.f16439e;
        if (aVar != null) {
            aVar.f(true);
        }
    }

    protected final void e() {
        String str;
        try {
            CampaignEx campaignEx = this.f16436b;
            if (campaignEx != null && campaignEx.isDynamicView() && this.f16438d && !this.f16436b.isCampaignIsFiltered()) {
                this.f16446l = true;
                return;
            }
            if (!this.f16435a || TextUtils.isEmpty(this.f16436b.getOnlyImpressionURL()) || com.mbridge.msdk.foundation.same.a.d.f13646a == null || com.mbridge.msdk.foundation.same.a.d.f13646a.containsKey(this.f16436b.getOnlyImpressionURL()) || this.f16446l) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.d.f13646a.put(this.f16436b.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
            String onlyImpressionURL = this.f16436b.getOnlyImpressionURL();
            if (this.f16436b.getSpareOfferFlag() == 1) {
                str = onlyImpressionURL + "&to=1&cbt=" + this.f16436b.getCbt() + "&tmorl=" + this.f16444j;
            } else {
                str = onlyImpressionURL + "&to=0&cbt=" + this.f16436b.getCbt() + "&tmorl=" + this.f16444j;
            }
            String str2 = str;
            if (!this.f16438d || this.f16436b.isCampaignIsFiltered()) {
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b, this.f16441g, str2, false, true, com.mbridge.msdk.click.a.a.f12396h);
                c();
            }
            this.f16446l = true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected final void f() {
        try {
            if (!this.f16435a || this.f16445k || TextUtils.isEmpty(this.f16436b.getImpressionURL())) {
                return;
            }
            this.f16445k = true;
            if (this.f16436b.isBidCampaign() && this.f16436b != null) {
                try {
                    HashMap hashMap = new HashMap();
                    List<com.mbridge.msdk.foundation.entity.c> b2 = com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).b(this.f16436b.getCampaignUnitId(), this.f16436b.getRequestId());
                    if (b2 != null && b2.size() > 0 && b2.get(0) != null) {
                        if (b2.get(0).d() == 1) {
                            hashMap.put("encrypt_p=", "encrypt_p=" + b2.get(0).b());
                            hashMap.put("irlfa=", "irlfa=1");
                            for (Map.Entry entry : hashMap.entrySet()) {
                                String str = (String) entry.getKey();
                                String str2 = (String) entry.getValue();
                                CampaignEx campaignEx = this.f16436b;
                                campaignEx.setImpressionURL(campaignEx.getImpressionURL().replaceAll(str, str2));
                                CampaignEx campaignEx2 = this.f16436b;
                                campaignEx2.setOnlyImpressionURL(campaignEx2.getOnlyImpressionURL().replaceAll(str, str2));
                            }
                        }
                        aa.a("BidReplaceCampignDao", "removeReplace count " + com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(this.f16436b.getRequestId()));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            String impressionURL = this.f16436b.getImpressionURL();
            com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b, this.f16441g, this.f16436b.getSpareOfferFlag() == 1 ? impressionURL + "&to=1&cbt=" + this.f16436b.getCbt() + "&tmorl=" + this.f16444j : impressionURL + "&to=0&cbt=" + this.f16436b.getCbt() + "&tmorl=" + this.f16444j, false, true, com.mbridge.msdk.click.a.a.f12395g);
            com.mbridge.msdk.video.module.b.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b);
            new Thread(new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.mbridge.msdk.foundation.db.k.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).b(k.this.f16436b.getId());
                    } catch (Throwable th) {
                        aa.b("NotifyListener", th.getMessage(), th);
                    }
                }
            }).start();
            if (!this.f16435a || com.mbridge.msdk.foundation.same.a.d.f13649d == null || TextUtils.isEmpty(this.f16436b.getId())) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.d.a(this.f16441g, this.f16436b, "reward");
        } catch (Throwable th) {
            aa.b("NotifyListener", th.getMessage(), th);
        }
    }

    protected final void g() {
        CampaignEx campaignEx;
        List<String> pv_urls;
        try {
            if (!this.f16435a || this.f16447m || (campaignEx = this.f16436b) == null) {
                return;
            }
            this.f16447m = true;
            if ((campaignEx.isDynamicView() && this.f16438d && !this.f16436b.isCampaignIsFiltered()) || (pv_urls = this.f16436b.getPv_urls()) == null || pv_urls.size() <= 0) {
                return;
            }
            Iterator<String> it = pv_urls.iterator();
            while (it.hasNext()) {
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b, this.f16441g, it.next(), false, true);
            }
        } catch (Throwable th) {
            aa.d("NotifyListener", th.getMessage());
        }
    }

    protected final void h() {
        CampaignEx campaignEx = this.f16436b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getCampaignUnitId()) || this.f16436b.getNativeVideoTracking() == null || this.f16436b.getNativeVideoTracking().o() == null) {
            return;
        }
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        CampaignEx campaignEx2 = this.f16436b;
        com.mbridge.msdk.click.a.a(g2, campaignEx2, campaignEx2.getCampaignUnitId(), this.f16436b.getNativeVideoTracking().o(), false, false);
    }

    protected final void a(String str) {
        com.mbridge.msdk.foundation.entity.n nVar;
        try {
            if (this.f16435a) {
                q a2 = q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                if (!TextUtils.isEmpty(this.f16436b.getNoticeUrl())) {
                    int r2 = w.r(com.mbridge.msdk.foundation.controller.b.d().g());
                    nVar = new com.mbridge.msdk.foundation.entity.n("2000021", r2, this.f16436b.getNoticeUrl(), str, w.a(com.mbridge.msdk.foundation.controller.b.d().g(), r2));
                } else if (TextUtils.isEmpty(this.f16436b.getClickURL())) {
                    nVar = null;
                } else {
                    int r3 = w.r(com.mbridge.msdk.foundation.controller.b.d().g());
                    nVar = new com.mbridge.msdk.foundation.entity.n("2000021", r3, this.f16436b.getClickURL(), str, w.a(com.mbridge.msdk.foundation.controller.b.d().g(), r3));
                }
                if (nVar != null) {
                    nVar.r(this.f16436b.getId());
                    nVar.e(this.f16436b.getVideoUrlEncode());
                    nVar.t(str);
                    nVar.n(this.f16436b.getRequestId());
                    nVar.p(this.f16436b.getRequestIdNotice());
                    nVar.q(this.f16441g);
                    a2.a(nVar);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected final void b(String str) {
        List<CampaignEx> list;
        if (this.f16436b == null || (list = this.f16437c) == null || list.size() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("camp_position")) {
                this.f16436b = this.f16437c.get(jSONObject.getInt("camp_position"));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
