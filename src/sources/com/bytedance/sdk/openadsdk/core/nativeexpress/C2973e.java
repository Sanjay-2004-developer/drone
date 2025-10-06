package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.common.InterfaceC2754b;
import com.bytedance.sdk.openadsdk.core.C2897g;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2882c;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.core.video.p252a.C3010b;
import com.bytedance.sdk.openadsdk.core.video.p255d.C3018a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ExpressAdLoadManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.e */
/* loaded from: classes2.dex */
public class C2973e {

    /* renamed from: j */
    private static final Set<C2973e> f11715j = Collections.synchronizedSet(new HashSet());

    /* renamed from: a */
    private AdSlot f11716a;

    /* renamed from: c */
    private final Context f11718c;

    /* renamed from: d */
    private PAGBannerAdLoadListener f11719d;

    /* renamed from: f */
    private List<AbstractC2944q> f11721f;

    /* renamed from: g */
    private List<AbstractC2944q> f11722g;

    /* renamed from: h */
    private a f11723h;

    /* renamed from: e */
    private final AtomicBoolean f11720e = new AtomicBoolean(false);

    /* renamed from: i */
    private int f11724i = 5;

    /* renamed from: k */
    private final ScheduledFuture<?> f11725k = null;

    /* renamed from: l */
    private ScheduledFuture<?> f11726l = null;

    /* renamed from: m */
    private ScheduledFuture<?> f11727m = null;

    /* renamed from: n */
    private final C3163ab f11728n = C3163ab.m18266b();

    /* renamed from: b */
    private final InterfaceC2986p f11717b = C2985o.m16726c();

    /* compiled from: ExpressAdLoadManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.e$a */
    public interface a {
        /* renamed from: a */
        void mo15591a();

        /* renamed from: a */
        void mo15592a(List<AbstractC2944q> list);
    }

    private C2973e(Context context) {
        if (context != null) {
            this.f11718c = context.getApplicationContext();
        } else {
            this.f11718c = C2985o.m16723a();
        }
        f11715j.add(this);
    }

    /* renamed from: a */
    public static C2973e m16656a(Context context) {
        return new C2973e(context);
    }

    /* renamed from: a */
    public void m16678a(AdSlot adSlot, int i2, InterfaceC2754b interfaceC2754b, int i3) {
        m16679a(adSlot, i2, interfaceC2754b, null, i3);
    }

