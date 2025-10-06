package com.applovin.exoplayer2.p048h;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.h.o */
/* loaded from: classes.dex */
public class C1276o {

    /* renamed from: LL */
    public final long f4204LL;

    /* renamed from: LM */
    public final int f4205LM;

    /* renamed from: gM */
    public final Object f4206gM;

    /* renamed from: gP */
    public final int f4207gP;

    /* renamed from: gQ */
    public final int f4208gQ;

    public C1276o(Object obj) {
        this(obj, -1L);
    }

    public C1276o(Object obj, long j2) {
        this(obj, -1, -1, j2, -1);
    }

    public C1276o(Object obj, long j2, int i2) {
        this(obj, -1, -1, j2, i2);
    }

    public C1276o(Object obj, int i2, int i3, long j2) {
        this(obj, i2, i3, j2, -1);
    }

    protected C1276o(C1276o c1276o) {
        this.f4206gM = c1276o.f4206gM;
        this.f4207gP = c1276o.f4207gP;
        this.f4208gQ = c1276o.f4208gQ;
        this.f4204LL = c1276o.f4204LL;
        this.f4205LM = c1276o.f4205LM;
    }

    private C1276o(Object obj, int i2, int i3, long j2, int i4) {
        this.f4206gM = obj;
        this.f4207gP = i2;
        this.f4208gQ = i3;
        this.f4204LL = j2;
        this.f4205LM = i4;
    }

    /* renamed from: G */
    public C1276o mo5001G(Object obj) {
        return this.f4206gM.equals(obj) ? this : new C1276o(obj, this.f4207gP, this.f4208gQ, this.f4204LL, this.f4205LM);
    }

    /* renamed from: la */
    public boolean m5002la() {
        return this.f4207gP != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1276o)) {
            return false;
        }
        C1276o c1276o = (C1276o) obj;
        return this.f4206gM.equals(c1276o.f4206gM) && this.f4207gP == c1276o.f4207gP && this.f4208gQ == c1276o.f4208gQ && this.f4204LL == c1276o.f4204LL && this.f4205LM == c1276o.f4205LM;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f4206gM.hashCode()) * 31) + this.f4207gP) * 31) + this.f4208gQ) * 31) + ((int) this.f4204LL)) * 31) + this.f4205LM;
    }
}
