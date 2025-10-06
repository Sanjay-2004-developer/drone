package com.mbridge.msdk.advanced.b;

import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;

/* compiled from: NativeAdvancedShowListenerImpl.java */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private NativeAdvancedAdListener f12161a;

    /* renamed from: b, reason: collision with root package name */
    private CampaignEx f12162b;

    /* renamed from: c, reason: collision with root package name */
    private c f12163c;

    public d(c cVar, NativeAdvancedAdListener nativeAdvancedAdListener, CampaignEx campaignEx) {
        this.f12163c = cVar;
        this.f12161a = nativeAdvancedAdListener;
        this.f12162b = campaignEx;
    }

    public final void a(MBridgeIds mBridgeIds) {
        c cVar = this.f12163c;
        if (cVar != null) {
            cVar.f12141a = true;
        }
        q.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f12162b, mBridgeIds.getUnitId(), new StringBuffer("load_to=0&allow_skip=").append(this.f12163c.c()).append(a.i.f11174c).toString());
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12161a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLogImpression(mBridgeIds);
        }
    }

    public final void a(MBridgeIds mBridgeIds, String str) {
        q.b(com.mbridge.msdk.foundation.controller.b.d().g(), this.f12162b, mBridgeIds.getUnitId(), str);
    }

    public final void b(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12161a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onClick(mBridgeIds);
        }
    }

    public final void c(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12161a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onClose(mBridgeIds);
            c cVar = this.f12163c;
            if (cVar != null) {
                cVar.f12141a = false;
            }
        }
    }

    public final void d(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12161a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLeaveApp(mBridgeIds);
        }
    }

    public final void e(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12161a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.showFullScreen(mBridgeIds);
        }
    }

    public final void f(MBridgeIds mBridgeIds) {
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12161a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.closeFullScreen(mBridgeIds);
        }
    }
}
