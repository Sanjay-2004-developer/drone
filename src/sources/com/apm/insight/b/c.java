package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.p;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static long f837b;

    /* renamed from: a, reason: collision with root package name */
    private final b f838a;

    /* renamed from: c, reason: collision with root package name */
    private boolean f839c = false;

    /* renamed from: d, reason: collision with root package name */
    private final Runnable f840d;

    c(b bVar) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f839c) {
                    return;
                }
                c.this.f838a.d();
                long unused = c.f837b = SystemClock.uptimeMillis();
                f.a();
                p.b().a(c.this.f840d, 500L);
                com.apm.insight.runtime.b.a(c.f837b);
            }
        };
        this.f840d = runnable;
        this.f838a = bVar;
        p.b().a(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public static boolean c() {
        return SystemClock.uptimeMillis() - f837b <= MBInterstitialActivity.WEB_LOAD_TIME;
    }

    public void a() {
        if (this.f839c) {
            return;
        }
        p.b().a(this.f840d, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public void b() {
        this.f839c = true;
    }
}
