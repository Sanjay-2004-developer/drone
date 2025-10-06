package com.applovin.adview;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.applovin.impl.adview.C1511q;
import com.applovin.impl.adview.activity.p074b.AbstractC1489a;
import com.applovin.impl.sdk.C1760n;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class AppLovinFullscreenAdViewObserver implements LifecycleObserver {

    /* renamed from: p */
    private AbstractC1489a f1545p;
    private C1511q parentInterstitialWrapper;

    /* renamed from: q */
    private final AtomicBoolean f1546q = new AtomicBoolean(true);
    private final C1760n sdk;

    public AppLovinFullscreenAdViewObserver(Lifecycle lifecycle, C1511q c1511q, C1760n c1760n) {
        this.parentInterstitialWrapper = c1511q;
        this.sdk = c1760n;
        lifecycle.addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        AbstractC1489a abstractC1489a = this.f1545p;
        if (abstractC1489a != null) {
            abstractC1489a.onPause();
            this.f1545p.pauseVideo();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        AbstractC1489a abstractC1489a;
        if (this.f1546q.getAndSet(false) || (abstractC1489a = this.f1545p) == null) {
            return;
        }
        abstractC1489a.onResume();
        this.f1545p.mo6811bE(0L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        AbstractC1489a abstractC1489a = this.f1545p;
        if (abstractC1489a != null) {
            abstractC1489a.onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C1511q c1511q = this.parentInterstitialWrapper;
        if (c1511q != null) {
            c1511q.m7074rO();
            this.parentInterstitialWrapper = null;
        }
        AbstractC1489a abstractC1489a = this.f1545p;
        if (abstractC1489a != null) {
            abstractC1489a.dismiss();
            this.f1545p.onDestroy();
            this.f1545p = null;
        }
    }

    public void setPresenter(AbstractC1489a abstractC1489a) {
        this.f1545p = abstractC1489a;
    }
}
