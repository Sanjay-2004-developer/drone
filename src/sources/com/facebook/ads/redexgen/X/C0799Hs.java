package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: com.facebook.ads.redexgen.X.Hs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0799Hs {
    public static String[] A07 = {"5DRquCQGg5fv0P6nja7IsOodPXBGhUeG", "CLJKgVN4XJask5diLy7MGSBxba0Pch5a", "wHftqcE0jDwIdOqBDBC3mNx0B5SBQznZ", "ol9v552kFRhJ1T6A32CtEuz", "A1CuUzQu9jwyUqSqJ17msfwDUTn6GREa", "TbNgrGyLzvQfDvkF0WCoqwQu2K", "lR0XC8VxWttqZJTwOmQs4gh4fjIE6f", "2mBuumTUpjmiSXNoBcdi8fBRoWPOanRf"};
    public static final Comparator<C0798Hr> A08 = new C0796Hp();
    public static final Comparator<C0798Hr> A09 = new C0797Hq();
    public int A01;
    public int A02;
    public int A03;
    public final int A04;
    public final C0798Hr[] A06 = new C0798Hr[5];
    public final ArrayList<C0798Hr> A05 = new ArrayList<>();
    public int A00 = -1;

    public C0799Hs(int i2) {
        this.A04 = i2;
    }

    private void A00() {
        if (this.A00 != 1) {
            Collections.sort(this.A05, A08);
            this.A00 = 1;
        }
    }

    private void A01() {
        if (this.A00 != 0) {
            Collections.sort(this.A05, A09);
            this.A00 = 0;
        }
    }

    public final float A02(float f2) {
        A01();
        float f3 = this.A03 * f2;
        int i2 = 0;
        for (int i3 = 0; i3 < this.A05.size(); i3++) {
            C0798Hr c0798Hr = this.A05.get(i3);
            i2 += c0798Hr.A02;
            float desiredWeight = i2;
            if (desiredWeight >= f3) {
                float desiredWeight2 = c0798Hr.A00;
                return desiredWeight2;
            }
        }
        if (this.A05.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C0798Hr> arrayList = this.A05;
        int size = arrayList.size();
        int accumulatedWeight = A07[3].length();
        if (accumulatedWeight == 12) {
            throw new RuntimeException();
        }
        A07[3] = "XkLaJBoD11zWycQ";
        float desiredWeight3 = arrayList.get(size - 1).A00;
        return desiredWeight3;
    }

    public final void A03(int i2, float f2) {
        C0798Hr oldestSample;
        A00();
        int i3 = this.A02;
        if (i3 > 0) {
            C0798Hr[] c0798HrArr = this.A06;
            int i4 = i3 - 1;
            this.A02 = i4;
            oldestSample = c0798HrArr[i4];
        } else {
            oldestSample = new C0798Hr(null);
        }
        int i5 = this.A01;
        this.A01 = i5 + 1;
        oldestSample.A01 = i5;
        oldestSample.A02 = i2;
        oldestSample.A00 = f2;
        this.A05.add(oldestSample);
        this.A03 += i2;
        while (true) {
            int i6 = this.A03;
            int i7 = this.A04;
            if (i6 > i7) {
                int excessWeight = i6 - i7;
                C0798Hr c0798Hr = this.A05.get(0);
                if (c0798Hr.A02 <= excessWeight) {
                    int i8 = this.A03;
                    int i9 = c0798Hr.A02;
                    if (A07[5].length() != 26) {
                        throw new RuntimeException();
                    }
                    A07[6] = "uvvU8EqEwFGMOcNu2z1EziqDegtCkn";
                    this.A03 = i8 - i9;
                    this.A05.remove(0);
                    int i10 = this.A02;
                    if (i10 < 5) {
                        C0798Hr[] c0798HrArr2 = this.A06;
                        this.A02 = i10 + 1;
                        c0798HrArr2[i10] = c0798Hr;
                    }
                } else {
                    c0798Hr.A02 -= excessWeight;
                    this.A03 -= excessWeight;
                }
            } else {
                return;
            }
        }
    }
}