    /* renamed from: a */
    public void m16679a(AdSlot adSlot, int i2, InterfaceC2754b interfaceC2754b, a aVar, int i3) {
        this.f11728n.m18269d();
        if (this.f11720e.get()) {
            C2528l.m13490e("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.f11724i = i2;
        this.f11720e.set(true);
        this.f11716a = adSlot;
        if (interfaceC2754b instanceof PAGBannerAdLoadListener) {
            this.f11719d = (PAGBannerAdLoadListener) interfaceC2754b;
        }
        this.f11723h = aVar;
        m16663a(adSlot, interfaceC2754b);
    }

    /* renamed from: a */
    private void m16663a(final AdSlot adSlot, InterfaceC2754b interfaceC2754b) {
        if (adSlot == null) {
            return;
        }
        C2946s c2946s = new C2946s();
        c2946s.f11417f = 2;
        this.f11717b.mo16734a(adSlot, c2946s, this.f11724i, new InterfaceC2986p.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.e.1
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14582a(int i2, String str) {
                C2973e.this.m16661a(i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
            /* renamed from: a */
            public void mo14583a(C2928a c2928a, C2929b c2929b) {
                if (c2928a.m15986c() == null || c2928a.m15986c().isEmpty()) {
                    C2973e.this.m16661a(-3, C2897g.m15677a(-3));
                    c2929b.m16003a(-3);
                    C2929b.m16001a(c2929b);
                    return;
                }
                C2973e.this.f11721f = c2928a.m15986c();
                C2973e.this.f11722g = c2928a.m15986c();
                C2973e.this.m16662a(adSlot);
                C2973e c2973e = C2973e.this;
                c2973e.m16667a(c2973e.f11728n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16662a(AdSlot adSlot) {
        List<AbstractC2944q> list = this.f11721f;
        if (list == null) {
            return;
        }
        for (AbstractC2944q abstractC2944q : list) {
            if (AbstractC2944q.m16212c(abstractC2944q) && abstractC2944q.mo16236K() != null && abstractC2944q.mo16236K().m10565k() != null) {
                if (C2985o.m16727d().mo16886e(String.valueOf(abstractC2944q.mo16300aZ())) && C2985o.m16727d().mo16856X()) {
                    C3010b m16205a = AbstractC2944q.m16205a(CacheDirFactory.getICacheDir(abstractC2944q.mo16285aK()).mo10124c(), abstractC2944q);
                    m16205a.m10582a("material_meta", abstractC2944q);
                    m16205a.m10582a("ad_slot", adSlot);
                    C3018a.m17178a(m16205a, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16667a(final C3163ab c3163ab) {
        if (this.f11720e.getAndSet(false)) {
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.e.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C2973e.this.f11722g == null || C2973e.this.f11722g.size() <= 0) {
                        if (C2973e.this.f11723h != null) {
                            C2973e.this.f11723h.mo15591a();
                        }
                    } else {
                        C2973e.this.m16673b(c3163ab);
                        if (C2973e.this.f11723h != null) {
                            C2973e.this.f11723h.mo15592a(C2973e.this.f11722g);
                        }
                    }
                    C2973e.this.m16659a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16673b(C3163ab c3163ab) {
        if (this.f11719d != null) {
            Iterator<AbstractC2944q> it = this.f11722g.iterator();
            PAGBannerAd pAGBannerAd = null;
            while (it.hasNext() && (pAGBannerAd = m16655a(it.next())) == null) {
            }
            if (pAGBannerAd != null) {
                if (!TextUtils.isEmpty(this.f11716a.getBidAdm())) {
                    C2703c.m14244c(this.f11722g.get(0), C3164ac.m18296c(this.f11724i), this.f11728n.m18268c());
                } else {
                    C2703c.m14238b(this.f11722g.get(0), C3164ac.m18296c(this.f11716a.getDurationSlotType()), c3163ab);
                }
                this.f11719d.onAdLoaded(pAGBannerAd);
                return;
            }
            this.f11719d.onError(103, C2897g.m15677a(103));
            m16660a(103);
        }
    }

    /* renamed from: a */
    private void m16660a(int i2) {
        List<AbstractC2944q> list = this.f11721f;
        C3093b m17762e = C3093b.m17751b().m17754a(this.f11724i).m17758c(this.f11716a.getCodeId()).m17762e((list == null || list.size() <= 0) ? "" : this.f11721f.get(0).mo16336bc());
        m17762e.m17756b(i2).m17764f(C2897g.m15677a(i2));
        C3095b.m17787a().m17795a(m17762e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16661a(int i2, String str) {
        if (this.f11720e.getAndSet(false)) {
            PAGBannerAdLoadListener pAGBannerAdLoadListener = this.f11719d;
            if (pAGBannerAdLoadListener != null) {
                pAGBannerAdLoadListener.onError(i2, str);
            }
            a aVar = this.f11723h;
            if (aVar != null) {
                aVar.mo15591a();
            }
            m16659a();
        }
    }

    /* renamed from: a */
    private PAGBannerAd m16655a(AbstractC2944q abstractC2944q) {
        if (this.f11724i != 1) {
            return null;
        }
        if (abstractC2944q.mo16236K() != null) {
            return new C2882c(this.f11718c, abstractC2944q, this.f11716a);
        }
        return new C2880a(this.f11718c, abstractC2944q, this.f11716a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16659a() {
        List<AbstractC2944q> list = this.f11721f;
        if (list != null) {
            list.clear();
        }
        List<AbstractC2944q> list2 = this.f11722g;
        if (list2 != null) {
            list2.clear();
        }
        m16668a(true);
        m16674b(true);
        m16676c(true);
        m16671b();
    }

    /* renamed from: a */
    private void m16668a(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f11726l;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            C2528l.m13490e("ExpressAdLoadManager", "CheckValidFutureTask-->cancel......success=" + this.f11726l.cancel(z));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private void m16674b(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f11727m;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            C2528l.m13477b("ExpressAdLoadManager", "CheckValidDoneFutureTask-->cancel.....success=" + this.f11727m.cancel(z));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private void m16676c(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f11725k;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            C2528l.m13490e("ExpressAdLoadManager", "TimeOutFutureTask-->cancel......success=" + this.f11725k.cancel(z));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private void m16671b() {
        f11715j.remove(this);
    }
}
