package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C2951n;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.C2917f;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.multipro.p275b.C3137a;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* compiled from: PAGFeedNativeVideoAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.b */
/* loaded from: classes2.dex */
public class C2677b extends C2685h implements InterfaceC1930c.c, InterfaceC1930c.d, C3137a.a {

    /* renamed from: h */
    private InterfaceC2678c f9359h;

    /* renamed from: i */
    private final C3137a f9360i;

    /* renamed from: j */
    private boolean f9361j;

    /* renamed from: k */
    private boolean f9362k;

    /* renamed from: l */
    private AdSlot f9363l;

    /* renamed from: m */
    private long f9364m;

    public C2677b(Context context, AbstractC2944q abstractC2944q, int i2, AdSlot adSlot) {
        super(context, abstractC2944q, i2, true);
        this.f9361j = false;
        this.f9362k = true;
        this.f9392e = i2;
        this.f9363l = adSlot;
        this.f9360i = new C3137a();
        m14073a(this.f9393f);
        mo14075a("embeded_ad");
        this.f9391d.m14045a(this);
    }

    public C2677b(Context context, AbstractC2944q abstractC2944q, int i2, AdSlot adSlot, C2676a c2676a, C2951n c2951n) {
        super(context, abstractC2944q, i2, false);
        this.f9361j = false;
        this.f9362k = true;
        this.f9391d = c2676a;
        this.f9388a = c2951n;
        this.f9392e = i2;
        this.f9363l = adSlot;
        this.f9360i = new C3137a();
        m14073a(this.f9393f);
        mo14075a("embeded_ad");
        c2676a.m14045a(this);
    }

    /* renamed from: f */
    public View m14076f() {
        NativeVideoTsView nativeVideoTsView;
        if (this.f9389b != null && this.f9390c != null) {
            if (AbstractC2944q.m16212c(this.f9389b)) {
                try {
                    nativeVideoTsView = new NativeVideoTsView(this.f9390c, this.f9389b, this.f9388a.m16534a());
                    if (this.f9389b != null && this.f9389b.mo16320at()) {
                        C2917f m17217a = nativeVideoTsView.m17217a((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        if (this.f9391d != null) {
                            this.f9391d.m14049a(m17217a);
                        }
                    }
                    this.f9388a.m16537a(nativeVideoTsView.getNativeVideoController());
                    if (this.f9391d != null) {
                        this.f9391d.m14050a(nativeVideoTsView);
                    }
                    nativeVideoTsView.setVideoAdClickListenerTTNativeAd(this);
                    nativeVideoTsView.setAdCreativeClickListener(new NativeVideoTsView.InterfaceC3025a() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.b.1
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.InterfaceC3025a
                        /* renamed from: a */
                        public void mo14078a(View view, int i2) {
                            if (C2677b.this.f9388a != null) {
                                C2677b.this.f9388a.m16535a(view, i2);
                            }
                        }
                    });
                    nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.InterfaceC3026b() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.b.2
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.InterfaceC3026b
                        /* renamed from: a */
                        public void mo14079a(boolean z, long j2, long j3, long j4, boolean z2) {
                            C2677b.this.f9360i.f12961a = z;
                            C2677b.this.f9360i.f12965e = j2;
                            C2677b.this.f9360i.f12966f = j3;
                            C2677b.this.f9360i.f12967g = j4;
                            C2677b.this.f9360i.f12964d = z2;
                        }
                    });
                    nativeVideoTsView.setVideoAdLoadListener(this);
                    nativeVideoTsView.setVideoAdInteractionListener(this);
                    if (5 == this.f9392e) {
                        nativeVideoTsView.setIsAutoPlay(this.f9361j ? this.f9363l.isAutoPlay() : this.f9362k);
                    } else {
                        nativeVideoTsView.setIsAutoPlay(this.f9362k);
                    }
                    nativeVideoTsView.setIsQuiet(C2985o.m16727d().mo16881c(String.valueOf(this.f9393f)));
                } catch (Exception e2) {
                    ApmHelper.reportCustomError("", "getAdView null", e2);
                }
                if (!AbstractC2944q.m16212c(this.f9389b) && nativeVideoTsView != null && nativeVideoTsView.m17219a(0L, true, false)) {
                    return nativeVideoTsView;
                }
                ApmHelper.reportCustomError(this.f9389b.mo16304ad() + "," + nativeVideoTsView, "getAdView null", new RuntimeException());
            }
            nativeVideoTsView = null;
            if (!AbstractC2944q.m16212c(this.f9389b)) {
            }
            ApmHelper.reportCustomError(this.f9389b.mo16304ad() + "," + nativeVideoTsView, "getAdView null", new RuntimeException());
        }
        return null;
    }

    /* renamed from: a */
    private void m14073a(int i2) {
        int mo16875b = C2985o.m16727d().mo16875b(i2);
        int m13509c = C2531o.m13509c(C2985o.m16723a());
        if (3 == mo16875b) {
            this.f9361j = false;
            this.f9362k = false;
        } else if (1 == mo16875b && C3164ac.m18302d(m13509c)) {
            this.f9361j = false;
            this.f9362k = true;
        } else if (2 == mo16875b) {
            if (C3164ac.m18306e(m13509c) || C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c)) {
                this.f9361j = false;
                this.f9362k = true;
            }
        } else if (4 == mo16875b) {
            this.f9361j = true;
        } else if (5 == mo16875b && (C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c))) {
            this.f9362k = true;
        }
        if (this.f9391d != null) {
            this.f9391d.m14051a(this.f9361j);
        }
    }

    /* renamed from: a */
    public void m14074a(InterfaceC2678c interfaceC2678c) {
        this.f9359h = interfaceC2678c;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.d
    /* renamed from: g_ */
    public void mo10678g_() {
        InterfaceC2678c interfaceC2678c = this.f9359h;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14067a(this);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.d
    /* renamed from: a */
    public void mo10677a(int i2, int i3) {
        InterfaceC2678c interfaceC2678c = this.f9359h;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14065a(i2, i3);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: a_ */
    public void mo10673a_() {
        InterfaceC2678c interfaceC2678c = this.f9359h;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14068b(this);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: d_ */
    public void mo10674d_() {
        InterfaceC2678c interfaceC2678c = this.f9359h;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14069c(this);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: e_ */
    public void mo10675e_() {
        InterfaceC2678c interfaceC2678c = this.f9359h;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14070d(this);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: a */
    public void mo10672a(long j2, long j3) {
        this.f9364m = j2;
        InterfaceC2678c interfaceC2678c = this.f9359h;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14066a(j2, j3);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: f_ */
    public void mo10676f_() {
        InterfaceC2678c interfaceC2678c = this.f9359h;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14071e(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.p275b.C3137a.a
    /* renamed from: g */
    public C3137a mo14077g() {
        return this.f9360i;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.C2685h
    /* renamed from: a */
    protected void mo14075a(String str) {
        super.mo14075a(str);
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.C2685h, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        if (this.f9391d != null) {
            this.f9391d.m14062l();
        }
    }
}
