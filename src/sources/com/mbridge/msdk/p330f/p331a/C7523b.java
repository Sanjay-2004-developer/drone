package com.mbridge.msdk.p330f.p331a;

import android.os.CountDownTimer;

/* compiled from: MBCountDownTimer.java */
/* renamed from: com.mbridge.msdk.f.a.b */
/* loaded from: classes3.dex */
public final class C7523b {

    /* renamed from: a */
    private long f20078a = 0;

    /* renamed from: b */
    private long f20079b;

    /* renamed from: c */
    private InterfaceC7522a f20080c;

    /* renamed from: d */
    private a f20081d;

    /* renamed from: a */
    public final C7523b m25055a(long j2) {
        if (j2 < 0) {
            j2 = 1000;
        }
        this.f20079b = j2;
        return this;
    }

    /* renamed from: a */
    public final C7523b m25056a(InterfaceC7522a interfaceC7522a) {
        this.f20080c = interfaceC7522a;
        return this;
    }

    /* renamed from: b */
    public final C7523b m25058b(long j2) {
        this.f20078a = j2;
        return this;
    }

    /* renamed from: a */
    public final void m25057a() {
        a aVar = this.f20081d;
        if (aVar == null) {
            if (aVar != null) {
                aVar.cancel();
                this.f20081d = null;
            }
            if (this.f20079b <= 0) {
                this.f20079b = this.f20078a + 1000;
            }
            a aVar2 = new a(this.f20078a, this.f20079b);
            this.f20081d = aVar2;
            aVar2.m25060a(this.f20080c);
        }
        this.f20081d.start();
    }

    /* renamed from: b */
    public final void m25059b() {
        a aVar = this.f20081d;
        if (aVar != null) {
            aVar.cancel();
            this.f20081d = null;
        }
    }

    /* compiled from: MBCountDownTimer.java */
    /* renamed from: com.mbridge.msdk.f.a.b$a */
    private static class a extends CountDownTimer {

        /* renamed from: a */
        private InterfaceC7522a f20082a;

        public a(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j2) {
            InterfaceC7522a interfaceC7522a = this.f20082a;
            if (interfaceC7522a != null) {
                interfaceC7522a.onTick(j2);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            InterfaceC7522a interfaceC7522a = this.f20082a;
            if (interfaceC7522a != null) {
                interfaceC7522a.onFinish();
            }
        }

        /* renamed from: a */
        final void m25060a(InterfaceC7522a interfaceC7522a) {
            this.f20082a = interfaceC7522a;
        }
    }
}
