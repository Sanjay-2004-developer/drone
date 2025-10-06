package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class w {

    /* renamed from: f, reason: collision with root package name */
    private static final w f10704f = new w();

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f10705a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, Boolean> f10706b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private int f10707c;

    /* renamed from: d, reason: collision with root package name */
    private int f10708d;

    /* renamed from: e, reason: collision with root package name */
    private int f10709e;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSource.AD_UNIT f10710a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10711b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f10712c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f10713d;

        a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, boolean z, String str) {
            this.f10710a = ad_unit;
            this.f10711b = ironSourceError;
            this.f10712c = z;
            this.f10713d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
            w.this.a(this.f10710a, this.f10711b, this.f10712c);
            w.this.f10706b.put(this.f10713d, Boolean.FALSE);
        }
    }

    private w() {
    }

    private int a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return this.f10708d;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return this.f10707c;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return this.f10709e;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
        return 0;
    }

    public static synchronized w a() {
        w wVar;
        synchronized (w.class) {
            wVar = f10704f;
        }
        return wVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, boolean z) {
        this.f10705a.put(ad_unit.toString(), Long.valueOf(System.currentTimeMillis()));
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            y0.a().a(ironSourceError);
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            b0.a().a(ironSourceError);
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            q.a().a(ironSourceError, z);
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
    }

    public void a(IronSource.AD_UNIT ad_unit, int i2) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.f10708d = i2;
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            this.f10707c = i2;
            return;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            this.f10709e = i2;
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + ad_unit);
    }

    public synchronized void a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        b(ad_unit, ironSourceError, false);
    }

    public synchronized void b(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, boolean z) {
        if (b(ad_unit)) {
            return;
        }
        String ad_unit2 = ad_unit.toString();
        if (!this.f10705a.containsKey(ad_unit2)) {
            a(ad_unit, ironSourceError, z);
            return;
        }
        long a2 = a(ad_unit) * 1000;
        long currentTimeMillis = System.currentTimeMillis() - this.f10705a.get(ad_unit2).longValue();
        if (currentTimeMillis > a2) {
            a(ad_unit, ironSourceError, z);
            return;
        }
        this.f10706b.put(ad_unit2, Boolean.TRUE);
        long j2 = a2 - currentTimeMillis;
        IronLog.INTERNAL.verbose("delaying callback by " + j2);
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(ad_unit, ironSourceError, z, ad_unit2), j2);
    }

    public synchronized boolean b(IronSource.AD_UNIT ad_unit) {
        if (!this.f10706b.containsKey(ad_unit.toString())) {
            return false;
        }
        return this.f10706b.get(ad_unit.toString()).booleanValue();
    }
}
