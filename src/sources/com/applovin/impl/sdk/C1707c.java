package com.applovin.impl.sdk;

import com.applovin.impl.sdk.C1703b;
import com.applovin.impl.sdk.p101ad.InterfaceC1696g;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1809r;
import java.lang.ref.WeakReference;

/* renamed from: com.applovin.impl.sdk.c */
/* loaded from: classes.dex */
public class C1707c {
    private final WeakReference<InterfaceC1696g> ayS;
    private final WeakReference<C1703b.a> ayT;
    private C1809r ayU;
    private final C1760n sdk;

    /* renamed from: a */
    public static C1707c m8699a(InterfaceC1696g interfaceC1696g, C1703b.a aVar, C1760n c1760n) {
        C1707c c1707c = new C1707c(interfaceC1696g, aVar, c1760n);
        c1707c.m8702bJ(interfaceC1696g.getTimeToLiveMillis());
        return c1707c;
    }

    private C1707c(InterfaceC1696g interfaceC1696g, C1703b.a aVar, C1760n c1760n) {
        this.ayS = new WeakReference<>(interfaceC1696g);
        this.ayT = new WeakReference<>(aVar);
        this.sdk = c1760n;
    }

    /* renamed from: AD */
    public InterfaceC1696g m8700AD() {
        return this.ayS.get();
    }

    /* renamed from: bJ */
    public void m8702bJ(long j2) {
        m8703tT();
        if (((Boolean) this.sdk.m9165a(C1709b.aMc)).booleanValue() || !this.sdk.m9142Ce().isApplicationPaused()) {
            this.ayU = C1809r.m9852b(j2, this.sdk, new Runnable() { // from class: com.applovin.impl.sdk.c$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1707c.this.m8698AF();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AF */
    public /* synthetic */ void m8698AF() {
        m8701AE();
        this.sdk.m9139Cb().m8658a(this);
    }

    /* renamed from: tT */
    public void m8703tT() {
        C1809r c1809r = this.ayU;
        if (c1809r != null) {
            c1809r.m9855tT();
            this.ayU = null;
        }
    }

    /* renamed from: AE */
    public void m8701AE() {
        m8703tT();
        InterfaceC1696g m8700AD = m8700AD();
        if (m8700AD == null) {
            return;
        }
        m8700AD.setExpired();
        C1703b.a aVar = this.ayT.get();
        if (aVar == null) {
            return;
        }
        aVar.onAdExpired(m8700AD);
    }
}
