package kotlin;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;

/* compiled from: UByte.kt */
@Metadata(m29323d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087@\u0018\u0000 v2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001vB\u0014\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\fø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0000H\u0097\nø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u0000H\u0087\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0005J\u001b\u0010\u001b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u000fJ\u001b\u0010\u001b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0012J\u001b\u0010\u001b\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\u001b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\b \u0010\u0018J\u001a\u0010!\u001a\u00020\"2\b\u0010\t\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b'\u0010\u000fJ\u001b\u0010&\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\bø\u0001\u0000¢\u0006\u0004\b(\u0010\u0012J\u001b\u0010&\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b)\u0010\u001fJ\u001b\u0010&\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\bø\u0001\u0000¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010+\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b,\u0010-J\u0016\u0010.\u001a\u00020\u0000H\u0087\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b/\u0010\u0005J\u0016\u00100\u001a\u00020\u0000H\u0087\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u0010\u0005J\u001b\u00102\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b3\u0010\u000fJ\u001b\u00102\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b4\u0010\u0012J\u001b\u00102\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b5\u0010\u001fJ\u001b\u00102\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\b6\u0010\u0018J\u001b\u00107\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b8\u0010\u000bJ\u001b\u00107\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\bø\u0001\u0000¢\u0006\u0004\b9\u0010\u0012J\u001b\u00107\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b:\u0010\u001fJ\u001b\u00107\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0016H\u0087\bø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\fø\u0001\u0000¢\u0006\u0004\b>\u0010\u000bJ\u001b\u0010?\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b@\u0010\u000fJ\u001b\u0010?\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\bA\u0010\u0012J\u001b\u0010?\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\bB\u0010\u001fJ\u001b\u0010?\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\bC\u0010\u0018J\u001b\u0010D\u001a\u00020E2\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\bF\u0010GJ\u001b\u0010H\u001a\u00020E2\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\bI\u0010GJ\u001b\u0010J\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\bK\u0010\u000fJ\u001b\u0010J\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\bL\u0010\u0012J\u001b\u0010J\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\bM\u0010\u001fJ\u001b\u0010J\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\bN\u0010\u0018J\u001b\u0010O\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\bP\u0010\u000fJ\u001b\u0010O\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\bQ\u0010\u0012J\u001b\u0010O\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\bR\u0010\u001fJ\u001b\u0010O\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\bS\u0010\u0018J\u0010\u0010T\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bU\u0010\u0005J\u0010\u0010V\u001a\u00020WH\u0087\b¢\u0006\u0004\bX\u0010YJ\u0010\u0010Z\u001a\u00020[H\u0087\b¢\u0006\u0004\b\\\u0010]J\u0010\u0010^\u001a\u00020\rH\u0087\b¢\u0006\u0004\b_\u0010-J\u0010\u0010`\u001a\u00020aH\u0087\b¢\u0006\u0004\bb\u0010cJ\u0010\u0010d\u001a\u00020eH\u0087\b¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020iH\u0016¢\u0006\u0004\bj\u0010kJ\u0016\u0010l\u001a\u00020\u0000H\u0087\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bm\u0010\u0005J\u0016\u0010n\u001a\u00020\u0010H\u0087\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bo\u0010-J\u0016\u0010p\u001a\u00020\u0013H\u0087\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bq\u0010cJ\u0016\u0010r\u001a\u00020\u0016H\u0087\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bs\u0010gJ\u001b\u0010t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\fø\u0001\u0000¢\u0006\u0004\bu\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u0092\u0001\u00020\u0003ø\u0001\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006w"}, m29324d2 = {"Lkotlin/UByte;", "", "data", "", "constructor-impl", "(B)B", "getData$annotations", "()V", "and", "other", "and-7apg3OU", "(BB)B", "compareTo", "", "compareTo-7apg3OU", "(BB)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(BI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(BJ)I", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(BS)I", "dec", "dec-w2LRezQ", TtmlNode.TAG_DIV, "div-7apg3OU", "div-WZ4Q5Ns", "div-VKZWuLQ", "(BJ)J", "div-xj2QHRw", "equals", "", "", "equals-impl", "(BLjava/lang/Object;)Z", "floorDiv", "floorDiv-7apg3OU", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "floorDiv-xj2QHRw", "hashCode", "hashCode-impl", "(B)I", "inc", "inc-w2LRezQ", "inv", "inv-w2LRezQ", "minus", "minus-7apg3OU", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "minus-xj2QHRw", "mod", "mod-7apg3OU", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "mod-xj2QHRw", "(BS)S", "or", "or-7apg3OU", "plus", "plus-7apg3OU", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "plus-xj2QHRw", "rangeTo", "Lkotlin/ranges/UIntRange;", "rangeTo-7apg3OU", "(BB)Lkotlin/ranges/UIntRange;", "rangeUntil", "rangeUntil-7apg3OU", "rem", "rem-7apg3OU", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "rem-xj2QHRw", "times", "times-7apg3OU", "times-WZ4Q5Ns", "times-VKZWuLQ", "times-xj2QHRw", "toByte", "toByte-impl", "toDouble", "", "toDouble-impl", "(B)D", "toFloat", "", "toFloat-impl", "(B)F", "toInt", "toInt-impl", "toLong", "", "toLong-impl", "(B)J", "toShort", "", "toShort-impl", "(B)S", "toString", "", "toString-impl", "(B)Ljava/lang/String;", "toUByte", "toUByte-w2LRezQ", "toUInt", "toUInt-pVg5ArA", "toULong", "toULong-s-VKNKU", "toUShort", "toUShort-Mh2AYeg", "xor", "xor-7apg3OU", "Companion", "kotlin-stdlib"}, m29325k = 1, m29326mv = {1, 8, 0}, m29328xi = 48)
@JvmInline
/* loaded from: classes4.dex */
public final class UByte implements Comparable<UByte> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final byte MAX_VALUE = -1;
    public static final byte MIN_VALUE = 0;
    public static final int SIZE_BITS = 8;
    public static final int SIZE_BYTES = 1;
    private final byte data;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UByte m32215boximpl(byte b2) {
        return new UByte(b2);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static byte m32221constructorimpl(byte b2) {
        return b2;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m32227equalsimpl(byte b2, Object obj) {
        return (obj instanceof UByte) && b2 == ((UByte) obj).getData();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m32228equalsimpl0(byte b2, byte b3) {
        return b2 == b3;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m32233hashCodeimpl(byte b2) {
        return b2;
    }

    /* renamed from: toByte-impl, reason: not valid java name */
    private static final byte m32259toByteimpl(byte b2) {
        return b2;
    }

    /* renamed from: toDouble-impl, reason: not valid java name */
    private static final double m32260toDoubleimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toFloat-impl, reason: not valid java name */
    private static final float m32261toFloatimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toInt-impl, reason: not valid java name */
    private static final int m32262toIntimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    private static final long m32263toLongimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toShort-impl, reason: not valid java name */
    private static final short m32264toShortimpl(byte b2) {
        return (short) (b2 & 255);
    }

    /* renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m32266toUBytew2LRezQ(byte b2) {
        return b2;
    }

    public boolean equals(Object obj) {
        return m32227equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m32233hashCodeimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ byte getData() {
        return this.data;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.compare(getData() & 255, uByte.getData() & 255);
    }

    private /* synthetic */ UByte(byte b2) {
        this.data = b2;
    }

    /* compiled from: UByte.kt */
    @Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u0004X\u0086Tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u00020\u0004X\u0086Tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\n"}, m29324d2 = {"Lkotlin/UByte$Companion;", "", "()V", "MAX_VALUE", "Lkotlin/UByte;", "B", "MIN_VALUE", "SIZE_BITS", "", "SIZE_BYTES", "kotlin-stdlib"}, m29325k = 1, m29326mv = {1, 8, 0}, m29328xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* renamed from: compareTo-7apg3OU, reason: not valid java name */
    private int m32216compareTo7apg3OU(byte b2) {
        return Intrinsics.compare(getData() & 255, b2 & 255);
    }

    /* renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static int m32217compareTo7apg3OU(byte b2, byte b3) {
        return Intrinsics.compare(b2 & 255, b3 & 255);
    }

    /* renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m32220compareToxj2QHRw(byte b2, short s2) {
        return Intrinsics.compare(b2 & 255, s2 & UShort.MAX_VALUE);
    }

    /* renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m32219compareToWZ4Q5Ns(byte b2, int i2) {
        int compare;
        compare = Integer.compare(UInt.m32298constructorimpl(b2 & 255) ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
        return compare;
    }

    /* renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m32218compareToVKZWuLQ(byte b2, long j2) {
        int compare;
        compare = Long.compare(ULong.m32377constructorimpl(b2 & 255) ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
        return compare;
    }

    /* renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m32245plus7apg3OU(byte b2, byte b3) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) + UInt.m32298constructorimpl(b3 & 255));
    }

    /* renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m32248plusxj2QHRw(byte b2, short s2) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) + UInt.m32298constructorimpl(s2 & UShort.MAX_VALUE));
    }

    /* renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m32247plusWZ4Q5Ns(byte b2, int i2) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) + i2);
    }

    /* renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m32246plusVKZWuLQ(byte b2, long j2) {
        return ULong.m32377constructorimpl(ULong.m32377constructorimpl(b2 & 255) + j2);
    }

    /* renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m32236minus7apg3OU(byte b2, byte b3) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) - UInt.m32298constructorimpl(b3 & 255));
    }

    /* renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m32239minusxj2QHRw(byte b2, short s2) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) - UInt.m32298constructorimpl(s2 & UShort.MAX_VALUE));
    }

    /* renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m32238minusWZ4Q5Ns(byte b2, int i2) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) - i2);
    }

    /* renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m32237minusVKZWuLQ(byte b2, long j2) {
        return ULong.m32377constructorimpl(ULong.m32377constructorimpl(b2 & 255) - j2);
    }

    /* renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m32255times7apg3OU(byte b2, byte b3) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) * UInt.m32298constructorimpl(b3 & 255));
    }

    /* renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m32258timesxj2QHRw(byte b2, short s2) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) * UInt.m32298constructorimpl(s2 & UShort.MAX_VALUE));
    }

    /* renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m32257timesWZ4Q5Ns(byte b2, int i2) {
        return UInt.m32298constructorimpl(UInt.m32298constructorimpl(b2 & 255) * i2);
    }

    /* renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m32256timesVKZWuLQ(byte b2, long j2) {
        return ULong.m32377constructorimpl(ULong.m32377constructorimpl(b2 & 255) * j2);
    }

    /* renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m32223div7apg3OU(byte b2, byte b3) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(b3 & 255));
    }

    /* renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m32226divxj2QHRw(byte b2, short s2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(s2 & UShort.MAX_VALUE));
    }

    /* renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m32225divWZ4Q5Ns(byte b2, int i2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m32298constructorimpl(b2 & 255), i2);
    }

    /* renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m32224divVKZWuLQ(byte b2, long j2) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m32377constructorimpl(b2 & 255), j2);
    }

    /* renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m32251rem7apg3OU(byte b2, byte b3) {
        return UByte$$ExternalSyntheticBackport0.m29333m(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(b3 & 255));
    }

    /* renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m32254remxj2QHRw(byte b2, short s2) {
        return UByte$$ExternalSyntheticBackport0.m29333m(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(s2 & UShort.MAX_VALUE));
    }

    /* renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m32253remWZ4Q5Ns(byte b2, int i2) {
        return UByte$$ExternalSyntheticBackport0.m29333m(UInt.m32298constructorimpl(b2 & 255), i2);
    }

    /* renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m32252remVKZWuLQ(byte b2, long j2) {
        return UByte$$ExternalSyntheticBackport0.m29337m(ULong.m32377constructorimpl(b2 & 255), j2);
    }

    /* renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m32229floorDiv7apg3OU(byte b2, byte b3) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(b3 & 255));
    }

    /* renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m32232floorDivxj2QHRw(byte b2, short s2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(s2 & UShort.MAX_VALUE));
    }

    /* renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m32231floorDivWZ4Q5Ns(byte b2, int i2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m32298constructorimpl(b2 & 255), i2);
    }

    /* renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m32230floorDivVKZWuLQ(byte b2, long j2) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m32377constructorimpl(b2 & 255), j2);
    }

    /* renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m32240mod7apg3OU(byte b2, byte b3) {
        return m32221constructorimpl((byte) UByte$$ExternalSyntheticBackport0.m29333m(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(b3 & 255)));
    }

    /* renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m32243modxj2QHRw(byte b2, short s2) {
        return UShort.m32484constructorimpl((short) UByte$$ExternalSyntheticBackport0.m29333m(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(s2 & UShort.MAX_VALUE)));
    }

    /* renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m32242modWZ4Q5Ns(byte b2, int i2) {
        return UByte$$ExternalSyntheticBackport0.m29333m(UInt.m32298constructorimpl(b2 & 255), i2);
    }

    /* renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m32241modVKZWuLQ(byte b2, long j2) {
        return UByte$$ExternalSyntheticBackport0.m29337m(ULong.m32377constructorimpl(b2 & 255), j2);
    }

    /* renamed from: inc-w2LRezQ, reason: not valid java name */
    private static final byte m32234incw2LRezQ(byte b2) {
        return m32221constructorimpl((byte) (b2 + 1));
    }

    /* renamed from: dec-w2LRezQ, reason: not valid java name */
    private static final byte m32222decw2LRezQ(byte b2) {
        return m32221constructorimpl((byte) (b2 - 1));
    }

    /* renamed from: rangeTo-7apg3OU, reason: not valid java name */
    private static final UIntRange m32249rangeTo7apg3OU(byte b2, byte b3) {
        return new UIntRange(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(b3 & 255), null);
    }

    /* renamed from: rangeUntil-7apg3OU, reason: not valid java name */
    private static final UIntRange m32250rangeUntil7apg3OU(byte b2, byte b3) {
        return URangesKt.m33483untilJ1ME1BU(UInt.m32298constructorimpl(b2 & 255), UInt.m32298constructorimpl(b3 & 255));
    }

    /* renamed from: and-7apg3OU, reason: not valid java name */
    private static final byte m32214and7apg3OU(byte b2, byte b3) {
        return m32221constructorimpl((byte) (b2 & b3));
    }

    /* renamed from: or-7apg3OU, reason: not valid java name */
    private static final byte m32244or7apg3OU(byte b2, byte b3) {
        return m32221constructorimpl((byte) (b2 | b3));
    }

    /* renamed from: xor-7apg3OU, reason: not valid java name */
    private static final byte m32270xor7apg3OU(byte b2, byte b3) {
        return m32221constructorimpl((byte) (b2 ^ b3));
    }

    /* renamed from: inv-w2LRezQ, reason: not valid java name */
    private static final byte m32235invw2LRezQ(byte b2) {
        return m32221constructorimpl((byte) (~b2));
    }

    /* renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m32269toUShortMh2AYeg(byte b2) {
        return UShort.m32484constructorimpl((short) (b2 & 255));
    }

    /* renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m32267toUIntpVg5ArA(byte b2) {
        return UInt.m32298constructorimpl(b2 & 255);
    }

    /* renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m32268toULongsVKNKU(byte b2) {
        return ULong.m32377constructorimpl(b2 & 255);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m32265toStringimpl(byte b2) {
        return String.valueOf(b2 & 255);
    }

    public String toString() {
        return m32265toStringimpl(this.data);
    }
}
