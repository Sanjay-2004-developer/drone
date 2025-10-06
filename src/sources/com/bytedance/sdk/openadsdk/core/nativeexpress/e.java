package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ExpressAdLoadManager.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: j, reason: collision with root package name */
    private static final Set<e> f6609j = Collections.synchronizedSet(new HashSet());

    /* renamed from: a, reason: collision with root package name */
    private AdSlot f6610a;

    /* renamed from: c, reason: collision with root package name */
    private final Context f6612c;

    /* renamed from: d, reason: collision with root package name */
    private PAGBannerAdLoadListener f6613d;

    /* renamed from: f, reason: collision with root package name */
    private List<q> f6615f;

    /* renamed from: g, reason: collision with root package name */
    private List<q> f6616g;

    /* renamed from: h, reason: collision with root package name */
    private a f6617h;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f6614e = new AtomicBoolean(false);

    /* renamed from: i, reason: collision with root package name */
    private int f6618i = 5;

    /* renamed from: k, reason: collision with root package name */
    private final ScheduledFuture<?> f6619k = null;

    /* renamed from: l, reason: collision with root package name */
    private ScheduledFuture<?> f6620l = null;

    /* renamed from: m, reason: collision with root package name */
    private ScheduledFuture<?> f6621m = null;

    /* renamed from: n, reason: collision with root package name */
    private final ab f6622n = ab.b();

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.p f6611b = com.bytedance.sdk.openadsdk.core.o.c();

    /* compiled from: ExpressAdLoadManager.java */
    public interface a {
        void a();

        void a(List<q> list);
    }

    private e(Context context) {
        if (context != null) {
            this.f6612c = context.getApplicationContext();
        } else {
            this.f6612c = com.bytedance.sdk.openadsdk.core.o.a();
        }
        f6609j.add(this);
    }

    public static e a(Context context) {
        return new e(context);
    }

    public void a(AdSlot adSlot, int i2, com.bytedance.sdk.openadsdk.common.b bVar, int i3) {
        a(adSlot, i2, bVar, null, i3);
    }

    public void a(AdSlot adSlot, int i2, com.bytedance.sdk.openadsdk.common.b bVar, a aVar, int i3) {
        this.f6622n.d();
        if (this.f6614e.get()) {
            com.bytedance.sdk.component.utils.l.e("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.f6618i = i2;
        this.f6614e.set(true);
        this.f6610a = adSlot;
        if (bVar instanceof PAGBannerAdLoadListener) {
            this.f6613d = (PAGBannerAdLoadListener) bVar;
        }
        this.f6617h = aVar;
        a(adSlot, bVar);
    }

    private void a(final AdSlot adSlot, com.bytedance.sdk.openadsdk.common.b bVar) {
        if (adSlot == null) {
            return;
        }
        s sVar = new s();
        sVar.f6431f = 2;
        this.f6611b.a(adSlot, sVar, this.f6618i, new p.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.e.1
            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(int i2, String str) {
                e.this.a(i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(com.bytedance.sdk.openadsdk.core.model.a aVar, com.bytedance.sdk.openadsdk.core.model.b bVar2) {
                if (aVar.c() == null || aVar.c().isEmpty()) {
                    e.this.a(-3, com.bytedance.sdk.openadsdk.core.g.a(-3));
                    bVar2.a(-3);
                    com.bytedance.sdk.openadsdk.core.model.b.a(bVar2);
                    return;
                }
                e.this.f6615f = aVar.c();
                e.this.f6616g = aVar.c();
                e.this.a(adSlot);
                e eVar = e.this;
                eVar.a(eVar.f6622n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdSlot adSlot) {
        List<q> list = this.f6615f;
        if (list == null) {
            return;
        }
        for (q qVar : list) {
            if (q.c(qVar) && qVar.K() != null && qVar.K().k() != null) {
                if (com.bytedance.sdk.openadsdk.core.o.d().e(String.valueOf(qVar.aZ())) && com.bytedance.sdk.openadsdk.core.o.d().X()) {
                    com.bytedance.sdk.openadsdk.core.video.a.b a2 = q.a(CacheDirFactory.getICacheDir(qVar.aK()).c(), qVar);
                    a2.a("material_meta", qVar);
                    a2.a("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.video.d.a.a(a2, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final ab abVar) {
        if (this.f6614e.getAndSet(false)) {
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.e.2
                @Override // java.lang.Runnable
                public void run() {
                    if (e.this.f6616g == null || e.this.f6616g.size() <= 0) {
                        if (e.this.f6617h != null) {
                            e.this.f6617h.a();
                        }
                    } else {
                        e.this.b(abVar);
                        if (e.this.f6617h != null) {
                            e.this.f6617h.a(e.this.f6616g);
                        }
                    }
                    e.this.a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ab abVar) {
        if (this.f6613d != null) {
            Iterator<q> it = this.f6616g.iterator();
            PAGBannerAd pAGBannerAd = null;
            while (it.hasNext() && (pAGBannerAd = a(it.next())) == null) {
            }
            if (pAGBannerAd != null) {
                if (!TextUtils.isEmpty(this.f6610a.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.b.c.c(this.f6616g.get(0), ac.c(this.f6618i), this.f6622n.c());
                } else {
                    com.bytedance.sdk.openadsdk.b.c.b(this.f6616g.get(0), ac.c(this.f6610a.getDurationSlotType()), abVar);
                }
                this.f6613d.onAdLoaded(pAGBannerAd);
                return;
            }
            this.f6613d.onError(103, com.bytedance.sdk.openadsdk.core.g.a(103));
            a(103);
        }
    }

    private void a(int i2) {
        List<q> list = this.f6615f;
        com.bytedance.sdk.openadsdk.j.a.b e2 = com.bytedance.sdk.openadsdk.j.a.b.b().a(this.f6618i).c(this.f6610a.getCodeId()).e((list == null || list.size() <= 0) ? "" : this.f6615f.get(0).bc());
        e2.b(i2).f(com.bytedance.sdk.openadsdk.core.g.a(i2));
        com.bytedance.sdk.openadsdk.j.b.a().a(e2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str) {
        if (this.f6614e.getAndSet(false)) {
            PAGBannerAdLoadListener pAGBannerAdLoadListener = this.f6613d;
            if (pAGBannerAdLoadListener != null) {
                pAGBannerAdLoadListener.onError(i2, str);
            }
            a aVar = this.f6617h;
            if (aVar != null) {
                aVar.a();
            }
            a();
        }
    }

    private PAGBannerAd a(q qVar) {
        if (this.f6618i != 1) {
            return null;
        }
        if (qVar.K() != null) {
            return new com.bytedance.sdk.openadsdk.core.bannerexpress.c(this.f6612c, qVar, this.f6610a);
        }
        return new com.bytedance.sdk.openadsdk.core.bannerexpress.a(this.f6612c, qVar, this.f6610a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        List<q> list = this.f6615f;
        if (list != null) {
            list.clear();
        }
        List<q> list2 = this.f6616g;
        if (list2 != null) {
            list2.clear();
        }
        a(true);
        b(true);
        c(true);
        b();
    }

    private void a(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f6620l;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.l.e("ExpressAdLoadManager", "CheckValidFutureTask-->cancel......success=" + this.f6620l.cancel(z));
        } catch (Throwable unused) {
        }
    }

    private void b(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f6621m;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.l.b("ExpressAdLoadManager", "CheckValidDoneFutureTask-->cancel.....success=" + this.f6621m.cancel(z));
        } catch (Throwable unused) {
        }
    }

    private void c(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f6619k;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.l.e("ExpressAdLoadManager", "TimeOutFutureTask-->cancel......success=" + this.f6619k.cancel(z));
        } catch (Throwable unused) {
        }
    }

    private void b() {
        f6609j.remove(this);
    }
}
