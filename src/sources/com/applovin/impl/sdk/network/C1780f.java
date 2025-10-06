package com.applovin.impl.sdk.network;

import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.f */
/* loaded from: classes.dex */
public class C1780f implements AppLovinBroadcastManager.Receiver {
    private final Object aFv = new Object();
    private final int aId;
    private final C1781g aIe;
    private final List<C1782h> aIf;
    private final Set<C1782h> aIg;
    private final List<C1782h> aIh;
    private final C1820x logger;
    private final C1760n sdk;

    public C1780f(C1760n c1760n) {
        ArrayList arrayList = new ArrayList();
        this.aIf = arrayList;
        this.aIg = new HashSet();
        this.aIh = new ArrayList();
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        int intValue = ((Integer) c1760n.m9165a(C1709b.aNF)).intValue();
        this.aId = intValue;
        if (((Boolean) c1760n.m9165a(C1709b.aNI)).booleanValue()) {
            C1781g c1781g = new C1781g(this, c1760n);
            this.aIe = c1781g;
            if (AbstractC1812u.m9926a(C1709b.aMb, c1760n) && AbstractC1812u.m9882Lx()) {
                m9321a(new Runnable() { // from class: com.applovin.impl.sdk.network.f$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1780f.this.m9330ln();
                    }
                }, true, true);
            } else {
                arrayList.addAll(c1781g.m9337gJ(intValue));
            }
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
            return;
        }
        this.aIe = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ln */
    public /* synthetic */ void m9330ln() {
        synchronized (this.aFv) {
            this.aIf.addAll(0, this.aIe.m9337gJ(this.aId));
        }
    }

    /* renamed from: a */
    public void m9333a(C1782h c1782h) {
        m9334a(c1782h, true);
    }

    /* renamed from: a */
    public void m9334a(C1782h c1782h, boolean z) {
        m9335a(c1782h, z, (AppLovinPostbackListener) null);
    }

