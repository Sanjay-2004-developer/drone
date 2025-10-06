package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b;
import com.bytedance.sdk.openadsdk.component.p231c.C2768a;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2785b;
import com.bytedance.sdk.openadsdk.component.reward.p238b.C2806h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3127e;
import com.bytedance.sdk.openadsdk.multipro.aidl.p274b.BinderC3133c;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.bytedance.sdk.openadsdk.utils.C3188w;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PAGInterstitialAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.f */
/* loaded from: classes2.dex */
class C2811f extends PAGInterstitialAd {

    /* renamed from: a */
    private final Context f10472a;

    /* renamed from: b */
    private final C2928a f10473b;

    /* renamed from: c */
    private InterfaceC2671b f10474c;

    /* renamed from: h */
    private boolean f10479h;

    /* renamed from: i */
    private boolean f10480i;

    /* renamed from: e */
    private final AtomicBoolean f10476e = new AtomicBoolean(false);

    /* renamed from: f */
    private boolean f10477f = false;

    /* renamed from: d */
    private boolean f10475d = false;

    /* renamed from: g */
    private final String f10478g = C3183r.m18451a();

    C2811f(Context context, C2928a c2928a) {
        this.f10472a = context;
        this.f10473b = c2928a;
    }

    /* renamed from: a */
    public void m15196a(boolean z) {
        this.f10477f = z;
    }

    /* renamed from: a */
    public void m15195a() {
        if (this.f10476e.get()) {
            return;
        }
        this.f10475d = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.f10474c = new C2768a(pAGInterstitialAdInteractionListener);
        m15191a(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.f10474c = new C2768a(pAGInterstitialAdInteractionCallback);
        m15191a(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            C2528l.m13490e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        C2928a c2928a = this.f10473b;
        if (c2928a == null || !c2928a.m15988d()) {
            return;
        }
        boolean m15990f = this.f10473b.m15990f();
        final AbstractC2944q m15989e = this.f10473b.m15989e();
        if (!C1912a.m10373b()) {
            C2703c.m14239b(m15989e, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            C2528l.m13490e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
        }
        if (this.f10476e.get()) {
            return;
        }
        this.f10476e.set(true);
        if (m15989e == null || (m15989e.mo16236K() == null && m15989e.mo16242Q() == null)) {
            C2703c.m14239b(m15989e, "fullscreen_interstitial_ad", "materialMeta error ");
            return;
        }
        Context context = activity == null ? this.f10472a : activity;
        if (context == null) {
            context = C2985o.m16723a();
        }
        if (m15990f) {
            intent = new Intent(context, (Class<?>) TTFullScreenExpressVideoActivity.class);
        } else if (m15989e.mo16416u() == 2 && m15989e.mo16398o() != 5 && m15989e.mo16398o() != 6 && m15989e.mo16398o() != 19) {
            if (C2806h.m15135a(m15989e)) {
                intent = new Intent(context, (Class<?>) TTInterstitialExpressActivity.class);
            } else {
                intent = new Intent(context, (Class<?>) TTFullScreenExpressVideoActivity.class);
            }
        } else if (C2806h.m15135a(m15989e)) {
            intent = new Intent(context, (Class<?>) TTInterstitialActivity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTFullScreenVideoActivity.class);
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        C2785b.m14718a(intent, activity, this.f10475d, this.f10473b, this.f10478g);
        intent.putExtra("is_verity_playable", this.f10477f);
        if (!C3136b.m18071c()) {
            C2989s.m16792a().m16793a(this.f10474c);
            this.f10474c = null;
        }
        C2518b.m13432a(context, intent, new C2518b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.f.1
            @Override // com.bytedance.sdk.component.utils.C2518b.a
            /* renamed from: a */
            public void mo13433a() {
                if (C2811f.this.f10477f) {
                    try {
                        C3095b.m17787a().m17796a(m15989e.mo16236K().m10566l());
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.bytedance.sdk.component.utils.C2518b.a
            /* renamed from: a */
            public void mo13434a(Throwable th) {
                C2528l.m13483c("TTFullScreenVideoAdImpl", "show full screen video error: ", th);
                if (C2811f.this.f10477f) {
                    try {
                        C3095b.m17787a().m17797a(m15989e.mo16236K().m10566l(), -1, th != null ? th.getMessage() : "playable tool error open");
                    } catch (Throwable unused) {
                    }
                }
                C2703c.m14239b(m15989e, "fullscreen_interstitial_ad", "activity start  fail ");
            }
        });
        if (m15990f) {
            return;
        }
        C2783a.m14715a(this.f10473b.m15989e(), this.f10475d);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        C2928a c2928a = this.f10473b;
        if (c2928a == null || c2928a.m15989e() == null) {
            return null;
        }
        return this.f10473b.m15989e().mo16309ai();
    }

    /* renamed from: a */
    private void m15191a(final int i2) {
        if (C3136b.m18071c()) {
            C3162aa.m18259c(new AbstractRunnableC2513h("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.f.2
                @Override // java.lang.Runnable
                public void run() {
                    C3122a m18038a = C3122a.m18038a();
                    if (i2 != 1 || C2811f.this.f10474c == null) {
                        return;
                    }
                    C2528l.m13477b("MultiProcess", "start registerFullScreenVideoListener ! ");
                    BinderC3133c binderC3133c = new BinderC3133c(C2811f.this.f10474c);
                    IListenerManager asInterface = BinderC3127e.asInterface(m18038a.m18045a(1));
                    if (asInterface != null) {
                        try {
                            asInterface.registerFullVideoListener(C2811f.this.f10478g, binderC3133c);
                            C2528l.m13477b("MultiProcess", "end registerFullScreenVideoListener ! ");
                        } catch (RemoteException e2) {
                            C2528l.m13490e("TTFullScreenVideoAdImpl", e2.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f10479h) {
            return;
        }
        C3188w.m18489a(this.f10473b.m15989e(), d2);
        this.f10479h = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f10480i) {
            return;
        }
        C3188w.m18490a(this.f10473b.m15989e(), d2, str, str2);
        this.f10480i = true;
    }
}
