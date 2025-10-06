package com.mbridge.msdk.mbbanner.p362a;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7725an;
import com.mbridge.msdk.mbbanner.common.p363a.C7789b;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c;
import com.mbridge.msdk.mbbanner.common.p365c.C7804a;
import com.mbridge.msdk.mbbanner.common.p365c.C7806c;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C7874a;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7355g;
import com.mbridge.msdk.p312c.C7356h;
import java.util.HashMap;
import java.util.List;
import org.objectweb.asm.Opcodes;

/* compiled from: BannerController.java */
/* renamed from: com.mbridge.msdk.mbbanner.a.a */
/* loaded from: classes3.dex */
public final class C7787a {

    /* renamed from: a */
    private static String f21407a = "BannerController";

    /* renamed from: b */
    private String f21408b;

    /* renamed from: c */
    private String f21409c;

    /* renamed from: d */
    private MBridgeIds f21410d;

    /* renamed from: e */
    private boolean f21411e;

    /* renamed from: f */
    private int f21412f;

    /* renamed from: g */
    private MBBannerView f21413g;

    /* renamed from: h */
    private int f21414h;

    /* renamed from: i */
    private int f21415i;

    /* renamed from: j */
    private int f21416j;

    /* renamed from: l */
    private BannerAdListener f21418l;

    /* renamed from: m */
    private CampaignUnit f21419m;

    /* renamed from: n */
    private C7806c f21420n;

    /* renamed from: o */
    private C7356h f21421o;

    /* renamed from: p */
    private C7355g f21422p;

    /* renamed from: q */
    private boolean f21423q;

    /* renamed from: r */
    private boolean f21424r;

    /* renamed from: s */
    private boolean f21425s;

    /* renamed from: t */
    private boolean f21426t;

    /* renamed from: u */
    private boolean f21427u;

    /* renamed from: k */
    private int f21417k = -1;

