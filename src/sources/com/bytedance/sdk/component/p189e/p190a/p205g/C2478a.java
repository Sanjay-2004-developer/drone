package com.bytedance.sdk.component.p189e.p190a.p205g;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;

/* compiled from: TimerUtils.java */
/* renamed from: com.bytedance.sdk.component.e.a.g.a */
/* loaded from: classes2.dex */
public class C2478a {

    /* renamed from: a */
    private static volatile HandlerThread f8514a = new HandlerThread("csj_ad_log", 10);

    /* renamed from: b */
    private static volatile Handler f8515b = null;

    /* renamed from: c */
    private static int f8516c = 3000;

    static {
        f8514a.start();
    }

    /* renamed from: a */
    public static Handler m13166a() {
        if (f8514a == null || !f8514a.isAlive()) {
            synchronized (C2478a.class) {
                if (f8514a == null || !f8514a.isAlive()) {
                    f8514a = new HandlerThread("csj_init_handle", -1);
                    f8514a.start();
                    f8515b = new Handler(f8514a.getLooper());
                }
            }
        } else if (f8515b == null) {
            synchronized (C2478a.class) {
                if (f8515b == null) {
                    f8515b = new Handler(f8514a.getLooper());
                }
            }
        }
        return f8515b;
    }

    /* renamed from: b */
    public static int m13167b() {
        if (f8516c <= 0) {
            f8516c = PathInterpolatorCompat.MAX_NUM_POINTS;
        }
        return f8516c;
    }
}
