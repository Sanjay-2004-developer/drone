package com.ironsource.mediationsdk.events;

import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.events.AbstractC7031b;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7303d;

/* renamed from: com.ironsource.mediationsdk.events.i */
/* loaded from: classes3.dex */
public class C7038i extends AbstractC7031b {

    /* renamed from: R */
    private static C7038i f15748R;

    /* renamed from: P */
    private String f15749P;

    /* renamed from: Q */
    private final InterfaceC7303d f15750Q = C7304e.m23953e().mo23948b();

    private C7038i() {
        this.f15675H = "outcome";
        this.f15674G = 3;
        this.f15676I = IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
        this.f15749P = "";
    }

    /* renamed from: i */
    public static synchronized C7038i m21482i() {
        C7038i c7038i;
        synchronized (C7038i.class) {
            if (f15748R == null) {
                C7038i c7038i2 = new C7038i();
                f15748R = c7038i2;
                c7038i2.m21466e();
            }
            c7038i = f15748R;
        }
        return c7038i;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: c */
    protected int mo21460c(C6924b c6924b) {
        return this.f15750Q.mo23949a(m21467f(c6924b.m20692c()) == AbstractC7031b.e.OFFERWALL.m21475a() ? IronSource.AD_UNIT.OFFERWALL : IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: d */
    protected void mo21463d() {
        this.f15677J.add(1000);
        this.f15677J.add(1001);
        this.f15677J.add(1002);
        this.f15677J.add(1003);
        this.f15677J.add(1200);
        this.f15677J.add(Integer.valueOf(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE));
        this.f15677J.add(1210);
        this.f15677J.add(1211);
        this.f15677J.add(Integer.valueOf(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON));
        this.f15677J.add(1213);
        this.f15677J.add(Integer.valueOf(IronSourceConstants.RV_MEDIATION_LOAD_ERROR));
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: d */
    protected boolean mo21464d(C6924b c6924b) {
        int m20692c = c6924b.m20692c();
        return m20692c == 14 || m20692c == 514 || m20692c == 305 || m20692c == 1003 || m20692c == 1005 || m20692c == 1203 || m20692c == 1010 || m20692c == 1301 || m20692c == 1302;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: e */
    protected String mo21465e(int i2) {
        return (i2 == 15 || (i2 >= 300 && i2 < 400)) ? this.f15749P : "";
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: f */
    protected void mo21468f(C6924b c6924b) {
        if (c6924b.m20692c() == 15 || (c6924b.m20692c() >= 300 && c6924b.m20692c() < 400)) {
            this.f15749P = c6924b.m20691b().optString("placement");
        }
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: j */
    protected boolean mo21472j(C6924b c6924b) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7031b
    /* renamed from: k */
    protected boolean mo21473k(C6924b c6924b) {
        return c6924b.m20692c() == 305;
    }
}
