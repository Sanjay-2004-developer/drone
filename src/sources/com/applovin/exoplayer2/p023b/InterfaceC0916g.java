package com.applovin.exoplayer2.p023b;

import android.os.Handler;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.InterfaceC0916g;
import com.applovin.exoplayer2.p024c.C0943e;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.b.g */
/* loaded from: classes.dex */
public interface InterfaceC0916g {

    /* renamed from: com.applovin.exoplayer2.b.g$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$A(InterfaceC0916g _this, boolean z) {
        }

        public static void $default$a(InterfaceC0916g _this, int i2, long j2, long j3) {
        }

        public static void $default$b(InterfaceC0916g _this, C1468v c1468v, C0946h c0946h) {
        }

        public static void $default$b(InterfaceC0916g _this, Exception exc) {
        }

        public static void $default$b(InterfaceC0916g _this, String str, long j2, long j3) {
        }

        public static void $default$c(InterfaceC0916g _this, C0943e c0943e) {
        }

        @Deprecated
        public static void $default$c(InterfaceC0916g _this, C1468v c1468v) {
        }

        public static void $default$c(InterfaceC0916g _this, Exception exc) {
        }

        public static void $default$d(InterfaceC0916g _this, C0943e c0943e) {
        }

        public static void $default$s(InterfaceC0916g _this, String str) {
        }

        public static void $default$z(InterfaceC0916g _this, long j2) {
        }
    }

    /* renamed from: A */
    void mo2293A(boolean z);

    /* renamed from: a */
    void mo2296a(int i2, long j2, long j3);

    /* renamed from: b */
    void mo2332b(C1468v c1468v, C0946h c0946h);

    /* renamed from: b */
    void mo2333b(Exception exc);

    /* renamed from: b */
    void mo2334b(String str, long j2, long j3);

    /* renamed from: c */
    void mo2337c(C0943e c0943e);

    @Deprecated
    /* renamed from: c */
    void mo2338c(C1468v c1468v);

    /* renamed from: c */
    void mo2339c(Exception exc);

    /* renamed from: d */
    void mo2344d(C0943e c0943e);

    /* renamed from: s */
    void mo2355s(String str);

    /* renamed from: z */
    void mo2360z(long j2);

    /* renamed from: com.applovin.exoplayer2.b.g$a */
    public static final class a {

        /* renamed from: jS */
        private final Handler f1991jS;

        /* renamed from: jT */
        private final InterfaceC0916g f1992jT;

        public a(Handler handler, InterfaceC0916g interfaceC0916g) {
            this.f1991jS = interfaceC0916g != null ? (Handler) C1383a.checkNotNull(handler) : null;
            this.f1992jT = interfaceC0916g;
        }

        /* renamed from: e */
        public void m2946e(final C0943e c0943e) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2938h(c0943e);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public /* synthetic */ void m2938h(C0943e c0943e) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2337c(c0943e);
        }

        /* renamed from: c */
        public void m2944c(final String str, final long j2, final long j3) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2934d(str, j2, j3);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m2934d(String str, long j2, long j3) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2334b(str, j2, j3);
        }

        /* renamed from: c */
        public void m2943c(final C1468v c1468v, final C0946h c0946h) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2933d(c1468v, c0946h);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m2933d(C1468v c1468v, C0946h c0946h) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2338c(c1468v);
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2332b(c1468v, c0946h);
        }

        /* renamed from: C */
        public void m2940C(final long j2) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2930D(j2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: D */
        public /* synthetic */ void m2930D(long j2) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2360z(j2);
        }

        /* renamed from: c */
        public void m2942c(final int i2, final long j2, final long j3) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2932d(i2, j2, j3);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m2932d(int i2, long j2, long j3) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2296a(i2, j2, j3);
        }

        /* renamed from: t */
        public void m2949t(final String str) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2939u(str);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: u */
        public /* synthetic */ void m2939u(String str) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2355s(str);
        }

        /* renamed from: f */
        public void m2948f(final C0943e c0943e) {
            c0943e.m3275he();
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2936g(c0943e);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public /* synthetic */ void m2936g(C0943e c0943e) {
            c0943e.m3275he();
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2344d(c0943e);
        }

        /* renamed from: D */
        public void m2941D(final boolean z) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2931E(z);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: E */
        public /* synthetic */ void m2931E(boolean z) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2293A(z);
        }

        /* renamed from: d */
        public void m2945d(final Exception exc) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2937g(exc);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public /* synthetic */ void m2937g(Exception exc) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2333b(exc);
        }

        /* renamed from: e */
        public void m2947e(final Exception exc) {
            Handler handler = this.f1991jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.b.g$a$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0916g.a.this.m2935f(exc);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public /* synthetic */ void m2935f(Exception exc) {
            ((InterfaceC0916g) C1392ai.m5848R(this.f1992jT)).mo2339c(exc);
        }
    }
}
