package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* compiled from: PAGFeedNativeVideoAdImpl.java */
/* loaded from: classes2.dex */
public class b extends h implements c.InterfaceC0098c, c.d, a.InterfaceC0153a {

    /* renamed from: h, reason: collision with root package name */
    private c f4538h;

    /* renamed from: i, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.multipro.b.a f4539i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4540j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4541k;

    /* renamed from: l, reason: collision with root package name */
    private AdSlot f4542l;

    /* renamed from: m, reason: collision with root package name */
    private long f4543m;

    public b(Context context, q qVar, int i2, AdSlot adSlot) {
        super(context, qVar, i2, true);
        this.f4540j = false;
        this.f4541k = true;
        this.f4571e = i2;
        this.f4542l = adSlot;
        this.f4539i = new com.bytedance.sdk.openadsdk.multipro.b.a();
        a(this.f4572f);
        a("embeded_ad");
        this.f4570d.a(this);
    }

    public b(Context context, q qVar, int i2, AdSlot adSlot, a aVar, n nVar) {
        super(context, qVar, i2, false);
        this.f4540j = false;
        this.f4541k = true;
        this.f4570d = aVar;
        this.f4567a = nVar;
        this.f4571e = i2;
        this.f4542l = adSlot;
        this.f4539i = new com.bytedance.sdk.openadsdk.multipro.b.a();
        a(this.f4572f);
        a("embeded_ad");
        aVar.a(this);
    }

    public View f() {
        NativeVideoTsView nativeVideoTsView;
        if (this.f4568b != null && this.f4569c != null) {
            if (q.c(this.f4568b)) {
                try {
                    nativeVideoTsView = new NativeVideoTsView(this.f4569c, this.f4568b, this.f4567a.a());
                    if (this.f4568b != null && this.f4568b.at()) {
                        com.bytedance.sdk.openadsdk.core.g.f a2 = nativeVideoTsView.a((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        if (this.f4570d != null) {
                            this.f4570d.a(a2);
                        }
                    }
                    this.f4567a.a(nativeVideoTsView.getNativeVideoController());
                    if (this.f4570d != null) {
                        this.f4570d.a(nativeVideoTsView);
                    }
                    nativeVideoTsView.setVideoAdClickListenerTTNativeAd(this);
                    nativeVideoTsView.setAdCreativeClickListener(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.b.1
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                        public void a(View view, int i2) {
                            if (b.this.f4567a != null) {
                                b.this.f4567a.a(view, i2);
                            }
                        }
                    });
                    nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.b() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.b.2
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.b
                        public void a(boolean z, long j2, long j3, long j4, boolean z2) {
                            b.this.f4539i.f7593a = z;
                            b.this.f4539i.f7597e = j2;
                            b.this.f4539i.f7598f = j3;
                            b.this.f4539i.f7599g = j4;
                            b.this.f4539i.f7596d = z2;
                        }
                    });
                    nativeVideoTsView.setVideoAdLoadListener(this);
                    nativeVideoTsView.setVideoAdInteractionListener(this);
                    if (5 == this.f4571e) {
                        nativeVideoTsView.setIsAutoPlay(this.f4540j ? this.f4542l.isAutoPlay() : this.f4541k);
                    } else {
                        nativeVideoTsView.setIsAutoPlay(this.f4541k);
                    }
                    nativeVideoTsView.setIsQuiet(o.d().c(String.valueOf(this.f4572f)));
                } catch (Exception e2) {
                    ApmHelper.reportCustomError("", "getAdView null", e2);
                }
                if (!q.c(this.f4568b) && nativeVideoTsView != null && nativeVideoTsView.a(0L, true, false)) {
                    return nativeVideoTsView;
                }
                ApmHelper.reportCustomError(this.f4568b.ad() + "," + nativeVideoTsView, "getAdView null", new RuntimeException());
            }
            nativeVideoTsView = null;
            if (!q.c(this.f4568b)) {
            }
            ApmHelper.reportCustomError(this.f4568b.ad() + "," + nativeVideoTsView, "getAdView null", new RuntimeException());
        }
        return null;
    }

    private void a(int i2) {
        int b2 = o.d().b(i2);
        int c2 = com.bytedance.sdk.component.utils.o.c(o.a());
        if (3 == b2) {
            this.f4540j = false;
            this.f4541k = false;
        } else if (1 == b2 && ac.d(c2)) {
            this.f4540j = false;
            this.f4541k = true;
        } else if (2 == b2) {
            if (ac.e(c2) || ac.d(c2) || ac.f(c2)) {
                this.f4540j = false;
                this.f4541k = true;
            }
        } else if (4 == b2) {
            this.f4540j = true;
        } else if (5 == b2 && (ac.d(c2) || ac.f(c2))) {
            this.f4541k = true;
        }
        if (this.f4570d != null) {
            this.f4570d.a(this.f4540j);
        }
    }

    public void a(c cVar) {
        this.f4538h = cVar;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.d
    public void g_() {
        c cVar = this.f4538h;
        if (cVar != null) {
            cVar.a(this);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.d
    public void a(int i2, int i3) {
        c cVar = this.f4538h;
        if (cVar != null) {
            cVar.a(i2, i3);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.InterfaceC0098c
    public void a_() {
        c cVar = this.f4538h;
        if (cVar != null) {
            cVar.b(this);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.InterfaceC0098c
    public void d_() {
        c cVar = this.f4538h;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.InterfaceC0098c
    public void e_() {
        c cVar = this.f4538h;
        if (cVar != null) {
            cVar.d(this);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.InterfaceC0098c
    public void a(long j2, long j3) {
        this.f4543m = j2;
        c cVar = this.f4538h;
        if (cVar != null) {
            cVar.a(j2, j3);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.InterfaceC0098c
    public void f_() {
        c cVar = this.f4538h;
        if (cVar != null) {
            cVar.e(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.b.a.InterfaceC0153a
    public com.bytedance.sdk.openadsdk.multipro.b.a g() {
        return this.f4539i;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.h
    protected void a(String str) {
        super.a(str);
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.h, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        if (this.f4570d != null) {
            this.f4570d.l();
        }
    }
}
