package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.mediationsdk.w */
/* loaded from: classes3.dex */
public class C7158w {

    /* renamed from: f */
    private static final C7158w f17020f = new C7158w();

    /* renamed from: a */
    private final Map<String, Long> f17021a = new HashMap();

    /* renamed from: b */
    private final Map<String, Boolean> f17022b = new HashMap();

    /* renamed from: c */
    private int f17023c;

    /* renamed from: d */
    private int f17024d;

    /* renamed from: e */
    private int f17025e;

    /* renamed from: com.ironsource.mediationsdk.w$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSource.AD_UNIT f17026a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f17027b;

        /* renamed from: c */
        final /* synthetic */ boolean f17028c;

        /* renamed from: d */
        final /* synthetic */ String f17029d;

        a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, boolean z, String str) {
            this.f17026a = ad_unit;
            this.f17027b = ironSourceError;
            this.f17028c = z;
            this.f17029d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
            C7158w.this.m22746a(this.f17026a, this.f17027b, this.f17028c);
            C7158w.this.f17022b.put(this.f17029d, Boolean.FALSE);
        }
    }

    private C7158w() {
    }

    /* renamed from: a */
    private int m22743a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return this.f17024d;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return this.f17023c;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return this.f17025e;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
        return 0;
    }

    /* renamed from: a */
    public static synchronized C7158w m22744a() {
        C7158w c7158w;
        synchronized (C7158w.class) {
            c7158w = f17020f;
        }
        return c7158w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22746a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, boolean z) {
        this.f17021a.put(ad_unit.toString(), Long.valueOf(System.currentTimeMillis()));
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            C7163y0.m22792a().m22822a(ironSourceError);
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            C6986b0.m21137a().m21166a(ironSourceError);
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            C7100q.m22220a().m22244a(ironSourceError, z);
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
    }

    /* renamed from: a */
    public void m22748a(IronSource.AD_UNIT ad_unit, int i2) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.f17024d = i2;
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            this.f17023c = i2;
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            this.f17025e = i2;
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
    }

    /* renamed from: a */
    public synchronized void m22749a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        m22750b(ad_unit, ironSourceError, false);
    }

    /* renamed from: b */
    public synchronized void m22750b(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, boolean z) {
        if (m22751b(ad_unit)) {
            return;
        }
        String ad_unit2 = ad_unit.toString();
        if (!this.f17021a.containsKey(ad_unit2)) {
            m22746a(ad_unit, ironSourceError, z);
            return;
        }
        long m22743a = m22743a(ad_unit) * 1000;
        long currentTimeMillis = System.currentTimeMillis() - this.f17021a.get(ad_unit2).longValue();
        if (currentTimeMillis > m22743a) {
            m22746a(ad_unit, ironSourceError, z);
            return;
        }
        this.f17022b.put(ad_unit2, Boolean.TRUE);
        long j2 = m22743a - currentTimeMillis;
        IronLog.INTERNAL.verbose("delaying callback by " + j2);
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(ad_unit, ironSourceError, z, ad_unit2), j2);
    }

    /* renamed from: b */
    public synchronized boolean m22751b(IronSource.AD_UNIT ad_unit) {
        if (!this.f17022b.containsKey(ad_unit.toString())) {
            return false;
        }
        return this.f17022b.get(ad_unit.toString()).booleanValue();
    }
}