    /* renamed from: v */
    private InterfaceC7794c f21428v = new InterfaceC7794c() { // from class: com.mbridge.msdk.mbbanner.a.a.1
        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: a */
        public final void mo26658a(List<CampaignEx> list) {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.onLoadSuccessed(C7787a.this.f21410d);
                try {
                    C7697m.m26065a().m26091a("2000127", list, new HashMap());
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: a */
        public final void mo26656a(CampaignEx campaignEx) {
            C7787a.this.m26652d();
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.onLogImpression(C7787a.this.f21410d);
                try {
                    C7697m.m26065a().m26083a("2000130", campaignEx, new HashMap());
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: a */
        public final void mo26657a(String str) {
            C7787a.this.m26623a(str);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: a */
        public final void mo26655a() {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.onClick(C7787a.this.f21410d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: b */
        public final void mo26659b() {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.onLeaveApp(C7787a.this.f21410d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: c */
        public final void mo26660c() {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.showFullScreen(C7787a.this.f21410d);
                C7787a.this.f21427u = true;
                C7804a.m26717a().m26721a(2, C7787a.this.f21409c, C7787a.this.f21408b, null, null);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: d */
        public final void mo26661d() {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.closeFullScreen(C7787a.this.f21410d);
                C7787a.this.f21427u = false;
                C7804a.m26717a().m26721a(3, C7787a.this.f21409c, C7787a.this.f21408b, new C7789b(C7787a.this.f21415i + "x" + C7787a.this.f21414h, C7787a.this.f21416j * 1000), C7787a.this.f21429w);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7794c
        /* renamed from: e */
        public final void mo26662e() {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.onCloseBanner(C7787a.this.f21410d);
                try {
                    C7697m.m26065a().m26085a("2000152", C7787a.this.f21410d, new HashMap());
                } catch (Exception unused) {
                }
            }
        }
    };

    /* renamed from: w */
    private InterfaceC7793b f21429w = new InterfaceC7793b() { // from class: com.mbridge.msdk.mbbanner.a.a.2
        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b
        /* renamed from: a */
        public final void mo26663a(String str, CampaignUnit campaignUnit, boolean z) {
            C7787a.this.f21419m = campaignUnit;
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b
        /* renamed from: a */
        public final void mo26664a(String str, C7592e c7592e, boolean z, CampaignEx campaignEx) {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.onLoadFailed(C7787a.this.f21410d, c7592e != null ? c7592e.m25471d() : "");
            }
            C7787a.this.m26652d();
            try {
                C7701q.m26137a(C7535b.m25216d().m25238g(), c7592e, C7787a.this.f21408b, z, campaignEx);
            } catch (Exception unused) {
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b
        /* renamed from: a */
        public final void mo26665a(String str, boolean z) {
            if (C7787a.this.f21419m != null) {
                try {
                    C7701q.m26143a(C7535b.m25216d().m25238g(), C7787a.this.f21419m.getAds(), C7787a.this.f21408b, z);
                } catch (Exception unused) {
                }
            }
            if (C7787a.this.f21413g != null) {
                C7787a.this.f21426t = true;
                C7787a.this.m26635h();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b
        /* renamed from: a */
        public final void mo26666a(String str, boolean z, CampaignEx campaignEx) {
            if (C7787a.this.f21418l != null) {
                C7787a.this.f21418l.onLoadFailed(C7787a.this.f21410d, "banner res load failed");
            }
            C7787a.this.m26652d();
            C7701q.m26137a(C7535b.m25216d().m25238g(), new C7592e(6, "banner res load failed"), C7787a.this.f21408b, z, campaignEx);
        }
    };

    /* renamed from: b */
    private int m26625b(int i2) {
        if (i2 <= 0) {
            return i2;
        }
        if (i2 < 10) {
            return 10;
        }
        return i2 > 180 ? Opcodes.GETFIELD : i2;
    }

    /* renamed from: a */
    public final String m26641a() {
        CampaignUnit campaignUnit = this.f21419m;
        return (campaignUnit == null || campaignUnit.getRequestId() == null) ? "" : this.f21419m.getRequestId();
    }

    /* renamed from: b */
    public final String m26648b() {
        CampaignUnit campaignUnit = this.f21419m;
        return campaignUnit != null ? C7609b.m25670a(campaignUnit.ads) : "";
    }

    public C7787a(MBBannerView mBBannerView, BannerSize bannerSize, String str, String str2) {
        this.f21413g = mBBannerView;
        if (bannerSize != null) {
            this.f21414h = bannerSize.getHeight();
            this.f21415i = bannerSize.getWidth();
        }
        this.f21408b = str2;
        this.f21409c = str;
        this.f21410d = new MBridgeIds(str, str2);
        String m25239h = C7535b.m25216d().m25239h();
        String m25241j = C7535b.m25216d().m25241j();
        if (this.f21422p == null) {
            this.f21422p = new C7355g();
        }
        this.f21422p.m24415a(C7535b.m25216d().m25238g(), m25239h, m25241j, this.f21408b);
        m26633g();
    }

    /* renamed from: a */
    public final void m26645a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.f21414h = bannerSize.getHeight();
            this.f21415i = bannerSize.getWidth();
        }
    }

    /* renamed from: a */
    public final void m26642a(int i2) {
        int m26625b = m26625b(i2);
        this.f21417k = m26625b;
        this.f21416j = m26625b;
    }

    /* renamed from: a */
    public final void m26647a(boolean z) {
        this.f21411e = z;
        this.f21412f = z ? 1 : 2;
    }

    /* renamed from: g */
    private void m26633g() {
        C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f21408b);
        this.f21421o = m24399e;
        if (m24399e == null) {
            this.f21421o = C7356h.m24420d(this.f21408b);
        }
        if (this.f21417k == -1) {
            this.f21416j = m26625b(this.f21421o.m24429c());
        }
        if (this.f21412f == 0) {
            boolean z = this.f21421o.m24431d() == 1;
            this.f21411e = z;
            C7806c c7806c = this.f21420n;
            if (c7806c != null) {
                c7806c.m26785a(z);
            }
        }
    }

    /* renamed from: a */
    public final void m26646a(String str, String str2) {
        boolean z;
        this.f21410d.setLocalRequestId(str2);
        if (this.f21414h < 1 || this.f21415i < 1) {
            BannerAdListener bannerAdListener = this.f21418l;
            if (bannerAdListener != null) {
                bannerAdListener.onLoadFailed(this.f21410d, "banner load failed because params are exception");
                return;
            }
            return;
        }
        try {
            z = C7874a.m27063a(C7535b.m25216d().m25238g());
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            BannerAdListener bannerAdListener2 = this.f21418l;
            if (bannerAdListener2 != null) {
                bannerAdListener2.onLoadFailed(this.f21410d, "banner load failed because WebView is not available");
                return;
            }
            return;
        }
        C7789b c7789b = new C7789b(this.f21415i + "x" + this.f21414h, this.f21416j * 1000);
        c7789b.m26679a(str);
        c7789b.m26684c(str2);
        c7789b.m26682b(this.f21409c);
        C7804a.m26717a().m26723a(this.f21409c, this.f21408b, c7789b, this.f21429w);
        C7804a.m26717a().m26721a(1, this.f21409c, this.f21408b, c7789b, this.f21429w);
    }

    /* renamed from: a */
    public final void m26644a(BannerAdListener bannerAdListener) {
        this.f21418l = bannerAdListener;
    }

    /* renamed from: c */
    public final void m26650c() {
        this.f21425s = true;
        if (this.f21418l != null) {
            this.f21418l = null;
        }
        if (this.f21429w != null) {
            this.f21429w = null;
        }
        if (this.f21428v != null) {
            this.f21428v = null;
        }
        if (this.f21413g != null) {
            this.f21413g = null;
        }
        C7804a.m26717a().m26721a(4, this.f21409c, this.f21408b, null, null);
        C7804a.m26717a().m26722a(this.f21408b);
        C7804a.m26717a().m26724b();
        C7806c c7806c = this.f21420n;
        if (c7806c != null) {
            c7806c.m26781a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m26635h() {
        if (this.f21425s || !this.f21426t) {
            return;
        }
        try {
            C7697m.m26065a().m26085a("2000129", this.f21410d, new HashMap());
        } catch (Exception unused) {
        }
        MBBannerView mBBannerView = this.f21413g;
        if (this.f21419m != null) {
            if (this.f21420n == null) {
                this.f21420n = new C7806c(mBBannerView, this.f21428v, this.f21409c, this.f21408b, this.f21411e, this.f21421o);
            }
            this.f21420n.m26787b(this.f21423q);
            this.f21420n.m26788c(this.f21424r);
            this.f21420n.m26786a(this.f21411e, this.f21412f);
            this.f21420n.m26784a(this.f21419m);
        } else {
            m26623a("banner show failed because campain is exception");
        }
        this.f21426t = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26623a(String str) {
        BannerAdListener bannerAdListener = this.f21418l;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.f21410d, str);
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("code", "");
                hashMap.put("reason", str);
                hashMap.put("failingURL", "");
                C7697m.m26065a().m26085a("2000131", this.f21410d, hashMap);
            } catch (Exception unused) {
            }
        }
        m26652d();
    }

    /* renamed from: d */
    public final void m26652d() {
        if (this.f21425s) {
            return;
        }
        m26637i();
        m26633g();
        C7789b c7789b = new C7789b(this.f21415i + "x" + this.f21414h, this.f21416j * 1000);
        c7789b.m26682b(this.f21409c);
        c7789b.m26680a(true);
        C7804a.m26717a().m26725b(this.f21409c, this.f21408b, c7789b, this.f21429w);
    }

    /* renamed from: b */
    public final void m26649b(boolean z) {
        this.f21423q = z;
        m26639j();
        m26635h();
    }

    /* renamed from: c */
    public final void m26651c(boolean z) {
        this.f21424r = z;
        m26639j();
    }

    /* renamed from: i */
    private void m26637i() {
        MBBannerView mBBannerView = this.f21413g;
        if (mBBannerView != null) {
            if (this.f21423q && this.f21424r && !this.f21427u && !C7725an.m26334a(mBBannerView, 1)) {
                C7804a.m26717a().m26721a(3, this.f21409c, this.f21408b, new C7789b(this.f21415i + "x" + this.f21414h, this.f21416j * 1000), this.f21429w);
            } else {
                C7804a.m26717a().m26721a(2, this.f21409c, this.f21408b, null, null);
            }
            if (this.f21423q) {
                return;
            }
            C7804a.m26717a().m26721a(4, this.f21409c, this.f21408b, null, null);
            C7804a.m26717a().m26722a(this.f21408b);
        }
    }

    /* renamed from: j */
    private void m26639j() {
        m26637i();
        C7806c c7806c = this.f21420n;
        if (c7806c != null) {
            c7806c.m26787b(this.f21423q);
            this.f21420n.m26788c(this.f21424r);
        }
    }

    /* renamed from: a */
    public final void m26643a(int i2, int i3, int i4, int i5) {
        C7806c c7806c = this.f21420n;
        if (c7806c != null) {
            c7806c.m26782a(i2, i3, i4, i5);
        }
    }

    /* renamed from: e */
    public final void m26653e() {
        C7804a.m26717a().m26721a(4, this.f21409c, this.f21408b, new C7789b(this.f21415i + "x" + this.f21414h, this.f21416j * 1000), this.f21429w);
    }

    /* renamed from: f */
    public final void m26654f() {
        C7804a.m26717a().m26721a(3, this.f21409c, this.f21408b, new C7789b(this.f21415i + "x" + this.f21414h, this.f21416j * 1000), this.f21429w);
    }
}
