package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p063l.C1383a;
import com.ironsource.sdk.constants.C7198a;

/* renamed from: com.applovin.exoplayer2.e.v */
/* loaded from: classes.dex */
public interface InterfaceC1192v {
    /* renamed from: ai */
    a mo3827ai(long j2);

    /* renamed from: dd */
    long mo3828dd();

    /* renamed from: hU */
    boolean mo3829hU();

    /* renamed from: com.applovin.exoplayer2.e.v$b */
    public static class b implements InterfaceC1192v {

        /* renamed from: fH */
        private final long f3735fH;

        /* renamed from: uS */
        private final a f3736uS;

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: hU */
        public boolean mo3829hU() {
            return false;
        }

        public b(long j2) {
            this(j2, 0L);
        }

        public b(long j2, long j3) {
            this.f3735fH = j2;
            this.f3736uS = new a(j3 == 0 ? C1193w.f3737uT : new C1193w(0L, j3));
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: dd */
        public long mo3828dd() {
            return this.f3735fH;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: ai */
        public a mo3827ai(long j2) {
            return this.f3736uS;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.v$a */
    public static final class a {

        /* renamed from: uQ */
        public final C1193w f3733uQ;

        /* renamed from: uR */
        public final C1193w f3734uR;

        public a(C1193w c1193w) {
            this(c1193w, c1193w);
        }

        public a(C1193w c1193w, C1193w c1193w2) {
            this.f3733uQ = (C1193w) C1383a.checkNotNull(c1193w);
            this.f3734uR = (C1193w) C1383a.checkNotNull(c1193w2);
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder(C7198a.i.f17667d);
            sb.append(this.f3733uQ);
            if (this.f3733uQ.equals(this.f3734uR)) {
                str = "";
            } else {
                str = ", " + this.f3734uR;
            }
            sb.append(str);
            sb.append(C7198a.i.f17669e);
            return sb.toString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3733uQ.equals(aVar.f3733uQ) && this.f3734uR.equals(aVar.f3734uR);
        }

        public int hashCode() {
            return (this.f3733uQ.hashCode() * 31) + this.f3734uR.hashCode();
        }
    }
}
