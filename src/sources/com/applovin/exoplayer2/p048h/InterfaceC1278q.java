package com.applovin.exoplayer2.p048h;

import android.os.Handler;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1278q;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.applovin.exoplayer2.h.q */
/* loaded from: classes.dex */
public interface InterfaceC1278q {

    /* renamed from: com.applovin.exoplayer2.h.q$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(InterfaceC1278q _this, int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
        }

        public static void $default$a(InterfaceC1278q _this, int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m, IOException iOException, boolean z) {
        }

        public static void $default$a(InterfaceC1278q _this, int i2, InterfaceC1277p.a aVar, C1274m c1274m) {
        }

        public static void $default$b(InterfaceC1278q _this, int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
        }

        public static void $default$c(InterfaceC1278q _this, int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
        }
    }

    /* renamed from: a */
    void mo2299a(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m);

    /* renamed from: a */
    void mo2300a(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m, IOException iOException, boolean z);

    /* renamed from: a */
    void mo2301a(int i2, InterfaceC1277p.a aVar, C1274m c1274m);

    /* renamed from: b */
    void mo2327b(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m);

    /* renamed from: c */
    void mo2336c(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m);

    /* renamed from: com.applovin.exoplayer2.h.q$a */
    public static class a {

        /* renamed from: LN */
        private final long f4209LN;

        /* renamed from: cN */
        public final int f4210cN;

        /* renamed from: jj */
        public final InterfaceC1277p.a f4211jj;

        /* renamed from: tg */
        private final CopyOnWriteArrayList<C9413a> f4212tg;

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private a(CopyOnWriteArrayList<C9413a> copyOnWriteArrayList, int i2, InterfaceC1277p.a aVar, long j2) {
            this.f4212tg = copyOnWriteArrayList;
            this.f4210cN = i2;
            this.f4211jj = aVar;
            this.f4209LN = j2;
        }

        /* renamed from: b */
        public a m5017b(int i2, InterfaceC1277p.a aVar, long j2) {
            return new a(this.f4212tg, i2, aVar, j2);
        }

        /* renamed from: a */
        public void m5011a(Handler handler, InterfaceC1278q interfaceC1278q) {
            C1383a.checkNotNull(handler);
            C1383a.checkNotNull(interfaceC1278q);
            this.f4212tg.add(new C9413a(handler, interfaceC1278q));
        }

        /* renamed from: a */
        public void m5016a(InterfaceC1278q interfaceC1278q) {
            Iterator<C9413a> it = this.f4212tg.iterator();
            while (it.hasNext()) {
                C9413a next = it.next();
                if (next.f4213LO == interfaceC1278q) {
                    this.f4212tg.remove(next);
                }
            }
        }

        /* renamed from: a */
        public void m5012a(C1271j c1271j, int i2, int i3, C1468v c1468v, int i4, Object obj, long j2, long j3) {
            m5014a(c1271j, new C1274m(i2, i3, c1468v, i4, obj, m5007aW(j2), m5007aW(j3)));
        }

