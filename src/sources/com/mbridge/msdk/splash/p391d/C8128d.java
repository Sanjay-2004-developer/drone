package com.mbridge.msdk.splash.p391d;

import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.splash.p387a.C8117b;
import com.mbridge.msdk.splash.p392e.C8129a;

/* compiled from: SplashShowListenerImpl.java */
/* renamed from: com.mbridge.msdk.splash.d.d */
/* loaded from: classes3.dex */
public final class C8128d {

    /* renamed from: a */
    private MBSplashShowListener f22891a;

    /* renamed from: b */
    private CampaignEx f22892b;

    /* renamed from: c */
    private C8127c f22893c;

    public C8128d(C8127c c8127c, MBSplashShowListener mBSplashShowListener, CampaignEx campaignEx) {
        this.f22893c = c8127c;
        this.f22891a = mBSplashShowListener;
        this.f22892b = campaignEx;
    }

    /* renamed from: a */
    public final void m27784a(MBridgeIds mBridgeIds) {
        C8127c c8127c = this.f22893c;
        if (c8127c != null) {
            c8127c.f22858a = true;
        }
        C7701q.m26133a(C7535b.m25216d().m25238g(), this.f22892b, mBridgeIds.getUnitId(), new StringBuffer("load_to=").append(this.f22893c.m27762b()).append("&allow_skip=").append(this.f22893c.m27771c() ? 1 : 0).append("&countdown=").append(this.f22893c.m27773d()).append(C7198a.i.f17665c).toString());
        MBSplashShowListener mBSplashShowListener = this.f22891a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowSuccessed(mBridgeIds);
        }
    }

    /* renamed from: a */
    public final void m27788a(MBridgeIds mBridgeIds, String str) {
        C8127c c8127c = this.f22893c;
        if (c8127c != null) {
            c8127c.f22858a = false;
        }
        C7701q.m26150b(C7535b.m25216d().m25238g(), this.f22892b, mBridgeIds.getUnitId(), str);
        MBSplashShowListener mBSplashShowListener = this.f22891a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(mBridgeIds, str);
        }
    }

    /* renamed from: b */
    public final void m27789b(MBridgeIds mBridgeIds) {
        MBSplashShowListener mBSplashShowListener = this.f22891a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onAdClicked(mBridgeIds);
        }
    }

    /* renamed from: a */
    public final void m27785a(MBridgeIds mBridgeIds, int i2) {
        C8117b m27561a;
        MBSplashShowListener mBSplashShowListener = this.f22891a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onDismiss(mBridgeIds, i2);
        }
        C8127c c8127c = this.f22893c;
        if (c8127c != null) {
            c8127c.f22858a = false;
        }
        if (i2 == 6 || i2 == 4 || i2 == 5) {
            CampaignEx campaignEx = this.f22892b;
            String unitId = mBridgeIds.getUnitId();
            if (campaignEx != null) {
                try {
                    m27561a = C8117b.m27559a().m27564b(unitId).m27567d(campaignEx.getRequestId()).m27570g(campaignEx.getRequestIdNotice()).m27566c(campaignEx.getId()).m27568e(campaignEx.getCreativeId() + "").m27561a(campaignEx.isBidCampaign());
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            } else {
                m27561a = null;
            }
            C8129a.m27796a(m27561a, unitId, i2);
        }
    }

    /* renamed from: a */
    public final void m27787a(MBridgeIds mBridgeIds, long j2) {
        MBSplashShowListener mBSplashShowListener = this.f22891a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onAdTick(mBridgeIds, j2);
        }
    }

    /* renamed from: a */
    public final void m27786a(MBridgeIds mBridgeIds, int i2, int i3, int i4) {
        MBSplashShowListener mBSplashShowListener = this.f22891a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onZoomOutPlayStart(mBridgeIds);
        }
        try {
            C7701q.m26133a(C7535b.m25216d().m25238g(), this.f22892b, mBridgeIds.getUnitId(), "flb_size=" + i3 + "x" + i2 + "&flb_type=" + i4 + C7198a.i.f17665c);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }
}
