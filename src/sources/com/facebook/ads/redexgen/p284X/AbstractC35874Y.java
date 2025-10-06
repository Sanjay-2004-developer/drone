package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.4Y */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC35874Y {
    public static byte[] A06;
    public static String[] A07 = {"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
    public InterfaceC35854W A04 = null;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05 = new ArrayList<>();
    public long A00 = 120;
    public long A03 = 120;
    public long A02 = 250;
    public long A01 = 250;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 42);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{85, 84, 123, 84, 83, 87, 91, 78, 83, 85, 84, 73, 124, 83, 84, 83, 73, 82, 95, 94};
    }

    public abstract boolean A0E(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2);

    public abstract boolean A0F(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2);

    public abstract boolean A0G(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2);

    public abstract boolean A0H(AbstractC36094u abstractC36094u, AbstractC36094u abstractC36094u2, C35864X c35864x, C35864X c35864x2);

    public abstract void A0I();

    public abstract void A0J();

    public abstract void A0K(AbstractC36094u abstractC36094u);

    public abstract boolean A0L();

    static {
        A03();
    }

    public static int A00(AbstractC36094u abstractC36094u) {
        int i2;
        i2 = abstractC36094u.A0C;
        int i3 = i2 & 14;
        if (abstractC36094u.A0b()) {
            return 4;
        }
        int flags = i3 & 4;
        if (flags == 0) {
            int A0J = abstractC36094u.A0J();
            int A0G = abstractC36094u.A0G();
            String[] strArr = A07;
            String str = strArr[3];
            String str2 = strArr[1];
            int oldPos = str.length();
            int flags2 = str2.length();
            if (oldPos == flags2) {
                throw new RuntimeException();
            }
            A07[0] = "z6mPnscAmNwlAliMzxZ9cFQDVALsWjfG";
            if (A0J != -1 && A0G != -1 && A0J != A0G) {
                return i3 | 2048;
            }
            return i3;
        }
        return i3;
    }

    private final C35864X A01() {
        return new C35864X();
    }

    public final long A04() {
        return this.A00;
    }

    public final long A05() {
        return this.A01;
    }

    public final long A06() {
        return this.A02;
    }

    public final long A07() {
        return this.A03;
    }

    public final C35864X A08(C36064r c36064r, AbstractC36094u abstractC36094u) {
        return A01().A01(abstractC36094u);
    }

    public final C35864X A09(C36064r c36064r, AbstractC36094u abstractC36094u, int i2, List<Object> payloads) {
        return A01().A01(abstractC36094u);
    }

    public final void A0A() {
        int count = this.A05.size();
        if (0 < count) {
            this.A05.get(0);
            throw new NullPointerException(A02(0, 20, 16));
        }
        this.A05.clear();
    }

    public final void A0B(InterfaceC35854W interfaceC35854W) {
        this.A04 = interfaceC35854W;
    }

    public final void A0C(AbstractC36094u abstractC36094u) {
        InterfaceC35854W interfaceC35854W = this.A04;
        if (interfaceC35854W != null) {
            interfaceC35854W.AAU(abstractC36094u);
        }
    }

    public boolean A0D(AbstractC36094u abstractC36094u) {
        return true;
    }

    public boolean A0M(AbstractC36094u abstractC36094u, List<Object> payloads) {
        return A0D(abstractC36094u);
    }
}
