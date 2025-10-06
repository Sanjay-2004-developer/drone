package com.applovin.exoplayer2.common.p025a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.p */
/* loaded from: classes.dex */
final class C0989p {
    /* renamed from: bg */
    static int m3501bg(int i2) {
        return (int) (Integer.rotateLeft((int) (i2 * (-862048943)), 15) * 461845907);
    }

    /* renamed from: s */
    static int m3502s(@NullableDecl Object obj) {
        return m3501bg(obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: a */
    static int m3500a(int i2, double d2) {
        int max = Math.max(i2, 2);
        int highestOneBit = Integer.highestOneBit(max);
        if (max <= ((int) (d2 * highestOneBit))) {
            return highestOneBit;
        }
        int i3 = highestOneBit << 1;
        if (i3 > 0) {
            return i3;
        }
        return 1073741824;
    }
}
