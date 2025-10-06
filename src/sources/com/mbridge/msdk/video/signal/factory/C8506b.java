package com.mbridge.msdk.video.signal.factory;

import android.app.Activity;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.signal.InterfaceC8394a;
import com.mbridge.msdk.video.signal.InterfaceC8409b;
import com.mbridge.msdk.video.signal.InterfaceC8410c;
import com.mbridge.msdk.video.signal.InterfaceC8503e;
import com.mbridge.msdk.video.signal.InterfaceC8504f;
import com.mbridge.msdk.video.signal.InterfaceC8508h;
import com.mbridge.msdk.video.signal.InterfaceC8509i;
import com.mbridge.msdk.video.signal.p419a.C8402h;
import com.mbridge.msdk.video.signal.p419a.C8403i;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.video.signal.p419a.C8405k;
import com.mbridge.msdk.video.signal.p419a.C8406l;
import com.mbridge.msdk.video.signal.p419a.C8407m;
import com.mbridge.msdk.video.signal.p419a.C8408n;
import java.util.List;

/* compiled from: JSFactory.java */
/* renamed from: com.mbridge.msdk.video.signal.factory.b */
/* loaded from: classes4.dex */
public final class C8506b extends C8505a {

    /* renamed from: h */
    private Activity f24319h;

    /* renamed from: i */
    private WebView f24320i;

    /* renamed from: j */
    private MBridgeVideoView f24321j;

    /* renamed from: k */
    private MBridgeContainerView f24322k;

    /* renamed from: l */
    private CampaignEx f24323l;

    /* renamed from: m */
    private MBridgeBTContainer f24324m;

    /* renamed from: n */
    private InterfaceC8410c.a f24325n;

    /* renamed from: o */
    private String f24326o;

    /* renamed from: p */
    private List<CampaignEx> f24327p;

    public C8506b(Activity activity) {
        this.f24319h = activity;
    }

    public C8506b(Activity activity, MBridgeBTContainer mBridgeBTContainer, WebView webView) {
        this.f24319h = activity;
        this.f24324m = mBridgeBTContainer;
        this.f24320i = webView;
    }

    public C8506b(Activity activity, WebView webView, MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, InterfaceC8410c.a aVar) {
        this.f24319h = activity;
        this.f24320i = webView;
        this.f24321j = mBridgeVideoView;
        this.f24322k = mBridgeContainerView;
        this.f24323l = campaignEx;
        this.f24325n = aVar;
        this.f24326o = mBridgeVideoView.getUnitId();
    }

    @Override // com.mbridge.msdk.video.signal.factory.C8505a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC8394a getActivityProxy() {
        if (this.f24320i == null) {
            return super.getActivityProxy();
        }
        if (this.f24312a == null) {
            this.f24312a = new C8402h(this.f24320i);
        }
        return this.f24312a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C8505a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC8504f getJSNotifyProxy() {
        if (this.f24320i == null) {
            return super.getJSNotifyProxy();
        }
        if (this.f24315d == null) {
            this.f24315d = new C8406l(this.f24320i);
        }
        return this.f24315d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C8505a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC8410c getJSCommon() {
        if (this.f24319h == null || this.f24323l == null) {
            return super.getJSCommon();
        }
        if (this.f24313b == null) {
            this.f24313b = new C8404j(this.f24319h, this.f24323l);
        }
        if (this.f24323l.getDynamicTempCode() == 5 && this.f24327p != null && (this.f24313b instanceof C8404j)) {
            ((C8404j) this.f24313b).m28563a(this.f24327p);
        }
        this.f24313b.mo28510a(this.f24319h);
        this.f24313b.mo28513a(this.f24326o);
        this.f24313b.mo28511a(this.f24325n);
        return this.f24313b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C8505a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC8509i getJSVideoModule() {
        if (this.f24321j == null) {
            return super.getJSVideoModule();
        }
        if (this.f24314c == null) {
            this.f24314c = new C8408n(this.f24321j);
        }
        return this.f24314c;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C8505a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC8503e getJSContainerModule() {
        if (this.f24322k == null) {
            return super.getJSContainerModule();
        }
        if (this.f24316e == null) {
            this.f24316e = new C8405k(this.f24322k);
        }
        return this.f24316e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C8505a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC8508h getIJSRewardVideoV1() {
        if (this.f24322k == null || this.f24319h == null) {
            return super.getIJSRewardVideoV1();
        }
        if (this.f24317f == null) {
            this.f24317f = new C8407m(this.f24319h, this.f24322k);
        }
        return this.f24317f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C8505a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC8409b getJSBTModule() {
        if (this.f24319h == null || this.f24324m == null) {
            return super.getJSBTModule();
        }
        if (this.f24318g == null) {
            this.f24318g = new C8403i(this.f24319h, this.f24324m);
        }
        return this.f24318g;
    }

    /* renamed from: a */
    public final void m28677a(C8404j c8404j) {
        this.f24313b = c8404j;
    }

    /* renamed from: a */
    public final void m28678a(List<CampaignEx> list) {
        this.f24327p = list;
    }
}
