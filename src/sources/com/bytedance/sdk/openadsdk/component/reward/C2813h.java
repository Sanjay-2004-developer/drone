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
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2785b;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3129g;
import com.bytedance.sdk.openadsdk.multipro.aidl.p274b.BinderC3134d;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.bytedance.sdk.openadsdk.utils.C3188w;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PAGRewardVideoAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.h */
/* loaded from: classes2.dex */
class C2813h extends PAGRewardedAd {

    /* renamed from: a */
    private final Context f10491a;

    /* renamed from: b */
    private final C2928a f10492b;

    /* renamed from: c */
    private final AdSlot f10493c;

    /* renamed from: d */
    private InterfaceC2674a f10494d;

    /* renamed from: e */
    private boolean f10495e;

    /* renamed from: f */
    private final AtomicBoolean f10496f = new AtomicBoolean(false);

    /* renamed from: g */
    private final String f10497g = C3183r.m18451a();

    /* renamed from: h */
    private boolean f10498h;

    /* renamed from: i */
    private boolean f10499i;

    C2813h(Context context, C2928a c2928a, AdSlot adSlot) {
        this.f10491a = context;
        this.f10492b = c2928a;
        this.f10493c = adSlot;
    }

    /* renamed from: a */
    public void m15203a() {
        if (this.f10496f.get()) {
            return;
        }
        this.f10495e = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.f10494d = new C2814i(pAGRewardedAdInteractionListener);
        m15199a(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.f10494d = new C2814i(pAGRewardedAdInteractionCallback);
        m15199a(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            C2528l.m13490e("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
            activity = null;
        }
        C2928a c2928a = this.f10492b;
        if (c2928a == null || !c2928a.m15988d()) {
            return;
        }
        boolean m15990f = this.f10492b.m15990f();
        final AbstractC2944q m15989e = this.f10492b.m15989e();
        if (!C1912a.m10373b()) {
            C2703c.m14239b(m15989e, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            C2528l.m13490e("TTRewardVideoAdImpl", "showRewardVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
        }
        if (this.f10496f.compareAndSet(false, true)) {
            if (m15989e == null || m15989e.mo16236K() == null) {
                C2703c.m14239b(m15989e, "fullscreen_interstitial_ad", "materialMeta error ");
                return;
            }
            Context context = activity == null ? this.f10491a : activity;
            if (context == null) {
                context = C2985o.m16723a();
            }
            if (m15990f) {
                intent = new Intent(context, (Class<?>) TTRewardExpressVideoActivity.class);
            } else if (m15989e.mo16416u() == 2 && m15989e.mo16398o() != 5 && m15989e.mo16398o() != 6 && m15989e.mo16398o() != 19) {
                intent = new Intent(context, (Class<?>) TTRewardExpressVideoActivity.class);
            } else {
                intent = new Intent(context, (Class<?>) TTRewardVideoActivity.class);
            }
            C2785b.m14718a(intent, activity, this.f10495e, this.f10492b, this.f10497g);
            intent.putExtra("media_extra", this.f10493c.getMediaExtra());
            intent.putExtra("user_id", this.f10493c.getUserID());
            intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
            if (!C3136b.m18071c()) {
                C2989s.m16792a().m16795a(this.f10494d);
                this.f10494d = null;
            }
            C2518b.m13432a(context, intent, new C2518b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.h.1
                @Override // com.bytedance.sdk.component.utils.C2518b.a
                /* renamed from: a */
                public void mo13433a() {
                }

                @Override // com.bytedance.sdk.component.utils.C2518b.a
                /* renamed from: a */
                public void mo13434a(Throwable th) {
                    C2528l.m13483c("TTRewardVideoAdImpl", "show reward video error: ", th);
                    C2703c.m14239b(m15989e, "fullscreen_interstitial_ad", "activity start  fail ");
                }
            });
            C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.h.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AdSlot mo16222D = m15989e.mo16222D();
                        if (mo16222D != null) {
                            C2817l.m15219a(C2813h.this.f10491a).m15233a(mo16222D.getCodeId());
                            if (C2813h.this.f10495e) {
                                C2817l.m15219a(C2813h.this.f10491a).m15234b(mo16222D);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        C2928a c2928a = this.f10492b;
        if (c2928a == null || c2928a.m15989e() == null) {
            return null;
        }
        return this.f10492b.m15989e().mo16309ai();
    }

    /* renamed from: a */
    private void m15199a(final int i2) {
        if (C3136b.m18071c()) {
            C3162aa.m18259c(new AbstractRunnableC2513h("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.h.3
                @Override // java.lang.Runnable
                public void run() {
                    C3122a m18038a = C3122a.m18038a();
                    if (i2 != 0 || C2813h.this.f10494d == null) {
                        return;
                    }
                    C2528l.m13477b("MultiProcess", "start registerRewardVideoListener ! ");
                    BinderC3134d binderC3134d = new BinderC3134d(C2813h.this.f10494d);
                    IListenerManager asInterface = BinderC3129g.asInterface(m18038a.m18045a(0));
                    if (asInterface != null) {
                        try {
                            asInterface.registerRewardVideoListener(C2813h.this.f10497g, binderC3134d);
                            C2528l.m13477b("MultiProcess", "end registerRewardVideoListener ! ");
                        } catch (RemoteException e2) {
                            C2528l.m13490e("TTRewardVideoAdImpl", e2.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f10498h) {
            return;
        }
        C3188w.m18489a(this.f10492b.m15989e(), d2);
        this.f10498h = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f10499i) {
            return;
        }
        C3188w.m18490a(this.f10492b.m15989e(), d2, str, str2);
        this.f10499i = true;
    }
}
