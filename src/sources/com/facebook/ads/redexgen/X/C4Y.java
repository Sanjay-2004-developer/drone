package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.4Y, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public abstract class C4Y {
    public static byte[] A06;
    public static String[] A07 = {"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
    public C4W A04 = null;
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

    public abstract boolean A0E(AbstractC04974u abstractC04974u, C4X c4x, C4X c4x2);

    public abstract boolean A0F(AbstractC04974u abstractC04974u, C4X c4x, C4X c4x2);

    public abstract boolean A0G(AbstractC04974u abstractC04974u, C4X c4x, C4X c4x2);

    public abstract boolean A0H(AbstractC04974u abstractC04974u, AbstractC04974u abstractC04974u2, C4X c4x, C4X c4x2);

    public abstract void A0I();

    public abstract void A0J();

    public abstract void A0K(AbstractC04974u abstractC04974u);

    public abstract boolean A0L();

    static {
        A03();
    }

    public static int A00(AbstractC04974u abstractC04974u) {
        int i2;
        i2 = abstractC04974u.A0C;
        int i3 = i2 & 14;
        if (abstractC04974u.A0b()) {
            return 4;
        }
        int flags = i3 & 4;
        if (flags == 0) {
            int A0J = abstractC04974u.A0J();
            int A0G = abstractC04974u.A0G();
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

    private final C4X A01() {
        return new C4X();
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

    public final C4X A08(C04944r c04944r, AbstractC04974u abstractC04974u) {
        return A01().A01(abstractC04974u);
    }

    public final C4X A09(C04944r c04944r, AbstractC04974u abstractC04974u, int i2, List<Object> payloads) {
        return A01().A01(abstractC04974u);
    }

    public final void A0A() {
        int count = this.A05.size();
        if (0 < count) {
            this.A05.get(0);
            throw new NullPointerException(A02(0, 20, 16));
        }
        this.A05.clear();
    }

    public final void A0B(C4W c4w) {
        this.A04 = c4w;
    }

    public final void A0C(AbstractC04974u abstractC04974u) {
        C4W c4w = this.A04;
        if (c4w != null) {
            c4w.AAU(abstractC04974u);
        }
    }

    public boolean A0D(AbstractC04974u abstractC04974u) {
        return true;
    }

    public boolean A0M(AbstractC04974u abstractC04974u, List<Object> payloads) {
        return A0D(abstractC04974u);
    }
}
