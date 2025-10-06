package com.ironsource.mediationsdk.events;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.events.b;
import com.ironsource.mediationsdk.utils.IronSourceConstants;

/* loaded from: classes3.dex */
public class e extends b {
    private static e R;
    private String P;
    private final com.ironsource.services.d Q = com.ironsource.services.e.e().b();

    private e() {
        this.H = "ironbeast";
        this.G = 2;
        this.I = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
        this.P = "";
    }

    public static synchronized e i() {
        e eVar;
        synchronized (e.class) {
            if (R == null) {
                e eVar2 = new e();
                R = eVar2;
                eVar2.e();
            }
            eVar = R;
        }
        return eVar;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected int c(com.ironsource.eventsmodule.b bVar) {
        com.ironsource.services.d dVar;
        IronSource.AD_UNIT ad_unit;
        int f2 = f(bVar.c());
        if (f2 == b.e.BANNER.a()) {
            dVar = this.Q;
            ad_unit = IronSource.AD_UNIT.BANNER;
        } else if (f2 == b.e.NATIVE_AD.a()) {
            dVar = this.Q;
            ad_unit = IronSource.AD_UNIT.NATIVE_AD;
        } else {
            dVar = this.Q;
            ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        }
        return dVar.a(ad_unit);
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected void d() {
        this.J.add(2001);
        this.J.add(2002);
        this.J.add(2003);
        this.J.add(2004);
        this.J.add(2200);
        this.J.add(2213);
        this.J.add(2211);
        this.J.add(2212);
        this.J.add(3001);
        this.J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_LOAD_ERROR));
        this.J.add(Integer.valueOf(IronSourceConstants.BN_RELOAD));
        this.J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR));
        this.J.add(Integer.valueOf(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS));
        this.J.add(3002);
        this.J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD));
        this.J.add(3005);
        this.J.add(3300);
        this.J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS));
        this.J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_RELOAD_ERROR));
        this.J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS));
        this.J.add(Integer.valueOf(IronSourceConstants.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS));
        this.J.add(3009);
        this.J.add(Integer.valueOf(IronSourceConstants.NT_LOAD));
        this.J.add(Integer.valueOf(IronSourceConstants.NT_CALLBACK_LOAD_ERROR));
        this.J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_LOAD));
        this.J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_LOAD_SUCCESS));
        this.J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_LOAD_ERROR));
        this.J.add(Integer.valueOf(IronSourceConstants.NT_INSTANCE_SHOW));
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean d(com.ironsource.eventsmodule.b bVar) {
        int c2 = bVar.c();
        return c2 == 2004 || c2 == 2005 || c2 == 2204 || c2 == 2301 || c2 == 2300 || c2 == 3009 || c2 == 3502 || c2 == 3501 || c2 == 4005 || c2 == 4009 || c2 == 4502 || c2 == 4501;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected String e(int i2) {
        return this.P;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected void f(com.ironsource.eventsmodule.b bVar) {
        this.P = bVar.b().optString("placement");
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean j(com.ironsource.eventsmodule.b bVar) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.events.b
    protected boolean k(com.ironsource.eventsmodule.b bVar) {
        return false;
    }
}