        /* renamed from: a */
        public void m5014a(final C1271j c1271j, final C1274m c1274m) {
            Iterator<C9413a> it = this.f4212tg.iterator();
            while (it.hasNext()) {
                C9413a next = it.next();
                final InterfaceC1278q interfaceC1278q = next.f4213LO;
                C1392ai.m5868a(next.f4214jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1278q.a.this.m5009c(interfaceC1278q, c1271j, c1274m);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m5009c(InterfaceC1278q interfaceC1278q, C1271j c1271j, C1274m c1274m) {
            interfaceC1278q.mo2299a(this.f4210cN, this.f4211jj, c1271j, c1274m);
        }

        /* renamed from: b */
        public void m5018b(C1271j c1271j, int i2, int i3, C1468v c1468v, int i4, Object obj, long j2, long j3) {
            m5019b(c1271j, new C1274m(i2, i3, c1468v, i4, obj, m5007aW(j2), m5007aW(j3)));
        }

        /* renamed from: b */
        public void m5019b(final C1271j c1271j, final C1274m c1274m) {
            Iterator<C9413a> it = this.f4212tg.iterator();
            while (it.hasNext()) {
                C9413a next = it.next();
                final InterfaceC1278q interfaceC1278q = next.f4213LO;
                C1392ai.m5868a(next.f4214jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1278q.a.this.m5008b(interfaceC1278q, c1271j, c1274m);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m5008b(InterfaceC1278q interfaceC1278q, C1271j c1271j, C1274m c1274m) {
            interfaceC1278q.mo2327b(this.f4210cN, this.f4211jj, c1271j, c1274m);
        }

        /* renamed from: c */
        public void m5021c(C1271j c1271j, int i2, int i3, C1468v c1468v, int i4, Object obj, long j2, long j3) {
            m5022c(c1271j, new C1274m(i2, i3, c1468v, i4, obj, m5007aW(j2), m5007aW(j3)));
        }

        /* renamed from: c */
        public void m5022c(final C1271j c1271j, final C1274m c1274m) {
            Iterator<C9413a> it = this.f4212tg.iterator();
            while (it.hasNext()) {
                C9413a next = it.next();
                final InterfaceC1278q interfaceC1278q = next.f4213LO;
                C1392ai.m5868a(next.f4214jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1278q.a.this.m5004a(interfaceC1278q, c1271j, c1274m);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m5004a(InterfaceC1278q interfaceC1278q, C1271j c1271j, C1274m c1274m) {
            interfaceC1278q.mo2336c(this.f4210cN, this.f4211jj, c1271j, c1274m);
        }

        /* renamed from: a */
        public void m5013a(C1271j c1271j, int i2, int i3, C1468v c1468v, int i4, Object obj, long j2, long j3, IOException iOException, boolean z) {
            m5015a(c1271j, new C1274m(i2, i3, c1468v, i4, obj, m5007aW(j2), m5007aW(j3)), iOException, z);
        }

        /* renamed from: a */
        public void m5015a(final C1271j c1271j, final C1274m c1274m, final IOException iOException, final boolean z) {
            Iterator<C9413a> it = this.f4212tg.iterator();
            while (it.hasNext()) {
                C9413a next = it.next();
                final InterfaceC1278q interfaceC1278q = next.f4213LO;
                C1392ai.m5868a(next.f4214jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1278q.a.this.m5005a(interfaceC1278q, c1271j, c1274m, iOException, z);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m5005a(InterfaceC1278q interfaceC1278q, C1271j c1271j, C1274m c1274m, IOException iOException, boolean z) {
            interfaceC1278q.mo2300a(this.f4210cN, this.f4211jj, c1271j, c1274m, iOException, z);
        }

        /* renamed from: a */
        public void m5010a(int i2, C1468v c1468v, int i3, Object obj, long j2) {
            m5020b(new C1274m(1, i2, c1468v, i3, obj, m5007aW(j2), C7963C.TIME_UNSET));
        }

        /* renamed from: b */
        public void m5020b(final C1274m c1274m) {
            Iterator<C9413a> it = this.f4212tg.iterator();
            while (it.hasNext()) {
                C9413a next = it.next();
                final InterfaceC1278q interfaceC1278q = next.f4213LO;
                C1392ai.m5868a(next.f4214jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1278q.a.this.m5006a(interfaceC1278q, c1274m);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m5006a(InterfaceC1278q interfaceC1278q, C1274m c1274m) {
            interfaceC1278q.mo2301a(this.f4210cN, this.f4211jj, c1274m);
        }

        /* renamed from: aW */
        private long m5007aW(long j2) {
            long m4879f = C1253h.m4879f(j2);
            return m4879f == C7963C.TIME_UNSET ? C7963C.TIME_UNSET : this.f4209LN + m4879f;
        }

        /* renamed from: com.applovin.exoplayer2.h.q$a$a, reason: collision with other inner class name */
        private static final class C9413a {

            /* renamed from: LO */
            public InterfaceC1278q f4213LO;

            /* renamed from: jS */
            public Handler f4214jS;

            public C9413a(Handler handler, InterfaceC1278q interfaceC1278q) {
                this.f4214jS = handler;
                this.f4213LO = interfaceC1278q;
            }
        }
    }
}
