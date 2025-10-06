package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.common.InterfaceC2754b;
import com.bytedance.sdk.openadsdk.component.C2775f;
import com.bytedance.sdk.openadsdk.component.p232d.C2771a;
import com.bytedance.sdk.openadsdk.component.p233e.C2773a;
import com.bytedance.sdk.openadsdk.component.p233e.C2774b;
import com.bytedance.sdk.openadsdk.core.C2897g;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.core.model.C2949v;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p268k.p269a.C3102b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TTAppOpenAdLoadManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.g */
/* loaded from: classes2.dex */
public class C2778g implements HandlerC2540x.a {

    /* renamed from: a */
    private final Context f10040a;

    /* renamed from: b */
    private final InterfaceC2986p<C2686a> f10041b;

    /* renamed from: c */
    private final C2775f f10042c;

    /* renamed from: f */
    private AdSlot f10045f;

    /* renamed from: g */
    private PAGAppOpenAdLoadListener f10046g;

    /* renamed from: h */
    private int f10047h;

    /* renamed from: k */
    private boolean f10050k;

    /* renamed from: d */
    private final AtomicBoolean f10043d = new AtomicBoolean(false);

    /* renamed from: e */
    private int f10044e = 0;

    /* renamed from: i */
    private volatile int f10048i = 0;

    /* renamed from: j */
    private final C2949v f10049j = new C2949v();

    public C2778g(Context context) {
        if (context != null) {
            this.f10040a = context.getApplicationContext();
        } else {
            this.f10040a = C2985o.m16723a();
        }
        this.f10041b = C2985o.m16726c();
        this.f10042c = C2775f.m14628a(this.f10040a);
    }

    /* renamed from: a */
    public static C2778g m14670a(Context context) {
        return new C2778g(context);
    }

    /* renamed from: a */
    public void m14686a(AdSlot adSlot, InterfaceC2754b interfaceC2754b, int i2) {
        if (interfaceC2754b == null) {
            return;
        }
        if (i2 <= 0) {
            C2528l.m13477b("TTAppOpenAdLoadManager", "Since the timeout value passed by loadAppOpenAd is <=0, now it is set to the default value of 3500ms");
            i2 = IronSourceConstants.BN_AUCTION_REQUEST;
        }
        this.f10045f = adSlot;
        this.f10049j.f11528a = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (interfaceC2754b instanceof PAGAppOpenAdLoadListener) {
            this.f10046g = (PAGAppOpenAdLoadListener) interfaceC2754b;
        }
        this.f10044e = m14685a(this.f10045f);
        this.f10047h = i2;
        this.f10049j.m16491a(C3163ab.m18265a());
        if (this.f10049j.f11528a || C3004o.m16961aj().mo16924x(this.f10045f.getCodeId()) == 0) {
            m14682b(this.f10045f);
        }
        if (this.f10049j.f11528a) {
            return;
        }
        new HandlerC2540x(C2926l.m15960b().getLooper(), this).sendEmptyMessageDelayed(1, i2);
        m14672a();
    }

