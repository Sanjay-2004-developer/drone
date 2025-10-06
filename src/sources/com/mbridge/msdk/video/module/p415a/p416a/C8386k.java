package com.mbridge.msdk.video.module.p415a.p416a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.entity.C7590c;
import com.mbridge.msdk.foundation.entity.C7593f;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7540b;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7548j;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.module.p417b.C8392b;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p420a.C8512a;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StatisticsOnNotifyListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.k */
/* loaded from: classes4.dex */
public class C8386k extends C8381f {

    /* renamed from: a */
    protected boolean f23931a;

    /* renamed from: b */
    protected CampaignEx f23932b;

    /* renamed from: c */
    protected List<CampaignEx> f23933c;

    /* renamed from: d */
    protected boolean f23934d;

    /* renamed from: e */
    protected C8522a f23935e;

    /* renamed from: f */
    protected C8515c f23936f;

    /* renamed from: g */
    protected String f23937g;

    /* renamed from: h */
    protected String f23938h;

    /* renamed from: i */
    protected InterfaceC8375a f23939i;

    /* renamed from: j */
    protected int f23940j;

    /* renamed from: k */
    private boolean f23941k = false;

    /* renamed from: l */
    private boolean f23942l = false;

    /* renamed from: m */
    private boolean f23943m = false;

    /* renamed from: a */
    public final void m28466a(CampaignEx campaignEx) {
        this.f23932b = campaignEx;
    }

    /* renamed from: a */
    public final void m28468a(List<CampaignEx> list) {
        this.f23933c = list;
    }

