package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.v;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TTAppOpenAdLoadManager.java */
/* loaded from: classes2.dex */
public class g implements x.a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5187a;

    /* renamed from: b, reason: collision with root package name */
    private final p<com.bytedance.sdk.openadsdk.b.a> f5188b;

    /* renamed from: c, reason: collision with root package name */
    private final f f5189c;

    /* renamed from: f, reason: collision with root package name */
    private AdSlot f5192f;

    /* renamed from: g, reason: collision with root package name */
    private PAGAppOpenAdLoadListener f5193g;

    /* renamed from: h, reason: collision with root package name */
    private int f5194h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f5197k;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f5190d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private int f5191e = 0;

    /* renamed from: i, reason: collision with root package name */
    private volatile int f5195i = 0;

    /* renamed from: j, reason: collision with root package name */
    private final v f5196j = new v();

    public g(Context context) {
        if (context != null) {
            this.f5187a = context.getApplicationContext();
        } else {
            this.f5187a = o.a();
        }
        this.f5188b = o.c();
        this.f5189c = f.a(this.f5187a);
    }

    public static g a(Context context) {
        return new g(context);
    }

    public void a(AdSlot adSlot, com.bytedance.sdk.openadsdk.common.b bVar, int i2) {
        if (bVar == null) {
            return;
        }
        if (i2 <= 0) {
            l.b("TTAppOpenAdLoadManager", "Since the timeout value passed by loadAppOpenAd is <=0, now it is set to the default value of 3500ms");
            i2 = IronSourceConstants.BN_AUCTION_REQUEST;
        }
        this.f5192f = adSlot;
        this.f5196j.f6460a = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (bVar instanceof PAGAppOpenAdLoadListener) {
            this.f5193g = (PAGAppOpenAdLoadListener) bVar;
        }
        this.f5191e = a(this.f5192f);
        this.f5194h = i2;
        this.f5196j.a(ab.a());
        if (this.f5196j.f6460a || com.bytedance.sdk.openadsdk.core.settings.o.aj().x(this.f5192f.getCodeId()) == 0) {
            b(this.f5192f);
        }
        if (this.f5196j.f6460a) {
            return;
        }
        new x(com.bytedance.sdk.openadsdk.core.l.b().getLooper(), this).sendEmptyMessageDelayed(1, i2);
        a();
    }

    private void b(final AdSlot adSlot) {
        final ab a2 = ab.a();
        this.f5195i = 1;
        s sVar = new s();
        sVar.f6433h = this.f5196j;
        sVar.f6429d = 1;
        sVar.f6431f = 2;
        this.f5188b.a(adSlot, sVar, 3, new p.a() { // from class: com.bytedance.sdk.openadsdk.component.g.1
            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(int i2, String str) {
                g.this.f5195i = 3;
                l.b("TTAppOpenAdLoadManager", "try load app open ad from network fail, " + i2 + ", " + str);
                g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(2, 100, i2, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.p.a
            public void a(com.bytedance.sdk.openadsdk.core.model.a aVar, com.bytedance.sdk.openadsdk.core.model.b bVar) {
                g.this.f5195i = 2;
                l.b("TTAppOpenAdLoadManager", "try load app open ad from network success");
                if (aVar == null || aVar.c() == null || aVar.c().size() == 0) {
                    g.this.f5195i = 3;
                    g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(2, 100, 20001, com.bytedance.sdk.openadsdk.core.g.a(20001)));
                    bVar.a(-3);
                    com.bytedance.sdk.openadsdk.core.model.b.a(bVar);
                    return;
                }
                final q qVar = aVar.c().get(0);
                long m2 = qVar.m();
                g.this.f5196j.f6461b = m2;
                if (qVar.br()) {
                    g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 100, qVar));
                } else if (q.c(qVar)) {
                    g.this.a(qVar, adSlot);
                } else {
                    if (o.d().k() == 1) {
                        g.this.f5196j.f6461b = -1L;
                        g.this.f5196j.a(3);
                        g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 100, qVar));
                    }
                    g.this.a(qVar);
                }
                if (g.this.f5196j.f6460a) {
                    com.bytedance.sdk.openadsdk.b.c.c(qVar, "open_ad", a2.c());
                    l.a("TTAppOpenAdLoadManager", "onAdLoad: invoke callback after ", Long.valueOf(m2), "ms for bidding");
                    if (m2 == 0) {
                        g.this.f5196j.a(2);
                        g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 100, qVar));
                    } else {
                        com.bytedance.sdk.openadsdk.core.l.b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.g.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                g.this.f5196j.a(2);
                                g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 100, qVar));
                            }
                        }, m2);
                    }
                }
            }
        });
    }

    private void a() {
        aa.b(new h("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.g.2
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                q e2 = g.this.f5189c.e(g.this.f5191e);
                if (e2 == null) {
                    g.this.a(false);
                    return;
                }
                boolean c2 = q.c(e2);
                if (e2.br()) {
                    g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 101, e2));
                    return;
                }
                if (c2 || o.d().k() != 1) {
                    z = false;
                } else {
                    g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 101, e2));
                    z = true;
                }
                if (g.this.f5189c.b(g.this.f5191e) || g.this.f5189c.d(g.this.f5191e)) {
                    if (com.bytedance.sdk.openadsdk.core.settings.o.aj().x(g.this.f5192f.getCodeId()) == 0) {
                        g.this.f5189c.g(g.this.f5191e);
                    }
                    l.b("TTAppOpenAdLoadManager", "Cached material resolution success, video = " + c2);
                    if (!c2) {
                        if (g.this.f5189c.b(e2)) {
                            if (z) {
                                return;
                            }
                            g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 101, e2));
                            return;
                        } else {
                            l.b("TTAppOpenAdLoadManager", "Image cache path not found");
                            g.this.a(false);
                            com.bytedance.sdk.openadsdk.component.d.a.b(e2);
                            return;
                        }
                    }
                    if (!TextUtils.isEmpty(g.this.f5189c.a(e2)) || Build.VERSION.SDK_INT < 23) {
                        g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(1, 101, e2));
                        return;
                    }
                    l.b("TTAppOpenAdLoadManager", "Video cache path not found");
                    g.this.a(false);
                    com.bytedance.sdk.openadsdk.component.d.a.b(e2);
                    return;
                }
                g.this.a(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (z) {
            this.f5189c.g(this.f5191e);
        }
        if (com.bytedance.sdk.openadsdk.core.settings.o.aj().x(this.f5192f.getCodeId()) == 1) {
            b(this.f5192f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final q qVar, AdSlot adSlot) {
        this.f5189c.a(qVar, adSlot, this.f5196j, new f.c() { // from class: com.bytedance.sdk.openadsdk.component.g.3
            @Override // com.bytedance.sdk.openadsdk.component.f.c
            public void a() {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                g.this.f5195i = 4;
                com.bytedance.sdk.openadsdk.component.e.b bVar = new com.bytedance.sdk.openadsdk.component.e.b(1, 100, qVar);
                bVar.a(true);
                g.this.a(bVar);
            }

            @Override // com.bytedance.sdk.openadsdk.component.f.c
            public void a(int i2, String str) {
                l.b("TTAppOpenAdLoadManager", "preLoadFail() called with: code = [" + i2 + "], message = [" + str + a.i.f11176e);
                g.this.f5195i = 5;
                g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(2, 100, 10003, com.bytedance.sdk.openadsdk.core.g.a(10003)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final q qVar) {
        this.f5189c.a(qVar, this.f5196j, new f.b() { // from class: com.bytedance.sdk.openadsdk.component.g.4
            @Override // com.bytedance.sdk.openadsdk.component.f.b
            public void a(com.bytedance.sdk.openadsdk.k.a.b bVar) {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                g.this.f5195i = 4;
                com.bytedance.sdk.openadsdk.component.e.b bVar2 = new com.bytedance.sdk.openadsdk.component.e.b(1, 100, qVar);
                bVar2.a(true);
                g.this.a(bVar2);
            }

            @Override // com.bytedance.sdk.openadsdk.component.f.b
            public void a() {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                g.this.f5195i = 5;
                g.this.a(new com.bytedance.sdk.openadsdk.component.e.b(2, 100, 10003, com.bytedance.sdk.openadsdk.core.g.a(10003)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.sdk.openadsdk.component.e.b bVar) {
        int b2 = bVar.b();
        int c2 = bVar.c();
        if (this.f5190d.get()) {
            if (b2 == 1 && c2 == 100 && bVar.a()) {
                f.a(o.a()).a(new com.bytedance.sdk.openadsdk.component.e.a(this.f5191e, bVar.d()));
                if (this.f5197k) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.d.a.a(bVar.d(), 1, this.f5196j);
                return;
            }
            return;
        }
        if (b2 != 1) {
            if (b2 == 2 || b2 == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.f5193g;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(bVar.e(), bVar.f());
                }
                this.f5190d.set(true);
                if (b2 == 3) {
                    com.bytedance.sdk.openadsdk.component.d.a.a(this.f5195i, this.f5194h);
                    return;
                }
                return;
            }
            return;
        }
        if (this.f5193g != null) {
            this.f5193g.onAdLoaded(new d(this.f5187a, bVar.d(), c2 == 101, this.f5192f));
        }
        this.f5190d.set(true);
        if (c2 == 101) {
            com.bytedance.sdk.openadsdk.component.d.a.a(bVar.d(), this.f5196j.a().c());
            return;
        }
        if (c2 == 100) {
            com.bytedance.sdk.openadsdk.component.d.a.a(bVar.d(), 0, this.f5196j);
            this.f5197k = true;
            if (this.f5196j.f6460a) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.settings.o.aj().x(this.f5192f.getCodeId()) == 0) {
                this.f5189c.a(this.f5192f);
            } else {
                this.f5189c.a(new com.bytedance.sdk.openadsdk.component.e.a(this.f5191e, bVar.d()));
            }
        }
    }

    public int a(AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.x.a
    public void a(Message message) {
        if (message.what != 1 || this.f5190d.get()) {
            return;
        }
        a(new com.bytedance.sdk.openadsdk.component.e.b(3, 102, 10002, com.bytedance.sdk.openadsdk.core.g.a(10002)));
    }
}
