package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p125e.AbstractC1932b;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1934b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2538v;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.common.InterfaceC2754b;
import com.bytedance.sdk.openadsdk.component.reward.C2816k;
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

/* compiled from: RewardVideoLoadManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.l */
/* loaded from: classes2.dex */
public class C2817l {

    /* renamed from: a */
    private static volatile C2817l f10517a;

    /* renamed from: b */
    private final Context f10518b;

    /* renamed from: e */
    private AbstractRunnableC2513h f10521e;

    /* renamed from: c */
    private final AtomicBoolean f10519c = new AtomicBoolean(false);

    /* renamed from: d */
    private final List<b> f10520d = Collections.synchronizedList(new ArrayList());

    /* renamed from: f */
    private final C2538v.a f10522f = new C2538v.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.l.7
        @Override // com.bytedance.sdk.component.utils.C2538v.a
        /* renamed from: a */
        public void mo13560a(Context context, Intent intent, boolean z, int i2) {
            if (z) {
                if (C2817l.this.f10521e == null) {
                    C2817l c2817l = C2817l.this;
                    c2817l.f10521e = new C2798b("net connect task", c2817l.f10520d);
                }
                C2524h.m13459a().post(C2817l.this.f10521e);
            }
        }
    };

    /* renamed from: a */
    public static C2817l m15219a(Context context) {
        if (f10517a == null) {
            synchronized (C2817l.class) {
                if (f10517a == null) {
                    f10517a = new C2817l(context);
                }
            }
        }
        return f10517a;
    }

    private C2817l(Context context) {
        this.f10518b = context == null ? C2985o.m16723a() : context.getApplicationContext();
        m15227b();
    }

    /* renamed from: a */
    public void m15231a(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || C2816k.m15205a(this.f10518b).m15215b(adSlot.getCodeId()) != null) {
            return;
        }
        m15234b(adSlot);
    }

    /* renamed from: a */
    public void m15230a() {
        try {
            C2816k.m15205a(this.f10518b).m15211a();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m15232a(AdSlot adSlot, InterfaceC2754b interfaceC2754b) {
        m15220a(adSlot, false, interfaceC2754b);
    }

    /* renamed from: b */
    public void m15234b(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getBidAdm())) {
            m15220a(adSlot, true, null);
        }
    }

    /* renamed from: a */
    private void m15220a(final AdSlot adSlot, boolean z, InterfaceC2754b interfaceC2754b) {
        final C3163ab m18265a = C3163ab.m18265a();
        if (z) {
            m15221a(adSlot, true, m18265a, interfaceC2754b);
            return;
        }
        C2928a m15215b = C2816k.m15205a(this.f10518b).m15215b(adSlot.getCodeId());
        if (m15215b != null && m15215b.m15988d()) {
            C2820o c2820o = new C2820o(this.f10518b, m15215b, adSlot);
            if (!m15215b.m15990f() && !C2947t.m16469k(m15215b.m15989e())) {
                c2820o.m15248b();
            }
            if (interfaceC2754b != null) {
                if (!m15215b.m15990f() && (interfaceC2754b instanceof PAGRewardedAdLoadListener) && C2985o.m16727d().mo16913s() == 0) {
                    ((PAGRewardedAdLoadListener) interfaceC2754b).onAdLoaded(c2820o.m15247a());
                }
                a aVar = new a(interfaceC2754b, m15215b);
                for (int i2 = 0; i2 < m15215b.m15986c().size(); i2++) {
                    m15225a(m15215b.m15986c().get(i2), adSlot, aVar, m18265a, c2820o, m15215b.m15990f());
                }
            }
            for (int i3 = 0; i3 < m15215b.m15986c().size(); i3++) {
                final AbstractC2944q abstractC2944q = m15215b.m15986c().get(i3);
                C3011a.m17032a().m17053a(abstractC2944q, new C3011a.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.l.1
                    @Override // com.bytedance.sdk.openadsdk.core.video.p253b.C3011a.a
                    /* renamed from: a */
                    public void mo15187a(boolean z2) {
                        if (C2947t.m16469k(abstractC2944q)) {
                            C2703c.m14238b(abstractC2944q, C3164ac.m18296c(adSlot.getDurationSlotType()), m18265a);
                        }
                    }
                });
            }
            C2528l.m13477b("RewardVideoLoadManager", "get cache data success");
            C2528l.m13477b("bidding", "reward video get cache data success");
            return;
        }
        m15221a(adSlot, false, m18265a, interfaceC2754b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.C2985o.m16727d().mo16913s() != 1) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m15225a(final com.bytedance.sdk.openadsdk.core.model.AbstractC2944q r14, final com.bytedance.sdk.openadsdk.AdSlot r15, final com.bytedance.sdk.openadsdk.component.reward.C2817l.a r16, final com.bytedance.sdk.openadsdk.utils.C3163ab r17, final com.bytedance.sdk.openadsdk.component.reward.C2820o r18, final boolean r19) {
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
            if (r1 != 0) goto L62
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            if (r1 < r3) goto L54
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
            com.bytedance.sdk.openadsdk.component.reward.l$2 r12 = new com.bytedance.sdk.openadsdk.component.reward.l$2
            r0 = r12
            r1 = r13
            r2 = r14
            r4 = r17
            r5 = r16
            r6 = r19
            r7 = r18
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.video.p255d.C3018a.m17178a(r11, r12)
            goto L63
        L54:
            r3 = r15
            int r1 = r15.getDurationSlotType()
            java.lang.String r1 = com.bytedance.sdk.openadsdk.utils.C3164ac.m18296c(r1)
            r3 = r17
            com.bytedance.sdk.openadsdk.p221b.C2703c.m14238b(r14, r1, r3)
        L62:
            r10 = r0
        L63:
            if (r10 == 0) goto L6c
            com.bytedance.sdk.openadsdk.component.reward.h r0 = r18.m15247a()
            r9.onAdLoaded(r0)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.C2817l.m15225a(com.bytedance.sdk.openadsdk.core.model.q, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.l$a, com.bytedance.sdk.openadsdk.utils.ab, com.bytedance.sdk.openadsdk.component.reward.o, boolean):void");
    }

    /* renamed from: a */
    private void m15221a(final AdSlot adSlot, final boolean z, final C3163ab c3163ab, final InterfaceC2754b interfaceC2754b) {
        if (C2528l.m13488d()) {
            C2528l.m13477b("bidding", "reward video doNetwork , get new materials:BidAdm->MD5->" + C1934b.m10683a(adSlot.getBidAdm()));
        }
        final long currentTimeMillis = System.currentTimeMillis();
        C2946s c2946s = new C2946s();
        c2946s.f11413b = z ? 2 : 1;
        if (C2985o.m16727d().mo16898k(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            c2946s.f11417f = 2;
        }
        C2985o.m16726c().mo16734a(adSlot, c2946s, 7, new InterfaceC2986p.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.l.3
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
                    C2528l.m13477b("RewardVideoLoadManager", "get material data success isPreload=" + z);
                    C2820o c2820o = new C2820o(C2817l.this.f10518b, c2928a, adSlot);
                    if (!z) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            C2703c.m14244c(c2928a.m15989e(), "rewarded_video", System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!c2928a.m15990f() && (interfaceC2754b instanceof PAGRewardedAdLoadListener) && C2985o.m16727d().mo16913s() == 0) {
                            ((PAGRewardedAdLoadListener) interfaceC2754b).onAdLoaded(c2820o.m15247a());
                        }
                    }
                    a aVar = new a(interfaceC2754b, c2928a);
                    for (int i2 = 0; i2 < c2928a.m15986c().size(); i2++) {
                        C2817l.this.m15224a(c2928a, c2928a.m15986c().get(i2), c2820o, adSlot, z, c3163ab, aVar, c2928a.m15990f());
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
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m15224a(final com.bytedance.sdk.openadsdk.core.model.C2928a r17, final com.bytedance.sdk.openadsdk.core.model.AbstractC2944q r18, final com.bytedance.sdk.openadsdk.component.reward.C2820o r19, final com.bytedance.sdk.openadsdk.AdSlot r20, final boolean r21, final com.bytedance.sdk.openadsdk.utils.C3163ab r22, final com.bytedance.sdk.openadsdk.component.reward.C2817l.a r23, final boolean r24) {
        /*
            r16 = this;
            r11 = r16
            r9 = r17
            r10 = r18
            r6 = r20
            r12 = r23
            com.bytedance.sdk.openadsdk.core.video.b.a r7 = com.bytedance.sdk.openadsdk.core.video.p253b.C3011a.m17032a()
            com.bytedance.sdk.openadsdk.component.reward.l$4 r8 = new com.bytedance.sdk.openadsdk.component.reward.l$4
            r0 = r8
            r1 = r16
            r2 = r21
            r3 = r18
            r4 = r20
            r5 = r22
            r0.<init>()
            r7.m17053a(r10, r8)
            r0 = 1
            if (r21 == 0) goto L4b
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.C2947t.m16469k(r18)
            if (r1 != 0) goto L4b
            com.bytedance.sdk.openadsdk.core.settings.e r1 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()
            java.lang.String r2 = r20.getCodeId()
            com.bytedance.sdk.openadsdk.core.settings.a r1 = r1.mo16927z(r2)
            int r1 = r1.f11858d
            if (r1 != r0) goto L4b
            android.content.Context r1 = r11.f10518b
            boolean r1 = com.bytedance.sdk.component.utils.C2531o.m13510d(r1)
            if (r1 != 0) goto L4b
            com.bytedance.sdk.openadsdk.component.reward.l$b r0 = new com.bytedance.sdk.openadsdk.component.reward.l$b
            r0.<init>(r10, r6, r9)
            r11.m15222a(r0)
            return
        L4b:
            if (r12 == 0) goto L5a
            if (r24 != 0) goto L5b
            com.bytedance.sdk.openadsdk.core.settings.e r1 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()
            int r1 = r1.mo16913s()
            if (r1 != r0) goto L5a
            goto L5b
        L5a:
            r0 = 0
        L5b:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.C2947t.m16469k(r18)
            if (r1 != 0) goto Lc9
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r1 < r2) goto La6
            com.bykv.vk.openvk.component.video.api.c.b r14 = r18.mo16236K()
            if (r14 == 0) goto Ld2
            int r0 = r18.mo16285aK()
            com.bykv.vk.openvk.component.video.api.a.b r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            java.lang.String r0 = r0.mo10119a()
            com.bytedance.sdk.openadsdk.core.video.a.b r15 = com.bytedance.sdk.openadsdk.core.model.AbstractC2944q.m16205a(r0, r10)
            java.lang.String r0 = "material_meta"
            r15.m10582a(r0, r10)
            java.lang.String r0 = "ad_slot"
            r15.m10582a(r0, r6)
            com.bytedance.sdk.openadsdk.component.reward.l$5 r8 = new com.bytedance.sdk.openadsdk.component.reward.l$5
            r0 = r8
            r1 = r16
            r2 = r19
            r3 = r21
            r4 = r18
            r5 = r20
            r6 = r22
            r7 = r23
            r10 = r8
            r8 = r24
            r9 = r17
            r13 = r10
            r10 = r14
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.video.p255d.C3018a.m17178a(r15, r13)
            goto Lc7
        La6:
            android.content.Context r0 = r11.f10518b
            com.bytedance.sdk.openadsdk.component.reward.k r13 = com.bytedance.sdk.openadsdk.component.reward.C2816k.m15205a(r0)
            com.bytedance.sdk.openadsdk.component.reward.l$6 r14 = new com.bytedance.sdk.openadsdk.component.reward.l$6
            r0 = r14
            r1 = r16
            r2 = r21
            r3 = r19
            r4 = r18
            r5 = r20
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r17
            r0.<init>()
            r13.m15213a(r10, r14)
        Lc7:
            r13 = 0
            goto Ld3
        Lc9:
            android.content.Context r1 = r11.f10518b
            com.bytedance.sdk.openadsdk.component.reward.k r1 = com.bytedance.sdk.openadsdk.component.reward.C2816k.m15205a(r1)
            r1.m15212a(r6, r9)
        Ld2:
            r13 = r0
        Ld3:
            if (r13 == 0) goto Ldc
            com.bytedance.sdk.openadsdk.component.reward.h r0 = r19.m15247a()
            r12.onAdLoaded(r0)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.C2817l.m15224a(com.bytedance.sdk.openadsdk.core.model.a, com.bytedance.sdk.openadsdk.core.model.q, com.bytedance.sdk.openadsdk.component.reward.o, com.bytedance.sdk.openadsdk.AdSlot, boolean, com.bytedance.sdk.openadsdk.utils.ab, com.bytedance.sdk.openadsdk.component.reward.l$a, boolean):void");
    }

    /* renamed from: a */
    public void m15233a(String str) {
        C2816k.m15205a(this.f10518b).m15214a(str);
    }

    /* renamed from: a */
    private void m15222a(b bVar) {
        if (bVar == null) {
            return;
        }
        if (this.f10520d.size() >= 1) {
            this.f10520d.remove(0);
        }
        this.f10520d.add(bVar);
    }

    /* renamed from: b */
    private void m15227b() {
        if (this.f10519c.get()) {
            return;
        }
        this.f10519c.set(true);
        C2538v.m13553a(this.f10522f, this.f10518b);
    }

    /* renamed from: c */
    private void m15229c() {
        if (this.f10519c.get()) {
            this.f10519c.set(false);
            try {
                C2538v.m13552a(this.f10522f);
            } catch (Exception unused) {
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.f10521e != null) {
            try {
                C2524h.m13459a().removeCallbacks(this.f10521e);
            } catch (Exception unused) {
            }
            this.f10521e = null;
        }
        m15229c();
    }

    /* compiled from: RewardVideoLoadManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.l$b */
    public static class b extends AbstractRunnableC2513h {

        /* renamed from: a */
        AbstractC2944q f10571a;

        /* renamed from: b */
        AdSlot f10572b;

        /* renamed from: c */
        C2928a f10573c;

        b(AbstractC2944q abstractC2944q, AdSlot adSlot, C2928a c2928a) {
            super("Reward Task");
            this.f10571a = abstractC2944q;
            this.f10572b = adSlot;
            this.f10573c = c2928a;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10571a == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.f10571a.mo16236K() != null) {
                    C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(this.f10571a.mo16285aK()).mo10119a(), this.f10571a);
                    m16205a.m10582a("material_meta", this.f10571a);
                    m16205a.m10582a("ad_slot", this.f10572b);
                    C3018a.m17178a(m16205a, new AbstractC1932b() { // from class: com.bytedance.sdk.openadsdk.component.reward.l.b.1
                        @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
                        /* renamed from: a */
                        public void mo10679a(C1927c c1927c, int i2) {
                            C2528l.m13482c("RewardVideoLoadManager", "RewardVideoLog: onVideoPreloadSuccess with net change !!");
                            C2816k.m15205a(C2985o.m16723a()).m15212a(b.this.f10572b, b.this.f10573c);
                        }

                        @Override // com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a.a
                        /* renamed from: a */
                        public void mo10680a(C1927c c1927c, int i2, String str) {
                            C2528l.m13482c("RewardVideoLoadManager", "RewardVideoLog: onVideoPreloadFail with net change !!");
                        }
                    });
                    return;
                }
                return;
            }
            C2816k.m15205a(C2985o.m16723a()).m15213a(this.f10571a, new C2816k.a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.l.b.2
                @Override // com.bytedance.sdk.openadsdk.component.reward.C2816k.a
                /* renamed from: a */
                public void mo15216a(boolean z, Object obj) {
                    if (z) {
                        C2528l.m13482c("RewardVideoLoadManager", "RewardVideoLog: onVideoPreloadSuccess with net change !!");
                        C2816k.m15205a(C2985o.m16723a()).m15212a(b.this.f10572b, b.this.f10573c);
                    } else {
                        C2528l.m13482c("RewardVideoLoadManager", "RewardVideoLog: onVideoPreloadFail with net change !!");
                    }
                }
            });
        }
    }

    /* compiled from: RewardVideoLoadManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.l$a */
    private static class a implements PAGRewardedAdLoadListener {

        /* renamed from: a */
        private final InterfaceC2754b f10566a;

        /* renamed from: b */
        private final AtomicBoolean f10567b;

        /* renamed from: c */
        private final AtomicInteger f10568c;

        /* renamed from: d */
        private final C2928a f10569d;

        private a(InterfaceC2754b interfaceC2754b, C2928a c2928a) {
            this.f10567b = new AtomicBoolean(false);
            this.f10566a = interfaceC2754b;
            this.f10569d = c2928a;
            this.f10568c = new AtomicInteger(m15235a());
        }

        /* renamed from: a */
        private int m15235a() {
            if (!this.f10569d.m15988d()) {
                return 0;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.f10569d.m15986c().size(); i3++) {
                AbstractC2944q abstractC2944q = this.f10569d.m15986c().get(i3);
                if (abstractC2944q != null && !C2947t.m16469k(abstractC2944q) && abstractC2944q.mo16236K() != null) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
        public void onError(int i2, String str) {
            if (this.f10568c.decrementAndGet() <= 0 && (this.f10566a instanceof PAGRewardedAdLoadListener) && this.f10567b.compareAndSet(false, true)) {
                this.f10566a.onError(i2, str);
                C3095b.m17790a("choose_ad_load_error", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.component.reward.l.a.1
                    @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
                    public InterfaceC3092a getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", a.this.f10569d.m15974a());
                        return C3093b.m17751b().m17755a("choose_ad_load_error").m17757b(jSONObject.toString());
                    }
                });
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.f10568c.decrementAndGet();
            if ((this.f10566a instanceof PAGRewardedAdLoadListener) && this.f10567b.compareAndSet(false, true)) {
                ((PAGRewardedAdLoadListener) this.f10566a).onAdLoaded(pAGRewardedAd);
            }
        }
    }
}
