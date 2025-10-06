package com.mbridge.msdk.splash.p391d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;

/* compiled from: SplashLoadListenerImpl.java */
/* renamed from: com.mbridge.msdk.splash.d.b */
/* loaded from: classes3.dex */
public final class C8126b {

    /* renamed from: a */
    private MBSplashLoadListener f22848a;

    /* renamed from: b */
    private C8127c f22849b;

    /* renamed from: c */
    private String f22850c;

    /* renamed from: d */
    private String f22851d;

    /* renamed from: e */
    private MBridgeIds f22852e;

    public C8126b(C8127c c8127c, MBridgeIds mBridgeIds) {
        this.f22849b = c8127c;
        this.f22852e = mBridgeIds;
        if (mBridgeIds != null) {
            this.f22850c = mBridgeIds.getUnitId();
        }
    }

    /* renamed from: a */
    public final void m27739a(MBSplashLoadListener mBSplashLoadListener) {
        this.f22848a = mBSplashLoadListener;
    }

    /* renamed from: a */
    public final void m27740a(String str) {
        this.f22851d = str;
    }

    /* renamed from: a */
    public final void m27737a(CampaignEx campaignEx, int i2) {
        C8127c c8127c;
        C8127c c8127c2 = this.f22849b;
        if (c8127c2 == null || !c8127c2.m27761a() || campaignEx == null) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f22848a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadSuccessed(this.f22852e, i2);
            this.f22848a.isSupportZoomOut(this.f22852e, campaignEx.getFlb() == 1);
        }
        this.f22849b.m27760a(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        C7701q.m26143a(C7535b.m25216d().m25238g(), arrayList, this.f22850c, campaignEx.isBidCampaign());
        if (i2 != 2 || (c8127c = this.f22849b) == null) {
            return;
        }
        c8127c.m27754a(campaignEx, 0, true);
    }

    /* renamed from: a */
    public final void m27738a(C7592e c7592e, int i2, CampaignEx campaignEx) {
        C8127c c8127c = this.f22849b;
        if (c8127c == null || !c8127c.m27761a()) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f22848a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadFailed(this.f22852e, c7592e != null ? c7592e.m25471d() : "", i2);
        }
        this.f22849b.m27760a(false);
        C7701q.m26137a(C7535b.m25216d().m25238g(), c7592e, this.f22850c, !TextUtils.isEmpty(this.f22851d), campaignEx);
    }

    /* renamed from: a */
    public final void m27741a(String str, int i2) {
        C8127c c8127c = this.f22849b;
        if (c8127c == null || !c8127c.m27761a()) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f22848a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadFailed(this.f22852e, str, i2);
        }
        this.f22849b.m27760a(false);
        C7701q.m26137a(C7535b.m25216d().m25238g(), new C7592e(1, str), this.f22850c, true ^ TextUtils.isEmpty(this.f22851d), (CampaignEx) null);
    }
}
