package com.applovin.exoplayer2.e;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public interface x {
    int a(com.applovin.exoplayer2.k.g gVar, int i2, boolean z) throws IOException;

    int a(com.applovin.exoplayer2.k.g gVar, int i2, boolean z, int i3) throws IOException;

    void a(long j2, int i2, int i3, int i4, a aVar);

    void a(com.applovin.exoplayer2.l.y yVar, int i2, int i3);

    void c(com.applovin.exoplayer2.l.y yVar, int i2);

    void j(com.applovin.exoplayer2.v vVar);

    public static final class a {
        public final int rq;
        public final int rr;
        public final int uU;
        public final byte[] uV;

        public a(int i2, byte[] bArr, int i3, int i4) {
            this.uU = i2;
            this.uV = bArr;
            this.rq = i3;
            this.rr = i4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.uU == aVar.uU && this.rq == aVar.rq && this.rr == aVar.rr && Arrays.equals(this.uV, aVar.uV);
        }

        public int hashCode() {
            return (((((this.uU * 31) + Arrays.hashCode(this.uV)) * 31) + this.rq) * 31) + this.rr;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.x$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
    }
}
