package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Fc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0733Fc {
    public static String[] A08 = {"XC7eQ7mnDigGIQL7dx0KfLpc2FT", "IUrjEkKy3b2jJtDJZ33sGt", "", "4VXLd4NK2UMSrr9tKiehY90A", "S2gwvpBwwRoio7AP3LwECfAaRkk6O4ZY", "9TUF7Ks7YtQxur", "s5iWH5PZ", "Ea283cgdBM89En3yGupwQHUZzzjf5u4Q"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public final List<C0732Fb> A06 = new ArrayList();
    public final List<SpannableString> A07 = new ArrayList();
    public final StringBuilder A05 = new StringBuilder();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final FV A05() {
        float f2;
        int i2;
        int i3;
        int i4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i5 = 0; i5 < this.A07.size(); i5++) {
            spannableStringBuilder.append((CharSequence) this.A07.get(i5));
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append((CharSequence) A00());
        if (A08[2].length() != 4) {
            A08[4] = "XUGi3jQBIuRQftqARNMB36bn2TyuzRos";
            if (spannableStringBuilder.length() == 0) {
                if (A08[1].length() != 22) {
                    A08[1] = "sMaadG1MTySiyP3TGzo1T4";
                    return null;
                }
                A08[1] = "nS4SC9sWxiUu8g9Arai4ZN";
                return null;
            }
            int i6 = this.A02;
            int i7 = this.A04;
            if (A08[7].charAt(3) != 'N') {
                A08[4] = "yDKFp8g0FkQkvFDtr9inWFZi093Wo6Xo";
                int i8 = i6 + i7;
                int length = (32 - i8) - spannableStringBuilder.length();
                int i9 = i8 - length;
                if (this.A00 == 2 && (Math.abs(i9) < 3 || length < 0)) {
                    f2 = 0.5f;
                    i2 = 1;
                } else if (this.A00 != 2 || i9 <= 0) {
                    f2 = (0.8f * (i8 / 32.0f)) + 0.1f;
                    i2 = 0;
                } else {
                    int i10 = 32 - length;
                    if (A08[4].charAt(13) == 'W') {
                        throw new RuntimeException();
                    }
                    A08[2] = "dWj1xsuyJgYxC";
                    f2 = (0.8f * (i10 / 32.0f)) + 0.1f;
                    i2 = 2;
                }
                if (this.A00 == 1 || this.A03 > 7) {
                    i3 = 2;
                    i4 = (this.A03 - 15) - 2;
                } else {
                    i3 = 0;
                    i4 = this.A03;
                }
                return new FV(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i4, 1, i3, f2, i2, Float.MIN_VALUE);
            }
        }
        throw new RuntimeException();
    }

    public C0733Fc(int i2, int i3) {
        A09(i2);
        A0A(i3);
    }

    private final SpannableString A00() {
        int i2;
        int[] iArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.A05);
        int nextColor = spannableStringBuilder.length();
        int color = -1;
        int colorStartPosition = -1;
        int italicStartPosition = 0;
        int underlineStartPosition = -1;
        boolean z = false;
        int i3 = -1;
        for (int length = 0; length < this.A06.size(); length++) {
            C0732Fb c0732Fb = this.A06.get(length);
            boolean z2 = c0732Fb.A02;
            int i4 = c0732Fb.A01;
            if (i4 != 8) {
                z = i4 == 7;
                if (i4 != 7) {
                    iArr = C3A.A0K;
                    i3 = iArr[i4];
                }
            }
            int i5 = c0732Fb.A00;
            if (A08[1].length() != 22) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[6] = "A7DJ6NHY";
            strArr[5] = "4roHVg72rzpV8d";
            if (length + 1 < this.A06.size()) {
                i2 = this.A06.get(length + 1).A00;
            } else {
                i2 = nextColor;
            }
            if (i5 != i2) {
                if (color != -1 && !z2) {
                    A02(spannableStringBuilder, color, i5);
                    color = -1;
                } else if (color == -1 && z2) {
                    color = i5;
                }
                if (colorStartPosition != -1 && !z) {
                    A01(spannableStringBuilder, colorStartPosition, i5);
                    colorStartPosition = -1;
                } else if (colorStartPosition == -1 && z) {
                    colorStartPosition = i5;
                }
                if (i3 != underlineStartPosition) {
                    A03(spannableStringBuilder, italicStartPosition, i5, underlineStartPosition);
                    underlineStartPosition = i3;
                    italicStartPosition = i5;
                }
            }
        }
        if (color != -1 && color != nextColor) {
            A02(spannableStringBuilder, color, nextColor);
        }
        if (colorStartPosition != -1 && colorStartPosition != nextColor) {
            A01(spannableStringBuilder, colorStartPosition, nextColor);
        }
        if (italicStartPosition != nextColor) {
            A03(spannableStringBuilder, italicStartPosition, nextColor, underlineStartPosition);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public static void A01(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
        spannableStringBuilder.setSpan(new StyleSpan(2), i2, i3, 33);
    }

    public static void A02(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
        spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
    }

    public static void A03(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4) {
        if (i4 == -1) {
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i2, i3, 33);
    }

    public final int A04() {
        return this.A03;
    }

    public final void A06() {
        int length = this.A05.length();
        if (length > 0) {
            int length2 = length - 1;
            this.A05.delete(length2, length);
            int length3 = this.A06.size();
            for (int i2 = length3 - 1; i2 >= 0; i2--) {
                C0732Fb c0732Fb = this.A06.get(i2);
                int length4 = c0732Fb.A00;
                if (length4 == length) {
                    int length5 = c0732Fb.A00;
                    c0732Fb.A00 = length5 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void A07() {
        this.A07.add(A00());
        this.A05.setLength(0);
        this.A06.clear();
        int min = Math.min(this.A01, this.A03);
        while (true) {
            int size = this.A07.size();
            String[] strArr = A08;
            String str = strArr[6];
            String str2 = strArr[5];
            int length = str.length();
            int numRows = str2.length();
            if (length == numRows) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[6] = "4Kk3waKD";
            strArr2[5] = "8nOP5N7C4Kf2hN";
            if (size >= min) {
                this.A07.remove(0);
            } else {
                return;
            }
        }
    }

    public final void A08(char c2) {
        this.A05.append(c2);
    }

    public final void A09(int i2) {
        this.A00 = i2;
        this.A06.clear();
        this.A07.clear();
        this.A05.setLength(0);
        this.A03 = 15;
        this.A02 = 0;
        this.A04 = 0;
    }

    public final void A0A(int i2) {
        this.A01 = i2;
    }

    public final void A0B(int i2) {
        this.A02 = i2;
    }

    public final void A0C(int i2) {
        this.A03 = i2;
    }

    public final void A0D(int i2) {
        this.A04 = i2;
    }

    public final void A0E(int i2, boolean z) {
        this.A06.add(new C0732Fb(i2, z, this.A05.length()));
    }

    public final boolean A0F() {
        return this.A06.isEmpty() && this.A07.isEmpty() && this.A05.length() == 0;
    }

    public final String toString() {
        return this.A05.toString();
    }
}
