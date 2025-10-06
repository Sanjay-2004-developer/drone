package com.facebook.ads.redexgen.p284X;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.core.view.InputDeviceCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.WB */
/* loaded from: assets/audience_network.dex */
public final class C5248WB implements InterfaceC4003Ba {
    public static String[] A08 = {"pV6afMZIVEGTOqSkK4PJAxqV3cRTXe0d", "IAHwWl6p9dkO64XBfZ0QYdoG1FARrH3l", "8O8qDLmpQAmlCV9yXa4a4pqjSYQFT4zH", "zdF1gQZIlZar6BQddk1LhfG9pE3e2nBq", "3CFwU8lFm", "v9T9Lg78nTaSAiVLG9Jw7rJGA2UCfL0z", "6lAaLpwrnWkg", "Pzi"};
    public static final InterfaceC4006Bd A09 = new C5249WC();
    public long A00;
    public InterfaceC4005Bc A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final SparseArray<C4067Cn> A05;
    public final C4361Hh A06;
    public final C4373Ht A07;

    public C5248WB() {
        this(new C4373Ht(0L));
    }

    public C5248WB(C4373Ht c4373Ht) {
        this.A07 = c4373Ht;
        this.A06 = new C4361Hh(4096);
        this.A05 = new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void A8e(InterfaceC4005Bc interfaceC4005Bc) {
        this.A01 = interfaceC4005Bc;
        interfaceC4005Bc.AEx(new C5299X0(C7963C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final int AE9(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        long j2;
        if (!interfaceC4004Bb.ADm(this.A06.A00, 0, 4, true)) {
            return -1;
        }
        this.A06.A0Y(0);
        int A082 = this.A06.A08();
        if (A082 == 441) {
            return -1;
        }
        if (A082 == 442) {
            interfaceC4004Bb.ADl(this.A06.A00, 0, 10);
            this.A06.A0Y(9);
            int nextStartCode = this.A06.A0E();
            interfaceC4004Bb.AFe((nextStartCode & 7) + 14);
            return 0;
        }
        if (A082 == 443) {
            interfaceC4004Bb.ADl(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            int nextStartCode2 = this.A06.A0I();
            int i2 = nextStartCode2 + 6;
            if (A08[7].length() != 22) {
                String[] strArr = A08;
                strArr[5] = "HKquBkRqV5bg6e7zOk5qC1bF2o25gd0c";
                strArr[0] = "faW9VDigV6ilhrF8PW3drZ4wwMfODA0N";
                interfaceC4004Bb.AFe(i2);
                return 0;
            }
        } else {
            int nextStartCode3 = A082 & InputDeviceCompat.SOURCE_ANY;
            if ((nextStartCode3 >> 8) != 1) {
                interfaceC4004Bb.AFe(1);
                return 0;
            }
            int i3 = A082 & 255;
            C4067Cn c4067Cn = this.A05.get(i3);
            if (!this.A02) {
                if (c4067Cn == null) {
                    InterfaceC4060Cg elementaryStreamReader = null;
                    if (i3 == 189) {
                        elementaryStreamReader = new C5263WQ();
                        this.A03 = true;
                        this.A00 = interfaceC4004Bb.A7a();
                    } else if ((i3 & 224) == 192) {
                        elementaryStreamReader = new C5251WE();
                        this.A03 = true;
                        this.A00 = interfaceC4004Bb.A7a();
                    } else if ((i3 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                        elementaryStreamReader = new C5256WJ();
                        this.A04 = true;
                        this.A00 = interfaceC4004Bb.A7a();
                    }
                    if (elementaryStreamReader != null) {
                        elementaryStreamReader.A4l(this.A01, new C4073Cu(i3, 256));
                        c4067Cn = new C4067Cn(elementaryStreamReader, this.A07);
                        this.A05.put(i3, c4067Cn);
                    }
                }
                if (this.A03 && this.A04) {
                    j2 = this.A00 + 8192;
                } else {
                    j2 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                }
                if (interfaceC4004Bb.A7a() > j2) {
                    this.A02 = true;
                    InterfaceC4005Bc interfaceC4005Bc = this.A01;
                    if (A08[6].length() != 7) {
                        A08[4] = "xdmI1xGjCkbROfx6HlMFi8Q1HtnAUXbK";
                        interfaceC4005Bc.A5T();
                    }
                }
            }
            interfaceC4004Bb.ADl(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            int nextStartCode4 = this.A06.A0I();
            int i4 = nextStartCode4 + 6;
            if (c4067Cn == null) {
                interfaceC4004Bb.AFe(i4);
            } else {
                this.A06.A0W(i4);
                interfaceC4004Bb.readFully(this.A06.A00, 0, i4);
                this.A06.A0Y(6);
                c4067Cn.A03(this.A06);
                C4361Hh c4361Hh = this.A06;
                int nextStartCode5 = c4361Hh.A05();
                c4361Hh.A0X(nextStartCode5);
            }
            return 0;
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x000c */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AEw(long r3, long r5) {
        /*
            r2 = this;
            com.facebook.ads.redexgen.X.Ht r0 = r2.A07
            r0.A08()
            r1 = 0
        L6:
            android.util.SparseArray<com.facebook.ads.redexgen.X.Cn> r0 = r2.A05
            int r0 = r0.size()
            if (r1 >= r0) goto L1c
            android.util.SparseArray<com.facebook.ads.redexgen.X.Cn> r0 = r2.A05
            java.lang.Object r0 = r0.valueAt(r1)
            com.facebook.ads.redexgen.X.Cn r0 = (com.facebook.ads.redexgen.p284X.C4067Cn) r0
            r0.A02()
            int r1 = r1 + 1
            goto L6
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5248WB.AEw(long, long):void");
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final boolean AFg(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        byte[] bArr = new byte[14];
        interfaceC4004Bb.ADl(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4) {
            return false;
        }
        int i2 = bArr[8] & 4;
        if (A08[4].length() != 31) {
            A08[6] = "Yb1F33WkxQfWiaSVh137";
            if (i2 != 4) {
                return false;
            }
            String[] strArr = A08;
            if (strArr[5].charAt(30) == strArr[0].charAt(30)) {
                String[] strArr2 = A08;
                strArr2[2] = "0jRSG84WTzZndWahG37MGXBabYk0DmjV";
                strArr2[3] = "QaZZpRdUVGXpS1N3yC2DPVE3W204sMee";
                if ((bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
                    return false;
                }
                int packStuffingLength = bArr[13] & 7;
                interfaceC4004Bb.A3S(packStuffingLength);
                interfaceC4004Bb.ADl(bArr, 0, 3);
                int packStuffingLength2 = bArr[0];
                int i3 = (packStuffingLength2 & 255) << 16;
                int packStuffingLength3 = bArr[1];
                int i4 = i3 | ((packStuffingLength3 & 255) << 8);
                int packStuffingLength4 = bArr[2];
                return 1 == ((packStuffingLength4 & 255) | i4);
            }
        }
        throw new RuntimeException();
    }
}
