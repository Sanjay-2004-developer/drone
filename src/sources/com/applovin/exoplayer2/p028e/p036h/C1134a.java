package com.applovin.exoplayer2.p028e.p036h;

import androidx.work.WorkRequest;
import com.applovin.exoplayer2.p028e.C1181k;
import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.h.a */
/* loaded from: classes.dex */
final class C1134a implements InterfaceC1139f {

    /* renamed from: BA */
    private long f3233BA;

    /* renamed from: BB */
    private long f3234BB;

    /* renamed from: Br */
    private final C1138e f3235Br;

    /* renamed from: Bs */
    private final long f3236Bs;

    /* renamed from: Bt */
    private final long f3237Bt;

    /* renamed from: Bu */
    private final AbstractC1141h f3238Bu;

    /* renamed from: Bv */
    private long f3239Bv;

    /* renamed from: Bw */
    private long f3240Bw;

    /* renamed from: Bx */
    private long f3241Bx;

    /* renamed from: By */
    private long f3242By;

    /* renamed from: Bz */
    private long f3243Bz;

    /* renamed from: Z */
    private int f3244Z;

    public C1134a(AbstractC1141h abstractC1141h, long j2, long j3, long j4, long j5, boolean z) {
        C1383a.checkArgument(j2 >= 0 && j3 > j2);
        this.f3238Bu = abstractC1141h;
        this.f3236Bs = j2;
        this.f3237Bt = j3;
        if (j4 == j3 - j2 || z) {
            this.f3239Bv = j5;
            this.f3244Z = 4;
        } else {
            this.f3244Z = 0;
        }
        this.f3235Br = new C1138e();
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
    /* renamed from: N */
    public long mo4227N(InterfaceC1143i interfaceC1143i) throws IOException {
        int i2 = this.f3244Z;
        if (i2 == 0) {
            long mo3926ie = interfaceC1143i.mo3926ie();
            this.f3240Bw = mo3926ie;
            this.f3244Z = 1;
            long j2 = this.f3237Bt - 65307;
            if (j2 > mo3926ie) {
                return j2;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                long m4221O = m4221O(interfaceC1143i);
                if (m4221O != -1) {
                    return m4221O;
                }
                this.f3244Z = 3;
            } else if (i2 != 3) {
                if (i2 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m4222P(interfaceC1143i);
            this.f3244Z = 4;
            return -(this.f3233BA + 2);
        }
        this.f3239Bv = m4228Q(interfaceC1143i);
        this.f3244Z = 4;
        return this.f3240Bw;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
    /* renamed from: iW, reason: merged with bridge method [inline-methods] */
    public a mo4231iX() {
        if (this.f3239Bv != 0) {
            return new a();
        }
        return null;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
    /* renamed from: aC */
    public void mo4229aC(long j2) {
        this.f3241Bx = C1392ai.m5879b(j2, 0L, this.f3239Bv - 1);
        this.f3244Z = 2;
        this.f3242By = this.f3236Bs;
        this.f3243Bz = this.f3237Bt;
        this.f3233BA = 0L;
        this.f3234BB = this.f3239Bv;
    }

    /* renamed from: O */
    private long m4221O(InterfaceC1143i interfaceC1143i) throws IOException {
        if (this.f3242By == this.f3243Bz) {
            return -1L;
        }
        long mo3926ie = interfaceC1143i.mo3926ie();
        if (!this.f3235Br.m4250c(interfaceC1143i, this.f3243Bz)) {
            long j2 = this.f3242By;
            if (j2 != mo3926ie) {
                return j2;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f3235Br.m4251f(interfaceC1143i, false);
        interfaceC1143i.mo3953ic();
        long j3 = this.f3241Bx - this.f3235Br.f3262BN;
        int i2 = this.f3235Br.f3267BT + this.f3235Br.f3268BU;
        if (0 <= j3 && j3 < 72000) {
            return -1L;
        }
        if (j3 < 0) {
            this.f3243Bz = mo3926ie;
            this.f3234BB = this.f3235Br.f3262BN;
        } else {
            this.f3242By = interfaceC1143i.mo3926ie() + i2;
            this.f3233BA = this.f3235Br.f3262BN;
        }
        long j4 = this.f3243Bz;
        long j5 = this.f3242By;
        if (j4 - j5 < 100000) {
            this.f3243Bz = j5;
            return j5;
        }
        long mo3926ie2 = interfaceC1143i.mo3926ie() - (i2 * (j3 <= 0 ? 2L : 1L));
        long j6 = this.f3243Bz;
        long j7 = this.f3242By;
        return C1392ai.m5879b(mo3926ie2 + ((j3 * (j6 - j7)) / (this.f3234BB - this.f3233BA)), j7, j6 - 1);
    }

    /* renamed from: P */
    private void m4222P(InterfaceC1143i interfaceC1143i) throws IOException {
        while (true) {
            this.f3235Br.m4248T(interfaceC1143i);
            this.f3235Br.m4251f(interfaceC1143i, false);
            if (this.f3235Br.f3262BN <= this.f3241Bx) {
                interfaceC1143i.mo3949bH(this.f3235Br.f3267BT + this.f3235Br.f3268BU);
                this.f3242By = interfaceC1143i.mo3926ie();
                this.f3233BA = this.f3235Br.f3262BN;
            } else {
                interfaceC1143i.mo3953ic();
                return;
            }
        }
    }

    /* renamed from: Q */
    long m4228Q(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f3235Br.m4249Y();
        if (!this.f3235Br.m4248T(interfaceC1143i)) {
            throw new EOFException();
        }
        this.f3235Br.m4251f(interfaceC1143i, false);
        interfaceC1143i.mo3949bH(this.f3235Br.f3267BT + this.f3235Br.f3268BU);
        long j2 = this.f3235Br.f3262BN;
        while ((this.f3235Br.f3270bs & 4) != 4 && this.f3235Br.m4248T(interfaceC1143i) && interfaceC1143i.mo3926ie() < this.f3237Bt && this.f3235Br.m4251f(interfaceC1143i, true) && C1181k.m4469a(interfaceC1143i, this.f3235Br.f3267BT + this.f3235Br.f3268BU)) {
            j2 = this.f3235Br.f3262BN;
        }
        return j2;
    }

    /* renamed from: com.applovin.exoplayer2.e.h.a$a */
    private final class a implements InterfaceC1192v {
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: hU */
        public boolean mo3829hU() {
            return true;
        }

        private a() {
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: ai */
        public InterfaceC1192v.a mo3827ai(long j2) {
            return new InterfaceC1192v.a(new C1193w(j2, C1392ai.m5879b((C1134a.this.f3236Bs + ((C1134a.this.f3238Bu.m4260aF(j2) * (C1134a.this.f3237Bt - C1134a.this.f3236Bs)) / C1134a.this.f3239Bv)) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, C1134a.this.f3236Bs, C1134a.this.f3237Bt - 1)));
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
        /* renamed from: dd */
        public long mo3828dd() {
            return C1134a.this.f3238Bu.m4259aE(C1134a.this.f3239Bv);
        }
    }
}
