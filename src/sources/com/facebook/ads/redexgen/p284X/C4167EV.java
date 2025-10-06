package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.EV */
/* loaded from: assets/audience_network.dex */
public final class C4167EV extends AbstractC5491a9 {
    public static byte[] A00;
    public static String[] A01 = {"QPajxPBXawZguZvIACdyFqOYUKJhGG1P", "5fhxQ1wmDDZwcYW6vVZtBFGAbpCppeaF", "0C8PIOmzvjBgpmOh8JUWA", "4kKOVZ4CcWBKVljagfvAN2XyBryastSO", "Oy7EzKzQwTS7e9udIDBq4FtqglrDvqBF", "BZaaKRqUw", "6zOS7wuF6dlGz7u6SsHniaRnv53e8kon", "jwUp8OtoUlvjJY1bP74aKb8UsU7a0Ko9"};

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            String[] strArr = A01;
            if (strArr[7].charAt(30) != strArr[6].charAt(30)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[1] = "Dg0tZg7IxBj4D2AEunqK4FRxjbaI0pzK";
            strArr2[4] = "5sVR5Q40j80Tm4EH72ZLdFDAQDj0jOHn";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 112);
            i5++;
        }
    }

    public static void A02() {
        A00 = new byte[]{-11, -13, 0, -78, 1, 0, -2, 11, -78, 5, -9, 6, -78, 1, 0, -78, 4, -9, 9, -13, 4, -10, -9, -10, -78, 8, -5, -10, -9, 1, -78, -13, -10, 5, -15, -14, -93, -28, -25, -28, -13, -9, -24, -11, -93, -11, -24, -28, -25, -4, -93, -9, -14, -93, -10, -24, -9, -93, -11, -24, -6, -28, -11, -25, -93, -14, -15};
    }

    static {
        A02();
    }

    public C4167EV(C5371YA c5371ya, C34231r c34231r) {
        super(c5371ya, c34231r);
    }

    private C5482a0 A00(Runnable runnable) {
        return new C5482a0(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0L() {
        AbstractC5514aW abstractC5514aW = (AbstractC5514aW) this.A01;
        abstractC5514aW.A00(this.A07.A00);
        abstractC5514aW.A01(this.A07.A01);
        abstractC5514aW.A0I();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0N(InterfaceC33580o interfaceC33580o, C38028F c38028f, C38008D c38008d, C34241s c34241s) {
        C4206FA c4206fa = (C4206FA) interfaceC33580o;
        C5483a1 c5483a1 = new C5483a1(this, c34241s, c4206fa);
        if (C4403IP.A23(this.A0B)) {
            A0E().postDelayed(c5483a1, c38028f.A05().A05());
        }
        C5371YA c5371ya = this.A0B;
        C5482a0 A002 = A00(c5483a1);
        boolean z = this.A07.A06;
        String str = this.A07.A04;
        C34231r c34231r = this.A07;
        String[] strArr = A01;
        if (strArr[3].charAt(31) == strArr[0].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[3] = "qv162d7nxdmOCgZ5HSNnY6lM4lD0tO4m";
        strArr2[0] = "JwvltbAvbK0MQjlZGmmyrgC4vpl52SAH";
        c4206fa.A0J(c5371ya, A002, c34241s, z, str, c34231r.A05);
    }

    public final void A0V(RewardData rewardData) {
        if (this.A01 != null) {
            if (this.A01.A7W() == AdPlacementType.REWARDED_VIDEO) {
                AbstractC5514aW rewardedVideoAdapter = (AbstractC5514aW) this.A01;
                rewardedVideoAdapter.A02(rewardData);
                return;
            }
            throw new IllegalStateException(A01(0, 34, 34));
        }
        throw new IllegalStateException(A01(34, 33, 19));
    }
}
