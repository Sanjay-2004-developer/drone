package com.apm.insight.p008b;

import android.os.SystemClock;
import com.apm.insight.runtime.C0858b;
import com.apm.insight.runtime.C0872p;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* renamed from: com.apm.insight.b.c */
/* loaded from: classes.dex */
public class C0752c {

    /* renamed from: b */
    private static long f998b;

    /* renamed from: a */
    private final C0751b f999a;

    /* renamed from: c */
    private boolean f1000c = false;

    /* renamed from: d */
    private final Runnable f1001d;

    C0752c(C0751b c0751b) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                if (C0752c.this.f1000c) {
                    return;
                }
                C0752c.this.f999a.m1184d();
                long unused = C0752c.f998b = SystemClock.uptimeMillis();
                C0755f.m1206a();
                C0872p.m2145b().m2197a(C0752c.this.f1001d, 500L);
                C0858b.m2034a(C0752c.f998b);
            }
        };
        this.f1001d = runnable;
        this.f999a = c0751b;
        C0872p.m2145b().m2197a(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* renamed from: c */
    public static boolean m1192c() {
        return SystemClock.uptimeMillis() - f998b <= MBInterstitialActivity.WEB_LOAD_TIME;
    }

    /* renamed from: a */
    public void m1194a() {
        if (this.f1000c) {
            return;
        }
        C0872p.m2145b().m2197a(this.f1001d, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* renamed from: b */
    public void m1195b() {
        this.f1000c = true;
    }
}