    /* renamed from: b */
    private void m14682b(final AdSlot adSlot) {
        final C3163ab m18265a = C3163ab.m18265a();
        this.f10048i = 1;
        C2946s c2946s = new C2946s();
        c2946s.f11419h = this.f10049j;
        c2946s.f11415d = 1;
        c2946s.f11417f = 2;
        this.f10041b.mo16734a(adSlot, c2946s, 3, new InterfaceC2986p.a() { // from class: com.bytedance.sdk.openadsdk.component.g.1
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14582a(int i2, String str) {
                C2778g.this.f10048i = 3;
                C2528l.m13477b("TTAppOpenAdLoadManager", "try load app open ad from network fail, " + i2 + ", " + str);
                C2778g.this.m14673a(new C2774b(2, 100, i2, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14583a(C2928a c2928a, C2929b c2929b) {
                C2778g.this.f10048i = 2;
                C2528l.m13477b("TTAppOpenAdLoadManager", "try load app open ad from network success");
                if (c2928a == null || c2928a.m15986c() == null || c2928a.m15986c().size() == 0) {
                    C2778g.this.f10048i = 3;
                    C2778g.this.m14673a(new C2774b(2, 100, 20001, C2897g.m15677a(20001)));
                    c2929b.m16003a(-3);
                    C2929b.m16001a(c2929b);
                    return;
                }
                final AbstractC2944q abstractC2944q = c2928a.m15986c().get(0);
                long mo16392m = abstractC2944q.mo16392m();
                C2778g.this.f10049j.f11529b = mo16392m;
                if (abstractC2944q.mo16351br()) {
                    C2778g.this.m14673a(new C2774b(1, 100, abstractC2944q));
                } else if (AbstractC2944q.m16212c(abstractC2944q)) {
                    C2778g.this.m14679a(abstractC2944q, adSlot);
                } else {
                    if (C2985o.m16727d().mo16897k() == 1) {
                        C2778g.this.f10049j.f11529b = -1L;
                        C2778g.this.f10049j.m16489a(3);
                        C2778g.this.m14673a(new C2774b(1, 100, abstractC2944q));
                    }
                    C2778g.this.m14678a(abstractC2944q);
                }
                if (C2778g.this.f10049j.f11528a) {
                    C2703c.m14244c(abstractC2944q, "open_ad", m18265a.m18268c());
                    C2528l.m13473a("TTAppOpenAdLoadManager", "onAdLoad: invoke callback after ", Long.valueOf(mo16392m), "ms for bidding");
                    if (mo16392m == 0) {
                        C2778g.this.f10049j.m16489a(2);
                        C2778g.this.m14673a(new C2774b(1, 100, abstractC2944q));
                    } else {
                        C2926l.m15960b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.g.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C2778g.this.f10049j.m16489a(2);
                                C2778g.this.m14673a(new C2774b(1, 100, abstractC2944q));
                            }
                        }, mo16392m);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    private void m14672a() {
        C3162aa.m18255b(new AbstractRunnableC2513h("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.g.2
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                AbstractC2944q m14653e = C2778g.this.f10042c.m14653e(C2778g.this.f10044e);
                if (m14653e == null) {
                    C2778g.this.m14680a(false);
                    return;
                }
                boolean m16212c = AbstractC2944q.m16212c(m14653e);
                if (m14653e.mo16351br()) {
                    C2778g.this.m14673a(new C2774b(1, 101, m14653e));
                    return;
                }
                if (m16212c || C2985o.m16727d().mo16897k() != 1) {
                    z = false;
                } else {
                    C2778g.this.m14673a(new C2774b(1, 101, m14653e));
                    z = true;
                }
                if (C2778g.this.f10042c.m14649b(C2778g.this.f10044e) || C2778g.this.f10042c.m14652d(C2778g.this.f10044e)) {
                    if (C3004o.m16961aj().mo16924x(C2778g.this.f10045f.getCodeId()) == 0) {
                        C2778g.this.f10042c.m14655g(C2778g.this.f10044e);
                    }
                    C2528l.m13477b("TTAppOpenAdLoadManager", "Cached material resolution success, video = " + m16212c);
                    if (!m16212c) {
                        if (C2778g.this.f10042c.m14650b(m14653e)) {
                            if (z) {
                                return;
                            }
                            C2778g.this.m14673a(new C2774b(1, 101, m14653e));
                            return;
                        } else {
                            C2528l.m13477b("TTAppOpenAdLoadManager", "Image cache path not found");
                            C2778g.this.m14680a(false);
                            C2771a.m14617b(m14653e);
                            return;
                        }
                    }
                    if (!TextUtils.isEmpty(C2778g.this.f10042c.m14639a(m14653e)) || Build.VERSION.SDK_INT < 23) {
                        C2778g.this.m14673a(new C2774b(1, 101, m14653e));
                        return;
                    }
                    C2528l.m13477b("TTAppOpenAdLoadManager", "Video cache path not found");
                    C2778g.this.m14680a(false);
                    C2771a.m14617b(m14653e);
                    return;
                }
                C2778g.this.m14680a(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14680a(boolean z) {
        if (z) {
            this.f10042c.m14655g(this.f10044e);
        }
        if (C3004o.m16961aj().mo16924x(this.f10045f.getCodeId()) == 1) {
            m14682b(this.f10045f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14679a(final AbstractC2944q abstractC2944q, AdSlot adSlot) {
        this.f10042c.m14644a(abstractC2944q, adSlot, this.f10049j, new C2775f.c() { // from class: com.bytedance.sdk.openadsdk.component.g.3
            @Override // com.bytedance.sdk.openadsdk.component.C2775f.c
            /* renamed from: a */
            public void mo14656a() {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                C2778g.this.f10048i = 4;
                C2774b c2774b = new C2774b(1, 100, abstractC2944q);
                c2774b.m14621a(true);
                C2778g.this.m14673a(c2774b);
            }

            @Override // com.bytedance.sdk.openadsdk.component.C2775f.c
            /* renamed from: a */
            public void mo14657a(int i2, String str) {
                C2528l.m13477b("TTAppOpenAdLoadManager", "preLoadFail() called with: code = [" + i2 + "], message = [" + str + C7198a.i.f17669e);
                C2778g.this.f10048i = 5;
                C2778g.this.m14673a(new C2774b(2, 100, 10003, C2897g.m15677a(10003)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14678a(final AbstractC2944q abstractC2944q) {
        this.f10042c.m14645a(abstractC2944q, this.f10049j, new C2775f.b() { // from class: com.bytedance.sdk.openadsdk.component.g.4
            @Override // com.bytedance.sdk.openadsdk.component.C2775f.b
            /* renamed from: a */
            public void mo14659a(C3102b c3102b) {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                C2778g.this.f10048i = 4;
                C2774b c2774b = new C2774b(1, 100, abstractC2944q);
                c2774b.m14621a(true);
                C2778g.this.m14673a(c2774b);
            }

            @Override // com.bytedance.sdk.openadsdk.component.C2775f.b
            /* renamed from: a */
            public void mo14658a() {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                C2778g.this.f10048i = 5;
                C2778g.this.m14673a(new C2774b(2, 100, 10003, C2897g.m15677a(10003)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14673a(C2774b c2774b) {
        int m14623b = c2774b.m14623b();
        int m14624c = c2774b.m14624c();
        if (this.f10043d.get()) {
            if (m14623b == 1 && m14624c == 100 && c2774b.m14622a()) {
                C2775f.m14628a(C2985o.m16723a()).m14643a(new C2773a(this.f10044e, c2774b.m14625d()));
                if (this.f10050k) {
                    return;
                }
                C2771a.m14612a(c2774b.m14625d(), 1, this.f10049j);
                return;
            }
            return;
        }
        if (m14623b != 1) {
            if (m14623b == 2 || m14623b == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.f10046g;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(c2774b.m14626e(), c2774b.m14627f());
                }
                this.f10043d.set(true);
                if (m14623b == 3) {
                    C2771a.m14609a(this.f10048i, this.f10047h);
                    return;
                }
                return;
            }
            return;
        }
        if (this.f10046g != null) {
            this.f10046g.onAdLoaded(new C2770d(this.f10040a, c2774b.m14625d(), m14624c == 101, this.f10045f));
        }
        this.f10043d.set(true);
        if (m14624c == 101) {
            C2771a.m14613a(c2774b.m14625d(), this.f10049j.m16488a().m18268c());
            return;
        }
        if (m14624c == 100) {
            C2771a.m14612a(c2774b.m14625d(), 0, this.f10049j);
            this.f10050k = true;
            if (this.f10049j.f11528a) {
                return;
            }
            if (C3004o.m16961aj().mo16924x(this.f10045f.getCodeId()) == 0) {
                this.f10042c.m14642a(this.f10045f);
            } else {
                this.f10042c.m14643a(new C2773a(this.f10044e, c2774b.m14625d()));
            }
        }
    }

    /* renamed from: a */
    public int m14685a(AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        if (message.what != 1 || this.f10043d.get()) {
            return;
        }
        m14673a(new C2774b(3, 102, 10002, C2897g.m15677a(10002)));
    }
}
