package com.mbridge.msdk.advanced.p306b;

import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;

/* compiled from: NativeAdvancedShowListenerImpl.java */
/* renamed from: com.mbridge.msdk.advanced.b.d */
/* loaded from: classes3.dex */
public final class C7323d {

    /* renamed from: a */
    private NativeAdvancedAdListener f18812a;

    /* renamed from: b */
    private CampaignEx f18813b;

    /* renamed from: c */
    private C7322c f18814c;

    public C7323d(C7322c c7322c, NativeAdvancedAdListener nativeAdvancedAdListener, CampaignEx campaignEx) {
        this.f18814c = c7322c;
        this.f18812a = nativeAdvancedAdListener;
        this.f18813b = campaignEx;
    }

    /* renamed from: a */
    public final void m24122a(MBridgeIds mBridgeIds) {
        C7322c c7322c = this.f18814c;
        if (c7322c != null) {
            c7322c.f18785a = true;
        }
        C7701q.m26133a(C7535b.m25216d().m25238g(), this.f18813b, mBridgeIds.getUnitId(), new StringBuffer("load_to=0&allow_skip=").append(this.f18814c.m24113c()).append(C7198a.i.f17665c).toString());
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18812a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLogImpression(mBridgeIds);
        }
    }

    /* renamed from: a */
    public final void m24123a(MBridgeIds mBridgeIds, String str) {
        C7701q.m26150b(C7535b.m25216d().m25238g(), this.f18813b, mBridgeIds.getUnitId(), str);
    }

    /* renamed from: b */
    public final void m24124b(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18812a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onClick(mBridgeIds);
        }
    }

    /* renamed from: c */
    public final void m24125c(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18812a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onClose(mBridgeIds);
            C7322c c7322c = this.f18814c;
            if (c7322c != null) {
                c7322c.f18785a = false;
            }
        }
    }

    /* renamed from: d */
    public final void m24126d(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18812a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLeaveApp(mBridgeIds);
        }
    }

    /* renamed from: e */
    public final void m24127e(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18812a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.showFullScreen(mBridgeIds);
        }
    }

    /* renamed from: f */
    public final void m24128f(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f18812a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.closeFullScreen(mBridgeIds);
        }
    }
}
