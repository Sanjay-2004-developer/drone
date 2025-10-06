package com.mbridge.msdk.video.dynview.i.c;

import android.os.CountDownTimer;

/* compiled from: MBCountDownTimer.java */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private long f16132a = 0;

    /* renamed from: b, reason: collision with root package name */
    private long f16133b;

    /* renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.i.c.a f16134c;

    /* renamed from: d, reason: collision with root package name */
    private a f16135d;

    public final b a(long j2) {
        if (j2 < 0) {
            j2 = 1000;
        }
        this.f16133b = j2;
        return this;
    }

    public final b a(com.mbridge.msdk.video.dynview.i.c.a aVar) {
        this.f16134c = aVar;
        return this;
    }

    public final b b(long j2) {
        this.f16132a = j2;
        return this;
    }

    private void c() {
        a aVar = this.f16135d;
        if (aVar != null) {
            aVar.cancel();
            this.f16135d = null;
        }
        if (this.f16133b <= 0) {
            this.f16133b = this.f16132a + 1000;
        }
        a aVar2 = new a(this.f16132a, this.f16133b);
        this.f16135d = aVar2;
        aVar2.a(this.f16134c);
    }

    public final void a() {
        if (this.f16135d == null) {
            c();
        }
        this.f16135d.start();
    }

    public final void a(long j2, com.mbridge.msdk.video.dynview.i.c.a aVar) {
        this.f16132a = j2;
        this.f16134c = aVar;
        c();
        a aVar2 = this.f16135d;
        if (aVar2 != null) {
            aVar2.start();
        }
    }

    public final void b() {
        a aVar = this.f16135d;
        if (aVar != null) {
            aVar.cancel();
            this.f16135d = null;
        }
    }

    /* compiled from: MBCountDownTimer.java */
    private static class a extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.dynview.i.c.a f16136a;

        public a(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j2) {
            com.mbridge.msdk.video.dynview.i.c.a aVar = this.f16136a;
            if (aVar != null) {
                aVar.a(j2);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            com.mbridge.msdk.video.dynview.i.c.a aVar = this.f16136a;
            if (aVar != null) {
                aVar.a();
            }
        }

        final void a(com.mbridge.msdk.video.dynview.i.c.a aVar) {
            this.f16136a = aVar;
        }
    }
}
