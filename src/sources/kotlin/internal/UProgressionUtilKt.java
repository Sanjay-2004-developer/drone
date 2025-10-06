package kotlin.internal;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.UInt;
import kotlin.ULong;

/* compiled from: UProgressionUtil.kt */
@Metadata(m29323d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a*\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m29324d2 = {"differenceModulo", "Lkotlin/UInt;", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", TtmlNode.END, "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, m29325k = 2, m29326mv = {1, 8, 0}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class UProgressionUtilKt {
    /* renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m33421differenceModuloWZ9TVnA(int i2, int i3, int i4) {
        int compare;
        int m29333m = UByte$$ExternalSyntheticBackport0.m29333m(i2, i4);
        int m29333m2 = UByte$$ExternalSyntheticBackport0.m29333m(i3, i4);
        compare = Integer.compare(m29333m ^ Integer.MIN_VALUE, m29333m2 ^ Integer.MIN_VALUE);
        int m32298constructorimpl = UInt.m32298constructorimpl(m29333m - m29333m2);
        return compare >= 0 ? m32298constructorimpl : UInt.m32298constructorimpl(m32298constructorimpl + i4);
    }

    /* renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m33422differenceModulosambcqE(long j2, long j3, long j4) {
        int compare;
        long m29337m = UByte$$ExternalSyntheticBackport0.m29337m(j2, j4);
        long m29337m2 = UByte$$ExternalSyntheticBackport0.m29337m(j3, j4);
        compare = Long.compare(m29337m ^ Long.MIN_VALUE, m29337m2 ^ Long.MIN_VALUE);
        long m32377constructorimpl = ULong.m32377constructorimpl(m29337m - m29337m2);
        return compare >= 0 ? m32377constructorimpl : ULong.m32377constructorimpl(m32377constructorimpl + j4);
    }

    /* renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m33424getProgressionLastElementNkh28Cs(int i2, int i3, int i4) {
        int compare;
        int compare2;
        if (i4 > 0) {
            compare2 = Integer.compare(i2 ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE);
            return compare2 >= 0 ? i3 : UInt.m32298constructorimpl(i3 - m33421differenceModuloWZ9TVnA(i3, i2, UInt.m32298constructorimpl(i4)));
        }
        if (i4 < 0) {
            compare = Integer.compare(i2 ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE);
            return compare <= 0 ? i3 : UInt.m32298constructorimpl(i3 + m33421differenceModuloWZ9TVnA(i2, i3, UInt.m32298constructorimpl(-i4)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m33423getProgressionLastElement7ftBX0g(long j2, long j3, long j4) {
        int compare;
        int compare2;
        if (j4 > 0) {
            compare2 = Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE);
            return compare2 >= 0 ? j3 : ULong.m32377constructorimpl(j3 - m33422differenceModulosambcqE(j3, j2, ULong.m32377constructorimpl(j4)));
        }
        if (j4 < 0) {
            compare = Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE);
            return compare <= 0 ? j3 : ULong.m32377constructorimpl(j3 + m33422differenceModulosambcqE(j2, j3, ULong.m32377constructorimpl(-j4)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
