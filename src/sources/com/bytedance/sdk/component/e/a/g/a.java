package com.bytedance.sdk.component.e.a.g;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;

/* compiled from: TimerUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile HandlerThread f3816a = new HandlerThread("csj_ad_log", 10);

    /* renamed from: b, reason: collision with root package name */
    private static volatile Handler f3817b = null;

    /* renamed from: c, reason: collision with root package name */
    private static int f3818c = 3000;

    static {
        f3816a.start();
    }

    public static Handler a() {
        if (f3816a == null || !f3816a.isAlive()) {
            synchronized (a.class) {
                if (f3816a == null || !f3816a.isAlive()) {
                    f3816a = new HandlerThread("csj_init_handle", -1);
                    f3816a.start();
                    f3817b = new Handler(f3816a.getLooper());
                }
            }
        } else if (f3817b == null) {
            synchronized (a.class) {
                if (f3817b == null) {
                    f3817b = new Handler(f3816a.getLooper());
                }
            }
        }
        return f3817b;
    }

    public static int b() {
        if (f3818c <= 0) {
            f3818c = PathInterpolatorCompat.MAX_NUM_POINTS;
        }
        return f3818c;
    }
}
