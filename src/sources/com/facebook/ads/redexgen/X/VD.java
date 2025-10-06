package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class VD implements InterfaceC0759Gc {
    public static byte[] A05;
    public static String[] A06 = {"2AQ", "PKEE8tvP1F9G5CS2asOfHv5i9NmL9OD8", "nghUlW0EKiCso94RSH6SGDaiGhOOZ9vR", "y3nJ4vSOM9HwnTFSw", "dDA", "lgpDjnw", "z3SCjqWwobuDiPiZI", "K1NyJtZzbkl5fIhEU"};
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;
    public final InterfaceC0779Gy<? super VD> A04;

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

    public VD() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public VD(InterfaceC0779Gy<? super VD> interfaceC0779Gy) {
        this.A04 = interfaceC0779Gy;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final Uri A85() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final long ADb(C0763Gg c0763Gg) throws C0765Gj {
        try {
            this.A01 = c0763Gg.A04;
            RandomAccessFile randomAccessFile = new RandomAccessFile(c0763Gg.A04.getPath(), A00(0, 1, 20));
            this.A02 = randomAccessFile;
            randomAccessFile.seek(c0763Gg.A03);
            long length = c0763Gg.A02 == -1 ? this.A02.length() - c0763Gg.A03 : c0763Gg.A02;
            this.A00 = length;
            if (length >= 0) {
                this.A03 = true;
                InterfaceC0779Gy<? super VD> interfaceC0779Gy = this.A04;
                if (interfaceC0779Gy != null) {
                    interfaceC0779Gy.ADF(this, c0763Gg);
                }
                return this.A00;
            }
            throw new EOFException();
        } catch (IOException e2) {
            throw new C0765Gj(e2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final void close() throws C0765Gj {
        this.A01 = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.A02;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e2) {
                throw new C0765Gj(e2);
            }
        } finally {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC0779Gy<? super VD> interfaceC0779Gy = this.A04;
                if (interfaceC0779Gy != null) {
                    interfaceC0779Gy.ADE(this);
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final int read(byte[] bArr, int i2, int i3) throws C0765Gj {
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
                InterfaceC0779Gy<? super VD> interfaceC0779Gy = this.A04;
                if (interfaceC0779Gy != null) {
                    interfaceC0779Gy.AAm(this, read);
                }
            }
            return read;
        } catch (IOException e2) {
            throw new C0765Gj(e2);
        }
    }
}
