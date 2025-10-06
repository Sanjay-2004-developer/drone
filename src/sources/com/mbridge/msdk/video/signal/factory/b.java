package com.mbridge.msdk.video.signal.factory;

import android.app.Activity;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.a.h;
import com.mbridge.msdk.video.signal.a.j;
import com.mbridge.msdk.video.signal.a.k;
import com.mbridge.msdk.video.signal.a.l;
import com.mbridge.msdk.video.signal.a.m;
import com.mbridge.msdk.video.signal.a.n;
import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.e;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.i;
import java.util.List;

/* compiled from: JSFactory.java */
/* loaded from: classes4.dex */
public final class b extends a {

    /* renamed from: h, reason: collision with root package name */
    private Activity f16813h;

    /* renamed from: i, reason: collision with root package name */
    private WebView f16814i;

    /* renamed from: j, reason: collision with root package name */
    private MBridgeVideoView f16815j;

    /* renamed from: k, reason: collision with root package name */
    private MBridgeContainerView f16816k;

    /* renamed from: l, reason: collision with root package name */
    private CampaignEx f16817l;

    /* renamed from: m, reason: collision with root package name */
    private MBridgeBTContainer f16818m;

    /* renamed from: n, reason: collision with root package name */
    private c.a f16819n;

    /* renamed from: o, reason: collision with root package name */
    private String f16820o;

    /* renamed from: p, reason: collision with root package name */
    private List<CampaignEx> f16821p;

    public b(Activity activity) {
        this.f16813h = activity;
    }

    public b(Activity activity, MBridgeBTContainer mBridgeBTContainer, WebView webView) {
        this.f16813h = activity;
        this.f16818m = mBridgeBTContainer;
        this.f16814i = webView;
    }

    public b(Activity activity, WebView webView, MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, c.a aVar) {
        this.f16813h = activity;
        this.f16814i = webView;
        this.f16815j = mBridgeVideoView;
        this.f16816k = mBridgeContainerView;
        this.f16817l = campaignEx;
        this.f16819n = aVar;
        this.f16820o = mBridgeVideoView.getUnitId();
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final com.mbridge.msdk.video.signal.a getActivityProxy() {
        if (this.f16814i == null) {
            return super.getActivityProxy();
        }
        if (this.f16806a == null) {
            this.f16806a = new h(this.f16814i);
        }
        return this.f16806a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final f getJSNotifyProxy() {
        if (this.f16814i == null) {
            return super.getJSNotifyProxy();
        }
        if (this.f16809d == null) {
            this.f16809d = new l(this.f16814i);
        }
        return this.f16809d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final c getJSCommon() {
        if (this.f16813h == null || this.f16817l == null) {
            return super.getJSCommon();
        }
        if (this.f16807b == null) {
            this.f16807b = new j(this.f16813h, this.f16817l);
        }
        if (this.f16817l.getDynamicTempCode() == 5 && this.f16821p != null && (this.f16807b instanceof j)) {
            ((j) this.f16807b).a(this.f16821p);
        }
        this.f16807b.a(this.f16813h);
        this.f16807b.a(this.f16820o);
        this.f16807b.a(this.f16819n);
        return this.f16807b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final i getJSVideoModule() {
        if (this.f16815j == null) {
            return super.getJSVideoModule();
        }
        if (this.f16808c == null) {
            this.f16808c = new n(this.f16815j);
        }
        return this.f16808c;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final e getJSContainerModule() {
        if (this.f16816k == null) {
            return super.getJSContainerModule();
        }
        if (this.f16810e == null) {
            this.f16810e = new k(this.f16816k);
        }
        return this.f16810e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final com.mbridge.msdk.video.signal.h getIJSRewardVideoV1() {
        if (this.f16816k == null || this.f16813h == null) {
            return super.getIJSRewardVideoV1();
        }
        if (this.f16811f == null) {
            this.f16811f = new m(this.f16813h, this.f16816k);
        }
        return this.f16811f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final com.mbridge.msdk.video.signal.b getJSBTModule() {
        if (this.f16813h == null || this.f16818m == null) {
            return super.getJSBTModule();
        }
        if (this.f16812g == null) {
            this.f16812g = new com.mbridge.msdk.video.signal.a.i(this.f16813h, this.f16818m);
        }
        return this.f16812g;
    }

    public final void a(j jVar) {
        this.f16807b = jVar;
    }

    public final void a(List<CampaignEx> list) {
        this.f16821p = list;
    }
}
