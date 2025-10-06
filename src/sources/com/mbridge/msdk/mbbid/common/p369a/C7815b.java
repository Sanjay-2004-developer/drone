package com.mbridge.msdk.mbbid.common.p369a;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.common.p370b.C7817a;
import com.mbridge.msdk.mbbid.common.p371c.C7820a;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.lang.reflect.Method;

/* compiled from: RequesManager.java */
/* renamed from: com.mbridge.msdk.mbbid.common.a.b */
/* loaded from: classes3.dex */
public final class C7815b {

    /* renamed from: a */
    private String f21601a;

    /* renamed from: b */
    private String f21602b;

    /* renamed from: c */
    private String f21603c;

    /* renamed from: e */
    private BidListennning f21605e;

    /* renamed from: f */
    private BidResponsedEx f21606f;

    /* renamed from: g */
    private int f21607g;

    /* renamed from: i */
    private long f21609i;

    /* renamed from: j */
    private long f21610j;

    /* renamed from: k */
    private boolean f21611k;

    /* renamed from: l */
    private int f21612l;

    /* renamed from: h */
    private boolean f21608h = false;

    /* renamed from: d */
    private Context f21604d = C7535b.m25216d().m25238g();

    /* renamed from: a */
    public final void m26813a(boolean z) {
        this.f21611k = z;
    }

    /* renamed from: a */
    public final void m26810a(int i2) {
        this.f21612l = i2;
    }

    /* renamed from: b */
    public final void m26814b(int i2) {
        this.f21607g = i2;
    }

    /* renamed from: a */
    public final void m26811a(long j2) {
        this.f21609i = j2;
    }

    /* renamed from: b */
    public final void m26815b(long j2) {
        this.f21610j = j2;
    }

    public C7815b(String str, String str2, String str3) {
        this.f21601a = str;
        this.f21602b = str2;
        this.f21603c = str3;
    }

    /* renamed from: b */
    public final void m26816b(boolean z) {
        try {
            if (!this.f21608h) {
                this.f21608h = true;
                if (this.f21604d == null) {
                    m26807a("context is null");
                }
                C7817a c7817a = new C7817a(this.f21604d);
                C7663d c7663d = new C7663d();
                String m25239h = C7535b.m25216d().m25239h();
                c7663d.m25843a("app_id", m25239h);
                c7663d.m25843a("sign", SameMD5.getMD5(m25239h + C7535b.m25216d().m25241j()));
                c7663d.m25843a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f21602b);
                if (!TextUtils.isEmpty(this.f21601a)) {
                    c7663d.m25843a(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, this.f21601a);
                }
                c7663d.m25843a("bid_floor", this.f21603c);
                c7663d.m25843a(C7663d.f20790c, C7717af.m26269b(this.f21604d, this.f21602b));
                c7663d.m25843a(C7663d.f20789b, C7608d.m25658a(this.f21602b, ""));
                String str = "1";
                c7663d.m25843a("req_type", this.f21611k ? "1" : "2");
                c7663d.m25843a("orientation", C7748w.m26437h(this.f21604d) + "");
                int i2 = this.f21607g;
                if (i2 == 296) {
                    if (this.f21609i > 0 && this.f21610j > 0) {
                        c7663d.m25843a(CampaignUnit.JSON_KEY_UNIT_SIZE, this.f21610j + "x" + this.f21609i);
                        try {
                            Method method = Class.forName("com.mbridge.msdk.mbbanner.common.util.BannerUtils").getMethod("getCloseIds", String.class);
                            if (method.invoke(null, this.f21602b) instanceof String) {
                                c7663d.m25843a("close_id", method.invoke(null, this.f21602b).toString());
                            }
                        } catch (Exception unused) {
                            m26807a("banner module is miss");
                            return;
                        }
                    } else {
                        m26807a("bid required param is missing or error");
                        return;
                    }
                } else if (i2 == 297) {
                    if (this.f21609i > 0 && this.f21610j > 0) {
                        c7663d.m25843a(CampaignUnit.JSON_KEY_UNIT_SIZE, this.f21610j + "x" + this.f21609i);
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.f21612l);
                        sb.append("");
                        c7663d.m25843a("orientation", sb.toString());
                    } else {
                        m26807a("ad display area is too small");
                        return;
                    }
                } else if (i2 != 298) {
                    if (!z) {
                        str = "0";
                    }
                    c7663d.m25843a("rw_plus", str);
                } else if (this.f21609i > 0 && this.f21610j > 0) {
                    c7663d.m25843a(CampaignUnit.JSON_KEY_UNIT_SIZE, this.f21610j + "x" + this.f21609i);
                } else {
                    m26807a("bid required param is missing or error");
                    return;
                }
                final String md5 = SameMD5.getMD5(C7717af.m26279c());
                c7663d.m25843a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                AbstractC7814a abstractC7814a = new AbstractC7814a(this.f21601a, this.f21602b) { // from class: com.mbridge.msdk.mbbid.common.a.b.1
                    @Override // com.mbridge.msdk.mbbid.common.p370b.AbstractC7818b
                    /* renamed from: a */
                    public final void mo26818a(BidResponsedEx bidResponsedEx) {
                        C7815b.this.f21608h = false;
                        C7815b.this.f21606f = bidResponsedEx;
                        C7820a.m26827a(C7815b.this.f21604d, C7815b.this.f21602b, bidResponsedEx.getBidId(), md5, bidResponsedEx.getBidToken());
                        C7815b.m26805a(C7815b.this, (BidResponsed) bidResponsedEx);
                    }

                    @Override // com.mbridge.msdk.mbbid.common.p370b.AbstractC7818b
                    /* renamed from: a */
                    public final void mo26817a(int i3, String str2) {
                        C7815b.this.f21608h = false;
                        C7820a.m26826a(C7815b.this.f21604d, C7815b.this.f21602b, str2, md5);
                        C7815b.this.m26807a(str2);
                    }
                };
                abstractC7814a.setUnitId(this.f21602b);
                abstractC7814a.setPlacementId(this.f21601a);
                c7817a.get(1, C7658d.m25828a().m25832a(false, ""), c7663d, abstractC7814a);
                return;
            }
            m26807a("current unit is biding");
        } catch (Throwable th) {
            m26807a(th.getMessage());
        }
    }

    /* renamed from: a */
    public final void m26812a(BidListennning bidListennning) {
        this.f21605e = bidListennning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26807a(String str) {
        BidListennning bidListennning = this.f21605e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m26805a(C7815b c7815b, BidResponsed bidResponsed) {
        BidListennning bidListennning = c7815b.f21605e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }
}
