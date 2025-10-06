package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: RewardFullExpressVideoLayout.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    com.com.bytedance.overseas.sdk.a.c f5726a;

    /* renamed from: b, reason: collision with root package name */
    Handler f5727b;

    /* renamed from: c, reason: collision with root package name */
    boolean f5728c = false;

    /* renamed from: d, reason: collision with root package name */
    boolean f5729d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f5730e = false;

    /* renamed from: f, reason: collision with root package name */
    private final Activity f5731f;

    /* renamed from: g, reason: collision with root package name */
    private final q f5732g;

    /* renamed from: h, reason: collision with root package name */
    private final String f5733h;

    /* renamed from: i, reason: collision with root package name */
    private FullRewardExpressView f5734i;

    /* renamed from: j, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.reward.a.a f5735j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f5736k;

    public c(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.f5735j = aVar;
        this.f5731f = aVar.V;
        this.f5732g = aVar.f5216a;
        this.f5733h = aVar.f5222g;
    }

    public void a(AdSlot adSlot) {
        if (this.f5730e) {
            return;
        }
        this.f5730e = true;
        this.f5734i = new FullRewardExpressView(this.f5735j, adSlot, this.f5733h);
    }

    public FullRewardExpressView a() {
        return this.f5734i;
    }

    public FrameLayout b() {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView == null) {
            return null;
        }
        FrameLayout videoFrameLayout = fullRewardExpressView.getVideoFrameLayout();
        if (this.f5734i.n()) {
            l();
        }
        return videoFrameLayout;
    }

    public boolean c() {
        return this.f5728c;
    }

    public void a(boolean z) {
        this.f5728c = z;
    }

    public boolean d() {
        return this.f5729d;
    }

    public void b(boolean z) {
        this.f5729d = z;
    }

    public void a(g gVar, f fVar) {
        q qVar;
        if (this.f5734i == null || (qVar = this.f5732g) == null) {
            return;
        }
        this.f5726a = a(qVar);
        gVar.a(this.f5734i);
        gVar.a(this.f5726a);
        this.f5734i.setClickListener(gVar);
        fVar.a((View) this.f5734i);
        fVar.a(this.f5726a);
        this.f5734i.setClickCreativeListener(fVar);
    }

    private com.com.bytedance.overseas.sdk.a.c a(q qVar) {
        if (qVar.M() == 4) {
            return com.com.bytedance.overseas.sdk.a.d.a(this.f5731f, qVar, this.f5733h);
        }
        return null;
    }

    public void a(l lVar) {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressVideoListenerProxy(lVar);
    }

    public void a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressInteractionListener(pAGBannerAdWrapperListener);
    }

    public Handler e() {
        if (this.f5727b == null) {
            this.f5727b = new Handler(Looper.getMainLooper());
        }
        return this.f5727b;
    }

    public void f() {
        if (this.f5736k) {
            return;
        }
        this.f5736k = true;
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.l();
        }
        Handler handler = this.f5727b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void g() {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.k();
        }
    }

    public boolean h() {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView == null) {
            return false;
        }
        return fullRewardExpressView.n();
    }

    public int i() {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getDynamicShowType();
        }
        return 0;
    }

    public void j() {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.i();
    }

    public void k() {
        FullRewardExpressView fullRewardExpressView = this.f5734i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.j();
        this.f5734i.k();
    }

    public void l() {
        if (q.c(this.f5732g) && this.f5732g.A() == 3 && this.f5732g.B() == 0) {
            try {
                if (this.f5732g.ak() == 1) {
                    int b2 = ad.b(o.a(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.f5734i.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = b2;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
