package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.facebook.ads.redexgen.X.2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C04342g<E> implements Cloneable {
    public static byte[] A04;
    public static final Object A05;
    public int A00;
    public boolean A01;
    public long[] A02;
    public Object[] A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final E A02(long j2, E e2) {
        E e3;
        int A03 = C04332f.A03(this.A02, this.A00, j2);
        return (A03 < 0 || (e3 = (E) this.A03[A03]) == A05) ? e2 : e3;
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 54);
        }
        return new String(copyOfRange);
    }

    public static void A05() {
        A04 = new byte[]{19, 79, 83, 82, 72, 27, 118, 90, 75, 18, 91, 87, 51, 53};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A0B(long j2, E e2) {
        int A03 = C04332f.A03(this.A02, this.A00, j2);
        if (A03 >= 0) {
            this.A03[A03] = e2;
            return;
        }
        int i2 = A03 ^ (-1);
        int i3 = this.A00;
        if (i2 < i3) {
            Object[] objArr = this.A03;
            if (objArr[i2] == A05) {
                this.A02[i2] = j2;
                objArr[i2] = e2;
                return;
            }
        }
        if (this.A01 && i3 >= this.A02.length) {
            A04();
            i2 = C04332f.A03(this.A02, this.A00, j2) ^ (-1);
        }
        int i4 = this.A00;
        if (i4 >= this.A02.length) {
            int A00 = C04332f.A00(i4 + 1);
            long[] jArr = new long[A00];
            Object[] objArr2 = new Object[A00];
            long[] jArr2 = this.A02;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.A03;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.A02 = jArr;
            this.A03 = objArr2;
        }
        int i5 = this.A00;
        if (i5 - i2 != 0) {
            long[] jArr3 = this.A02;
            System.arraycopy(jArr3, i2, jArr3, i2 + 1, i5 - i2);
            Object[] objArr4 = this.A03;
            System.arraycopy(objArr4, i2, objArr4, i2 + 1, this.A00 - i2);
        }
        this.A02[i2] = j2;
        this.A03[i2] = e2;
        this.A00++;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final String toString() {
        if (A06() <= 0) {
            return A03(12, 2, 126);
        }
        StringBuilder sb = new StringBuilder(this.A00 * 28);
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        for (int i2 = 0; i2 < this.A00; i2++) {
            if (i2 > 0) {
                sb.append(A03(10, 2, 65));
            }
            sb.append(A00(i2));
            sb.append('=');
            E A07 = A07(i2);
            if (A07 != this) {
                sb.append(A07);
            } else {
                sb.append(A03(0, 10, 13));
            }
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    static {
        A05();
        A05 = new Object();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public C04342g() {
        this(10);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public C04342g(int i2) {
        this.A01 = false;
        if (i2 == 0) {
            this.A02 = C04332f.A01;
            this.A03 = C04332f.A02;
        } else {
            int A00 = C04332f.A00(i2);
            this.A02 = new long[A00];
            this.A03 = new Object[A00];
        }
        this.A00 = 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    private final long A00(int i2) {
        if (this.A01) {
            A04();
        }
        return this.A02[i2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C04342g<E> clone() {
        C04342g<E> c04342g = null;
        try {
            c04342g = (C04342g) super.clone();
            c04342g.A02 = (long[]) this.A02.clone();
            c04342g.A03 = (Object[]) this.A03.clone();
            return c04342g;
        } catch (CloneNotSupportedException unused) {
            return c04342g;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    private void A04() {
        int i2 = this.A00;
        int i3 = 0;
        long[] jArr = this.A02;
        Object[] objArr = this.A03;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != A05) {
                if (i4 != i3) {
                    jArr[i3] = jArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.A01 = false;
        this.A00 = i3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final int A06() {
        if (this.A01) {
            A04();
        }
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final E A07(int i2) {
        if (this.A01) {
            A04();
        }
        return (E) this.A03[i2];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final E A08(long j2) {
        return A02(j2, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final void A09() {
        int i2 = this.A00;
        Object[] objArr = this.A03;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.A00 = 0;
        this.A01 = false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final void A0A(int i2) {
        Object[] objArr = this.A03;
        Object obj = objArr[i2];
        Object obj2 = A05;
        if (obj != obj2) {
            objArr[i2] = obj2;
            this.A01 = true;
        }
    }
}
