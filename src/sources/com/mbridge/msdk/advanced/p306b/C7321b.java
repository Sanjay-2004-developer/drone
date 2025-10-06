package com.mbridge.msdk.advanced.p306b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import java.util.ArrayList;

/* compiled from: NativeAdvancedLoadListenerImpl.java */
/* renamed from: com.mbridge.msdk.advanced.b.b */
/* loaded from: classes3.dex */
public final class C7321b {

    /* renamed from: a */
    private NativeAdvancedAdListener f18772a;

    /* renamed from: b */
    private C7322c f18773b;

    /* renamed from: c */
    private String f18774c;

    /* renamed from: d */
    private String f18775d;

    /* renamed from: e */
    private MBridgeIds f18776e;

    public C7321b(C7322c c7322c, MBridgeIds mBridgeIds) {
        this.f18773b = c7322c;
        this.f18776e = mBridgeIds;
        this.f18774c = mBridgeIds.getUnitId();
    }

    /* renamed from: a */
    public final void m24086a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f18772a = nativeAdvancedAdListener;
    }

    /* renamed from: a */
    public final void m24087a(String str) {
        this.f18775d = str;
    }

    /* renamed from: a */
    public final void m24083a(CampaignEx campaignEx, int i2) {
        C7322c c7322c;
        C7322c c7322c2 = this.f18773b;
        if (c7322c2 == null || !c7322c2.m24109a() || campaignEx == null) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18772a;
        if (nativeAdvancedAdListener != null && this.f18773b != null) {
            nativeAdvancedAdListener.onLoadSuccessed(this.f18776e);
        }
        this.f18773b.m24108a(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        C7701q.m26143a(C7535b.m25216d().m25238g(), arrayList, this.f18774c, campaignEx.isBidCampaign());
        if (i2 != 2 || (c7322c = this.f18773b) == null) {
            return;
        }
        c7322c.m24104a(campaignEx, true);
    }

    /* renamed from: a */
    public final void m24085a(C7592e c7592e, int i2, CampaignEx campaignEx) {
        C7322c c7322c = this.f18773b;
        if (c7322c == null || !c7322c.m24109a()) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18772a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f18776e, c7592e != null ? c7592e.m25471d() : "");
        }
        this.f18773b.m24108a(false);
        C7701q.m26137a(C7535b.m25216d().m25238g(), c7592e, this.f18774c, !TextUtils.isEmpty(this.f18775d), campaignEx);
    }

    /* renamed from: a */
    public final void m24084a(C7592e c7592e, int i2) {
        C7322c c7322c = this.f18773b;
        if (c7322c == null || !c7322c.m24109a()) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18772a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f18776e, c7592e != null ? c7592e.m25471d() : "");
        }
        this.f18773b.m24108a(false);
        C7701q.m26137a(C7535b.m25216d().m25238g(), c7592e, this.f18774c, !TextUtils.isEmpty(this.f18775d), (CampaignEx) null);
    }
}
