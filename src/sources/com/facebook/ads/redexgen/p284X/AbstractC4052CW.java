package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.CW */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4052CW {
    public static String[] A0D = {"0vhu5jxS", "Yr1jkp10QbCUuCnawnVg6DyED3T", "sHPBJpa0rClOKB4ts4mek83zSMf", "023O0ZSY", "oXq1fAkWHKLdk2C1T6ZzlQ7WbkpG5dco", "r27coonoikndR5VwsgZJDPH1Xbh3nrzE", "wA4WoZs0OtPlvEvglX5psUeQApq37N8U", "1wN1LzZhcL4LE4gXrEEsM7fopE3lhqwu"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public InterfaceC4005Bc A06;
    public InterfaceC4015Bm A07;
    public InterfaceC4049CT A08;
    public C4051CV A09;
    public boolean A0A;
    public boolean A0B;
    public final C4047CR A0C = new C4047CR();

    public abstract long A07(C4361Hh c4361Hh);

    public abstract boolean A0A(C4361Hh c4361Hh, long j2, C4051CV c4051cv) throws IOException, InterruptedException;

    private int A00(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        boolean z = true;
        while (z) {
            boolean readingHeaders = this.A0C.A05(interfaceC4004Bb);
            if (!readingHeaders) {
                this.A01 = 3;
                return -1;
            }
            this.A03 = interfaceC4004Bb.A7a() - this.A04;
            z = A0A(this.A0C.A02(), this.A04, this.A09);
            if (z) {
                this.A04 = interfaceC4004Bb.A7a();
            }
        }
        this.A00 = this.A09.A00.A0C;
        boolean readingHeaders2 = this.A0A;
        if (!readingHeaders2) {
            this.A07.A5j(this.A09.A00);
            this.A0A = true;
        }
        if (this.A09.A01 != null) {
            this.A08 = this.A09.A01;
        } else if (interfaceC4004Bb.A7B() == -1) {
            this.A08 = new C5267WU();
        } else {
            C4048CS firstPayloadPageHeader = this.A0C.A01();
            this.A08 = new C5273Wa(this.A04, interfaceC4004Bb.A7B(), this, firstPayloadPageHeader.A01 + firstPayloadPageHeader.A00, firstPayloadPageHeader.A05);
        }
        this.A09 = null;
        this.A01 = 2;
        this.A0C.A04();
        return 0;
    }

    private int A01(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        long position = this.A08.AEA(interfaceC4004Bb);
        if (position >= 0) {
            c4010Bh.A00 = position;
            return 1;
        }
        if (position < -1) {
            A08(-(2 + position));
        }
        if (!this.A0B) {
            this.A06.AEx(this.A08.A4i());
            this.A0B = true;
        }
        if (this.A03 <= 0 && !this.A0C.A05(interfaceC4004Bb)) {
            this.A01 = 3;
            return -1;
        }
        this.A03 = 0L;
        C4361Hh A02 = this.A0C.A02();
        long A07 = A07(A02);
        if (A07 >= 0) {
            long j2 = this.A02;
            long granulesInPacket = j2 + A07;
            if (granulesInPacket >= this.A05) {
                long A03 = A03(j2);
                this.A07.AEr(A02, A02.A07());
                this.A07.AEs(A03, 1, A02.A07(), 0, null);
                this.A05 = -1L;
            }
        }
        this.A02 += A07;
        return 0;
    }

    public final int A02(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        switch (this.A01) {
            case 0:
                return A00(interfaceC4004Bb);
            case 1:
                interfaceC4004Bb.AFe((int) this.A04);
                this.A01 = 2;
                return 0;
            case 2:
                return A01(interfaceC4004Bb, c4010Bh);
            default:
                throw new IllegalStateException();
        }
    }

    public final long A03(long j2) {
        return (1000000 * j2) / this.A00;
    }

    public final long A04(long j2) {
        return (this.A00 * j2) / 1000000;
    }

    public final void A05(long j2, long j3) {
        this.A0C.A03();
        if (j2 == 0) {
            boolean z = !this.A0B;
            String[] strArr = A0D;
            if (strArr[6].charAt(24) == strArr[7].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[4] = "k4zvnx9t3uHSh6LLctIVLoh0Ftprjk2l";
            strArr2[5] = "HhnKvAaHZTpmoBA85UMRj52n1m1tHG3b";
            A09(z);
            return;
        }
        if (this.A01 == 0) {
            return;
        }
        this.A05 = this.A08.AFm(j3);
        this.A01 = 2;
    }

    public final void A06(InterfaceC4005Bc interfaceC4005Bc, InterfaceC4015Bm interfaceC4015Bm) {
        this.A06 = interfaceC4005Bc;
        this.A07 = interfaceC4015Bm;
        A09(true);
    }

    public void A08(long j2) {
        this.A02 = j2;
    }

    public void A09(boolean z) {
        if (z) {
            this.A09 = new C4051CV();
            this.A04 = 0L;
            this.A01 = 0;
        } else {
            this.A01 = 1;
        }
        this.A05 = -1L;
        this.A02 = 0L;
    }
}
