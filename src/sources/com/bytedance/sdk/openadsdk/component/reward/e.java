package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.component.reward.d;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.video.b.a;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: FullScreenVideoLoadManager.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f5482a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f5483b;

    /* renamed from: e, reason: collision with root package name */
    private com.bytedance.sdk.component.g.h f5486e;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f5484c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    private final List<b> f5485d = Collections.synchronizedList(new ArrayList());

    /* renamed from: f, reason: collision with root package name */
    private final v.a f5487f = new v.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.7
        @Override // com.bytedance.sdk.component.utils.v.a
        public void a(Context context, Intent intent, boolean z, int i2) {
            if (z) {
                if (e.this.f5486e == null) {
                    e eVar = e.this;
                    eVar.f5486e = new com.bytedance.sdk.openadsdk.component.reward.b("fsv net connect task", eVar.f5485d);
                }
                com.bytedance.sdk.component.utils.h.a().post(e.this.f5486e);
            }
        }
    };

    public static e a(Context context) {
        if (f5482a == null) {
            synchronized (e.class) {
                if (f5482a == null) {
                    f5482a = new e(context);
                }
            }
        }
        return f5482a;
    }

    private e(Context context) {
        this.f5483b = context == null ? com.bytedance.sdk.openadsdk.core.o.a() : context.getApplicationContext();
        b();
    }

    public void a() {
        try {
            d.a(this.f5483b).a();
        } catch (Throwable unused) {
        }
    }

    public void a(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || d.a(this.f5483b).b(adSlot.getCodeId()) != null) {
            return;
        }
        b(adSlot);
    }

    public void a(AdSlot adSlot, com.bytedance.sdk.openadsdk.common.b bVar) {
        a(adSlot, false, bVar);
    }

    public void b(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getBidAdm())) {
            a(adSlot, true, null);
        }
    }

    private void a(final AdSlot adSlot, boolean z, com.bytedance.sdk.openadsdk.common.b bVar) {
        final ab a2 = ab.a();
        if (z) {
            a(adSlot, true, a2, bVar);
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.a b2 = d.a(this.f5483b).b(adSlot.getCodeId());
        if (b2 != null && b2.d()) {
            n nVar = new n(this.f5483b, b2);
            if (!b2.f() && !t.k(b2.e())) {
                nVar.b();
            }
            if (bVar != null) {
                if (!b2.f() && (bVar instanceof PAGInterstitialAdLoadListener) && com.bytedance.sdk.openadsdk.core.o.d().s() == 0) {
                    ((PAGInterstitialAdLoadListener) bVar).onAdLoaded(nVar.a());
                }
                a aVar = new a(bVar, b2);
                for (int i2 = 0; i2 < b2.c().size(); i2++) {
                    a(b2.c().get(i2), adSlot, aVar, a2, nVar, b2.f());
                }
            }
            for (int i3 = 0; i3 < b2.c().size(); i3++) {
                final q qVar = b2.c().get(i3);
                com.bytedance.sdk.openadsdk.core.video.b.a.a().a(qVar, new a.InterfaceC0147a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.1
                    @Override // com.bytedance.sdk.openadsdk.core.video.b.a.InterfaceC0147a
                    public void a(boolean z2) {
                        if (t.k(qVar)) {
                            com.bytedance.sdk.openadsdk.b.c.b(qVar, ac.c(adSlot.getDurationSlotType()), a2);
                        }
                    }
                });
            }
            com.bytedance.sdk.component.utils.l.b("ScreenVideoLoadM", "get cache data success");
            com.bytedance.sdk.component.utils.l.b("bidding", "full video get cache data success");
            return;
        }
        a(adSlot, false, a2, bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.o.d().s() != 1) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(final com.bytedance.sdk.openadsdk.core.model.q r14, final com.bytedance.sdk.openadsdk.AdSlot r15, final com.bytedance.sdk.openadsdk.component.reward.e.a r16, final com.bytedance.sdk.openadsdk.utils.ab r17, final com.bytedance.sdk.openadsdk.component.reward.n r18, final boolean r19) {
        /*
            r13 = this;
            r2 = r14
            r9 = r16
            r10 = 0
            if (r9 == 0) goto L14
            r0 = 1
            if (r19 != 0) goto L15
            com.bytedance.sdk.openadsdk.core.settings.e r1 = com.bytedance.sdk.openadsdk.core.o.d()
            int r1 = r1.s()
            if (r1 != r0) goto L14
            goto L15
        L14:
            r0 = 0
        L15:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.t.k(r14)
            if (r1 != 0) goto L68
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.q.c(r14)
            if (r1 == 0) goto L68
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            if (r1 < r3) goto L5a
            com.bykv.vk.openvk.component.video.api.c.b r8 = r14.K()
            int r0 = r14.aK()
            com.bykv.vk.openvk.component.video.api.a.b r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            java.lang.String r0 = r0.a()
            com.bytedance.sdk.openadsdk.core.video.a.b r11 = com.bytedance.sdk.openadsdk.core.model.q.a(r0, r14)
            java.lang.String r0 = "material_meta"
            r11.a(r0, r14)
            java.lang.String r0 = "ad_slot"
            r3 = r15
            r11.a(r0, r15)
            com.bytedance.sdk.openadsdk.component.reward.e$2 r12 = new com.bytedance.sdk.openadsdk.component.reward.e$2
            r0 = r12
            r1 = r13
            r2 = r14
            r4 = r17
            r5 = r16
            r6 = r19
            r7 = r18
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.video.d.a.a(r11, r12)
            goto L69
        L5a:
            r3 = r15
            int r1 = r15.getDurationSlotType()
            java.lang.String r1 = com.bytedance.sdk.openadsdk.utils.ac.c(r1)
            r3 = r17
            com.bytedance.sdk.openadsdk.b.c.b(r14, r1, r3)
        L68:
            r10 = r0
        L69:
            if (r10 == 0) goto L72
            com.bytedance.sdk.openadsdk.component.reward.f r0 = r18.a()
            r9.onAdLoaded(r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.e.a(com.bytedance.sdk.openadsdk.core.model.q, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.e$a, com.bytedance.sdk.openadsdk.utils.ab, com.bytedance.sdk.openadsdk.component.reward.n, boolean):void");
    }

    private void a(final AdSlot adSlot, final boolean z, final ab abVar, final com.bytedance.sdk.openadsdk.common.b bVar) {
        final long currentTimeMillis = System.currentTimeMillis();
        s sVar = new s();
        sVar.f6428c = z ? 2 : 1;
        if (com.bytedance.sdk.openadsdk.core.o.d().k(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            sVar.f6431f = 2;
        }
        com.bytedance.sdk.openadsdk.core.o.c().a(adSlot, sVar, 8, new p.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.3
            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(int i2, String str) {
                com.bytedance.sdk.openadsdk.common.b bVar2;
                if (z || (bVar2 = bVar) == null) {
                    return;
                }
                bVar2.onError(i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(com.bytedance.sdk.openadsdk.core.model.a aVar, com.bytedance.sdk.openadsdk.core.model.b bVar2) {
                com.bytedance.sdk.openadsdk.common.b bVar3;
                if (aVar.c() != null && !aVar.c().isEmpty()) {
                    com.bytedance.sdk.component.utils.l.b("ScreenVideoLoadM", "get material data success isPreload=" + z);
                    n nVar = new n(e.this.f5483b, aVar);
                    if (!z) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.b.c.c(aVar.e(), "fullscreen_interstitial_ad", System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!aVar.f() && (bVar instanceof PAGInterstitialAdLoadListener) && com.bytedance.sdk.openadsdk.core.o.d().s() == 0) {
                            ((PAGInterstitialAdLoadListener) bVar).onAdLoaded(nVar.a());
                        }
                    }
                    a aVar2 = new a(bVar, aVar);
                    for (int i2 = 0; i2 < aVar.c().size(); i2++) {
                        e.this.a(aVar, aVar.c().get(i2), nVar, adSlot, z, abVar, aVar2, aVar.f());
                    }
                    return;
                }
                if (z || (bVar3 = bVar) == null) {
                    return;
                }
                bVar3.onError(-3, com.bytedance.sdk.openadsdk.core.g.a(-3));
                bVar2.a(-3);
                com.bytedance.sdk.openadsdk.core.model.b.a(bVar2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(final com.bytedance.sdk.openadsdk.core.model.a r17, final com.bytedance.sdk.openadsdk.core.model.q r18, final com.bytedance.sdk.openadsdk.component.reward.n r19, final com.bytedance.sdk.openadsdk.AdSlot r20, final boolean r21, final com.bytedance.sdk.openadsdk.utils.ab r22, final com.bytedance.sdk.openadsdk.component.reward.e.a r23, final boolean r24) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.e.a(com.bytedance.sdk.openadsdk.core.model.a, com.bytedance.sdk.openadsdk.core.model.q, com.bytedance.sdk.openadsdk.component.reward.n, com.bytedance.sdk.openadsdk.AdSlot, boolean, com.bytedance.sdk.openadsdk.utils.ab, com.bytedance.sdk.openadsdk.component.reward.e$a, boolean):void");
    }

    public void a(String str) {
        d.a(this.f5483b).a(str);
    }

    private void a(b bVar) {
        if (bVar == null) {
            return;
        }
        if (this.f5485d.size() >= 1) {
            this.f5485d.remove(0);
        }
        this.f5485d.add(bVar);
    }

    private void b() {
        if (this.f5484c.get()) {
            return;
        }
        this.f5484c.set(true);
        v.a(this.f5487f, this.f5483b);
    }

    private void c() {
        if (this.f5484c.get()) {
            this.f5484c.set(false);
            try {
                v.a(this.f5487f);
            } catch (Exception unused) {
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.f5486e != null) {
            try {
                com.bytedance.sdk.component.utils.h.a().removeCallbacks(this.f5486e);
            } catch (Exception unused) {
            }
            this.f5486e = null;
        }
        c();
    }

    /* compiled from: FullScreenVideoLoadManager.java */
    private static class b extends com.bytedance.sdk.component.g.h {

        /* renamed from: a, reason: collision with root package name */
        q f5536a;

        /* renamed from: b, reason: collision with root package name */
        AdSlot f5537b;

        /* renamed from: c, reason: collision with root package name */
        com.bytedance.sdk.openadsdk.core.model.a f5538c;

        b(q qVar, AdSlot adSlot) {
            super("Fullscreen Task");
            this.f5536a = qVar;
            this.f5537b = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5536a == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.f5536a.K() != null) {
                    com.bytedance.sdk.openadsdk.core.video.a.b a2 = q.a(CacheDirFactory.getICacheDir(this.f5536a.aK()).a(), this.f5536a);
                    a2.a("material_meta", this.f5536a);
                    a2.a("ad_slot", this.f5537b);
                    com.bytedance.sdk.component.utils.l.c("ScreenVideoLoadM", "FullScreenLog: preload video ");
                    com.bytedance.sdk.openadsdk.core.video.d.a.a(a2, new com.bykv.vk.openvk.component.video.api.e.b() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.b.1
                        @Override // com.bykv.vk.openvk.component.video.api.e.a.InterfaceC0099a
                        public void a(com.bykv.vk.openvk.component.video.api.c.c cVar, int i2) {
                            d.a(com.bytedance.sdk.openadsdk.core.o.a()).a(b.this.f5537b, b.this.f5538c);
                            com.bytedance.sdk.component.utils.l.c("ScreenVideoLoadM", "FullScreenLog: preload video success with net change ");
                        }

                        @Override // com.bykv.vk.openvk.component.video.api.e.a.InterfaceC0099a
                        public void a(com.bykv.vk.openvk.component.video.api.c.c cVar, int i2, String str) {
                            com.bytedance.sdk.component.utils.l.c("ScreenVideoLoadM", "FullScreenLog: preload video success with net fail with net change ");
                        }
                    });
                    return;
                }
                return;
            }
            d.a(com.bytedance.sdk.openadsdk.core.o.a()).a(this.f5536a, new d.a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.b.2
                @Override // com.bytedance.sdk.openadsdk.component.reward.d.a
                public void a(boolean z, Object obj) {
                    if (z) {
                        d.a(com.bytedance.sdk.openadsdk.core.o.a()).a(b.this.f5537b, b.this.f5538c);
                        com.bytedance.sdk.component.utils.l.c("ScreenVideoLoadM", "FullScreenLog: preload video success with net change ");
                    } else {
                        com.bytedance.sdk.component.utils.l.c("ScreenVideoLoadM", "FullScreenLog: preload video success with net fail ");
                    }
                }
            });
        }
    }

    /* compiled from: FullScreenVideoLoadManager.java */
    private static class a implements PAGInterstitialAdLoadListener {

        /* renamed from: a, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.common.b f5531a;

        /* renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f5532b;

        /* renamed from: c, reason: collision with root package name */
        private final AtomicInteger f5533c;

        /* renamed from: d, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.core.model.a f5534d;

        private a(com.bytedance.sdk.openadsdk.common.b bVar, com.bytedance.sdk.openadsdk.core.model.a aVar) {
            this.f5532b = new AtomicBoolean(false);
            this.f5531a = bVar;
            this.f5534d = aVar;
            this.f5533c = new AtomicInteger(a());
        }

        private int a() {
            if (!this.f5534d.d()) {
                return 0;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.f5534d.c().size(); i3++) {
                q qVar = this.f5534d.c().get(i3);
                if (qVar != null && !t.k(qVar) && qVar.K() != null) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.b
        public void onError(int i2, String str) {
            if (this.f5533c.decrementAndGet() > 0 || !this.f5532b.compareAndSet(false, true)) {
                return;
            }
            this.f5531a.onError(i2, str);
            com.bytedance.sdk.openadsdk.j.b.a("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.e.a.1
                @Override // com.bytedance.sdk.openadsdk.j.a
                public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", a.this.f5534d.a());
                    return com.bytedance.sdk.openadsdk.j.a.b.b().a("choose_ad_load_error").b(jSONObject.toString());
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.f5533c.decrementAndGet();
            if ((this.f5531a instanceof PAGInterstitialAdLoadListener) && this.f5532b.compareAndSet(false, true)) {
                ((PAGInterstitialAdLoadListener) this.f5531a).onAdLoaded(pAGInterstitialAd);
            }
        }
    }
}
