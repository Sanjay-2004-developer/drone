package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.p211g.p212a.C2502a;

/* compiled from: HandlerUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.h */
/* loaded from: classes2.dex */
public class C2524h {

    /* renamed from: a */
    private static volatile Handler f8714a;

    /* renamed from: a */
    public static Handler m13459a() {
        return C2502a.m13358a().m13365b();
    }

    /* renamed from: b */
    public static Handler m13460b() {
        if (f8714a == null) {
            synchronized (C2524h.class) {
                if (f8714a == null) {
                    f8714a = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f8714a;
    }
}
