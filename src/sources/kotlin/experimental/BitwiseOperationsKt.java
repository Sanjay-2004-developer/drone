package kotlin.experimental;

import kotlin.Metadata;

/* compiled from: bitwiseOperations.kt */
@Metadata(m29323d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u0015\u0010\u0000\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\f\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0001H\u0087\b\u001a\r\u0010\u0004\u001a\u00020\u0003*\u00020\u0003H\u0087\b\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u0015\u0010\u0005\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\f\u001a\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u0015\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\f¨\u0006\u0007"}, m29324d2 = {"and", "", "other", "", "inv", "or", "xor", "kotlin-stdlib"}, m29325k = 2, m29326mv = {1, 8, 0}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class BitwiseOperationsKt {
    private static final byte and(byte b2, byte b3) {
        return (byte) (b2 & b3);
    }

    private static final short and(short s2, short s3) {
        return (short) (s2 & s3);
    }

    private static final byte inv(byte b2) {
        return (byte) (~b2);
    }

    private static final short inv(short s2) {
        return (short) (~s2);
    }

    /* renamed from: or */
    private static final byte m29356or(byte b2, byte b3) {
        return (byte) (b2 | b3);
    }

    /* renamed from: or */
    private static final short m29357or(short s2, short s3) {
        return (short) (s2 | s3);
    }

    private static final byte xor(byte b2, byte b3) {
        return (byte) (b2 ^ b3);
    }

    private static final short xor(short s2, short s3) {
        return (short) (s2 ^ s3);
    }
}
