package com.bytedance.sdk.component.p173b.p174a.p177b;

/* compiled from: SegmentPool.java */
/* renamed from: com.bytedance.sdk.component.b.a.b.f */
/* loaded from: classes2.dex */
final class C2328f {

    /* renamed from: a */
    static C2327e f7950a;

    /* renamed from: b */
    static long f7951b;

    private C2328f() {
    }

    /* renamed from: a */
    static C2327e m12371a() {
        synchronized (C2328f.class) {
            C2327e c2327e = f7950a;
            if (c2327e != null) {
                f7950a = c2327e.f7948f;
                c2327e.f7948f = null;
                f7951b -= 8192;
                return c2327e;
            }
            return new C2327e();
        }
    }

    /* renamed from: a */
    static void m12372a(C2327e c2327e) {
        if (c2327e.f7948f != null || c2327e.f7949g != null) {
            throw new IllegalArgumentException();
        }
        if (c2327e.f7946d) {
            return;
        }
        synchronized (C2328f.class) {
            long j2 = f7951b;
            if (j2 + 8192 > 65536) {
                return;
            }
            f7951b = j2 + 8192;
            c2327e.f7948f = f7950a;
            c2327e.f7945c = 0;
            c2327e.f7944b = 0;
            f7950a = c2327e;
        }
    }
}
