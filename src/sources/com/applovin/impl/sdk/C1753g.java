package com.applovin.impl.sdk;

import android.os.Handler;
import android.os.HandlerThread;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.applovin.impl.sdk.g */
/* loaded from: classes.dex */
public class C1753g {
    private static final C1753g azq = new C1753g();
    private Handler azh;
    private Handler azj;
    private Thread azm;
    private C1760n sdk;
    private final AtomicLong azg = new AtomicLong(0);
    private final HandlerThread azi = new HandlerThread("AppLovinSdk:anr_detector");
    private final AtomicBoolean azk = new AtomicBoolean();
    private final AtomicBoolean azl = new AtomicBoolean();
    private long azn = TimeUnit.SECONDS.toMillis(4);
    private long azo = TimeUnit.SECONDS.toMillis(3);
    private long azp = TimeUnit.SECONDS.toMillis(3);

    private C1753g() {
    }

    /* renamed from: n */
    private void m8986n(C1760n c1760n) {
        if (this.azl.compareAndSet(false, true)) {
            this.sdk = c1760n;
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.g$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1753g.this.m8974AR();
                }
            });
            this.azn = ((Long) c1760n.m9165a(C1709b.aQw)).longValue();
            this.azo = ((Long) c1760n.m9165a(C1709b.aQx)).longValue();
            this.azp = ((Long) c1760n.m9165a(C1709b.aQy)).longValue();
            this.azh = new Handler(C1760n.getApplicationContext().getMainLooper());
            this.azi.start();
            this.azh.post(new b());
            Handler handler = new Handler(this.azi.getLooper());
            this.azj = handler;
            handler.postDelayed(new a(), this.azp / 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AR */
    public /* synthetic */ void m8974AR() {
        this.azm = Thread.currentThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m8975X() {
        if (this.azl.get()) {
            this.azk.set(true);
        }
    }

    /* renamed from: o */
    public static void m8987o(C1760n c1760n) {
        if (c1760n != null) {
            if (((Boolean) c1760n.m9165a(C1709b.aQv)).booleanValue() && !AbstractC1812u.m9946b(C1760n.getApplicationContext(), c1760n)) {
                azq.m8986n(c1760n);
            } else {
                azq.m8975X();
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.g$b */
    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1753g.this.azk.get()) {
                return;
            }
            C1753g.this.azg.set(System.currentTimeMillis());
            C1753g.this.azh.postDelayed(this, C1753g.this.azo);
        }
    }

    /* renamed from: com.applovin.impl.sdk.g$a */
    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (C1753g.this.azk.get()) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis() - C1753g.this.azg.get();
            if (currentTimeMillis < 0 || currentTimeMillis > C1753g.this.azn) {
                C1753g.this.m8975X();
                if (C1753g.this.azm == null || C1753g.this.azm.getStackTrace().length <= 0) {
                    str = "None";
                } else {
                    StackTraceElement stackTraceElement = C1753g.this.azm.getStackTrace()[0];
                    str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
                }
                long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - C1760n.m9060CH());
                HashMap hashMap = new HashMap(3);
                hashMap.put("top_main_method", str);
                hashMap.put("source", C1753g.this.sdk.m9103BL() ? "non_first_session" : "first_session");
                hashMap.put("details", "seconds_since_app_launch=" + seconds);
                C1753g.this.sdk.m9156Cs().m9559a(C1787r.a.ANR, hashMap);
            }
            C1753g.this.azj.postDelayed(this, C1753g.this.azp);
        }
    }
}
