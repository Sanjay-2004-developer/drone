package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public final class V3 implements InterfaceC0759Gc {
    public static String[] A04 = {"X6WlBdbGeBIUy9RcgyD1kPyvMH5gl65h", "mWixtdhRvEEOtO49Z6LrUITCnd", "19dVuEeyHaOsnSLi", "Fh0FDziHvuuc46M8RjDn", "TMNOdV", "BntQd7XboiQ5Pp5LCDj1cbVKSXS32D1x", "NrlP0Z8V9f9J6rKzzcCufZh8yiDjfbRh", "BOidXQkRBMfwkg7VYmAkrOpgeHcKVKv0"};
    public long A00;
    public boolean A01;
    public final InterfaceC0757Ga A02;
    public final InterfaceC0759Gc A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final long ADb(C0763Gg c0763Gg) throws IOException {
        long ADb = this.A03.ADb(c0763Gg);
        this.A00 = ADb;
        if (ADb == 0) {
            return 0L;
        }
        if (c0763Gg.A02 == -1 && this.A00 != -1) {
            c0763Gg = new C0763Gg(c0763Gg.A04, c0763Gg.A01, c0763Gg.A03, this.A00, c0763Gg.A05, c0763Gg.A00);
        }
        this.A01 = true;
        this.A02.ADd(c0763Gg);
        return this.A00;
    }

    public V3(InterfaceC0759Gc interfaceC0759Gc, InterfaceC0757Ga interfaceC0757Ga) {
        this.A03 = (InterfaceC0759Gc) HI.A01(interfaceC0759Gc);
        this.A02 = (InterfaceC0757Ga) HI.A01(interfaceC0757Ga);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final Uri A85() {
        return this.A03.A85();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final void close() throws IOException {
        try {
            this.A03.close();
            if (this.A01) {
                this.A01 = false;
                this.A02.close();
            }
        } catch (Throwable th) {
            boolean z = this.A01;
            if (A04[5].charAt(29) != 'a') {
                A04[1] = "CXpRjqYaQVmivrsYVOmY1oz";
                if (z) {
                    this.A01 = false;
                    InterfaceC0757Ga interfaceC0757Ga = this.A02;
                    if (A04[1].length() != 2) {
                        A04[5] = "FmRI3fMemMJaQGBcEYhbAky7hUfnuUR1";
                        interfaceC0757Ga.close();
                    }
                }
                throw th;
            }
            throw new RuntimeException();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        if (this.A00 == 0) {
            return -1;
        }
        int read = this.A03.read(bArr, i2, i3);
        if (read > 0) {
            this.A02.write(bArr, i2, read);
            long j2 = this.A00;
            if (j2 != -1) {
                this.A00 = j2 - read;
            }
        }
        return read;
    }
}
