package com.mbridge.msdk.video.dynview.p409i.p412c;

import android.os.CountDownTimer;

/* compiled from: MBCountDownTimer.java */
/* renamed from: com.mbridge.msdk.video.dynview.i.c.b */
/* loaded from: classes4.dex */
public final class C8291b {

    /* renamed from: a */
    private long f23454a = 0;

    /* renamed from: b */
    private long f23455b;

    /* renamed from: c */
    private InterfaceC8290a f23456c;

    /* renamed from: d */
    private a f23457d;

    /* renamed from: a */
    public final C8291b m28239a(long j2) {
        if (j2 < 0) {
            j2 = 1000;
        }
        this.f23455b = j2;
        return this;
    }

    /* renamed from: a */
    public final C8291b m28240a(InterfaceC8290a interfaceC8290a) {
        this.f23456c = interfaceC8290a;
        return this;
    }

    /* renamed from: b */
    public final C8291b m28243b(long j2) {
        this.f23454a = j2;
        return this;
    }

    /* renamed from: c */
    private void m28238c() {
        a aVar = this.f23457d;
        if (aVar != null) {
            aVar.cancel();
            this.f23457d = null;
        }
        if (this.f23455b <= 0) {
            this.f23455b = this.f23454a + 1000;
        }
        a aVar2 = new a(this.f23454a, this.f23455b);
        this.f23457d = aVar2;
        aVar2.m28245a(this.f23456c);
    }

    /* renamed from: a */
    public final void m28241a() {
        if (this.f23457d == null) {
            m28238c();
        }
        this.f23457d.start();
    }

    /* renamed from: a */
    public final void m28242a(long j2, InterfaceC8290a interfaceC8290a) {
        this.f23454a = j2;
        this.f23456c = interfaceC8290a;
        m28238c();
        a aVar = this.f23457d;
        if (aVar != null) {
            aVar.start();
        }
    }

    /* renamed from: b */
    public final void m28244b() {
        a aVar = this.f23457d;
        if (aVar != null) {
            aVar.cancel();
            this.f23457d = null;
        }
    }

    /* compiled from: MBCountDownTimer.java */
    /* renamed from: com.mbridge.msdk.video.dynview.i.c.b$a */
    private static class a extends CountDownTimer {

        /* renamed from: a */
        private InterfaceC8290a f23458a;

        public a(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j2) {
            InterfaceC8290a interfaceC8290a = this.f23458a;
            if (interfaceC8290a != null) {
                interfaceC8290a.mo28237a(j2);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            InterfaceC8290a interfaceC8290a = this.f23458a;
            if (interfaceC8290a != null) {
                interfaceC8290a.mo28236a();
            }
        }

        /* renamed from: a */
        final void m28245a(InterfaceC8290a interfaceC8290a) {
            this.f23458a = interfaceC8290a;
        }
    }
}
