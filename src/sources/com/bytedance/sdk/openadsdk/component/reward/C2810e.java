package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p125e.AbstractC1932b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2538v;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.common.InterfaceC2754b;
import com.bytedance.sdk.openadsdk.component.reward.C2809d;
import com.bytedance.sdk.openadsdk.core.C2897g;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.video.p252a.C3010b;
import com.bytedance.sdk.openadsdk.core.video.p253b.C3011a;
import com.bytedance.sdk.openadsdk.core.video.p255d.C3018a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: FullScreenVideoLoadManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.e */
/* loaded from: classes2.dex */
public class C2810e {

    /* renamed from: a */
    private static volatile C2810e f10413a;

    /* renamed from: b */
    private final Context f10414b;

    /* renamed from: e */
    private AbstractRunnableC2513h f10417e;

    /* renamed from: c */
    private final AtomicBoolean f10415c = new AtomicBoolean(false);

    /* renamed from: d */
    private final List<b> f10416d = Collections.synchronizedList(new ArrayList());

    /* renamed from: f */
    private final C2538v.a f10418f = new C2538v.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.7
        @Override // com.bytedance.sdk.component.utils.C2538v.a
        /* renamed from: a */
        public void mo13560a(Context context, Intent intent, boolean z, int i2) {
            if (z) {
                if (C2810e.this.f10417e == null) {
                    C2810e c2810e = C2810e.this;
                    c2810e.f10417e = new C2798b("fsv net connect task", c2810e.f10416d);
                }
                C2524h.m13459a().post(C2810e.this.f10417e);
            }
        }
    };

    /* renamed from: a */
    public static C2810e m15171a(Context context) {
        if (f10413a == null) {
            synchronized (C2810e.class) {
                if (f10413a == null) {
                    f10413a = new C2810e(context);
                }
            }
        }
        return f10413a;
    }

    private C2810e(Context context) {
        this.f10414b = context == null ? C2985o.m16723a() : context.getApplicationContext();
        m15179b();
    }

    /* renamed from: a */
    public void m15182a() {
        try {
            C2809d.m15156a(this.f10414b).m15163a();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m15183a(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || C2809d.m15156a(this.f10414b).m15167b(adSlot.getCodeId()) != null) {
            return;
        }
        m15186b(adSlot);
    }

    /* renamed from: a */
    public void m15184a(AdSlot adSlot, InterfaceC2754b interfaceC2754b) {
        m15172a(adSlot, false, interfaceC2754b);
    }

    /* renamed from: b */
    public void m15186b(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getBidAdm())) {
            m15172a(adSlot, true, null);
        }
    }

    /* renamed from: a */
    private void m15172a(final AdSlot adSlot, boolean z, InterfaceC2754b interfaceC2754b) {
        final C3163ab m18265a = C3163ab.m18265a();
        if (z) {
            m15173a(adSlot, true, m18265a, interfaceC2754b);
            return;
        }
        C2928a m15167b = C2809d.m15156a(this.f10414b).m15167b(adSlot.getCodeId());
        if (m15167b != null && m15167b.m15988d()) {
            C2819n c2819n = new C2819n(this.f10414b, m15167b);
            if (!m15167b.m15990f() && !C2947t.m16469k(m15167b.m15989e())) {
                c2819n.m15246b();
            }
            if (interfaceC2754b != null) {
                if (!m15167b.m15990f() && (interfaceC2754b instanceof PAGInterstitialAdLoadListener) && C2985o.m16727d().mo16913s() == 0) {
                    ((PAGInterstitialAdLoadListener) interfaceC2754b).onAdLoaded(c2819n.m15244a());
                }
                a aVar = new a(interfaceC2754b, m15167b);
                for (int i2 = 0; i2 < m15167b.m15986c().size(); i2++) {
                    m15177a(m15167b.m15986c().get(i2), adSlot, aVar, m18265a, c2819n, m15167b.m15990f());
                }
            }
            for (int i3 = 0; i3 < m15167b.m15986c().size(); i3++) {
                final AbstractC2944q abstractC2944q = m15167b.m15986c().get(i3);
                C3011a.m17032a().m17053a(abstractC2944q, new C3011a.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.1
                    @Override // com.bytedance.sdk.openadsdk.core.video.p253b.C3011a.a
                    /* renamed from: a */
                    public void mo15187a(boolean z2) {
                        if (C2947t.m16469k(abstractC2944q)) {
                            C2703c.m14238b(abstractC2944q, C3164ac.m18296c(adSlot.getDurationSlotType()), m18265a);
                        }
                    }
                });
            }
            C2528l.m13477b("ScreenVideoLoadM", "get cache data success");
            C2528l.m13477b("bidding", "full video get cache data success");
            return;
        }
        m15173a(adSlot, false, m18265a, interfaceC2754b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.C2985o.m16727d().mo16913s() != 1) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m15177a(final com.bytedance.sdk.openadsdk.core.model.AbstractC2944q r14, final com.bytedance.sdk.openadsdk.AdSlot r15, final com.bytedance.sdk.openadsdk.component.reward.C2810e.a r16, final com.bytedance.sdk.openadsdk.utils.C3163ab r17, final com.bytedance.sdk.openadsdk.component.reward.C2819n r18, final boolean r19) {
        /*
            r13 = this;
            r2 = r14
            r9 = r16
            r10 = 0
            if (r9 == 0) goto L14
            r0 = 1
            if (r19 != 0) goto L15
            com.bytedance.sdk.openadsdk.core.settings.e r1 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()
            int r1 = r1.mo16913s()
            if (r1 != r0) goto L14
            goto L15
        L14:
            r0 = 0
        L15:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.C2947t.m16469k(r14)
            if (r1 != 0) goto L68
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.AbstractC2944q.m16212c(r14)
            if (r1 == 0) goto L68
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            if (r1 < r3) goto L5a
            com.bykv.vk.openvk.component.video.api.c.b r8 = r14.mo16236K()
            int r0 = r14.mo16285aK()
            com.bykv.vk.openvk.component.video.api.a.b r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            java.lang.String r0 = r0.mo10119a()
            com.bytedance.sdk.openadsdk.core.video.a.b r11 = com.bytedance.sdk.openadsdk.core.model.AbstractC2944q.m16205a(r0, r14)
            java.lang.String r0 = "material_meta"
            r11.m10582a(r0, r14)
            java.lang.String r0 = "ad_slot"
            r3 = r15
            r11.m10582a(r0, r15)
            com.bytedance.sdk.openadsdk.component.reward.e$2 r12 = new com.bytedance.sdk.openadsdk.component.reward.e$2
            r0 = r12
            r1 = r13
            r2 = r14
            r4 = r17
            r5 = r16
            r6 = r19
            r7 = r18
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.video.p255d.C3018a.m17178a(r11, r12)
            goto L69
        L5a:
            r3 = r15
            int r1 = r15.getDurationSlotType()
            java.lang.String r1 = com.bytedance.sdk.openadsdk.utils.C3164ac.m18296c(r1)
            r3 = r17
            com.bytedance.sdk.openadsdk.p221b.C2703c.m14238b(r14, r1, r3)
        L68:
            r10 = r0
        L69:
            if (r10 == 0) goto L72
            com.bytedance.sdk.openadsdk.component.reward.f r0 = r18.m15244a()
            r9.onAdLoaded(r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.C2810e.m15177a(com.bytedance.sdk.openadsdk.core.model.q, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.e$a, com.bytedance.sdk.openadsdk.utils.ab, com.bytedance.sdk.openadsdk.component.reward.n, boolean):void");
    }

    /* renamed from: a */
    private void m15173a(final AdSlot adSlot, final boolean z, final C3163ab c3163ab, final InterfaceC2754b interfaceC2754b) {
        final long currentTimeMillis = System.currentTimeMillis();
        C2946s c2946s = new C2946s();
        c2946s.f11414c = z ? 2 : 1;
        if (C2985o.m16727d().mo16898k(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            c2946s.f11417f = 2;
        }
        C2985o.m16726c().mo16734a(adSlot, c2946s, 8, new InterfaceC2986p.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.3
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14582a(int i2, String str) {
                InterfaceC2754b interfaceC2754b2;
                if (z || (interfaceC2754b2 = interfaceC2754b) == null) {
                    return;
                }
                interfaceC2754b2.onError(i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14583a(C2928a c2928a, C2929b c2929b) {
                InterfaceC2754b interfaceC2754b2;
                if (c2928a.m15986c() != null && !c2928a.m15986c().isEmpty()) {
                    C2528l.m13477b("ScreenVideoLoadM", "get material data success isPreload=" + z);
                    C2819n c2819n = new C2819n(C2810e.this.f10414b, c2928a);
                    if (!z) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            C2703c.m14244c(c2928a.m15989e(), "fullscreen_interstitial_ad", System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!c2928a.m15990f() && (interfaceC2754b instanceof PAGInterstitialAdLoadListener) && C2985o.m16727d().mo16913s() == 0) {
                            ((PAGInterstitialAdLoadListener) interfaceC2754b).onAdLoaded(c2819n.m15244a());
                        }
                    }
                    a aVar = new a(interfaceC2754b, c2928a);
                    for (int i2 = 0; i2 < c2928a.m15986c().size(); i2++) {
                        C2810e.this.m15176a(c2928a, c2928a.m15986c().get(i2), c2819n, adSlot, z, c3163ab, aVar, c2928a.m15990f());
                    }
                    return;
                }
                if (z || (interfaceC2754b2 = interfaceC2754b) == null) {
                    return;
                }
                interfaceC2754b2.onError(-3, C2897g.m15677a(-3));
                c2929b.m16003a(-3);
                C2929b.m16001a(c2929b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m15176a(final com.bytedance.sdk.openadsdk.core.model.C2928a r17, final com.bytedance.sdk.openadsdk.core.model.AbstractC2944q r18, final com.bytedance.sdk.openadsdk.component.reward.C2819n r19, final com.bytedance.sdk.openadsdk.AdSlot r20, final boolean r21, final com.bytedance.sdk.openadsdk.utils.C3163ab r22, final com.bytedance.sdk.openadsdk.component.reward.C2810e.a r23, final boolean r24) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.C2810e.m15176a(com.bytedance.sdk.openadsdk.core.model.a, com.bytedance.sdk.openadsdk.core.model.q, com.bytedance.sdk.openadsdk.component.reward.n, com.bytedance.sdk.openadsdk.AdSlot, boolean, com.bytedance.sdk.openadsdk.utils.ab, com.bytedance.sdk.openadsdk.component.reward.e$a, boolean):void");
    }

    /* renamed from: a */
    public void m15185a(String str) {
        C2809d.m15156a(this.f10414b).m15166a(str);
    }

    /* renamed from: a */
    private void m15174a(b bVar) {
        if (bVar == null) {
            return;
        }
        if (this.f10416d.size() >= 1) {
            this.f10416d.remove(0);
        }
        this.f10416d.add(bVar);
    }

    /* renamed from: b */
    private void m15179b() {
        if (this.f10415c.get()) {
            return;
        }
        this.f10415c.set(true);
        C2538v.m13553a(this.f10418f, this.f10414b);
    }

    /* renamed from: c */
    private void m15181c() {
        if (this.f10415c.get()) {
            this.f10415c.set(false);
            try {
                C2538v.m13552a(this.f10418f);
            } catch (Exception unused) {
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.f10417e != null) {
            try {
                C2524h.m13459a().removeCallbacks(this.f10417e);
            } catch (Exception unused) {
            }
            this.f10417e = null;
        }
        m15181c();
    }

    /* compiled from: FullScreenVideoLoadManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.e$b */
    private static class b extends AbstractRunnableC2513h {

        /* renamed from: a */
        AbstractC2944q f10467a;

        /* renamed from: b */
        AdSlot f10468b;

        /* renamed from: c */
        C2928a f10469c;

        b(AbstractC2944q abstractC2944q, AdSlot adSlot) {
            super("Fullscreen Task");
            this.f10467a = abstractC2944q;
            this.f10468b = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10467a == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.f10467a.mo16236K() != null) {
                    C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(this.f10467a.mo16285aK()).mo10119a(), this.f10467a);
                    m16205a.m10582a("material_meta", this.f10467a);
                    m16205a.m10582a("ad_slot", this.f10468b);
                    C2528l.m13482c("ScreenVideoLoadM", "FullScreenLog: preload video ");
                    C3018a.m17178a(m16205a, new AbstractC1932b() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.b.1
                        @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
                        /* renamed from: a */
                        public void mo10679a(C1927c c1927c, int i2) {
                            C2809d.m15156a(C2985o.m16723a()).m15164a(b.this.f10468b, b.this.f10469c);
                            C2528l.m13482c("ScreenVideoLoadM", "FullScreenLog: preload video success with net change ");
                        }

                        @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
                        /* renamed from: a */
                        public void mo10680a(C1927c c1927c, int i2, String str) {
                            C2528l.m13482c("ScreenVideoLoadM", "FullScreenLog: preload video success with net fail with net change ");
                        }
                    });
                    return;
                }
                return;
            }
            C2809d.m15156a(C2985o.m16723a()).m15165a(this.f10467a, new C2809d.a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.b.2
                @Override // com.bytedance.sdk.openadsdk.component.reward.C2809d.a
                /* renamed from: a */
                public void mo15168a(boolean z, Object obj) {
                    if (z) {
                        C2809d.m15156a(C2985o.m16723a()).m15164a(b.this.f10468b, b.this.f10469c);
                        C2528l.m13482c("ScreenVideoLoadM", "FullScreenLog: preload video success with net change ");
                    } else {
                        C2528l.m13482c("ScreenVideoLoadM", "FullScreenLog: preload video success with net fail ");
                    }
                }
            });
        }
    }

    /* compiled from: FullScreenVideoLoadManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.e$a */
    private static class a implements PAGInterstitialAdLoadListener {

        /* renamed from: a */
        private final InterfaceC2754b f10462a;

        /* renamed from: b */
        private final AtomicBoolean f10463b;

        /* renamed from: c */
        private final AtomicInteger f10464c;

        /* renamed from: d */
        private final C2928a f10465d;

        private a(InterfaceC2754b interfaceC2754b, C2928a c2928a) {
            this.f10463b = new AtomicBoolean(false);
            this.f10462a = interfaceC2754b;
            this.f10465d = c2928a;
            this.f10464c = new AtomicInteger(m15188a());
        }

        /* renamed from: a */
        private int m15188a() {
            if (!this.f10465d.m15988d()) {
                return 0;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.f10465d.m15986c().size(); i3++) {
                AbstractC2944q abstractC2944q = this.f10465d.m15986c().get(i3);
                if (abstractC2944q != null && !C2947t.m16469k(abstractC2944q) && abstractC2944q.mo16236K() != null) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
        public void onError(int i2, String str) {
            if (this.f10464c.decrementAndGet() > 0 || !this.f10463b.compareAndSet(false, true)) {
                return;
            }
            this.f10462a.onError(i2, str);
            C3095b.m17790a("choose_ad_load_error", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.a.1
                @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
                public InterfaceC3092a getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", a.this.f10465d.m15974a());
                    return C3093b.m17751b().m17755a("choose_ad_load_error").m17757b(jSONObject.toString());
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.f10464c.decrementAndGet();
            if ((this.f10462a instanceof PAGInterstitialAdLoadListener) && this.f10463b.compareAndSet(false, true)) {
                ((PAGInterstitialAdLoadListener) this.f10462a).onAdLoaded(pAGInterstitialAd);
            }
        }
    }
}
