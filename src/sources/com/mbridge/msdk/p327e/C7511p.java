package com.mbridge.msdk.p327e;

import android.util.Log;

/* compiled from: ProcessorWrapper.java */
/* renamed from: com.mbridge.msdk.e.p */
/* loaded from: classes3.dex */
final class C7511p implements InterfaceC7507l {

    /* renamed from: a */
    private final C7502g f20027a;

    public C7511p(C7502g c7502g) {
        this.f20027a = c7502g;
    }

    @Override // com.mbridge.msdk.p327e.InterfaceC7507l
    /* renamed from: a */
    public final void mo24929a(C7500e c7500e) {
        if (C7520y.m25049a(this.f20027a)) {
            return;
        }
        this.f20027a.mo24929a(c7500e);
    }

    @Override // com.mbridge.msdk.p327e.InterfaceC7507l
    /* renamed from: b */
    public final void mo24931b(C7500e c7500e) {
        if (C7520y.m25049a(this.f20027a)) {
            return;
        }
        try {
            InterfaceC7503h m24923i = c7500e.m24923i();
            if (C7520y.m25052b(m24923i)) {
                c7500e.m24911a(m24923i.mo24932a(c7500e));
            }
            this.f20027a.mo24931b(c7500e);
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "process event error", e2);
            }
        }
    }

    @Override // com.mbridge.msdk.p327e.InterfaceC7507l
    /* renamed from: a */
    public final long[] mo24930a() {
        return C7520y.m25049a(this.f20027a) ? new long[]{0, 0} : this.f20027a.mo24930a();
    }
}