    /* renamed from: a */
    public void m9335a(final C1782h c1782h, boolean z, final AppLovinPostbackListener appLovinPostbackListener) {
        if (TextUtils.isEmpty(c1782h.m9349Iu())) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("PersistentPostbackManager", "Requested a postback dispatch for empty URL; nothing to do...");
            }
        } else {
            if (z) {
                c1782h.m9343IB();
            }
            m9321a(new Runnable() { // from class: com.applovin.impl.sdk.network.f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1780f.this.m9325b(c1782h, appLovinPostbackListener);
                }
            }, AbstractC1812u.m9882Lx(), c1782h.m9345IE());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m9325b(C1782h c1782h, AppLovinPostbackListener appLovinPostbackListener) {
        synchronized (this.aFv) {
            m9327c(c1782h);
            m9320a(c1782h, appLovinPostbackListener);
        }
    }

    /* renamed from: Iq */
    public void m9331Iq() {
        m9321a(new Runnable() { // from class: com.applovin.impl.sdk.network.f$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1780f.this.m9317It();
            }
        }, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: It */
    public /* synthetic */ void m9317It() {
        synchronized (this.aFv) {
            Iterator it = new ArrayList(this.aIf).iterator();
            while (it.hasNext()) {
                m9324b((C1782h) it.next());
            }
        }
    }

    /* renamed from: Ir */
    protected List<C1782h> m9332Ir() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.aFv) {
            if (((Boolean) this.sdk.m9165a(C1709b.aNH)).booleanValue()) {
                arrayList.ensureCapacity(this.aIh.size());
                arrayList.addAll(this.aIh);
            } else {
                arrayList.ensureCapacity(this.aIf.size());
                arrayList.addAll(this.aIf);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private void m9324b(C1782h c1782h) {
        m9320a(c1782h, (AppLovinPostbackListener) null);
    }

    /* renamed from: a */
    private void m9320a(final C1782h c1782h, final AppLovinPostbackListener appLovinPostbackListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("PersistentPostbackManager", "Preparing to submit postback: " + c1782h);
        }
        if (this.sdk.m9119Bp() && !c1782h.m9345IE()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("PersistentPostbackManager", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(c1782h.m9349Iu())) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("PersistentPostbackManager", "Skipping empty postback dispatch...");
                return;
            }
            return;
        }
        synchronized (this.aFv) {
            if (this.aIg.contains(c1782h)) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("PersistentPostbackManager", "Skipping in progress postback: " + c1782h.m9349Iu());
                }
                return;
            }
            c1782h.m9342IA();
            Integer num = (Integer) this.sdk.m9165a(C1709b.aNE);
            if (c1782h.m9354Iz() > num.intValue()) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10035h("PersistentPostbackManager", "Exceeded maximum persisted attempt count of " + num + ". Dequeuing postback: " + c1782h);
                }
                m9328d(c1782h);
                return;
            }
            synchronized (this.aFv) {
                this.aIg.add(c1782h);
            }
            C1783i mo9249Ig = C1783i.m9380E(this.sdk).mo9259cW(c1782h.m9349Iu()).mo9261cY(c1782h.m9350Iv()).mo9265k(c1782h.m9340HR()).mo9260cX(c1782h.m9339HQ()).mo9266l(c1782h.m9341HS()).mo9250K(c1782h.m9351Iw() != null ? new JSONObject(c1782h.m9351Iw()) : null).mo9257aU(c1782h.m9348If()).mo9255aS(c1782h.m9346Ic()).mo9251a(c1782h.m9347Id()).m9391bb(c1782h.m9352Ix()).m9396di(c1782h.m9353Iy()).mo9249Ig();
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("PersistentPostbackManager", "Submitting postback: " + c1782h);
            }
            this.sdk.m9157Ct().dispatchPostbackRequest(mo9249Ig, new AppLovinPostbackListener() { // from class: com.applovin.impl.sdk.network.f.1
                @Override // com.applovin.sdk.AppLovinPostbackListener
                public void onPostbackSuccess(String str) {
                    C1780f.this.m9328d(c1782h);
                    C1820x unused = C1780f.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1780f.this.logger.m10033f("PersistentPostbackManager", "Successfully submit postback: " + c1782h);
                    }
                    C1780f.this.m9316Is();
                    C1804m.m9740a(appLovinPostbackListener, str);
                }

                @Override // com.applovin.sdk.AppLovinPostbackListener
                public void onPostbackFailure(String str, int i2) {
                    C1820x unused = C1780f.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1780f.this.logger.m10034g("PersistentPostbackManager", "Failed to submit postback: " + c1782h + " with error code: " + i2 + "; will retry later...");
                    }
                    C1780f.this.m9329e(c1782h);
                    C1804m.m9741a(appLovinPostbackListener, str, i2);
                    if (c1782h.m9354Iz() == 1) {
                        C1780f.this.sdk.m9156Cs().m9561b(str, "dispatchPostback", i2);
                    }
                }
            });
        }
    }

    /* renamed from: c */
    private void m9327c(C1782h c1782h) {
        synchronized (this.aFv) {
            while (this.aIf.size() > this.aId) {
                this.aIf.remove(0);
            }
            this.aIf.add(c1782h);
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("PersistentPostbackManager", "Enqueued postback: " + c1782h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m9328d(C1782h c1782h) {
        synchronized (this.aFv) {
            this.aIg.remove(c1782h);
            this.aIf.remove(c1782h);
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("PersistentPostbackManager", "Dequeued postback: " + c1782h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m9329e(C1782h c1782h) {
        synchronized (this.aFv) {
            this.aIg.remove(c1782h);
            this.aIh.add(c1782h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Is */
    public void m9316Is() {
        synchronized (this.aFv) {
            Iterator<C1782h> it = this.aIh.iterator();
            while (it.hasNext()) {
                m9324b(it.next());
            }
            this.aIh.clear();
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        this.sdk.m9106BO().m8929a(this.aIe, C1742q.b.POSTBACKS);
    }

    /* renamed from: a */
    private void m9321a(Runnable runnable, boolean z, boolean z2) {
        if (z) {
            this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, z2, "runPostbackTask", runnable), C1742q.b.POSTBACKS);
        } else {
            runnable.run();
        }
    }
}
