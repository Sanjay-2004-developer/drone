package com.applovin.exoplayer2.p062k;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p025a.AbstractC0994u;
import com.applovin.exoplayer2.common.p025a.C0993t;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1415w;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.environment.C6905n;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.k.n */
/* loaded from: classes.dex */
public final class C1369n implements InterfaceC1355aa, InterfaceC1359d {

    /* renamed from: ZL */
    public static final C0993t<String, Integer> f5020ZL = m5718ol();

    /* renamed from: ZM */
    public static final AbstractC0992s<Long> f5021ZM = AbstractC0992s.m3506a(6200000L, 3900000L, 2300000L, 1300000L, 620000L);

    /* renamed from: ZN */
    public static final AbstractC0992s<Long> f5022ZN = AbstractC0992s.m3506a(248000L, 160000L, 142000L, 127000L, 113000L);

    /* renamed from: ZO */
    public static final AbstractC0992s<Long> f5023ZO = AbstractC0992s.m3506a(2200000L, 1300000L, 950000L, 760000L, 520000L);

    /* renamed from: ZP */
    public static final AbstractC0992s<Long> f5024ZP = AbstractC0992s.m3506a(4400000L, 2300000L, 1500000L, 1100000L, 640000L);

    /* renamed from: ZQ */
    public static final AbstractC0992s<Long> f5025ZQ = AbstractC0992s.m3506a(10000000L, 7200000L, 5000000L, 2700000L, 1600000L);

    /* renamed from: ZR */
    public static final AbstractC0992s<Long> f5026ZR = AbstractC0992s.m3506a(2600000L, 2200000L, 2000000L, 1500000L, 470000L);

    /* renamed from: ZS */
    private static C1369n f5027ZS;

    /* renamed from: ZT */
    private final AbstractC0994u<Integer, Long> f5028ZT;

    /* renamed from: ZU */
    private final InterfaceC1359d.a.C9415a f5029ZU;

    /* renamed from: ZV */
    private final C1380y f5030ZV;

    /* renamed from: ZW */
    private final boolean f5031ZW;

    /* renamed from: ZX */
    private int f5032ZX;

    /* renamed from: ZY */
    private long f5033ZY;

    /* renamed from: ZZ */
    private long f5034ZZ;
    private int aaa;
    private long aab;
    private long aac;
    private long aad;
    private long aae;
    private boolean aaf;
    private int aag;

