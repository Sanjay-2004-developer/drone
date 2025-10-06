package com.bytedance.sdk.component.b.a.b;

/* compiled from: SegmentPool.java */
/* loaded from: classes2.dex */
final class f {

    /* renamed from: a, reason: collision with root package name */
    static e f3308a;

    /* renamed from: b, reason: collision with root package name */
    static long f3309b;

    private f() {
    }

    static e a() {
        synchronized (f.class) {
            e eVar = f3308a;
            if (eVar != null) {
                f3308a = eVar.f3306f;
                eVar.f3306f = null;
                f3309b -= 8192;
                return eVar;
            }
            return new e();
        }
    }

    static void a(e eVar) {
        if (eVar.f3306f != null || eVar.f3307g != null) {
            throw new IllegalArgumentException();
        }
        if (eVar.f3304d) {
            return;
        }
        synchronized (f.class) {
            long j2 = f3309b;
            if (j2 + 8192 > 65536) {
                return;
            }
            f3309b = j2 + 8192;
            eVar.f3306f = f3308a;
            eVar.f3303c = 0;
            eVar.f3302b = 0;
            f3308a = eVar;
        }
    }
}