    public C8386k(CampaignEx campaignEx, C8522a c8522a, C8515c c8515c, String str, String str2, InterfaceC8375a interfaceC8375a, int i2, boolean z) {
        this.f23934d = false;
        this.f23939i = new C8381f();
        this.f23940j = 1;
        if (!z && campaignEx != null && C7722ak.m26318b(str2) && c8522a != null && interfaceC8375a != null) {
            this.f23932b = campaignEx;
            this.f23938h = str;
            this.f23937g = str2;
            this.f23935e = c8522a;
            this.f23936f = c8515c;
            this.f23939i = interfaceC8375a;
            this.f23931a = true;
            this.f23940j = i2;
            this.f23934d = false;
            return;
        }
        if (!z || campaignEx == null || !C7722ak.m26318b(str2) || interfaceC8375a == null) {
            return;
        }
        this.f23932b = campaignEx;
        this.f23938h = str;
        this.f23937g = str2;
        this.f23935e = c8522a;
        this.f23936f = c8515c;
        this.f23939i = interfaceC8375a;
        this.f23931a = true;
        this.f23940j = i2;
        this.f23934d = true;
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public void mo28042a(int i2, Object obj) {
        super.mo28042a(i2, obj);
        this.f23939i.mo28042a(i2, obj);
    }

    /* renamed from: a */
    public final void m28464a(int i2) {
        if (this.f23932b != null) {
            if (i2 == 1 || i2 == 2) {
                C8392b.m28485a(C7535b.m25216d().m25238g(), this.f23932b, i2, this.f23940j);
            }
        }
    }

    /* renamed from: a */
    public final void m28463a() {
        if (!this.f23931a || this.f23932b == null) {
            return;
        }
        C7601n c7601n = new C7601n("2000061", this.f23932b.getId(), this.f23932b.getRequestId(), this.f23932b.getRequestIdNotice(), this.f23937g, C7748w.m26456r(C7535b.m25216d().m25238g()));
        c7601n.m25606b(this.f23932b.isMraid() ? C7601n.f20431a : C7601n.f20432b);
        C7698n.m26106b(c7601n, C7535b.m25216d().m25238g(), this.f23937g);
    }

    /* renamed from: a */
    public final void m28465a(int i2, String str) {
        if (this.f23932b != null) {
            C7698n.m26108c(new C7601n("2000062", this.f23932b.getId(), this.f23932b.getRequestId(), this.f23932b.getRequestIdNotice(), this.f23937g, C7748w.m26456r(C7535b.m25216d().m25238g()), i2, str), C7535b.m25216d().m25238g(), this.f23937g);
        }
    }

    /* renamed from: b */
    public final void m28470b(int i2) {
        CampaignEx campaignEx = this.f23932b;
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
                this.f23932b.setNoticeUrl(noticeUrl);
            }
        }
    }

    /* renamed from: b */
    public final void m28469b() {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!C8386k.this.f23931a || C8386k.this.f23932b == null || !C7722ak.m26318b(C8386k.this.f23937g) || C7535b.m25216d().m25238g() == null) {
                        return;
                    }
                    C7548j m25349a = C7548j.m25349a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                    C7593f c7593f = new C7593f();
                    c7593f.m25476a(System.currentTimeMillis());
                    c7593f.m25479b(C8386k.this.f23937g);
                    c7593f.m25477a(C8386k.this.f23932b.getId());
                    m25349a.m25351a(c7593f);
                } catch (Throwable th) {
                    C7712aa.m26196b("NotifyListener", th.getMessage(), th);
                }
            }
        };
        C7536c.m25244a();
        C7630b.m25751a().execute(runnable);
    }

    /* renamed from: c */
    public final void m28472c() {
        try {
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (C8386k.this.f23931a && C8386k.this.f23932b != null && C7722ak.m26318b(C8386k.this.f23937g)) {
                            C8512a.m28696a().m28704a(C8386k.this.f23932b, C8386k.this.f23937g);
                        }
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                        }
                    }
                    try {
                        C8512a.m28696a().m28717c(C8386k.this.f23938h, C8386k.this.f23932b.getAdType());
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    } catch (Throwable th) {
                        C7712aa.m26192a("NotifyListener", th.getMessage());
                    }
                }
            };
            C7536c.m25244a();
            C7630b.m25751a().execute(runnable);
        } catch (Throwable th) {
            C7712aa.m26196b("NotifyListener", th.getMessage(), th);
        }
    }

    /* renamed from: d */
    protected final void m28473d() {
        C8522a c8522a = this.f23935e;
        if (c8522a != null) {
            c8522a.m28900f(true);
        }
    }

    /* renamed from: e */
    protected final void m28474e() {
        String str;
        try {
            CampaignEx campaignEx = this.f23932b;
            if (campaignEx != null && campaignEx.isDynamicView() && this.f23934d && !this.f23932b.isCampaignIsFiltered()) {
                this.f23942l = true;
                return;
            }
            if (!this.f23931a || TextUtils.isEmpty(this.f23932b.getOnlyImpressionURL()) || C7608d.f20509a == null || C7608d.f20509a.containsKey(this.f23932b.getOnlyImpressionURL()) || this.f23942l) {
                return;
            }
            C7608d.f20509a.put(this.f23932b.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
            String onlyImpressionURL = this.f23932b.getOnlyImpressionURL();
            if (this.f23932b.getSpareOfferFlag() == 1) {
                str = onlyImpressionURL + "&to=1&cbt=" + this.f23932b.getCbt() + "&tmorl=" + this.f23940j;
            } else {
                str = onlyImpressionURL + "&to=0&cbt=" + this.f23932b.getCbt() + "&tmorl=" + this.f23940j;
            }
            String str2 = str;
            if (!this.f23934d || this.f23932b.isCampaignIsFiltered()) {
                C7357a.m24458a(C7535b.m25216d().m25238g(), this.f23932b, this.f23937g, str2, false, true, C7358a.f19153h);
                m28472c();
            }
            this.f23942l = true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f */
    protected final void m28475f() {
        try {
            if (!this.f23931a || this.f23941k || TextUtils.isEmpty(this.f23932b.getImpressionURL())) {
                return;
            }
            this.f23941k = true;
            if (this.f23932b.isBidCampaign() && this.f23932b != null) {
                try {
                    HashMap hashMap = new HashMap();
                    List<C7590c> m25275b = C7540b.m25269a(C7535b.m25216d().m25238g()).m25275b(this.f23932b.getCampaignUnitId(), this.f23932b.getRequestId());
                    if (m25275b != null && m25275b.size() > 0 && m25275b.get(0) != null) {
                        if (m25275b.get(0).m25440d() == 1) {
                            hashMap.put("encrypt_p=", "encrypt_p=" + m25275b.get(0).m25435b());
                            hashMap.put("irlfa=", "irlfa=1");
                            for (Map.Entry entry : hashMap.entrySet()) {
                                String str = (String) entry.getKey();
                                String str2 = (String) entry.getValue();
                                CampaignEx campaignEx = this.f23932b;
                                campaignEx.setImpressionURL(campaignEx.getImpressionURL().replaceAll(str, str2));
                                CampaignEx campaignEx2 = this.f23932b;
                                campaignEx2.setOnlyImpressionURL(campaignEx2.getOnlyImpressionURL().replaceAll(str, str2));
                            }
                        }
                        C7712aa.m26192a("BidReplaceCampignDao", "removeReplace count " + C7540b.m25269a(C7535b.m25216d().m25238g()).m25271a(this.f23932b.getRequestId()));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            String impressionURL = this.f23932b.getImpressionURL();
            C7357a.m24458a(C7535b.m25216d().m25238g(), this.f23932b, this.f23937g, this.f23932b.getSpareOfferFlag() == 1 ? impressionURL + "&to=1&cbt=" + this.f23932b.getCbt() + "&tmorl=" + this.f23940j : impressionURL + "&to=0&cbt=" + this.f23932b.getCbt() + "&tmorl=" + this.f23940j, false, true, C7358a.f19152g);
            C8392b.m28484a(C7535b.m25216d().m25238g(), this.f23932b);
            new Thread(new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7549k.m25353a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25359b(C8386k.this.f23932b.getId());
                    } catch (Throwable th) {
                        C7712aa.m26196b("NotifyListener", th.getMessage(), th);
                    }
                }
            }).start();
            if (!this.f23931a || C7608d.f20512d == null || TextUtils.isEmpty(this.f23932b.getId())) {
                return;
            }
            C7608d.m25660a(this.f23937g, this.f23932b, "reward");
        } catch (Throwable th) {
            C7712aa.m26196b("NotifyListener", th.getMessage(), th);
        }
    }

    /* renamed from: g */
    protected final void m28476g() {
        CampaignEx campaignEx;
        List<String> pv_urls;
        try {
            if (!this.f23931a || this.f23943m || (campaignEx = this.f23932b) == null) {
                return;
            }
            this.f23943m = true;
            if ((campaignEx.isDynamicView() && this.f23934d && !this.f23932b.isCampaignIsFiltered()) || (pv_urls = this.f23932b.getPv_urls()) == null || pv_urls.size() <= 0) {
                return;
            }
            Iterator<String> it = pv_urls.iterator();
            while (it.hasNext()) {
                C7357a.m24457a(C7535b.m25216d().m25238g(), this.f23932b, this.f23937g, it.next(), false, true);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("NotifyListener", th.getMessage());
        }
    }

    /* renamed from: h */
    protected final void m28477h() {
        CampaignEx campaignEx = this.f23932b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getCampaignUnitId()) || this.f23932b.getNativeVideoTracking() == null || this.f23932b.getNativeVideoTracking().m25542o() == null) {
            return;
        }
        Context m25238g = C7535b.m25216d().m25238g();
        CampaignEx campaignEx2 = this.f23932b;
        C7357a.m24459a(m25238g, campaignEx2, campaignEx2.getCampaignUnitId(), this.f23932b.getNativeVideoTracking().m25542o(), false, false);
    }

    /* renamed from: a */
    protected final void m28467a(String str) {
        C7601n c7601n;
        try {
            if (this.f23931a) {
                C7555q m25390a = C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                if (!TextUtils.isEmpty(this.f23932b.getNoticeUrl())) {
                    int m26456r = C7748w.m26456r(C7535b.m25216d().m25238g());
                    c7601n = new C7601n("2000021", m26456r, this.f23932b.getNoticeUrl(), str, C7748w.m26421a(C7535b.m25216d().m25238g(), m26456r));
                } else if (TextUtils.isEmpty(this.f23932b.getClickURL())) {
                    c7601n = null;
                } else {
                    int m26456r2 = C7748w.m26456r(C7535b.m25216d().m25238g());
                    c7601n = new C7601n("2000021", m26456r2, this.f23932b.getClickURL(), str, C7748w.m26421a(C7535b.m25216d().m25238g(), m26456r2));
                }
                if (c7601n != null) {
                    c7601n.m25642r(this.f23932b.getId());
                    c7601n.m25616e(this.f23932b.getVideoUrlEncode());
                    c7601n.m25646t(str);
                    c7601n.m25634n(this.f23932b.getRequestId());
                    c7601n.m25638p(this.f23932b.getRequestIdNotice());
                    c7601n.m25640q(this.f23937g);
                    m25390a.m25392a(c7601n);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    protected final void m28471b(String str) {
        List<CampaignEx> list;
        if (this.f23932b == null || (list = this.f23933c) == null || list.size() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("camp_position")) {
                this.f23932b = this.f23933c.get(jSONObject.getInt("camp_position"));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
