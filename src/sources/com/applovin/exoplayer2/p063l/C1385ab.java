package com.applovin.exoplayer2.p063l;

/* renamed from: com.applovin.exoplayer2.l.ab */
/* loaded from: classes.dex */
public final class C1385ab {
    /* renamed from: M */
    public static boolean m5799M(int i2, int i3) {
        if (i2 != 0) {
            return i2 != 1 ? i2 == 2 && (i3 & 2) != 0 : (i3 & 1) != 0;
        }
        return true;
    }

    /* renamed from: L */
    public static int m5798L(int i2, int i3) {
        for (int i4 = 1; i4 <= 2; i4++) {
            int i5 = (i2 + i4) % 3;
            if (m5799M(i5, i3)) {
                return i5;
            }
        }
        return i2;
    }
}
