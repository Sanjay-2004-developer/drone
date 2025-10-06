package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.facebook.ads.redexgen.X.V1 */
/* loaded from: assets/audience_network.dex */
public final class C5179V1 implements InterfaceC4292Ga {
    public long A00;
    public long A01;
    public C4298Gg A02;
    public C4368Ho A03;
    public File A04;
    public FileOutputStream A05;
    public OutputStream A06;
    public final int A07;
    public final long A08;
    public final InterfaceC4320H2 A09;
    public final boolean A0A;

    public C5179V1(InterfaceC4320H2 interfaceC4320H2, long j2) {
        this(interfaceC4320H2, j2, CacheDataSink.DEFAULT_BUFFER_SIZE, true);
    }

    public C5179V1(InterfaceC4320H2 interfaceC4320H2, long j2, int i2, boolean z) {
        this.A09 = (InterfaceC4320H2) C4336HI.A01(interfaceC4320H2);
        this.A08 = j2;
        this.A07 = i2;
        this.A0A = z;
    }

    private void A00() throws IOException {
        OutputStream outputStream = this.A06;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            if (this.A0A) {
                this.A05.getFD().sync();
            }
            C4377Hx.A0X(this.A06);
            this.A06 = null;
            File fileToCommit = this.A04;
            this.A04 = null;
            if (1 != 0) {
                this.A09.A4K(fileToCommit);
            } else {
                fileToCommit.delete();
            }
        } catch (Throwable th) {
            C4377Hx.A0X(this.A06);
            this.A06 = null;
            File file = this.A04;
            this.A04 = null;
            if (0 != 0) {
                this.A09.A4K(file);
            } else {
                file.delete();
            }
            throw th;
        }
    }

    private void A01() throws IOException {
        long maxLength;
        if (this.A02.A02 == -1) {
            maxLength = this.A08;
        } else {
            maxLength = Math.min(this.A02.A02 - this.A00, this.A08);
        }
        this.A04 = this.A09.AFi(this.A02.A05, this.A00 + this.A02.A01, maxLength);
        FileOutputStream fileOutputStream = new FileOutputStream(this.A04);
        this.A05 = fileOutputStream;
        if (this.A07 > 0) {
            C4368Ho c4368Ho = this.A03;
            if (c4368Ho == null) {
                this.A03 = new C4368Ho(this.A05, this.A07);
            } else {
                c4368Ho.A00(fileOutputStream);
            }
            this.A06 = this.A03;
        } else {
            this.A06 = fileOutputStream;
        }
        this.A01 = 0L;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4292Ga
    public final void ADd(C4298Gg c4298Gg) throws C5180V2 {
        if (c4298Gg.A02 == -1 && !c4298Gg.A02(2)) {
            this.A02 = null;
            return;
        }
        this.A02 = c4298Gg;
        this.A00 = 0L;
        try {
            A01();
        } catch (IOException e2) {
            throw new C5180V2(e2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4292Ga
    public final void close() throws C5180V2 {
        if (this.A02 == null) {
            return;
        }
        try {
            A00();
        } catch (IOException e2) {
            throw new C5180V2(e2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4292Ga
    public final void write(byte[] bArr, int i2, int i3) throws C5180V2 {
        if (this.A02 == null) {
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            try {
                if (this.A01 == this.A08) {
                    A00();
                    A01();
                }
                int bytesWritten = i3 - i4;
                int min = (int) Math.min(bytesWritten, this.A08 - this.A01);
                int bytesWritten2 = i2 + i4;
                this.A06.write(bArr, bytesWritten2, min);
                i4 += min;
                this.A01 += min;
                this.A00 += min;
            } catch (IOException e2) {
                throw new C5180V2(e2);
            }
        }
    }
}
