package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.VM */
/* loaded from: assets/audience_network.dex */
public final class C5200VM implements InterfaceC4294Gc {
    public static byte[] A06;
    public static String[] A07 = {"LZDHzUEPY8huLib8qPH1v7czaaxlCYVW", "Hfajs1uaSYD8XiY9EEWii1aSJKbCXH1k", "56ilEDtV1sbTjQDLh", "Yd2dmsZ5", "tr3yrs0rtPd5aa0L", "Zl3VJckSqinxve9JbD33GDfHo4YeuNba", "", ""};
    public long A00;
    public Uri A01;
    public InputStream A02;
    public boolean A03;
    public final AssetManager A04;
    public final InterfaceC4316Gy<? super C5200VM> A05;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            String[] strArr = A07;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A07[3] = "kcdTjQCUlglhSnU2yukjc";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 41);
            i5++;
        }
    }

    public static void A01() {
        A06 = new byte[]{100, 107, -99, -86, -96, -82, -85, -91, -96, -101, -99, -81, -81, -95, -80, 107};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final long ADb(C4298Gg c4298Gg) throws C4287GV {
        try {
            Uri uri = c4298Gg.A04;
            this.A01 = uri;
            String path = uri.getPath();
            if (path.startsWith(A00(1, 15, 19))) {
                path = path.substring(15);
            } else if (path.startsWith(A00(0, 1, 12))) {
                path = path.substring(1);
            }
            InputStream open = this.A04.open(path, 1);
            this.A02 = open;
            if (open.skip(c4298Gg.A03) < c4298Gg.A03) {
                throw new EOFException();
            }
            if (c4298Gg.A02 != -1) {
                this.A00 = c4298Gg.A02;
            } else {
                long available = this.A02.available();
                this.A00 = available;
                if (available == 2147483647L) {
                    this.A00 = -1L;
                }
            }
            this.A03 = true;
            InterfaceC4316Gy<? super C5200VM> interfaceC4316Gy = this.A05;
            if (interfaceC4316Gy != null) {
                interfaceC4316Gy.ADF(this, c4298Gg);
            }
            return this.A00;
        } catch (IOException e2) {
            throw new C4287GV(e2);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.AssetDataSource> */
    public C5200VM(Context context, InterfaceC4316Gy<? super C5200VM> interfaceC4316Gy) {
        this.A04 = context.getAssets();
        this.A05 = interfaceC4316Gy;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final Uri A85() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final void close() throws C4287GV {
        this.A01 = null;
        try {
            try {
                InputStream inputStream = this.A02;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e2) {
                throw new C4287GV(e2);
            }
        } finally {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC4316Gy<? super C5200VM> interfaceC4316Gy = this.A05;
                if (interfaceC4316Gy != null) {
                    interfaceC4316Gy.ADE(this);
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final int read(byte[] bArr, int i2, int i3) throws C4287GV {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.A00;
        if (j2 == 0) {
            return -1;
        }
        if (j2 != -1) {
            try {
                i3 = (int) Math.min(j2, i3);
            } catch (IOException e2) {
                throw new C4287GV(e2);
            }
        }
        int read = this.A02.read(bArr, i2, i3);
        if (read == -1) {
            if (this.A00 == -1) {
                return -1;
            }
            throw new C4287GV(new EOFException());
        }
        long j3 = this.A00;
        if (j3 != -1) {
            long j4 = read;
            if (A07[3].length() == 13) {
                throw new RuntimeException();
            }
            A07[4] = "Doxe12teItAf98KBLMhQOs4gzgBHzz";
            this.A00 = j3 - j4;
        }
        InterfaceC4316Gy<? super C5200VM> interfaceC4316Gy = this.A05;
        if (interfaceC4316Gy != null) {
            interfaceC4316Gy.AAm(this, read);
        }
        return read;
    }
}
