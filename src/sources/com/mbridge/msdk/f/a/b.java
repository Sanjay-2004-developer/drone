package com.mbridge.msdk.f.a;

import android.os.CountDownTimer;

/* compiled from: MBCountDownTimer.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private long f13269a = 0;

    /* renamed from: b, reason: collision with root package name */
    private long f13270b;

    /* renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.f.a.a f13271c;

    /* renamed from: d, reason: collision with root package name */
    private a f13272d;

    public final b a(long j2) {
        if (j2 < 0) {
            j2 = 1000;
        }
        this.f13270b = j2;
        return this;
    }

    public final b a(com.mbridge.msdk.f.a.a aVar) {
        this.f13271c = aVar;
        return this;
    }

    public final b b(long j2) {
        this.f13269a = j2;
        return this;
    }

    public final void a() {
        a aVar = this.f13272d;
        if (aVar == null) {
            if (aVar != null) {
                aVar.cancel();
                this.f13272d = null;
            }
            if (this.f13270b <= 0) {
                this.f13270b = this.f13269a + 1000;
            }
            a aVar2 = new a(this.f13269a, this.f13270b);
            this.f13272d = aVar2;
            aVar2.a(this.f13271c);
        }
        this.f13272d.start();
    }

    public final void b() {
        a aVar = this.f13272d;
        if (aVar != null) {
            aVar.cancel();
            this.f13272d = null;
        }
    }

    /* compiled from: MBCountDownTimer.java */
    private static class a extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.f.a.a f13273a;

        public a(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j2) {
            com.mbridge.msdk.f.a.a aVar = this.f13273a;
            if (aVar != null) {
                aVar.onTick(j2);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            com.mbridge.msdk.f.a.a aVar = this.f13273a;
            if (aVar != null) {
                aVar.onFinish();
            }
        }

        final void a(com.mbridge.msdk.f.a.a aVar) {
            this.f13273a = aVar;
        }
    }
}
