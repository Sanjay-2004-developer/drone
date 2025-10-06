package com.mbridge.msdk.mbbid.common.a;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.h.d;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.lang.reflect.Method;

/* compiled from: RequesManager.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private String f14659a;

    /* renamed from: b, reason: collision with root package name */
    private String f14660b;

    /* renamed from: c, reason: collision with root package name */
    private String f14661c;

    /* renamed from: e, reason: collision with root package name */
    private BidListennning f14663e;

    /* renamed from: f, reason: collision with root package name */
    private BidResponsedEx f14664f;

    /* renamed from: g, reason: collision with root package name */
    private int f14665g;

    /* renamed from: i, reason: collision with root package name */
    private long f14667i;

    /* renamed from: j, reason: collision with root package name */
    private long f14668j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f14669k;

    /* renamed from: l, reason: collision with root package name */
    private int f14670l;

    /* renamed from: h, reason: collision with root package name */
    private boolean f14666h = false;

    /* renamed from: d, reason: collision with root package name */
    private Context f14662d = com.mbridge.msdk.foundation.controller.b.d().g();

    public final void a(boolean z) {
        this.f14669k = z;
    }

    public final void a(int i2) {
        this.f14670l = i2;
    }

    public final void b(int i2) {
        this.f14665g = i2;
    }

    public final void a(long j2) {
        this.f14667i = j2;
    }

    public final void b(long j2) {
        this.f14668j = j2;
    }

    public b(String str, String str2, String str3) {
        this.f14659a = str;
        this.f14660b = str2;
        this.f14661c = str3;
    }

    public final void b(boolean z) {
        try {
            if (!this.f14666h) {
                this.f14666h = true;
                if (this.f14662d == null) {
                    a("context is null");
                }
                com.mbridge.msdk.mbbid.common.b.a aVar = new com.mbridge.msdk.mbbid.common.b.a(this.f14662d);
                d dVar = new d();
                String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
                dVar.a("app_id", h2);
                dVar.a("sign", SameMD5.getMD5(h2 + com.mbridge.msdk.foundation.controller.b.d().j()));
                dVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f14660b);
                if (!TextUtils.isEmpty(this.f14659a)) {
                    dVar.a(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, this.f14659a);
                }
                dVar.a("bid_floor", this.f14661c);
                dVar.a(d.f13888c, af.b(this.f14662d, this.f14660b));
                dVar.a(d.f13887b, com.mbridge.msdk.foundation.same.a.d.a(this.f14660b, ""));
                String str = "1";
                dVar.a("req_type", this.f14669k ? "1" : "2");
                dVar.a("orientation", w.h(this.f14662d) + "");
                int i2 = this.f14665g;
                if (i2 == 296) {
                    if (this.f14667i > 0 && this.f14668j > 0) {
                        dVar.a(CampaignUnit.JSON_KEY_UNIT_SIZE, this.f14668j + "x" + this.f14667i);
                        try {
                            Method method = Class.forName("com.mbridge.msdk.mbbanner.common.util.BannerUtils").getMethod("getCloseIds", String.class);
                            if (method.invoke(null, this.f14660b) instanceof String) {
                                dVar.a("close_id", method.invoke(null, this.f14660b).toString());
                            }
                        } catch (Exception unused) {
                            a("banner module is miss");
                            return;
                        }
                    } else {
                        a("bid required param is missing or error");
                        return;
                    }
                } else if (i2 == 297) {
                    if (this.f14667i > 0 && this.f14668j > 0) {
                        dVar.a(CampaignUnit.JSON_KEY_UNIT_SIZE, this.f14668j + "x" + this.f14667i);
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.f14670l);
                        sb.append("");
                        dVar.a("orientation", sb.toString());
                    } else {
                        a("ad display area is too small");
                        return;
                    }
                } else if (i2 != 298) {
                    if (!z) {
                        str = "0";
                    }
                    dVar.a("rw_plus", str);
                } else if (this.f14667i > 0 && this.f14668j > 0) {
                    dVar.a(CampaignUnit.JSON_KEY_UNIT_SIZE, this.f14668j + "x" + this.f14667i);
                } else {
                    a("bid required param is missing or error");
                    return;
                }
                final String md5 = SameMD5.getMD5(af.c());
                dVar.a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                a aVar2 = new a(this.f14659a, this.f14660b) { // from class: com.mbridge.msdk.mbbid.common.a.b.1
                    @Override // com.mbridge.msdk.mbbid.common.b.b
                    public final void a(BidResponsedEx bidResponsedEx) {
                        b.this.f14666h = false;
                        b.this.f14664f = bidResponsedEx;
                        com.mbridge.msdk.mbbid.common.c.a.a(b.this.f14662d, b.this.f14660b, bidResponsedEx.getBidId(), md5, bidResponsedEx.getBidToken());
                        b.a(b.this, (BidResponsed) bidResponsedEx);
                    }

                    @Override // com.mbridge.msdk.mbbid.common.b.b
                    public final void a(int i3, String str2) {
                        b.this.f14666h = false;
                        com.mbridge.msdk.mbbid.common.c.a.a(b.this.f14662d, b.this.f14660b, str2, md5);
                        b.this.a(str2);
                    }
                };
                aVar2.setUnitId(this.f14660b);
                aVar2.setPlacementId(this.f14659a);
                aVar.get(1, com.mbridge.msdk.foundation.same.net.g.d.a().a(false, ""), dVar, aVar2);
                return;
            }
            a("current unit is biding");
        } catch (Throwable th) {
            a(th.getMessage());
        }
    }

    public final void a(BidListennning bidListennning) {
        this.f14663e = bidListennning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        BidListennning bidListennning = this.f14663e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    static /* synthetic */ void a(b bVar, BidResponsed bidResponsed) {
        BidListennning bidListennning = bVar.f14663e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }
}
