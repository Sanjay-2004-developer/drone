package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import androidx.work.WorkRequest;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class BT implements InterfaceC1145Vg, InterfaceC0648Bc, InterfaceC0769Go<C1149Vk>, InterfaceC0772Gr, InterfaceC0723Es {
    public static byte[] A0c;
    public static String[] A0d = {"uM3", "HhtEoeszujhq2hqW803X6wAUFNr2yIvk", "llgRlYE2HHrDKVr9Tlv1gg4sawaKL", "gd26Zevc0BeMQVnsPvgEWj4kMHitbDqE", "B56DgxYfwXnRdFUWoxgY8ZwWxUmrPQlR", "o6X9hbG4Io42IRbcZylLcsRNIhbJFPRA", "SBfu1SOz9uKNnyoy8", "5PtJb97AhuhjIJJCziWFyl83Esr9CMYA"};
    public int A00;
    public int A01;
    public int A02;
    public long A04;
    public InterfaceC0653Bj A07;
    public InterfaceC1146Vh A08;
    public TrackGroupArray A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean[] A0L;
    public boolean[] A0M;
    public boolean[] A0N;
    public final int A0O;
    public final long A0P;
    public final Uri A0Q;
    public final ES A0S;
    public final ET A0T;
    public final C0714Ej A0U;
    public final GU A0V;
    public final InterfaceC0759Gc A0W;
    public final String A0b;
    public final V6 A0X = new V6(A07(0, 27, 27));
    public final HO A0Y = new HO();
    public final Runnable A0Z = new EQ(this);
    public final Runnable A0a = new ER(this);
    public final Handler A0R = new Handler();
    public int[] A0J = new int[0];
    public C1144Vf[] A0K = new C1144Vf[0];
    public long A06 = C.TIME_UNSET;
    public long A05 = -1;
    public long A03 = C.TIME_UNSET;

    public static String A07(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0c, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 25);
        }
        return new String(copyOfRange);
    }

    public static void A0B() {
        A0c = new byte[]{78, 109, 99, 102, 103, 112, 56, 71, 122, 118, 112, 99, 97, 118, 109, 112, 79, 103, 102, 107, 99, 82, 103, 112, 107, 109, 102};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final long AF1(GO[] goArr, boolean[] zArr, InterfaceC0724Et[] interfaceC0724EtArr, boolean[] zArr2, long j2) {
        int i2;
        HI.A04(this.A0F);
        int i3 = this.A01;
        int i4 = 0;
        while (true) {
            int i5 = 0;
            if (i4 >= goArr.length) {
                boolean z = !this.A0I ? j2 == 0 : i3 != 0;
                for (int i6 = 0; i6 < goArr.length; i6++) {
                    if (interfaceC0724EtArr[i6] == null && goArr[i6] != null) {
                        GO go = goArr[i6];
                        HI.A04(go.length() == 1);
                        HI.A04(go.A75(0) == 0);
                        int A00 = this.A09.A00(go.A81());
                        HI.A04(!this.A0L[A00]);
                        this.A01++;
                        this.A0L[A00] = true;
                        interfaceC0724EtArr[i6] = new C1148Vj(this, A00);
                        zArr2[i6] = true;
                        if (!z) {
                            C1144Vf c1144Vf = this.A0K[A00];
                            c1144Vf.A0J();
                            z = c1144Vf.A0D(j2, true, true) == -1 && c1144Vf.A0B() != 0;
                        }
                    }
                }
                if (this.A01 == 0) {
                    this.A0E = false;
                    this.A0D = false;
                    if (this.A0X.A08()) {
                        C1144Vf[] c1144VfArr = this.A0K;
                        int length = c1144VfArr.length;
                        while (i5 < length) {
                            c1144VfArr[i5].A0H();
                            i5++;
                        }
                        this.A0X.A05();
                    } else {
                        C1144Vf[] c1144VfArr2 = this.A0K;
                        int length2 = c1144VfArr2.length;
                        while (i5 < length2) {
                            c1144VfArr2[i5].A0I();
                            i5++;
                        }
                    }
                } else if (z) {
                    j2 = AF0(j2);
                    for (int i7 = 0; i7 < interfaceC0724EtArr.length; i7++) {
                        if (interfaceC0724EtArr[i7] != null) {
                            zArr2[i7] = true;
                        }
                    }
                }
                this.A0I = true;
                return j2;
            }
            InterfaceC0724Et interfaceC0724Et = interfaceC0724EtArr[i4];
            String[] strArr = A0d;
            if (strArr[4].charAt(19) == strArr[5].charAt(19)) {
                throw new RuntimeException();
            }
            A0d[2] = "mg4ta7ka0nUwB4FGZ9fOP";
            if (interfaceC0724Et != null && (goArr[i4] == null || !zArr[i4])) {
                i2 = ((C1148Vj) interfaceC0724EtArr[i4]).A00;
                HI.A04(this.A0L[i2]);
                this.A01--;
                this.A0L[i2] = false;
                interfaceC0724EtArr[i4] = null;
            }
            i4++;
        }
    }

    static {
        A0B();
    }

    public BT(Uri uri, InterfaceC0759Gc interfaceC0759Gc, InterfaceC0646Ba[] interfaceC0646BaArr, int i2, C0714Ej c0714Ej, ET et, GU gu, String str, int i3) {
        this.A0Q = uri;
        this.A0W = interfaceC0759Gc;
        this.A0O = i2;
        this.A0U = c0714Ej;
        this.A0T = et;
        this.A0V = gu;
        this.A0b = str;
        this.A0P = i3;
        this.A0S = new ES(interfaceC0646BaArr, this);
        this.A00 = i2 == -1 ? 3 : i2;
        c0714Ej.A03();
    }

    private int A00() {
        int i2 = 0;
        for (C1144Vf c1144Vf : this.A0K) {
            int extractedSamplesCount = c1144Vf.A0C();
            i2 += extractedSamplesCount;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0769Go
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final int ABs(C1149Vk c1149Vk, long j2, long j3, IOException iOException) {
        boolean isErrorFatal = A0N(iOException);
        this.A0U.A0H(c1149Vk.A03, 1, -1, null, 0, null, c1149Vk.A02, this.A03, j2, j3, c1149Vk.A00, iOException, isErrorFatal);
        A0E(c1149Vk);
        if (isErrorFatal) {
            return 3;
        }
        int A00 = A00();
        boolean madeProgress = A00 > this.A02;
        if (A0L(c1149Vk, A00)) {
            return madeProgress ? 1 : 0;
        }
        return 2;
    }

    private long A02() {
        long j2 = Long.MIN_VALUE;
        for (C1144Vf c1144Vf : this.A0K) {
            long largestQueuedTimestampUs = c1144Vf.A0F();
            j2 = Math.max(j2, largestQueuedTimestampUs);
        }
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A0G || this.A0F || this.A07 == null || !this.A0H) {
            return;
        }
        for (C1144Vf c1144Vf : this.A0K) {
            if (c1144Vf.A0G() == null) {
                return;
            }
        }
        this.A0Y.A01();
        int length = this.A0K.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        this.A0N = new boolean[length];
        this.A0L = new boolean[length];
        this.A0M = new boolean[length];
        this.A03 = this.A07.A6k();
        int i2 = 0;
        while (true) {
            boolean isAudioVideo = true;
            if (i2 >= length) {
                break;
            }
            Format A0G = this.A0K[i2].A0G();
            trackGroupArr[i2] = new TrackGroup(A0G);
            String str = A0G.A0O;
            if (!C0781Ha.A0B(str) && !C0781Ha.A09(str)) {
                isAudioVideo = false;
            }
            this.A0N[i2] = isAudioVideo;
            this.A0A |= isAudioVideo;
            i2++;
        }
        this.A09 = new TrackGroupArray(trackGroupArr);
        if (this.A0O == -1 && this.A05 == -1 && this.A07.A6k() == C.TIME_UNSET) {
            String[] strArr = A0d;
            String str2 = strArr[4];
            String str3 = strArr[5];
            int charAt = str2.charAt(19);
            int trackCount = str3.charAt(19);
            if (charAt == trackCount) {
                throw new RuntimeException();
            }
            A0d[2] = "7a3gC0RfnKvRSexgB6r2d4KLSEZ";
            this.A00 = 6;
        }
        this.A0F = true;
        this.A0T.ACy(this.A03, this.A07.A95());
        this.A08.ACW(this);
    }

    private void A0A() {
        C1149Vk c1149Vk = new C1149Vk(this, this.A0Q, this.A0W, this.A0S, this.A0Y);
        if (this.A0F) {
            HI.A04(A0I());
            long j2 = this.A03;
            if (j2 != C.TIME_UNSET && this.A06 >= j2) {
                this.A0B = true;
                this.A06 = C.TIME_UNSET;
                return;
            } else {
                c1149Vk.A04(this.A07.A7l(this.A06).A00.A00, this.A06);
                this.A06 = C.TIME_UNSET;
            }
        }
        this.A02 = A00();
        this.A0U.A0E(c1149Vk.A03, 1, -1, null, 0, null, c1149Vk.A02, this.A03, this.A0X.A04(c1149Vk, this, this.A00));
    }

    private void A0C(int i2) {
        if (!this.A0M[i2]) {
            Format A01 = this.A09.A01(i2).A01(0);
            this.A0U.A06(C0781Ha.A01(A01.A0O), A01, 0, null, this.A04);
            boolean[] zArr = this.A0M;
            if (A0d[2].length() == 31) {
                throw new RuntimeException();
            }
            A0d[2] = "eh27oOHcwVOmHzYfi8kDTS";
            zArr[i2] = true;
        }
    }

    private void A0D(int i2) {
        if (this.A0E && this.A0N[i2] && !this.A0K[i2].A0M()) {
            String[] strArr = A0d;
            if (strArr[7].charAt(26) != strArr[1].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[6] = "sgNFiq5UDquEcD4Be";
            strArr2[0] = "0a9";
            this.A06 = 0L;
            this.A0E = false;
            this.A0D = true;
            this.A04 = 0L;
            this.A02 = 0;
            for (C1144Vf c1144Vf : this.A0K) {
                c1144Vf.A0I();
            }
            this.A08.AAx(this);
        }
    }

    private void A0E(C1149Vk c1149Vk) {
        if (this.A05 != -1) {
            return;
        }
        this.A05 = c1149Vk.A01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0769Go
    /* renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final void ABr(C1149Vk c1149Vk, long j2, long j3) {
        long j4;
        if (this.A03 == C.TIME_UNSET) {
            long A02 = A02();
            if (A02 == Long.MIN_VALUE) {
                j4 = 0;
            } else {
                j4 = WorkRequest.MIN_BACKOFF_MILLIS + A02;
            }
            this.A03 = j4;
            this.A0T.ACy(j4, this.A07.A95());
        }
        this.A0U.A0G(c1149Vk.A03, 1, -1, null, 0, null, c1149Vk.A02, this.A03, j2, j3, c1149Vk.A00);
        A0E(c1149Vk);
        this.A0B = true;
        this.A08.AAx(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0769Go
    /* renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final void ABp(C1149Vk c1149Vk, long j2, long j3, boolean z) {
        this.A0U.A0F(c1149Vk.A03, 1, -1, null, 0, null, c1149Vk.A02, this.A03, j2, j3, c1149Vk.A00);
        if (!z) {
            A0E(c1149Vk);
            for (C1144Vf c1144Vf : this.A0K) {
                c1144Vf.A0I();
            }
            if (this.A01 > 0) {
                this.A08.AAx(this);
            }
        }
    }

    private boolean A0I() {
        return this.A06 != C.TIME_UNSET;
    }

    private boolean A0J() {
        return this.A0D || A0I();
    }

    private boolean A0K(long j2) {
        int length = this.A0K.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                return true;
            }
            C1144Vf c1144Vf = this.A0K[i2];
            c1144Vf.A0J();
            int i3 = c1144Vf.A0D(j2, true, false);
            boolean seekInsideQueue = i3 != -1;
            if (!seekInsideQueue) {
                if (this.A0N[i2]) {
                    break;
                }
                boolean z = this.A0A;
                String[] strArr = A0d;
                String str = strArr[4];
                String str2 = strArr[5];
                int i4 = str.charAt(19);
                int trackCount = str2.charAt(19);
                if (i4 == trackCount) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0d;
                strArr2[7] = "iCn5X7g6PoYVWCe4GwpQYWYt9drfTGBT";
                strArr2[1] = "IDd3eJ2NBG0wgz78gdspZyWtrcrofueQ";
                if (!z) {
                    break;
                }
            }
            i2++;
        }
        return false;
    }

    private boolean A0L(C1149Vk c1149Vk, int i2) {
        InterfaceC0653Bj interfaceC0653Bj;
        if (this.A05 != -1 || ((interfaceC0653Bj = this.A07) != null && interfaceC0653Bj.A6k() != C.TIME_UNSET)) {
            this.A02 = i2;
            if (A0d[2].length() == 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0d;
            strArr[6] = "F1SGTXFlfQdsRtCv2";
            strArr[0] = "c29";
            return true;
        }
        if (this.A0F && !A0J()) {
            this.A0E = true;
            return false;
        }
        this.A0D = this.A0F;
        this.A04 = 0L;
        this.A02 = 0;
        for (C1144Vf c1144Vf : this.A0K) {
            c1144Vf.A0I();
        }
        c1149Vk.A04(0L, 0L);
        return true;
    }

    public static boolean A0N(IOException iOException) {
        return iOException instanceof C1142Vd;
    }

    public final int A0O(int i2, long j2) {
        int A0D;
        if (A0J()) {
            return 0;
        }
        C1144Vf c1144Vf = this.A0K[i2];
        if (this.A0B && j2 > c1144Vf.A0F()) {
            A0D = c1144Vf.A0A();
        } else {
            A0D = c1144Vf.A0D(j2, true, true);
            String[] strArr = A0d;
            String str = strArr[4];
            String str2 = strArr[5];
            int skipCount = str.charAt(19);
            if (skipCount == str2.charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[6] = "NIYG9FQCzFZSe10IE";
            strArr2[0] = "6cN";
            if (A0D == -1) {
                A0D = 0;
            }
        }
        if (A0D > 0) {
            A0C(i2);
        } else {
            A0D(i2);
        }
        return A0D;
    }

    public final int A0P(int i2, C9X c9x, XE xe, boolean z) {
        if (A0J()) {
            return -3;
        }
        int A0E = this.A0K[i2].A0E(c9x, xe, z, this.A0B, this.A04);
        if (A0E == -4) {
            A0C(i2);
        } else if (A0E == -3) {
            A0D(i2);
        }
        return A0E;
    }

    public final void A0Q() throws IOException {
        this.A0X.A06(this.A00);
    }

    public final void A0R() {
        if (this.A0F) {
            for (C1144Vf c1144Vf : this.A0K) {
                c1144Vf.A0H();
            }
        }
        this.A0X.A07(this);
        this.A0R.removeCallbacksAndMessages(null);
        this.A08 = null;
        this.A0G = true;
        this.A0U.A04();
    }

    public final boolean A0S(int i2) {
        return !A0J() && (this.A0B || this.A0K[i2].A0M());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final boolean A4Q(long j2) {
        if (this.A0B || this.A0E) {
            return false;
        }
        if (this.A0F && this.A01 == 0) {
            return false;
        }
        boolean A02 = this.A0Y.A02();
        boolean continuedLoading = this.A0X.A08();
        if (!continuedLoading) {
            A0A();
            return true;
        }
        return A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final void A55(long j2, boolean z) {
        int length = this.A0K.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.A0K[i2].A0K(j2, z, this.A0L[i2]);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0648Bc
    public final void A5T() {
        this.A0H = true;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final long A5s(long j2, C06169v c06169v) {
        if (!this.A07.A95()) {
            return 0L;
        }
        C0652Bi A7l = this.A07.A7l(j2);
        return C0804Hx.A0I(j2, c06169v, A7l.A00.A01, A7l.A01.A01);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final long A68() {
        long A02;
        if (this.A0B) {
            return Long.MIN_VALUE;
        }
        if (A0I()) {
            long j2 = this.A06;
            String[] strArr = A0d;
            if (strArr[7].charAt(26) != strArr[1].charAt(26)) {
                throw new RuntimeException();
            }
            A0d[3] = "ld4wWqv9tK9nTvU7QEEl8vpde5wWqGSi";
            return j2;
        }
        if (this.A0A) {
            A02 = Long.MAX_VALUE;
            int i2 = this.A0K.length;
            for (int i3 = 0; i3 < i2; i3++) {
                if (this.A0N[i3]) {
                    A02 = Math.min(A02, this.A0K[i3].A0F());
                }
            }
        } else {
            A02 = A02();
        }
        if (A02 == Long.MIN_VALUE) {
            return this.A04;
        }
        return A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final long A7M() {
        if (this.A01 == 0) {
            return Long.MIN_VALUE;
        }
        return A68();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final TrackGroupArray A82() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final void AA3() throws IOException {
        A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Gr
    public final void ABw() {
        for (C1144Vf c1144Vf : this.A0K) {
            c1144Vf.A0I();
        }
        this.A0S.A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0723Es
    public final void ADI(Format format) {
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final void ADu(InterfaceC1146Vh interfaceC1146Vh, long j2) {
        this.A08 = interfaceC1146Vh;
        this.A0Y.A02();
        A0A();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final long AED() {
        if (!this.A0C) {
            this.A0U.A05();
            this.A0C = true;
        }
        boolean z = this.A0D;
        String[] strArr = A0d;
        if (strArr[6].length() != strArr[0].length()) {
            A0d[2] = "";
            if (z && (this.A0B || A00() > this.A02)) {
                this.A0D = false;
                return this.A04;
            }
            String[] strArr2 = A0d;
            if (strArr2[7].charAt(26) == strArr2[1].charAt(26)) {
                String[] strArr3 = A0d;
                strArr3[4] = "a8TiTKBNhx8jXxPRrcAgh1BUcIw96G2f";
                strArr3[5] = "NHpS1UqcJuZi4hHtySMRiLK65X8yfSYb";
                return C.TIME_UNSET;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final void AEK(long j2) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0648Bc
    public final void AEx(InterfaceC0653Bj interfaceC0653Bj) {
        this.A07 = interfaceC0653Bj;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1145Vg
    public final long AF0(long j2) {
        if (!this.A07.A95()) {
            j2 = 0;
        }
        this.A04 = j2;
        this.A0D = false;
        if (!A0I()) {
            boolean A0K = A0K(j2);
            String[] strArr = A0d;
            if (strArr[4].charAt(19) == strArr[5].charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[4] = "4t4h1X84Q9aXzP6i3O1IFqP61fZwJyic";
            strArr2[5] = "YchhDxV7HDCpyjRy2lVbypcIuIxdt4SR";
            if (A0K) {
                return j2;
            }
        }
        this.A0E = false;
        this.A06 = j2;
        this.A0B = false;
        if (this.A0X.A08()) {
            this.A0X.A05();
        } else {
            for (C1144Vf c1144Vf : this.A0K) {
                c1144Vf.A0I();
            }
        }
        return j2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0648Bc
    public final InterfaceC0656Bm AFx(int i2, int i3) {
        int length = this.A0K.length;
        for (int i4 = 0; i4 < length; i4++) {
            int trackCount = this.A0J[i4];
            if (trackCount == i2) {
                return this.A0K[i4];
            }
        }
        C1144Vf c1144Vf = new C1144Vf(this.A0V);
        c1144Vf.A0L(this);
        int trackCount2 = length + 1;
        int[] copyOf = Arrays.copyOf(this.A0J, trackCount2);
        this.A0J = copyOf;
        copyOf[length] = i2;
        int trackCount3 = length + 1;
        C1144Vf[] c1144VfArr = (C1144Vf[]) Arrays.copyOf(this.A0K, trackCount3);
        this.A0K = c1144VfArr;
        c1144VfArr[length] = c1144Vf;
        return c1144Vf;
    }
}
