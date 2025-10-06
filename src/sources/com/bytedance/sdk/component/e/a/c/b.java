package com.bytedance.sdk.component.e.a.c;

import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: EventMonitorUtils.java */
/* loaded from: classes2.dex */
public class b {
    public static void a(AtomicLong atomicLong, int i2) {
        f p2 = i.g().p();
        if (p2 == null || !p2.h() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i2);
    }
}
