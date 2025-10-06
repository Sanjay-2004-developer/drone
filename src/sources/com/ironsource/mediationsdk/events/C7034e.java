package com.ironsource.mediationsdk.events;

import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.events.AbstractC7031b;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7303d;

/* renamed from: com.ironsource.mediationsdk.events.e */
/* loaded from: classes3.dex */
public class C7034e extends AbstractC7031b {

    /* renamed from: R */
    private static C7034e f15739R;

    /* renamed from: P */
    private String f15740P;

    /* renamed from: Q */
    private final InterfaceC7303d f15741Q = C7304e.m23953e().mo23948b();

    private C7034e() {
        this.f15675H = "ironbeast";
        this.f15674G = 2;
        this.f15676I = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
        this.f15740P = "";
    }

    /* renamed from: i */
    public static synchronized C7034e m21481i() {
        C7034e c7034e;
        synchronized (C7034e.class) {
            if (f15739R == null) {
                C7034e c7034e2 = new C7034e();
                f15739R = c7034e2;
                c7034e2.m21466e();
            }
            c7034e = f15739R;
        }
        return c7034e;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: c */
    protected int mo21460c(C6924b c6924b) {
        InterfaceC7303d interfaceC7303d;
        IronSource.AD_UNIT ad_unit;
        int m21467f = m21467f(c6924b.m20692c());
        if (m21467f == AbstractC7031b.e.BANNER.m21475a()) {
            interfaceC7303d = this.f15741Q;
            ad_unit = IronSource.AD_UNIT.BANNER;
        } else if (m21467f == AbstractC7031b.e.NATIVE_AD.m21475a()) {
            interfaceC7303d = this.f15741Q;
            ad_unit = IronSource.AD_UNIT.NATIVE_AD;
        } else {
            interfaceC7303d = this.f15741Q;
            ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        }
        return interfaceC7303d.mo23949a(ad_unit);
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: d */
    protected void mo21463d() {
        this.f15677J.add(2001);
        this.f15677J.add(2002);
        this.f15677J.add(2003);
        this.f15677J.add(2004);
        this.f15677J.add(2200);
        this.f15677J.add(2213);
        this.f15677J.add(2211);
        this.f15677J.add(2212);
        this.f15677J.add(3001);
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_LOAD_ERROR));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_RELOAD));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS));
        this.f15677J.add(3002);
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD));
        this.f15677J.add(3005);
        this.f15677J.add(3300);
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD_ERROR));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS));
        this.f15677J.add(3009);
        this.f15677J.add(Integer.valueOf(IronSourceConstants.NT_LOAD));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.NT_CALLBACK_LOAD_ERROR));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_LOAD));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_LOAD_SUCCESS));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_LOAD_ERROR));
        this.f15677J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_SHOW));
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: d */
    protected boolean mo21464d(C6924b c6924b) {
        int m20692c = c6924b.m20692c();
        return m20692c == 2004 || m20692c == 2005 || m20692c == 2204 || m20692c == 2301 || m20692c == 2300 || m20692c == 3009 || m20692c == 3502 || m20692c == 3501 || m20692c == 4005 || m20692c == 4009 || m20692c == 4502 || m20692c == 4501;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: e */
    protected String mo21465e(int i2) {
        return this.f15740P;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: f */
    protected void mo21468f(C6924b c6924b) {
        this.f15740P = c6924b.m20691b().optString("placement");
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: j */
    protected boolean mo21472j(C6924b c6924b) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: k */
    protected boolean mo21473k(C6924b c6924b) {
        return false;
    }
}
