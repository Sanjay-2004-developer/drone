package com.bytedance.sdk.component.p189e.p190a.p199c;

import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: EventMonitorUtils.java */
/* renamed from: com.bytedance.sdk.component.e.a.c.b */
/* loaded from: classes2.dex */
public class C2456b {
    /* renamed from: a */
    public static void m13040a(AtomicLong atomicLong, int i2) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || !m13201p.mo13129h() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i2);
    }
}