    /* renamed from: bR */
    private final InterfaceC1396d f5035bR;

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1355aa
    /* renamed from: a */
    public void mo5671a(InterfaceC1364i interfaceC1364i, C1367l c1367l, boolean z) {
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1359d
    /* renamed from: od */
    public InterfaceC1355aa mo5682od() {
        return this;
    }

    /* renamed from: com.applovin.exoplayer2.k.n$a */
    public static final class a {

        /* renamed from: E */
        private final Context f5036E;

        /* renamed from: ZW */
        private boolean f5037ZW;
        private Map<Integer, Long> aah;
        private int aai;

        /* renamed from: bR */
        private InterfaceC1396d f5038bR;

        public a(Context context) {
            this.f5036E = context == null ? null : context.getApplicationContext();
            this.aah = m5719aM(C1392ai.m5916n(context));
            this.aai = 2000;
            this.f5038bR = InterfaceC1396d.abJ;
            this.f5037ZW = true;
        }

        /* renamed from: om */
        public C1369n m5721om() {
            return new C1369n(this.f5036E, this.aah, this.aai, this.f5038bR, this.f5037ZW);
        }

        /* renamed from: aM */
        private static Map<Integer, Long> m5719aM(String str) {
            AbstractC0992s<Integer> m5720aN = m5720aN(str);
            HashMap hashMap = new HashMap(8);
            hashMap.put(0, 1000000L);
            hashMap.put(2, C1369n.f5021ZM.get(m5720aN.get(0).intValue()));
            hashMap.put(3, C1369n.f5022ZN.get(m5720aN.get(1).intValue()));
            hashMap.put(4, C1369n.f5023ZO.get(m5720aN.get(2).intValue()));
            hashMap.put(5, C1369n.f5024ZP.get(m5720aN.get(3).intValue()));
            hashMap.put(10, C1369n.f5025ZQ.get(m5720aN.get(4).intValue()));
            hashMap.put(9, C1369n.f5026ZR.get(m5720aN.get(5).intValue()));
            hashMap.put(7, C1369n.f5021ZM.get(m5720aN.get(0).intValue()));
            return hashMap;
        }

        /* renamed from: aN */
        private static AbstractC0992s<Integer> m5720aN(String str) {
            AbstractC0992s<Integer> mo3331k = C1369n.f5020ZL.mo3331k(str);
            return mo3331k.isEmpty() ? AbstractC0992s.m3507a(2, 2, 2, 2, 2, 2) : mo3331k;
        }
    }

    /* renamed from: i */
    public static synchronized C1369n m5717i(Context context) {
        C1369n c1369n;
        synchronized (C1369n.class) {
            if (f5027ZS == null) {
                f5027ZS = new a(context).m5721om();
            }
            c1369n = f5027ZS;
        }
        return c1369n;
    }

    @Deprecated
    public C1369n() {
        this(null, AbstractC0994u.m3537gi(), 2000, InterfaceC1396d.abJ, false);
    }

    private C1369n(Context context, Map<Integer, Long> map, int i2, InterfaceC1396d interfaceC1396d, boolean z) {
        this.f5028ZT = AbstractC0994u.m3536a(map);
        this.f5029ZU = new InterfaceC1359d.a.C9415a();
        this.f5030ZV = new C1380y(i2);
        this.f5035bR = interfaceC1396d;
        this.f5031ZW = z;
        if (context != null) {
            C1415w m6042k = C1415w.m6042k(context);
            int m6047pc = m6042k.m6047pc();
            this.aaa = m6047pc;
            this.aad = m5715fk(m6047pc);
            m6042k.m6046a(new C1415w.b() { // from class: com.applovin.exoplayer2.k.n$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.p063l.C1415w.b
                public final void onNetworkTypeChanged(int i3) {
                    C1369n.this.onNetworkTypeChanged(i3);
                }
            });
            return;
        }
        this.aaa = 0;
        this.aad = m5715fk(0);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1359d
    /* renamed from: a */
    public void mo5680a(Handler handler, InterfaceC1359d.a aVar) {
        C1383a.checkNotNull(handler);
        C1383a.checkNotNull(aVar);
        this.f5029ZU.m5684b(handler, aVar);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1359d
    /* renamed from: a */
    public void mo5681a(InterfaceC1359d.a aVar) {
        this.f5029ZU.m5685b(aVar);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1355aa
    /* renamed from: b */
    public synchronized void mo5673b(InterfaceC1364i interfaceC1364i, C1367l c1367l, boolean z) {
        if (m5714a(c1367l, z)) {
            if (this.f5032ZX == 0) {
                this.f5033ZY = this.f5035bR.mo5803oK();
            }
            this.f5032ZX++;
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1355aa
    /* renamed from: a */
    public synchronized void mo5672a(InterfaceC1364i interfaceC1364i, C1367l c1367l, boolean z, int i2) {
        if (m5714a(c1367l, z)) {
            this.f5034ZZ += i2;
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1355aa
    /* renamed from: c */
    public synchronized void mo5674c(InterfaceC1364i interfaceC1364i, C1367l c1367l, boolean z) {
        if (m5714a(c1367l, z)) {
            C1383a.checkState(this.f5032ZX > 0);
            long mo5803oK = this.f5035bR.mo5803oK();
            int i2 = (int) (mo5803oK - this.f5033ZY);
            this.aab += i2;
            long j2 = this.aac;
            long j3 = this.f5034ZZ;
            this.aac = j2 + j3;
            if (i2 > 0) {
                this.f5030ZV.m5783e((int) Math.sqrt(j3), (j3 * 8000.0f) / i2);
                if (this.aab >= 2000 || this.aac >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.aad = (long) this.f5030ZV.m5784x(0.5f);
                }
                m5716h(i2, this.f5034ZZ, this.aad);
                this.f5033ZY = mo5803oK;
                this.f5034ZZ = 0L;
            }
            this.f5032ZX--;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onNetworkTypeChanged(int i2) {
        int i3 = this.aaa;
        if (i3 == 0 || this.f5031ZW) {
            if (this.aaf) {
                i2 = this.aag;
            }
            if (i3 == i2) {
                return;
            }
            this.aaa = i2;
            if (i2 != 1 && i2 != 0 && i2 != 8) {
                this.aad = m5715fk(i2);
                long mo5803oK = this.f5035bR.mo5803oK();
                m5716h(this.f5032ZX > 0 ? (int) (mo5803oK - this.f5033ZY) : 0, this.f5034ZZ, this.aad);
                this.f5033ZY = mo5803oK;
                this.f5034ZZ = 0L;
                this.aac = 0L;
                this.aab = 0L;
                this.f5030ZV.m5782Y();
            }
        }
    }

    /* renamed from: h */
    private void m5716h(int i2, long j2, long j3) {
        if (i2 == 0 && j2 == 0 && j3 == this.aae) {
            return;
        }
        this.aae = j3;
        this.f5029ZU.m5686g(i2, j2, j3);
    }

    /* renamed from: fk */
    private long m5715fk(int i2) {
        Long l2 = this.f5028ZT.get(Integer.valueOf(i2));
        if (l2 == null) {
            l2 = this.f5028ZT.get(0);
        }
        if (l2 == null) {
            l2 = 1000000L;
        }
        return l2.longValue();
    }

    /* renamed from: a */
    private static boolean m5714a(C1367l c1367l, boolean z) {
        return z && !c1367l.m5699fg(8);
    }

    /* renamed from: ol */
    private static C0993t<String, Integer> m5718ol() {
        return C0993t.m3526gf().m3530a((C0993t.a) "AD", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "AE", (Object[]) new Integer[]{1, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "AF", (Object[]) new Integer[]{4, 4, 3, 4, 2, 2}).m3530a((C0993t.a) "AG", (Object[]) new Integer[]{4, 2, 1, 4, 2, 2}).m3530a((C0993t.a) "AI", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "AL", (Object[]) new Integer[]{1, 1, 1, 1, 2, 2}).m3530a((C0993t.a) "AM", (Object[]) new Integer[]{2, 2, 1, 3, 2, 2}).m3530a((C0993t.a) "AO", (Object[]) new Integer[]{3, 4, 3, 1, 2, 2}).m3530a((C0993t.a) "AR", (Object[]) new Integer[]{2, 4, 2, 1, 2, 2}).m3530a((C0993t.a) "AS", (Object[]) new Integer[]{2, 2, 3, 3, 2, 2}).m3530a((C0993t.a) "AT", (Object[]) new Integer[]{0, 1, 0, 0, 0, 2}).m3530a((C0993t.a) "AU", (Object[]) new Integer[]{0, 2, 0, 1, 1, 2}).m3530a((C0993t.a) "AW", (Object[]) new Integer[]{1, 2, 0, 4, 2, 2}).m3530a((C0993t.a) "AX", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "AZ", (Object[]) new Integer[]{3, 3, 3, 4, 4, 2}).m3530a((C0993t.a) "BA", (Object[]) new Integer[]{1, 1, 0, 1, 2, 2}).m3530a((C0993t.a) "BB", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "BD", (Object[]) new Integer[]{2, 0, 3, 3, 2, 2}).m3530a((C0993t.a) "BE", (Object[]) new Integer[]{0, 0, 2, 3, 2, 2}).m3530a((C0993t.a) "BF", (Object[]) new Integer[]{4, 4, 4, 2, 2, 2}).m3530a((C0993t.a) "BG", (Object[]) new Integer[]{0, 1, 0, 0, 2, 2}).m3530a((C0993t.a) "BH", (Object[]) new Integer[]{1, 0, 2, 4, 2, 2}).m3530a((C0993t.a) "BI", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "BJ", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "BL", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "BM", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "BN", (Object[]) new Integer[]{3, 2, 1, 0, 2, 2}).m3530a((C0993t.a) "BO", (Object[]) new Integer[]{1, 2, 4, 2, 2, 2}).m3530a((C0993t.a) "BQ", (Object[]) new Integer[]{1, 2, 1, 2, 2, 2}).m3530a((C0993t.a) "BR", (Object[]) new Integer[]{2, 4, 3, 2, 2, 2}).m3530a((C0993t.a) "BS", (Object[]) new Integer[]{2, 2, 1, 3, 2, 2}).m3530a((C0993t.a) "BT", (Object[]) new Integer[]{3, 0, 3, 2, 2, 2}).m3530a((C0993t.a) "BW", (Object[]) new Integer[]{3, 4, 1, 1, 2, 2}).m3530a((C0993t.a) "BY", (Object[]) new Integer[]{1, 1, 1, 2, 2, 2}).m3530a((C0993t.a) "BZ", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "CA", (Object[]) new Integer[]{0, 3, 1, 2, 4, 2}).m3530a((C0993t.a) "CD", (Object[]) new Integer[]{4, 2, 2, 1, 2, 2}).m3530a((C0993t.a) "CF", (Object[]) new Integer[]{4, 2, 3, 2, 2, 2}).m3530a((C0993t.a) "CG", (Object[]) new Integer[]{3, 4, 2, 2, 2, 2}).m3530a((C0993t.a) "CH", (Object[]) new Integer[]{0, 0, 0, 0, 1, 2}).m3530a((C0993t.a) "CI", (Object[]) new Integer[]{3, 3, 3, 3, 2, 2}).m3530a((C0993t.a) "CK", (Object[]) new Integer[]{2, 2, 3, 0, 2, 2}).m3530a((C0993t.a) "CL", (Object[]) new Integer[]{1, 1, 2, 2, 2, 2}).m3530a((C0993t.a) "CM", (Object[]) new Integer[]{3, 4, 3, 2, 2, 2}).m3530a((C0993t.a) "CN", (Object[]) new Integer[]{2, 2, 2, 1, 3, 2}).m3530a((C0993t.a) "CO", (Object[]) new Integer[]{2, 3, 4, 2, 2, 2}).m3530a((C0993t.a) "CR", (Object[]) new Integer[]{2, 3, 4, 4, 2, 2}).m3530a((C0993t.a) "CU", (Object[]) new Integer[]{4, 4, 2, 2, 2, 2}).m3530a((C0993t.a) "CV", (Object[]) new Integer[]{2, 3, 1, 0, 2, 2}).m3530a((C0993t.a) "CW", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "CY", (Object[]) new Integer[]{1, 1, 0, 0, 2, 2}).m3530a((C0993t.a) "CZ", (Object[]) new Integer[]{0, 1, 0, 0, 1, 2}).m3530a((C0993t.a) "DE", (Object[]) new Integer[]{0, 0, 1, 1, 0, 2}).m3530a((C0993t.a) "DJ", (Object[]) new Integer[]{4, 0, 4, 4, 2, 2}).m3530a((C0993t.a) "DK", (Object[]) new Integer[]{0, 0, 1, 0, 0, 2}).m3530a((C0993t.a) "DM", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "DO", (Object[]) new Integer[]{3, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "DZ", (Object[]) new Integer[]{3, 3, 4, 4, 2, 4}).m3530a((C0993t.a) "EC", (Object[]) new Integer[]{2, 4, 3, 1, 2, 2}).m3530a((C0993t.a) "EE", (Object[]) new Integer[]{0, 1, 0, 0, 2, 2}).m3530a((C0993t.a) "EG", (Object[]) new Integer[]{3, 4, 3, 3, 2, 2}).m3530a((C0993t.a) "EH", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "ER", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "ES", (Object[]) new Integer[]{0, 1, 1, 1, 2, 2}).m3530a((C0993t.a) "ET", (Object[]) new Integer[]{4, 4, 4, 1, 2, 2}).m3530a((C0993t.a) "FI", (Object[]) new Integer[]{0, 0, 0, 0, 0, 2}).m3530a((C0993t.a) "FJ", (Object[]) new Integer[]{3, 0, 2, 3, 2, 2}).m3530a((C0993t.a) "FK", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "FM", (Object[]) new Integer[]{3, 2, 4, 4, 2, 2}).m3530a((C0993t.a) "FO", (Object[]) new Integer[]{1, 2, 0, 1, 2, 2}).m3530a((C0993t.a) "FR", (Object[]) new Integer[]{1, 1, 2, 0, 1, 2}).m3530a((C0993t.a) "GA", (Object[]) new Integer[]{3, 4, 1, 1, 2, 2}).m3530a((C0993t.a) "GB", (Object[]) new Integer[]{0, 0, 1, 1, 1, 2}).m3530a((C0993t.a) "GD", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "GE", (Object[]) new Integer[]{1, 1, 1, 2, 2, 2}).m3530a((C0993t.a) "GF", (Object[]) new Integer[]{2, 2, 2, 3, 2, 2}).m3530a((C0993t.a) "GG", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "GH", (Object[]) new Integer[]{3, 1, 3, 2, 2, 2}).m3530a((C0993t.a) "GI", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "GL", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "GM", (Object[]) new Integer[]{4, 3, 2, 4, 2, 2}).m3530a((C0993t.a) "GN", (Object[]) new Integer[]{4, 3, 4, 2, 2, 2}).m3530a((C0993t.a) "GP", (Object[]) new Integer[]{2, 1, 2, 3, 2, 2}).m3530a((C0993t.a) "GQ", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).m3530a((C0993t.a) "GR", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "GT", (Object[]) new Integer[]{3, 2, 3, 1, 2, 2}).m3530a((C0993t.a) "GU", (Object[]) new Integer[]{1, 2, 3, 4, 2, 2}).m3530a((C0993t.a) "GW", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "GY", (Object[]) new Integer[]{3, 3, 3, 4, 2, 2}).m3530a((C0993t.a) "HK", (Object[]) new Integer[]{0, 1, 2, 3, 2, 0}).m3530a((C0993t.a) "HN", (Object[]) new Integer[]{3, 1, 3, 3, 2, 2}).m3530a((C0993t.a) "HR", (Object[]) new Integer[]{1, 1, 0, 0, 3, 2}).m3530a((C0993t.a) "HT", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "HU", (Object[]) new Integer[]{0, 0, 0, 0, 0, 2}).m3530a((C0993t.a) "ID", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).m3530a((C0993t.a) "IE", (Object[]) new Integer[]{0, 0, 1, 1, 3, 2}).m3530a((C0993t.a) "IL", (Object[]) new Integer[]{1, 0, 2, 3, 4, 2}).m3530a((C0993t.a) "IM", (Object[]) new Integer[]{0, 2, 0, 1, 2, 2}).m3530a((C0993t.a) "IN", (Object[]) new Integer[]{2, 1, 3, 3, 2, 2}).m3530a((C0993t.a) "IO", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).m3530a((C0993t.a) "IQ", (Object[]) new Integer[]{3, 3, 4, 4, 2, 2}).m3530a((C0993t.a) "IR", (Object[]) new Integer[]{3, 2, 3, 2, 2, 2}).m3530a((C0993t.a) IronSourceConstants.INTERSTITIAL_EVENT_TYPE, (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "IT", (Object[]) new Integer[]{0, 4, 0, 1, 2, 2}).m3530a((C0993t.a) "JE", (Object[]) new Integer[]{2, 2, 1, 2, 2, 2}).m3530a((C0993t.a) "JM", (Object[]) new Integer[]{3, 3, 4, 4, 2, 2}).m3530a((C0993t.a) "JO", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).m3530a((C0993t.a) "JP", (Object[]) new Integer[]{0, 0, 0, 0, 2, 1}).m3530a((C0993t.a) "KE", (Object[]) new Integer[]{3, 4, 2, 2, 2, 2}).m3530a((C0993t.a) "KG", (Object[]) new Integer[]{2, 0, 1, 1, 2, 2}).m3530a((C0993t.a) "KH", (Object[]) new Integer[]{1, 0, 4, 3, 2, 2}).m3530a((C0993t.a) "KI", (Object[]) new Integer[]{4, 2, 4, 3, 2, 2}).m3530a((C0993t.a) "KM", (Object[]) new Integer[]{4, 3, 2, 3, 2, 2}).m3530a((C0993t.a) "KN", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "KP", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "KR", (Object[]) new Integer[]{0, 0, 1, 3, 1, 2}).m3530a((C0993t.a) "KW", (Object[]) new Integer[]{1, 3, 1, 1, 1, 2}).m3530a((C0993t.a) "KY", (Object[]) new Integer[]{1, 2, 0, 2, 2, 2}).m3530a((C0993t.a) "KZ", (Object[]) new Integer[]{2, 2, 2, 3, 2, 2}).m3530a((C0993t.a) "LA", (Object[]) new Integer[]{1, 2, 1, 1, 2, 2}).m3530a((C0993t.a) "LB", (Object[]) new Integer[]{3, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "LC", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "LI", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "LK", (Object[]) new Integer[]{2, 0, 2, 3, 2, 2}).m3530a((C0993t.a) "LR", (Object[]) new Integer[]{3, 4, 4, 3, 2, 2}).m3530a((C0993t.a) "LS", (Object[]) new Integer[]{3, 3, 2, 3, 2, 2}).m3530a((C0993t.a) "LT", (Object[]) new Integer[]{0, 0, 0, 0, 2, 2}).m3530a((C0993t.a) "LU", (Object[]) new Integer[]{1, 0, 1, 1, 2, 2}).m3530a((C0993t.a) "LV", (Object[]) new Integer[]{0, 0, 0, 0, 2, 2}).m3530a((C0993t.a) "LY", (Object[]) new Integer[]{4, 2, 4, 3, 2, 2}).m3530a((C0993t.a) RequestConfiguration.MAX_AD_CONTENT_RATING_MA, (Object[]) new Integer[]{3, 2, 2, 1, 2, 2}).m3530a((C0993t.a) "MC", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).m3530a((C0993t.a) C6905n.f14762B, (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "ME", (Object[]) new Integer[]{1, 2, 0, 1, 2, 2}).m3530a((C0993t.a) "MF", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).m3530a((C0993t.a) "MG", (Object[]) new Integer[]{3, 4, 2, 2, 2, 2}).m3530a((C0993t.a) "MH", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).m3530a((C0993t.a) "MK", (Object[]) new Integer[]{1, 1, 0, 0, 2, 2}).m3530a((C0993t.a) "ML", (Object[]) new Integer[]{4, 4, 2, 2, 2, 2}).m3530a((C0993t.a) "MM", (Object[]) new Integer[]{2, 3, 3, 3, 2, 2}).m3530a((C0993t.a) "MN", (Object[]) new Integer[]{2, 4, 2, 2, 2, 2}).m3530a((C0993t.a) "MO", (Object[]) new Integer[]{0, 2, 4, 4, 2, 2}).m3530a((C0993t.a) "MP", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "MQ", (Object[]) new Integer[]{2, 2, 2, 3, 2, 2}).m3530a((C0993t.a) "MR", (Object[]) new Integer[]{3, 0, 4, 3, 2, 2}).m3530a((C0993t.a) "MS", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "MT", (Object[]) new Integer[]{0, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "MU", (Object[]) new Integer[]{2, 1, 1, 2, 2, 2}).m3530a((C0993t.a) "MV", (Object[]) new Integer[]{4, 3, 2, 4, 2, 2}).m3530a((C0993t.a) "MW", (Object[]) new Integer[]{4, 2, 1, 0, 2, 2}).m3530a((C0993t.a) "MX", (Object[]) new Integer[]{2, 4, 4, 4, 4, 2}).m3530a((C0993t.a) "MY", (Object[]) new Integer[]{1, 0, 3, 2, 2, 2}).m3530a((C0993t.a) "MZ", (Object[]) new Integer[]{3, 3, 2, 1, 2, 2}).m3530a((C0993t.a) "NA", (Object[]) new Integer[]{4, 3, 3, 2, 2, 2}).m3530a((C0993t.a) "NC", (Object[]) new Integer[]{3, 0, 4, 4, 2, 2}).m3530a((C0993t.a) "NE", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "NF", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "NG", (Object[]) new Integer[]{3, 3, 2, 3, 2, 2}).m3530a((C0993t.a) "NI", (Object[]) new Integer[]{2, 1, 4, 4, 2, 2}).m3530a((C0993t.a) "NL", (Object[]) new Integer[]{0, 2, 3, 2, 0, 2}).m3530a((C0993t.a) "NO", (Object[]) new Integer[]{0, 1, 2, 0, 0, 2}).m3530a((C0993t.a) "NP", (Object[]) new Integer[]{2, 0, 4, 2, 2, 2}).m3530a((C0993t.a) "NR", (Object[]) new Integer[]{3, 2, 3, 1, 2, 2}).m3530a((C0993t.a) "NU", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "NZ", (Object[]) new Integer[]{0, 2, 1, 2, 4, 2}).m3530a((C0993t.a) "OM", (Object[]) new Integer[]{2, 2, 1, 3, 3, 2}).m3530a((C0993t.a) "PA", (Object[]) new Integer[]{1, 3, 3, 3, 2, 2}).m3530a((C0993t.a) "PE", (Object[]) new Integer[]{2, 3, 4, 4, 2, 2}).m3530a((C0993t.a) "PF", (Object[]) new Integer[]{2, 2, 2, 1, 2, 2}).m3530a((C0993t.a) RequestConfiguration.MAX_AD_CONTENT_RATING_PG, (Object[]) new Integer[]{4, 4, 3, 2, 2, 2}).m3530a((C0993t.a) "PH", (Object[]) new Integer[]{2, 1, 3, 3, 3, 2}).m3530a((C0993t.a) "PK", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).m3530a((C0993t.a) "PL", (Object[]) new Integer[]{1, 0, 1, 2, 3, 2}).m3530a((C0993t.a) "PM", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "PR", (Object[]) new Integer[]{2, 1, 2, 2, 4, 3}).m3530a((C0993t.a) "PS", (Object[]) new Integer[]{3, 3, 2, 2, 2, 2}).m3530a((C0993t.a) "PT", (Object[]) new Integer[]{0, 1, 1, 0, 2, 2}).m3530a((C0993t.a) "PW", (Object[]) new Integer[]{1, 2, 4, 1, 2, 2}).m3530a((C0993t.a) "PY", (Object[]) new Integer[]{2, 0, 3, 2, 2, 2}).m3530a((C0993t.a) "QA", (Object[]) new Integer[]{2, 3, 1, 2, 3, 2}).m3530a((C0993t.a) "RE", (Object[]) new Integer[]{1, 0, 2, 2, 2, 2}).m3530a((C0993t.a) "RO", (Object[]) new Integer[]{0, 1, 0, 1, 0, 2}).m3530a((C0993t.a) "RS", (Object[]) new Integer[]{1, 2, 0, 0, 2, 2}).m3530a((C0993t.a) "RU", (Object[]) new Integer[]{0, 1, 0, 1, 4, 2}).m3530a((C0993t.a) "RW", (Object[]) new Integer[]{3, 3, 3, 1, 2, 2}).m3530a((C0993t.a) "SA", (Object[]) new Integer[]{2, 2, 2, 1, 1, 2}).m3530a((C0993t.a) "SB", (Object[]) new Integer[]{4, 2, 3, 2, 2, 2}).m3530a((C0993t.a) "SC", (Object[]) new Integer[]{4, 2, 1, 3, 2, 2}).m3530a((C0993t.a) "SD", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "SE", (Object[]) new Integer[]{0, 0, 0, 0, 0, 2}).m3530a((C0993t.a) "SG", (Object[]) new Integer[]{1, 0, 1, 2, 3, 2}).m3530a((C0993t.a) "SH", (Object[]) new Integer[]{4, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "SI", (Object[]) new Integer[]{0, 0, 0, 0, 2, 2}).m3530a((C0993t.a) "SJ", (Object[]) new Integer[]{2, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "SK", (Object[]) new Integer[]{0, 1, 0, 0, 2, 2}).m3530a((C0993t.a) "SL", (Object[]) new Integer[]{4, 3, 4, 0, 2, 2}).m3530a((C0993t.a) "SM", (Object[]) new Integer[]{0, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "SN", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "SO", (Object[]) new Integer[]{3, 3, 3, 4, 2, 2}).m3530a((C0993t.a) "SR", (Object[]) new Integer[]{3, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "SS", (Object[]) new Integer[]{4, 4, 3, 3, 2, 2}).m3530a((C0993t.a) "ST", (Object[]) new Integer[]{2, 2, 1, 2, 2, 2}).m3530a((C0993t.a) "SV", (Object[]) new Integer[]{2, 1, 4, 3, 2, 2}).m3530a((C0993t.a) "SX", (Object[]) new Integer[]{2, 2, 1, 0, 2, 2}).m3530a((C0993t.a) "SY", (Object[]) new Integer[]{4, 3, 3, 2, 2, 2}).m3530a((C0993t.a) "SZ", (Object[]) new Integer[]{3, 3, 2, 4, 2, 2}).m3530a((C0993t.a) "TC", (Object[]) new Integer[]{2, 2, 2, 0, 2, 2}).m3530a((C0993t.a) "TD", (Object[]) new Integer[]{4, 3, 4, 4, 2, 2}).m3530a((C0993t.a) "TG", (Object[]) new Integer[]{3, 2, 2, 4, 2, 2}).m3530a((C0993t.a) "TH", (Object[]) new Integer[]{0, 3, 2, 3, 2, 2}).m3530a((C0993t.a) "TJ", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "TL", (Object[]) new Integer[]{4, 0, 4, 4, 2, 2}).m3530a((C0993t.a) "TM", (Object[]) new Integer[]{4, 2, 4, 3, 2, 2}).m3530a((C0993t.a) "TN", (Object[]) new Integer[]{2, 1, 1, 2, 2, 2}).m3530a((C0993t.a) "TO", (Object[]) new Integer[]{3, 3, 4, 3, 2, 2}).m3530a((C0993t.a) "TR", (Object[]) new Integer[]{1, 2, 1, 1, 2, 2}).m3530a((C0993t.a) "TT", (Object[]) new Integer[]{1, 4, 0, 1, 2, 2}).m3530a((C0993t.a) "TV", (Object[]) new Integer[]{3, 2, 2, 4, 2, 2}).m3530a((C0993t.a) "TW", (Object[]) new Integer[]{0, 0, 0, 0, 1, 0}).m3530a((C0993t.a) "TZ", (Object[]) new Integer[]{3, 3, 3, 2, 2, 2}).m3530a((C0993t.a) C6905n.f14772G, (Object[]) new Integer[]{0, 3, 1, 1, 2, 2}).m3530a((C0993t.a) "UG", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).m3530a((C0993t.a) "US", (Object[]) new Integer[]{1, 1, 2, 2, 4, 2}).m3530a((C0993t.a) "UY", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).m3530a((C0993t.a) "UZ", (Object[]) new Integer[]{2, 1, 3, 4, 2, 2}).m3530a((C0993t.a) "VC", (Object[]) new Integer[]{1, 2, 2, 2, 2, 2}).m3530a((C0993t.a) "VE", (Object[]) new Integer[]{4, 4, 4, 4, 2, 2}).m3530a((C0993t.a) "VG", (Object[]) new Integer[]{2, 2, 1, 1, 2, 2}).m3530a((C0993t.a) "VI", (Object[]) new Integer[]{1, 2, 1, 2, 2, 2}).m3530a((C0993t.a) "VN", (Object[]) new Integer[]{0, 1, 3, 4, 2, 2}).m3530a((C0993t.a) "VU", (Object[]) new Integer[]{4, 0, 3, 1, 2, 2}).m3530a((C0993t.a) "WF", (Object[]) new Integer[]{4, 2, 2, 4, 2, 2}).m3530a((C0993t.a) "WS", (Object[]) new Integer[]{3, 1, 3, 1, 2, 2}).m3530a((C0993t.a) "XK", (Object[]) new Integer[]{0, 1, 1, 0, 2, 2}).m3530a((C0993t.a) "YE", (Object[]) new Integer[]{4, 4, 4, 3, 2, 2}).m3530a((C0993t.a) "YT", (Object[]) new Integer[]{4, 2, 2, 3, 2, 2}).m3530a((C0993t.a) "ZA", (Object[]) new Integer[]{3, 3, 2, 1, 2, 2}).m3530a((C0993t.a) "ZM", (Object[]) new Integer[]{3, 2, 3, 3, 2, 2}).m3530a((C0993t.a) "ZW", (Object[]) new Integer[]{3, 2, 4, 3, 2, 2}).mo3534gh();
    }
}
