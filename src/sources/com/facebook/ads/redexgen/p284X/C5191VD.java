package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.VD */
/* loaded from: assets/audience_network.dex */
public final class C5191VD implements InterfaceC4294Gc {
    public static byte[] A05;
    public static String[] A06 = {"2AQ", "PKEE8tvP1F9G5CS2asOfHv5i9NmL9OD8", "nghUlW0EKiCso94RSH6SGDaiGhOOZ9vR", "y3nJ4vSOM9HwnTFSw", "dDA", "lgpDjnw", "z3SCjqWwobuDiPiZI", "K1NyJtZzbkl5fIhEU"};
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;
    public final InterfaceC4316Gy<? super C5191VD> A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 99);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-23};
        if (A06[3].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[2] = "0CNdTW9yzTlkWk7IYlaLkwwChYLMq6mo";
        strArr[1] = "0Hm8psTbLgTGmvvfzx0WFuRjr22Bb9pe";
        A05 = bArr;
    }

    static {
        A01();
    }

    public C5191VD() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C5191VD(InterfaceC4316Gy<? super C5191VD> interfaceC4316Gy) {
        this.A04 = interfaceC4316Gy;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final Uri A85() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final long ADb(C4298Gg c4298Gg) throws C4301Gj {
        try {
            this.A01 = c4298Gg.A04;
            RandomAccessFile randomAccessFile = new RandomAccessFile(c4298Gg.A04.getPath(), A00(0, 1, 20));
            this.A02 = randomAccessFile;
            randomAccessFile.seek(c4298Gg.A03);
            long length = c4298Gg.A02 == -1 ? this.A02.length() - c4298Gg.A03 : c4298Gg.A02;
            this.A00 = length;
            if (length >= 0) {
                this.A03 = true;
                InterfaceC4316Gy<? super C5191VD> interfaceC4316Gy = this.A04;
                if (interfaceC4316Gy != null) {
                    interfaceC4316Gy.ADF(this, c4298Gg);
                }
                return this.A00;
            }
            throw new EOFException();
        } catch (IOException e2) {
            throw new C4301Gj(e2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final void close() throws C4301Gj {
        this.A01 = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.A02;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e2) {
                throw new C4301Gj(e2);
            }
        } finally {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC4316Gy<? super C5191VD> interfaceC4316Gy = this.A04;
                if (interfaceC4316Gy != null) {
                    interfaceC4316Gy.ADE(this);
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final int read(byte[] bArr, int i2, int i3) throws C4301Gj {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.A00;
        if (j2 == 0) {
            return -1;
        }
        try {
            int read = this.A02.read(bArr, i2, (int) Math.min(j2, i3));
            if (read > 0) {
                this.A00 -= read;
                InterfaceC4316Gy<? super C5191VD> interfaceC4316Gy = this.A04;
                if (interfaceC4316Gy != null) {
                    interfaceC4316Gy.AAm(this, read);
                }
            }
            return read;
        } catch (IOException e2) {
            throw new C4301Gj(e2);
        }
    }
}
