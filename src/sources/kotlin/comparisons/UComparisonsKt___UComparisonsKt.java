package kotlin.comparisons;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: _UComparisons.kt */
@Metadata(m29323d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\t\u001a\u00020\n\"\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\"\u0010\u0000\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0000\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a&\u0010\u0000\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\n\u0010\t\u001a\u00020\u0012\"\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\"\u0010\u0000\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0000\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a&\u0010\u0000\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\n\u0010\t\u001a\u00020\u001a\"\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\"\u0010\u0000\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010\u0000\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001dH\u0087\bø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a&\u0010\u0000\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\n\u0010\t\u001a\u00020\"\"\u00020\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\"\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010\u0005\u001a+\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b'\u0010\b\u001a&\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\t\u001a\u00020\n\"\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010\f\u001a\"\u0010%\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010\u000f\u001a+\u0010%\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\bø\u0001\u0000¢\u0006\u0004\b*\u0010\u0011\u001a&\u0010%\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\n\u0010\t\u001a\u00020\u0012\"\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010\u0014\u001a\"\u0010%\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010\u0017\u001a+\u0010%\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H\u0087\bø\u0001\u0000¢\u0006\u0004\b-\u0010\u0019\u001a&\u0010%\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\n\u0010\t\u001a\u00020\u001a\"\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010\u001c\u001a\"\u0010%\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b/\u0010\u001f\u001a+\u0010%\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001dH\u0087\bø\u0001\u0000¢\u0006\u0004\b0\u0010!\u001a&\u0010%\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\n\u0010\t\u001a\u00020\"\"\u00020\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b1\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, m29324d2 = {"maxOf", "Lkotlin/UByte;", "a", "b", "maxOf-Kr8caGY", "(BB)B", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "maxOf-b33U2AM", "(BBB)B", "other", "Lkotlin/UByteArray;", "maxOf-Wr6uiD8", "(B[B)B", "Lkotlin/UInt;", "maxOf-J1ME1BU", "(II)I", "maxOf-WZ9TVnA", "(III)I", "Lkotlin/UIntArray;", "maxOf-Md2H83M", "(I[I)I", "Lkotlin/ULong;", "maxOf-eb3DHEI", "(JJ)J", "maxOf-sambcqE", "(JJJ)J", "Lkotlin/ULongArray;", "maxOf-R03FKyM", "(J[J)J", "Lkotlin/UShort;", "maxOf-5PvTz6A", "(SS)S", "maxOf-VKSA0NQ", "(SSS)S", "Lkotlin/UShortArray;", "maxOf-t1qELG4", "(S[S)S", "minOf", "minOf-Kr8caGY", "minOf-b33U2AM", "minOf-Wr6uiD8", "minOf-J1ME1BU", "minOf-WZ9TVnA", "minOf-Md2H83M", "minOf-eb3DHEI", "minOf-sambcqE", "minOf-R03FKyM", "minOf-5PvTz6A", "minOf-VKSA0NQ", "minOf-t1qELG4", "kotlin-stdlib"}, m29325k = 5, m29326mv = {1, 8, 0}, m29328xi = 49, m29329xs = "kotlin/comparisons/UComparisonsKt")
/* loaded from: classes4.dex */
public class UComparisonsKt___UComparisonsKt {
    /* renamed from: maxOf-J1ME1BU, reason: not valid java name */
    public static final int m33397maxOfJ1ME1BU(int i2, int i3) {
        int compare;
        compare = Integer.compare(i2 ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE);
        return compare >= 0 ? i2 : i3;
    }

    /* renamed from: maxOf-eb3DHEI, reason: not valid java name */
    public static final long m33405maxOfeb3DHEI(long j2, long j3) {
        int compare;
        compare = Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE);
        return compare >= 0 ? j2 : j3;
    }

    /* renamed from: maxOf-Kr8caGY, reason: not valid java name */
    public static final byte m33398maxOfKr8caGY(byte b2, byte b3) {
        return Intrinsics.compare(b2 & 255, b3 & 255) >= 0 ? b2 : b3;
    }

    /* renamed from: maxOf-5PvTz6A, reason: not valid java name */
    public static final short m33396maxOf5PvTz6A(short s2, short s3) {
        return Intrinsics.compare(s2 & UShort.MAX_VALUE, 65535 & s3) >= 0 ? s2 : s3;
    }

    /* renamed from: maxOf-WZ9TVnA, reason: not valid java name */
    private static final int m33402maxOfWZ9TVnA(int i2, int i3, int i4) {
        return UComparisonsKt.m33397maxOfJ1ME1BU(i2, UComparisonsKt.m33397maxOfJ1ME1BU(i3, i4));
    }

    /* renamed from: maxOf-sambcqE, reason: not valid java name */
    private static final long m33406maxOfsambcqE(long j2, long j3, long j4) {
        return UComparisonsKt.m33405maxOfeb3DHEI(j2, UComparisonsKt.m33405maxOfeb3DHEI(j3, j4));
    }

    /* renamed from: maxOf-b33U2AM, reason: not valid java name */
    private static final byte m33404maxOfb33U2AM(byte b2, byte b3, byte b4) {
        return UComparisonsKt.m33398maxOfKr8caGY(b2, UComparisonsKt.m33398maxOfKr8caGY(b3, b4));
    }

    /* renamed from: maxOf-VKSA0NQ, reason: not valid java name */
    private static final short m33401maxOfVKSA0NQ(short s2, short s3, short s4) {
        return UComparisonsKt.m33396maxOf5PvTz6A(s2, UComparisonsKt.m33396maxOf5PvTz6A(s3, s4));
    }

    /* renamed from: maxOf-Md2H83M, reason: not valid java name */
    public static final int m33399maxOfMd2H83M(int i2, int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32359getSizeimpl = UIntArray.m32359getSizeimpl(other);
        for (int i3 = 0; i3 < m32359getSizeimpl; i3++) {
            i2 = UComparisonsKt.m33397maxOfJ1ME1BU(i2, UIntArray.m32358getpVg5ArA(other, i3));
        }
        return i2;
    }

    /* renamed from: maxOf-R03FKyM, reason: not valid java name */
    public static final long m33400maxOfR03FKyM(long j2, long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32438getSizeimpl = ULongArray.m32438getSizeimpl(other);
        for (int i2 = 0; i2 < m32438getSizeimpl; i2++) {
            j2 = UComparisonsKt.m33405maxOfeb3DHEI(j2, ULongArray.m32437getsVKNKU(other, i2));
        }
        return j2;
    }

    /* renamed from: maxOf-Wr6uiD8, reason: not valid java name */
    public static final byte m33403maxOfWr6uiD8(byte b2, byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32280getSizeimpl = UByteArray.m32280getSizeimpl(other);
        for (int i2 = 0; i2 < m32280getSizeimpl; i2++) {
            b2 = UComparisonsKt.m33398maxOfKr8caGY(b2, UByteArray.m32279getw2LRezQ(other, i2));
        }
        return b2;
    }

    /* renamed from: maxOf-t1qELG4, reason: not valid java name */
    public static final short m33407maxOft1qELG4(short s2, short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32543getSizeimpl = UShortArray.m32543getSizeimpl(other);
        for (int i2 = 0; i2 < m32543getSizeimpl; i2++) {
            s2 = UComparisonsKt.m33396maxOf5PvTz6A(s2, UShortArray.m32542getMh2AYeg(other, i2));
        }
        return s2;
    }

    /* renamed from: minOf-J1ME1BU, reason: not valid java name */
    public static final int m33409minOfJ1ME1BU(int i2, int i3) {
        int compare;
        compare = Integer.compare(i2 ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE);
        return compare <= 0 ? i2 : i3;
    }

    /* renamed from: minOf-eb3DHEI, reason: not valid java name */
    public static final long m33417minOfeb3DHEI(long j2, long j3) {
        int compare;
        compare = Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE);
        return compare <= 0 ? j2 : j3;
    }

    /* renamed from: minOf-Kr8caGY, reason: not valid java name */
    public static final byte m33410minOfKr8caGY(byte b2, byte b3) {
        return Intrinsics.compare(b2 & 255, b3 & 255) <= 0 ? b2 : b3;
    }

    /* renamed from: minOf-5PvTz6A, reason: not valid java name */
    public static final short m33408minOf5PvTz6A(short s2, short s3) {
        return Intrinsics.compare(s2 & UShort.MAX_VALUE, 65535 & s3) <= 0 ? s2 : s3;
    }

    /* renamed from: minOf-WZ9TVnA, reason: not valid java name */
    private static final int m33414minOfWZ9TVnA(int i2, int i3, int i4) {
        return UComparisonsKt.m33409minOfJ1ME1BU(i2, UComparisonsKt.m33409minOfJ1ME1BU(i3, i4));
    }

    /* renamed from: minOf-sambcqE, reason: not valid java name */
    private static final long m33418minOfsambcqE(long j2, long j3, long j4) {
        return UComparisonsKt.m33417minOfeb3DHEI(j2, UComparisonsKt.m33417minOfeb3DHEI(j3, j4));
    }

    /* renamed from: minOf-b33U2AM, reason: not valid java name */
    private static final byte m33416minOfb33U2AM(byte b2, byte b3, byte b4) {
        return UComparisonsKt.m33410minOfKr8caGY(b2, UComparisonsKt.m33410minOfKr8caGY(b3, b4));
    }

    /* renamed from: minOf-VKSA0NQ, reason: not valid java name */
    private static final short m33413minOfVKSA0NQ(short s2, short s3, short s4) {
        return UComparisonsKt.m33408minOf5PvTz6A(s2, UComparisonsKt.m33408minOf5PvTz6A(s3, s4));
    }

    /* renamed from: minOf-Md2H83M, reason: not valid java name */
    public static final int m33411minOfMd2H83M(int i2, int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32359getSizeimpl = UIntArray.m32359getSizeimpl(other);
        for (int i3 = 0; i3 < m32359getSizeimpl; i3++) {
            i2 = UComparisonsKt.m33409minOfJ1ME1BU(i2, UIntArray.m32358getpVg5ArA(other, i3));
        }
        return i2;
    }

    /* renamed from: minOf-R03FKyM, reason: not valid java name */
    public static final long m33412minOfR03FKyM(long j2, long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32438getSizeimpl = ULongArray.m32438getSizeimpl(other);
        for (int i2 = 0; i2 < m32438getSizeimpl; i2++) {
            j2 = UComparisonsKt.m33417minOfeb3DHEI(j2, ULongArray.m32437getsVKNKU(other, i2));
        }
        return j2;
    }

    /* renamed from: minOf-Wr6uiD8, reason: not valid java name */
    public static final byte m33415minOfWr6uiD8(byte b2, byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32280getSizeimpl = UByteArray.m32280getSizeimpl(other);
        for (int i2 = 0; i2 < m32280getSizeimpl; i2++) {
            b2 = UComparisonsKt.m33410minOfKr8caGY(b2, UByteArray.m32279getw2LRezQ(other, i2));
        }
        return b2;
    }

    /* renamed from: minOf-t1qELG4, reason: not valid java name */
    public static final short m33419minOft1qELG4(short s2, short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int m32543getSizeimpl = UShortArray.m32543getSizeimpl(other);
        for (int i2 = 0; i2 < m32543getSizeimpl; i2++) {
            s2 = UComparisonsKt.m33408minOf5PvTz6A(s2, UShortArray.m32542getMh2AYeg(other, i2));
        }
        return s2;
    }
}
