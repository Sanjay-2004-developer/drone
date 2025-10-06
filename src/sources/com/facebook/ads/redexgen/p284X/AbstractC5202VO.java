package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.VO */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5202VO implements InterfaceC4280GO {
    public static String[] A06 = {"EBmdqLWecJMvF32HHOtKZq3CgXIvE452", "BdAZUE9bv2aYbX", "p2jaFpqqtq7wiSmM9WukcsLyXw4b4dtx", "1X", "vopxokSVw1ySmQXekO1RjBQd7v2xLqd9", "VPvZphdKETm07yfZNyzcurZ6EUXJ9z1S", "", "4goZxeGj3kqt5M"};
    public int A00;
    public final long[] A01;
    public final Format[] A02;
    public final int A03;
    public final TrackGroup A04;
    public final int[] A05;

    public AbstractC5202VO(TrackGroup trackGroup, int... iArr) {
        C4336HI.A04(iArr.length > 0);
        this.A04 = (TrackGroup) C4336HI.A01(trackGroup);
        int length = iArr.length;
        this.A03 = length;
        this.A02 = new Format[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.A02[i2] = trackGroup.A01(iArr[i2]);
        }
        Arrays.sort(this.A02, new C4270GC());
        this.A05 = new int[this.A03];
        int i3 = 0;
        while (true) {
            int i4 = this.A03;
            if (i3 < i4) {
                this.A05[i3] = trackGroup.A00(this.A02[i3]);
                i3++;
            } else {
                this.A01 = new long[i4];
                return;
            }
        }
    }

    public final boolean A00(int i2, long j2) {
        return this.A01[i2] > j2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public void A5P() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final Format A6z(int i2) {
        return this.A02[i2];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final int A75(int i2) {
        return this.A05[i2];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final Format A7m() {
        return this.A02[A7n()];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final TrackGroup A81() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public void ACP(float f2) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            Class<?> cls = getClass();
            Class<?> cls2 = obj.getClass();
            if (A06[0].charAt(2) == '6') {
                throw new RuntimeException();
            }
            A06[5] = "DltTTItYFp9j4gBSYKna0NySMwUM0opE";
            if (cls == cls2) {
                AbstractC5202VO abstractC5202VO = (AbstractC5202VO) obj;
                return this.A04 == abstractC5202VO.A04 && Arrays.equals(this.A05, abstractC5202VO.A05);
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            this.A00 = (System.identityHashCode(this.A04) * 31) + Arrays.hashCode(this.A05);
        }
        int i2 = this.A00;
        if (A06[3].length() == 1) {
            throw new RuntimeException();
        }
        A06[2] = "bVwK8O26HvXVwTm7sFYRRd9zYTspDJxL";
        return i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final int length() {
        return this.A05.length;
    }
}
