package com.mbridge.msdk.e;

import android.util.Log;

/* compiled from: ProcessorWrapper.java */
/* loaded from: classes3.dex */
final class p implements l {

    /* renamed from: a, reason: collision with root package name */
    private final g f13218a;

    public p(g gVar) {
        this.f13218a = gVar;
    }

    @Override // com.mbridge.msdk.e.l
    public final void a(e eVar) {
        if (y.a(this.f13218a)) {
            return;
        }
        this.f13218a.a(eVar);
    }

    @Override // com.mbridge.msdk.e.l
    public final void b(e eVar) {
        if (y.a(this.f13218a)) {
            return;
        }
        try {
            h i2 = eVar.i();
            if (y.b(i2)) {
                eVar.a(i2.a(eVar));
            }
            this.f13218a.b(eVar);
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "process event error", e2);
            }
        }
    }

    @Override // com.mbridge.msdk.e.l
    public final long[] a() {
        return y.a(this.f13218a) ? new long[]{0, 0} : this.f13218a.a();
    }
}
