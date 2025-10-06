package com.mbridge.msdk.mbbanner.a;

import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.mbbanner.common.a.b;
import com.mbridge.msdk.mbbanner.common.c.c;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.HashMap;
import java.util.List;
import org.objectweb.asm.Opcodes;

/* compiled from: BannerController.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static String f14480a = "BannerController";

    /* renamed from: b, reason: collision with root package name */
    private String f14481b;

    /* renamed from: c, reason: collision with root package name */
    private String f14482c;

    /* renamed from: d, reason: collision with root package name */
    private MBridgeIds f14483d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14484e;

    /* renamed from: f, reason: collision with root package name */
    private int f14485f;

    /* renamed from: g, reason: collision with root package name */
    private MBBannerView f14486g;

    /* renamed from: h, reason: collision with root package name */
    private int f14487h;

    /* renamed from: i, reason: collision with root package name */
    private int f14488i;

    /* renamed from: j, reason: collision with root package name */
    private int f14489j;

    /* renamed from: l, reason: collision with root package name */
    private BannerAdListener f14491l;

    /* renamed from: m, reason: collision with root package name */
    private CampaignUnit f14492m;

    /* renamed from: n, reason: collision with root package name */
    private c f14493n;

    /* renamed from: o, reason: collision with root package name */
    private h f14494o;

    /* renamed from: p, reason: collision with root package name */
    private g f14495p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f14496q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f14497r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f14498s;
    private boolean t;
    private boolean u;

    /* renamed from: k, reason: collision with root package name */
    private int f14490k = -1;
    private com.mbridge.msdk.mbbanner.common.b.c v = new com.mbridge.msdk.mbbanner.common.b.c() { // from class: com.mbridge.msdk.mbbanner.a.a.1
        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a(List<CampaignEx> list) {
            if (a.this.f14491l != null) {
                a.this.f14491l.onLoadSuccessed(a.this.f14483d);
                try {
                    m.a().a("2000127", list, new HashMap());
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a(CampaignEx campaignEx) {
            a.this.d();
            if (a.this.f14491l != null) {
                a.this.f14491l.onLogImpression(a.this.f14483d);
                try {
                    m.a().a("2000130", campaignEx, new HashMap());
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a(String str) {
            a.this.a(str);
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a() {
            if (a.this.f14491l != null) {
                a.this.f14491l.onClick(a.this.f14483d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void b() {
            if (a.this.f14491l != null) {
                a.this.f14491l.onLeaveApp(a.this.f14483d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void c() {
            if (a.this.f14491l != null) {
                a.this.f14491l.showFullScreen(a.this.f14483d);
                a.this.u = true;
                com.mbridge.msdk.mbbanner.common.c.a.a().a(2, a.this.f14482c, a.this.f14481b, null, null);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void d() {
            if (a.this.f14491l != null) {
                a.this.f14491l.closeFullScreen(a.this.f14483d);
                a.this.u = false;
                com.mbridge.msdk.mbbanner.common.c.a.a().a(3, a.this.f14482c, a.this.f14481b, new b(a.this.f14488i + "x" + a.this.f14487h, a.this.f14489j * 1000), a.this.w);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void e() {
            if (a.this.f14491l != null) {
                a.this.f14491l.onCloseBanner(a.this.f14483d);
                try {
                    m.a().a("2000152", a.this.f14483d, new HashMap());
                } catch (Exception unused) {
                }
            }
        }
    };
    private com.mbridge.msdk.mbbanner.common.b.b w = new com.mbridge.msdk.mbbanner.common.b.b() { // from class: com.mbridge.msdk.mbbanner.a.a.2
        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void a(String str, CampaignUnit campaignUnit, boolean z) {
            a.this.f14492m = campaignUnit;
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void a(String str, e eVar, boolean z, CampaignEx campaignEx) {
            if (a.this.f14491l != null) {
                a.this.f14491l.onLoadFailed(a.this.f14483d, eVar != null ? eVar.d() : "");
            }
            a.this.d();
            try {
                q.a(com.mbridge.msdk.foundation.controller.b.d().g(), eVar, a.this.f14481b, z, campaignEx);
            } catch (Exception unused) {
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void a(String str, boolean z) {
            if (a.this.f14492m != null) {
                try {
                    q.a(com.mbridge.msdk.foundation.controller.b.d().g(), a.this.f14492m.getAds(), a.this.f14481b, z);
                } catch (Exception unused) {
                }
            }
            if (a.this.f14486g != null) {
                a.this.t = true;
                a.this.h();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void a(String str, boolean z, CampaignEx campaignEx) {
            if (a.this.f14491l != null) {
                a.this.f14491l.onLoadFailed(a.this.f14483d, "banner res load failed");
            }
            a.this.d();
            q.a(com.mbridge.msdk.foundation.controller.b.d().g(), new e(6, "banner res load failed"), a.this.f14481b, z, campaignEx);
        }
    };

    private int b(int i2) {
        if (i2 <= 0) {
            return i2;
        }
        if (i2 < 10) {
            return 10;
        }
        return i2 > 180 ? Opcodes.GETFIELD : i2;
    }

    public final String a() {
        CampaignUnit campaignUnit = this.f14492m;
        return (campaignUnit == null || campaignUnit.getRequestId() == null) ? "" : this.f14492m.getRequestId();
    }

    public final String b() {
        CampaignUnit campaignUnit = this.f14492m;
        return campaignUnit != null ? com.mbridge.msdk.foundation.same.b.a(campaignUnit.ads) : "";
    }

    public a(MBBannerView mBBannerView, BannerSize bannerSize, String str, String str2) {
        this.f14486g = mBBannerView;
        if (bannerSize != null) {
            this.f14487h = bannerSize.getHeight();
            this.f14488i = bannerSize.getWidth();
        }
        this.f14481b = str2;
        this.f14482c = str;
        this.f14483d = new MBridgeIds(str, str2);
        String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
        String j2 = com.mbridge.msdk.foundation.controller.b.d().j();
        if (this.f14495p == null) {
            this.f14495p = new g();
        }
        this.f14495p.a(com.mbridge.msdk.foundation.controller.b.d().g(), h2, j2, this.f14481b);
        g();
    }

    public final void a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.f14487h = bannerSize.getHeight();
            this.f14488i = bannerSize.getWidth();
        }
    }

    public final void a(int i2) {
        int b2 = b(i2);
        this.f14490k = b2;
        this.f14489j = b2;
    }

    public final void a(boolean z) {
        this.f14484e = z;
        this.f14485f = z ? 1 : 2;
    }

    private void g() {
        h e2 = f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.f14481b);
        this.f14494o = e2;
        if (e2 == null) {
            this.f14494o = h.d(this.f14481b);
        }
        if (this.f14490k == -1) {
            this.f14489j = b(this.f14494o.c());
        }
        if (this.f14485f == 0) {
            boolean z = this.f14494o.d() == 1;
            this.f14484e = z;
            c cVar = this.f14493n;
            if (cVar != null) {
                cVar.a(z);
            }
        }
    }

    public final void a(String str, String str2) {
        boolean z;
        this.f14483d.setLocalRequestId(str2);
        if (this.f14487h < 1 || this.f14488i < 1) {
            BannerAdListener bannerAdListener = this.f14491l;
            if (bannerAdListener != null) {
                bannerAdListener.onLoadFailed(this.f14483d, "banner load failed because params are exception");
                return;
            }
            return;
        }
        try {
            z = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.a(com.mbridge.msdk.foundation.controller.b.d().g());
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            BannerAdListener bannerAdListener2 = this.f14491l;
            if (bannerAdListener2 != null) {
                bannerAdListener2.onLoadFailed(this.f14483d, "banner load failed because WebView is not available");
                return;
            }
            return;
        }
        b bVar = new b(this.f14488i + "x" + this.f14487h, this.f14489j * 1000);
        bVar.a(str);
        bVar.c(str2);
        bVar.b(this.f14482c);
        com.mbridge.msdk.mbbanner.common.c.a.a().a(this.f14482c, this.f14481b, bVar, this.w);
        com.mbridge.msdk.mbbanner.common.c.a.a().a(1, this.f14482c, this.f14481b, bVar, this.w);
    }

    public final void a(BannerAdListener bannerAdListener) {
        this.f14491l = bannerAdListener;
    }

    public final void c() {
        this.f14498s = true;
        if (this.f14491l != null) {
            this.f14491l = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        if (this.v != null) {
            this.v = null;
        }
        if (this.f14486g != null) {
            this.f14486g = null;
        }
        com.mbridge.msdk.mbbanner.common.c.a.a().a(4, this.f14482c, this.f14481b, null, null);
        com.mbridge.msdk.mbbanner.common.c.a.a().a(this.f14481b);
        com.mbridge.msdk.mbbanner.common.c.a.a().b();
        c cVar = this.f14493n;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f14498s || !this.t) {
            return;
        }
        try {
            m.a().a("2000129", this.f14483d, new HashMap());
        } catch (Exception unused) {
        }
        MBBannerView mBBannerView = this.f14486g;
        if (this.f14492m != null) {
            if (this.f14493n == null) {
                this.f14493n = new c(mBBannerView, this.v, this.f14482c, this.f14481b, this.f14484e, this.f14494o);
            }
            this.f14493n.b(this.f14496q);
            this.f14493n.c(this.f14497r);
            this.f14493n.a(this.f14484e, this.f14485f);
            this.f14493n.a(this.f14492m);
        } else {
            a("banner show failed because campain is exception");
        }
        this.t = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        BannerAdListener bannerAdListener = this.f14491l;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.f14483d, str);
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("code", "");
                hashMap.put("reason", str);
                hashMap.put("failingURL", "");
                m.a().a("2000131", this.f14483d, hashMap);
            } catch (Exception unused) {
            }
        }
        d();
    }

    public final void d() {
        if (this.f14498s) {
            return;
        }
        i();
        g();
        b bVar = new b(this.f14488i + "x" + this.f14487h, this.f14489j * 1000);
        bVar.b(this.f14482c);
        bVar.a(true);
        com.mbridge.msdk.mbbanner.common.c.a.a().b(this.f14482c, this.f14481b, bVar, this.w);
    }

    public final void b(boolean z) {
        this.f14496q = z;
        j();
        h();
    }

    public final void c(boolean z) {
        this.f14497r = z;
        j();
    }

    private void i() {
        MBBannerView mBBannerView = this.f14486g;
        if (mBBannerView != null) {
            if (this.f14496q && this.f14497r && !this.u && !an.a(mBBannerView, 1)) {
                com.mbridge.msdk.mbbanner.common.c.a.a().a(3, this.f14482c, this.f14481b, new b(this.f14488i + "x" + this.f14487h, this.f14489j * 1000), this.w);
            } else {
                com.mbridge.msdk.mbbanner.common.c.a.a().a(2, this.f14482c, this.f14481b, null, null);
            }
            if (this.f14496q) {
                return;
            }
            com.mbridge.msdk.mbbanner.common.c.a.a().a(4, this.f14482c, this.f14481b, null, null);
            com.mbridge.msdk.mbbanner.common.c.a.a().a(this.f14481b);
        }
    }

    private void j() {
        i();
        c cVar = this.f14493n;
        if (cVar != null) {
            cVar.b(this.f14496q);
            this.f14493n.c(this.f14497r);
        }
    }

    public final void a(int i2, int i3, int i4, int i5) {
        c cVar = this.f14493n;
        if (cVar != null) {
            cVar.a(i2, i3, i4, i5);
        }
    }

    public final void e() {
        com.mbridge.msdk.mbbanner.common.c.a.a().a(4, this.f14482c, this.f14481b, new b(this.f14488i + "x" + this.f14487h, this.f14489j * 1000), this.w);
    }

    public final void f() {
        com.mbridge.msdk.mbbanner.common.c.a.a().a(3, this.f14482c, this.f14481b, new b(this.f14488i + "x" + this.f14487h, this.f14489j * 1000), this.w);
    }
}
