package com.applovin.exoplayer2;

import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.av */
/* loaded from: classes.dex */
public final class C0904av {

    /* renamed from: hj */
    public static final C0904av f1845hj;

    /* renamed from: hk */
    public static final C0904av f1846hk;

    /* renamed from: hl */
    public static final C0904av f1847hl;

    /* renamed from: hm */
    public static final C0904av f1848hm;

    /* renamed from: hn */
    public static final C0904av f1849hn;

    /* renamed from: ho */
    public final long f1850ho;

    /* renamed from: hp */
    public final long f1851hp;

    static {
        C0904av c0904av = new C0904av(0L, 0L);
        f1845hj = c0904av;
        f1846hk = new C0904av(Long.MAX_VALUE, Long.MAX_VALUE);
        f1847hl = new C0904av(Long.MAX_VALUE, 0L);
        f1848hm = new C0904av(0L, Long.MAX_VALUE);
        f1849hn = c0904av;
    }

    public C0904av(long j2, long j3) {
        C1383a.checkArgument(j2 >= 0);
        C1383a.checkArgument(j3 >= 0);
        this.f1850ho = j2;
        this.f1851hp = j3;
    }

    /* renamed from: a */
    public long m2781a(long j2, long j3, long j4) {
        long j5 = this.f1850ho;
        if (j5 == 0 && this.f1851hp == 0) {
            return j2;
        }
        long m5897d = C1392ai.m5897d(j2, j5, Long.MIN_VALUE);
        long m5895c = C1392ai.m5895c(j2, this.f1851hp, Long.MAX_VALUE);
        boolean z = m5897d <= j3 && j3 <= m5895c;
        boolean z2 = m5897d <= j4 && j4 <= m5895c;
        return (z && z2) ? Math.abs(j3 - j2) <= Math.abs(j4 - j2) ? j3 : j4 : z ? j3 : z2 ? j4 : m5897d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0904av c0904av = (C0904av) obj;
        return this.f1850ho == c0904av.f1850ho && this.f1851hp == c0904av.f1851hp;
    }

    public int hashCode() {
        return (((int) this.f1850ho) * 31) + ((int) this.f1851hp);
    }
}
