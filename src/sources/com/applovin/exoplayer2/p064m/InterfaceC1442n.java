package com.applovin.exoplayer2.p064m;

import android.os.Handler;
import android.os.SystemClock;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p024c.C0943e;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p064m.InterfaceC1442n;

/* renamed from: com.applovin.exoplayer2.m.n */
/* loaded from: classes.dex */
public interface InterfaceC1442n {

    /* renamed from: com.applovin.exoplayer2.m.n$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(InterfaceC1442n _this, long j2, int i2) {
        }

        public static void $default$a(InterfaceC1442n _this, C0943e c0943e) {
        }

        public static void $default$a(InterfaceC1442n _this, C1443o c1443o) {
        }

        public static void $default$a(InterfaceC1442n _this, C1468v c1468v, C0946h c0946h) {
        }

        public static void $default$a(InterfaceC1442n _this, Exception exc) {
        }

        public static void $default$a(InterfaceC1442n _this, Object obj, long j2) {
        }

        public static void $default$a(InterfaceC1442n _this, String str, long j2, long j3) {
        }

        public static void $default$b(InterfaceC1442n _this, int i2, long j2) {
        }

        public static void $default$b(InterfaceC1442n _this, C0943e c0943e) {
        }

        public static void $default$r(InterfaceC1442n _this, String str) {
        }

        @Deprecated
        public static void $default$y(InterfaceC1442n _this, C1468v c1468v) {
        }
    }

    /* renamed from: a */
    void mo2303a(long j2, int i2);

    /* renamed from: a */
    void mo2311a(C0943e c0943e);

    /* renamed from: a */
    void mo2314a(C1443o c1443o);

    /* renamed from: a */
    void mo2316a(C1468v c1468v, C0946h c0946h);

    /* renamed from: a */
    void mo2317a(Exception exc);

    /* renamed from: a */
    void mo2318a(Object obj, long j2);

    /* renamed from: a */
    void mo2319a(String str, long j2, long j3);

    /* renamed from: b */
    void mo2324b(int i2, long j2);

    /* renamed from: b */
    void mo2331b(C0943e c0943e);

    /* renamed from: r */
    void mo2354r(String str);

    @Deprecated
    /* renamed from: y */
    void mo2358y(C1468v c1468v);

    /* renamed from: com.applovin.exoplayer2.m.n$a */
    public static final class a {
        private final InterfaceC1442n afj;

        /* renamed from: jS */
        private final Handler f5152jS;

        public a(Handler handler, InterfaceC1442n interfaceC1442n) {
            this.f5152jS = interfaceC1442n != null ? (Handler) C1383a.checkNotNull(handler) : null;
            this.afj = interfaceC1442n;
        }

        /* renamed from: e */
        public void m6275e(final C0943e c0943e) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6267h(c0943e);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public /* synthetic */ void m6267h(C0943e c0943e) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2311a(c0943e);
        }

        /* renamed from: c */
        public void m6274c(final String str, final long j2, final long j3) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6265d(str, j2, j3);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m6265d(String str, long j2, long j3) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2319a(str, j2, j3);
        }

        /* renamed from: c */
        public void m6273c(final C1468v c1468v, final C0946h c0946h) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6264d(c1468v, c0946h);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m6264d(C1468v c1468v, C0946h c0946h) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2358y(c1468v);
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2316a(c1468v, c0946h);
        }

        /* renamed from: l */
        public void m6279l(final int i2, final long j2) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6270m(i2, j2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public /* synthetic */ void m6270m(int i2, long j2) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2324b(i2, j2);
        }

        /* renamed from: f */
        public void m6276f(final long j2, final int i2) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6266g(j2, i2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public /* synthetic */ void m6266g(long j2, int i2) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2303a(j2, i2);
        }

        /* renamed from: b */
        public void m6272b(final C1443o c1443o) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6262c(c1443o);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m6262c(C1443o c1443o) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2314a(c1443o);
        }

        /* renamed from: T */
        public void m6271T(final Object obj) {
            if (this.f5152jS != null) {
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f5152jS.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6263c(obj, elapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m6263c(Object obj, long j2) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2318a(obj, j2);
        }

        /* renamed from: t */
        public void m6280t(final String str) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6261bp(str);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: bp */
        public /* synthetic */ void m6261bp(String str) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2354r(str);
        }

        /* renamed from: f */
        public void m6277f(final C0943e c0943e) {
            c0943e.m3275he();
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6268i(c0943e);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public /* synthetic */ void m6268i(C0943e c0943e) {
            c0943e.m3275he();
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2331b(c0943e);
        }

        /* renamed from: k */
        public void m6278k(final Exception exc) {
            Handler handler = this.f5152jS;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1442n.a.this.m6269l(exc);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public /* synthetic */ void m6269l(Exception exc) {
            ((InterfaceC1442n) C1392ai.m5848R(this.afj)).mo2317a(exc);
        }
    }
}
