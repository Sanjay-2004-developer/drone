package com.mbridge.msdk.splash.d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;

/* compiled from: SplashLoadListenerImpl.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private MBSplashLoadListener f15675a;

    /* renamed from: b, reason: collision with root package name */
    private c f15676b;

    /* renamed from: c, reason: collision with root package name */
    private String f15677c;

    /* renamed from: d, reason: collision with root package name */
    private String f15678d;

    /* renamed from: e, reason: collision with root package name */
    private MBridgeIds f15679e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.f15676b = cVar;
        this.f15679e = mBridgeIds;
        if (mBridgeIds != null) {
            this.f15677c = mBridgeIds.getUnitId();
        }
    }

    public final void a(MBSplashLoadListener mBSplashLoadListener) {
        this.f15675a = mBSplashLoadListener;
    }

    public final void a(String str) {
        this.f15678d = str;
    }

    public final void a(CampaignEx campaignEx, int i2) {
        c cVar;
        c cVar2 = this.f15676b;
        if (cVar2 == null || !cVar2.a() || campaignEx == null) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f15675a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadSuccessed(this.f15679e, i2);
            this.f15675a.isSupportZoomOut(this.f15679e, campaignEx.getFlb() == 1);
        }
        this.f15676b.a(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        q.a(com.mbridge.msdk.foundation.controller.b.d().g(), arrayList, this.f15677c, campaignEx.isBidCampaign());
        if (i2 != 2 || (cVar = this.f15676b) == null) {
            return;
        }
        cVar.a(campaignEx, 0, true);
    }

    public final void a(e eVar, int i2, CampaignEx campaignEx) {
        c cVar = this.f15676b;
        if (cVar == null || !cVar.a()) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f15675a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadFailed(this.f15679e, eVar != null ? eVar.d() : "", i2);
        }
        this.f15676b.a(false);
        q.a(com.mbridge.msdk.foundation.controller.b.d().g(), eVar, this.f15677c, !TextUtils.isEmpty(this.f15678d), campaignEx);
    }

    public final void a(String str, int i2) {
        c cVar = this.f15676b;
        if (cVar == null || !cVar.a()) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f15675a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadFailed(this.f15679e, str, i2);
        }
        this.f15676b.a(false);
        q.a(com.mbridge.msdk.foundation.controller.b.d().g(), new e(1, str), this.f15677c, true ^ TextUtils.isEmpty(this.f15678d), (CampaignEx) null);
    }
}
