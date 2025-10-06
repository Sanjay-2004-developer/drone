package com.mbridge.msdk.advanced.b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import java.util.ArrayList;

/* compiled from: NativeAdvancedLoadListenerImpl.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private NativeAdvancedAdListener f12135a;

    /* renamed from: b, reason: collision with root package name */
    private c f12136b;

    /* renamed from: c, reason: collision with root package name */
    private String f12137c;

    /* renamed from: d, reason: collision with root package name */
    private String f12138d;

    /* renamed from: e, reason: collision with root package name */
    private MBridgeIds f12139e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.f12136b = cVar;
        this.f12139e = mBridgeIds;
        this.f12137c = mBridgeIds.getUnitId();
    }

    public final void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f12135a = nativeAdvancedAdListener;
    }

    public final void a(String str) {
        this.f12138d = str;
    }

    public final void a(CampaignEx campaignEx, int i2) {
        c cVar;
        c cVar2 = this.f12136b;
        if (cVar2 == null || !cVar2.a() || campaignEx == null) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12135a;
        if (nativeAdvancedAdListener != null && this.f12136b != null) {
            nativeAdvancedAdListener.onLoadSuccessed(this.f12139e);
        }
        this.f12136b.a(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        q.a(com.mbridge.msdk.foundation.controller.b.d().g(), arrayList, this.f12137c, campaignEx.isBidCampaign());
        if (i2 != 2 || (cVar = this.f12136b) == null) {
            return;
        }
        cVar.a(campaignEx, true);
    }

    public final void a(e eVar, int i2, CampaignEx campaignEx) {
        c cVar = this.f12136b;
        if (cVar == null || !cVar.a()) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12135a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f12139e, eVar != null ? eVar.d() : "");
        }
        this.f12136b.a(false);
        q.a(com.mbridge.msdk.foundation.controller.b.d().g(), eVar, this.f12137c, !TextUtils.isEmpty(this.f12138d), campaignEx);
    }

    public final void a(e eVar, int i2) {
        c cVar = this.f12136b;
        if (cVar == null || !cVar.a()) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f12135a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f12139e, eVar != null ? eVar.d() : "");
        }
        this.f12136b.a(false);
        q.a(com.mbridge.msdk.foundation.controller.b.d().g(), eVar, this.f12137c, !TextUtils.isEmpty(this.f12138d), (CampaignEx) null);
    }
}
