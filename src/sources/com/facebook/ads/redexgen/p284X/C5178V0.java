package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.V0 */
/* loaded from: assets/audience_network.dex */
public final class C5178V0 implements InterfaceC4294Gc {
    public static byte[] A0L;
    public static String[] A0M = {"BZiYu5nwNf87X3b9kN", "UgTeeMN2jxyMd9Kylf", "PJ", "CPqLt3pCFfCSwfi", "XN4Dvc1", "tWEaaCCiJhgiXtacO5se5vgeqa", "S002dfR", "J7ycXdK5d"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public InterfaceC4294Gc A07;
    public C4324H6 A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final InterfaceC4294Gc A0D;
    public final InterfaceC4294Gc A0E;
    public final InterfaceC4294Gc A0F;
    public final InterfaceC4320H2 A0G;
    public final InterfaceC4322H4 A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0L, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 35);
        }
        return new String(copyOfRange);
    }

    public static void A06() {
        A0L = new byte[]{-92, -93, 120, -106, -104, -99, -102, -103, 119, -82, -87, -102, -88, -121, -102, -106, -103};
    }

    static {
        A06();
    }

    public C5178V0(InterfaceC4320H2 interfaceC4320H2, InterfaceC4294Gc interfaceC4294Gc, InterfaceC4294Gc interfaceC4294Gc2, InterfaceC4292Ga interfaceC4292Ga, int i2, InterfaceC4322H4 interfaceC4322H4) {
        this.A0G = interfaceC4320H2;
        this.A0D = interfaceC4294Gc2;
        this.A0I = (i2 & 1) != 0;
        this.A0K = (i2 & 2) != 0;
        this.A0J = (i2 & 4) != 0;
        this.A0F = interfaceC4294Gc;
        if (interfaceC4292Ga != null) {
            this.A0E = new C5181V3(interfaceC4294Gc, interfaceC4292Ga);
        } else {
            this.A0E = null;
        }
        this.A0H = interfaceC4322H4;
    }

    private int A00(C4298Gg c4298Gg) {
        if (this.A0K) {
            boolean z = this.A0C;
            String[] strArr = A0M;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[3] = "r97zDVaaptRGknr";
            strArr2[6] = "AimjfMN";
            if (z) {
                if (A0M[7].length() != 14) {
                    A0M[7] = "lgdHkpCnxjAeRqVRog4eGXXV3TVVS";
                    return 0;
                }
                A0M[4] = "GvTYan8nqvP";
                return 0;
            }
        }
        if (this.A0J && c4298Gg.A02 == -1) {
            return 1;
        }
        return -1;
    }

    public static Uri A01(InterfaceC4320H2 interfaceC4320H2, String str, Uri uri) {
        InterfaceC4330HC contentMetadata = interfaceC4320H2.A6R(str);
        Uri A01 = C4331HD.A01(contentMetadata);
        return A01 == null ? uri : A01;
    }

    private void A03() throws IOException {
        InterfaceC4294Gc interfaceC4294Gc = this.A07;
        if (interfaceC4294Gc == null) {
            return;
        }
        try {
            interfaceC4294Gc.close();
            this.A07 = null;
            this.A0A = false;
            C4324H6 c4324h6 = this.A08;
            if (A0M[5].length() != 26) {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[3] = "f78PdfdQFRIsoy9";
            strArr[6] = "Xl8bArW";
            if (c4324h6 != null) {
                this.A0G.AES(c4324h6);
                this.A08 = null;
            }
        } catch (Throwable th) {
            this.A07 = null;
            this.A0A = false;
            C4324H6 c4324h62 = this.A08;
            if (c4324h62 != null) {
                this.A0G.AES(c4324h62);
                this.A08 = null;
            }
            throw th;
        }
    }

    private void A04() {
        if (this.A0H != null && this.A04 > 0) {
            this.A0G.A6A();
            throw new NullPointerException(A02(0, 17, 18));
        }
    }

    private void A05() throws IOException {
        this.A01 = 0L;
        if (A0C()) {
            this.A0G.AFD(this.A09, this.A03);
        }
    }

    private void A07(IOException iOException) {
        if (A0A() || (iOException instanceof C4318H0)) {
            this.A0C = true;
        }
    }

    private void A08(boolean z) throws IOException {
        C4324H6 AFk;
        long j2;
        C4298Gg c4298Gg;
        InterfaceC4294Gc nextDataSource;
        long j3;
        if (this.A0B) {
            AFk = null;
        } else if (this.A0I) {
            try {
                AFk = this.A0G.AFk(this.A09, this.A03);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            AFk = this.A0G.AFl(this.A09, this.A03);
        }
        if (AFk == null) {
            nextDataSource = this.A0F;
            c4298Gg = new C4298Gg(this.A06, this.A03, this.A01, this.A09, this.A00);
        } else if (AFk.A05) {
            Uri fromFile = Uri.fromFile(AFk.A03);
            long filePosition = this.A03 - AFk.A02;
            long length = AFk.A01 - filePosition;
            long j4 = this.A01;
            if (j4 != -1) {
                length = Math.min(length, j4);
            }
            c4298Gg = new C4298Gg(fromFile, this.A03, filePosition, length, this.A09, this.A00);
            nextDataSource = this.A0D;
        } else {
            if (AFk.A02()) {
                j2 = this.A01;
            } else {
                j2 = AFk.A01;
                long length2 = this.A01;
                if (length2 != -1) {
                    j2 = Math.min(j2, length2);
                }
            }
            c4298Gg = new C4298Gg(this.A06, this.A03, j2, this.A09, this.A00);
            if (this.A0E != null) {
                nextDataSource = this.A0E;
            } else {
                nextDataSource = this.A0F;
                this.A0G.AES(AFk);
                AFk = null;
            }
        }
        if (!this.A0B && nextDataSource == this.A0F) {
            j3 = this.A03 + 102400;
        } else {
            j3 = Long.MAX_VALUE;
        }
        this.A02 = j3;
        if (z) {
            C4336HI.A04(A09());
            if (nextDataSource == this.A0F) {
                return;
            }
            try {
                A03();
            } catch (Throwable th) {
                if (AFk.A01()) {
                    this.A0G.AES(AFk);
                }
                throw th;
            }
        }
        if (AFk != null && AFk.A01()) {
            this.A08 = AFk;
        }
        this.A07 = nextDataSource;
        this.A0A = c4298Gg.A02 == -1;
        long ADb = nextDataSource.ADb(c4298Gg);
        C4332HE c4332he = new C4332HE();
        if (this.A0A) {
            if (A0M[2].length() != 2) {
                throw new RuntimeException();
            }
            A0M[7] = "GQ8HbidAJ3";
            if (ADb != -1) {
                this.A01 = ADb;
                C4331HD.A05(c4332he, this.A03 + ADb);
            }
        }
        if (A0B()) {
            Uri A85 = this.A07.A85();
            this.A05 = A85;
            if (true ^ this.A06.equals(A85)) {
                Uri uri = this.A05;
                if (A0M[5].length() != 26) {
                    C4331HD.A06(c4332he, uri);
                } else {
                    A0M[4] = "mDcPGOd9V6d2O";
                    C4331HD.A06(c4332he, uri);
                }
            } else {
                C4331HD.A04(c4332he);
            }
        }
        if (A0C()) {
            this.A0G.A3W(this.A09, c4332he);
        }
    }

    private boolean A09() {
        return this.A07 == this.A0F;
    }

    private boolean A0A() {
        return this.A07 == this.A0D;
    }

    private boolean A0B() {
        return !A0A();
    }

    private boolean A0C() {
        return this.A07 == this.A0E;
    }

    public static boolean A0D(IOException iOException) {
        for (IOException iOException2 = iOException; iOException2 != null; iOException2 = iOException2.getCause()) {
            if ((iOException2 instanceof C4295Gd) && ((C4295Gd) iOException2).A00 == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final Uri A85() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final long ADb(C4298Gg c4298Gg) throws IOException {
        try {
            this.A09 = C4326H8.A02(c4298Gg);
            Uri uri = c4298Gg.A04;
            this.A06 = uri;
            this.A05 = A01(this.A0G, this.A09, uri);
            this.A00 = c4298Gg.A00;
            this.A03 = c4298Gg.A03;
            this.A0B = A00(c4298Gg) != -1;
            if (c4298Gg.A02 != -1 || this.A0B) {
                this.A01 = c4298Gg.A02;
            } else {
                long A6Q = this.A0G.A6Q(this.A09);
                this.A01 = A6Q;
                if (A6Q != -1) {
                    long j2 = A6Q - c4298Gg.A03;
                    this.A01 = j2;
                    if (j2 <= 0) {
                        throw new C4295Gd(0);
                    }
                }
            }
            A08(false);
            return this.A01;
        } catch (IOException e2) {
            A07(e2);
            throw e2;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final void close() throws IOException {
        this.A06 = null;
        this.A05 = null;
        A04();
        try {
            A03();
        } catch (IOException e2) {
            A07(e2);
            throw e2;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 == 0) {
            return 0;
        }
        if (this.A01 == 0) {
            return -1;
        }
        try {
            if (this.A03 >= this.A02) {
                A08(true);
            }
            int read = this.A07.read(bArr, i2, i3);
            if (read != -1) {
                if (A0A()) {
                    this.A04 += read;
                }
                this.A03 += read;
                long j2 = this.A01;
                if (j2 != -1) {
                    this.A01 = j2 - read;
                }
            } else if (this.A0A) {
                A05();
            } else {
                long j3 = this.A01;
                if (j3 <= 0) {
                    if (j3 == -1) {
                    }
                }
                A03();
                A08(false);
                return read(bArr, i2, i3);
            }
            return read;
        } catch (IOException e2) {
            if (this.A0A && A0D(e2)) {
                A05();
                return -1;
            }
            A07(e2);
            throw e2;
        }
    }
}
