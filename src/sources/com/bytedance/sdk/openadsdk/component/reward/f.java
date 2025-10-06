package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PAGInterstitialAdImpl.java */
/* loaded from: classes2.dex */
class f extends PAGInterstitialAd {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5541a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.model.a f5542b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.apiImpl.b.b f5543c;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5548h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5549i;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f5545e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private boolean f5546f = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5544d = false;

    /* renamed from: g, reason: collision with root package name */
    private final String f5547g = r.a();

    f(Context context, com.bytedance.sdk.openadsdk.core.model.a aVar) {
        this.f5541a = context;
        this.f5542b = aVar;
    }

    public void a(boolean z) {
        this.f5546f = z;
    }

    public void a() {
        if (this.f5545e.get()) {
            return;
        }
        this.f5544d = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.f5543c = new com.bytedance.sdk.openadsdk.component.c.a(pAGInterstitialAdInteractionListener);
        a(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.f5543c = new com.bytedance.sdk.openadsdk.component.c.a(pAGInterstitialAdInteractionCallback);
        a(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            com.bytedance.sdk.component.utils.l.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.a aVar = this.f5542b;
        if (aVar == null || !aVar.d()) {
            return;
        }
        boolean f2 = this.f5542b.f();
        final q e2 = this.f5542b.e();
        if (!com.bykv.vk.openvk.component.video.a.c.a.b()) {
            com.bytedance.sdk.openadsdk.b.c.b(e2, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            com.bytedance.sdk.component.utils.l.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
        }
        if (this.f5545e.get()) {
            return;
        }
        this.f5545e.set(true);
        if (e2 == null || (e2.K() == null && e2.Q() == null)) {
            com.bytedance.sdk.openadsdk.b.c.b(e2, "fullscreen_interstitial_ad", "materialMeta error ");
            return;
        }
        Context context = activity == null ? this.f5541a : activity;
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.o.a();
        }
        if (f2) {
            intent = new Intent(context, (Class<?>) TTFullScreenExpressVideoActivity.class);
        } else if (e2.u() == 2 && e2.o() != 5 && e2.o() != 6 && e2.o() != 19) {
            if (com.bytedance.sdk.openadsdk.component.reward.b.h.a(e2)) {
                intent = new Intent(context, (Class<?>) TTInterstitialExpressActivity.class);
            } else {
                intent = new Intent(context, (Class<?>) TTFullScreenExpressVideoActivity.class);
            }
        } else if (com.bytedance.sdk.openadsdk.component.reward.b.h.a(e2)) {
            intent = new Intent(context, (Class<?>) TTInterstitialActivity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTFullScreenVideoActivity.class);
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.component.reward.a.b.a(intent, activity, this.f5544d, this.f5542b, this.f5547g);
        intent.putExtra("is_verity_playable", this.f5546f);
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            s.a().a(this.f5543c);
            this.f5543c = null;
        }
        com.bytedance.sdk.component.utils.b.a(context, intent, new b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.f.1
            @Override // com.bytedance.sdk.component.utils.b.a
            public void a() {
                if (f.this.f5546f) {
                    try {
                        com.bytedance.sdk.openadsdk.j.b.a().a(e2.K().l());
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.bytedance.sdk.component.utils.b.a
            public void a(Throwable th) {
                com.bytedance.sdk.component.utils.l.c("TTFullScreenVideoAdImpl", "show full screen video error: ", th);
                if (f.this.f5546f) {
                    try {
                        com.bytedance.sdk.openadsdk.j.b.a().a(e2.K().l(), -1, th != null ? th.getMessage() : "playable tool error open");
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.b.c.b(e2, "fullscreen_interstitial_ad", "activity start  fail ");
            }
        });
        if (f2) {
            return;
        }
        a.a(this.f5542b.e(), this.f5544d);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.a aVar = this.f5542b;
        if (aVar == null || aVar.e() == null) {
            return null;
        }
        return this.f5542b.e().ai();
    }

    private void a(final int i2) {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            aa.c(new com.bytedance.sdk.component.g.h("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.f.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a();
                    if (i2 != 1 || f.this.f5543c == null) {
                        return;
                    }
                    com.bytedance.sdk.component.utils.l.b("MultiProcess", "start registerFullScreenVideoListener ! ");
                    com.bytedance.sdk.openadsdk.multipro.aidl.b.c cVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.c(f.this.f5543c);
                    IListenerManager asInterface = com.bytedance.sdk.openadsdk.multipro.aidl.a.e.asInterface(a2.a(1));
                    if (asInterface != null) {
                        try {
                            asInterface.registerFullVideoListener(f.this.f5547g, cVar);
                            com.bytedance.sdk.component.utils.l.b("MultiProcess", "end registerFullScreenVideoListener ! ");
                        } catch (RemoteException e2) {
                            com.bytedance.sdk.component.utils.l.e("TTFullScreenVideoAdImpl", e2.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f5548h) {
            return;
        }
        w.a(this.f5542b.e(), d2);
        this.f5548h = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f5549i) {
            return;
        }
        w.a(this.f5542b.e(), d2, str, str2);
        this.f5549i = true;
    }
}
