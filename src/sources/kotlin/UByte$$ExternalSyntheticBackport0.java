package kotlin;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class UByte$$ExternalSyntheticBackport0 {
    /* renamed from: m */
    public static /* synthetic */ int m29332m(double d2) {
        long doubleToLongBits = Double.doubleToLongBits(d2);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    /* renamed from: m */
    public static /* synthetic */ int m29333m(int i2, int i3) {
        return (int) ((i2 & 4294967295L) % (i3 & 4294967295L));
    }

    /* renamed from: m */
    public static /* synthetic */ int m29334m(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    /* renamed from: m */
    public static /* synthetic */ int m29336m(boolean z) {
        return z ? 1231 : 1237;
    }

    /* renamed from: m */
    public static /* synthetic */ long m29337m(long j2, long j3) {
        if (j3 < 0) {
            return (j2 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j3) ? j2 : j2 - j3;
        }
        if (j2 >= 0) {
            return j2 % j3;
        }
        long j4 = j2 - ((((j2 >>> 1) / j3) << 1) * j3);
        if ((j4 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j3)) {
            j3 = 0;
        }
        return j4 - j3;
    }

    /* renamed from: m */
    public static /* synthetic */ String m29339m(int i2, int i3) {
        return Long.toString(i2 & 4294967295L, i3);
    }

    /* renamed from: m */
    public static /* synthetic */ String m29341m(long j2, int i2) {
        if (j2 == 0) {
            return "0";
        }
        if (j2 > 0) {
            return Long.toString(j2, i2);
        }
        if (i2 < 2 || i2 > 36) {
            i2 = 10;
        }
        int i3 = 64;
        char[] cArr = new char[64];
        int i4 = i2 - 1;
        if ((i2 & i4) == 0) {
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i2);
            do {
                i3--;
                cArr[i3] = Character.forDigit(((int) j2) & i4, i2);
                j2 >>>= numberOfTrailingZeros;
            } while (j2 != 0);
        } else {
            long m$1 = (i2 & 1) == 0 ? (j2 >>> 1) / (i2 >>> 1) : m$1(j2, i2);
            long j3 = i2;
            cArr[63] = Character.forDigit((int) (j2 - (m$1 * j3)), i2);
            i3 = 63;
            while (m$1 > 0) {
                i3--;
                cArr[i3] = Character.forDigit((int) (m$1 % j3), i2);
                m$1 /= j3;
            }
        }
        return new String(cArr, i3, 64 - i3);
    }

    /* renamed from: m */
    public static /* synthetic */ String m29342m(CharSequence charSequence, Iterable iterable) {
        if (charSequence == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append(charSequence);
            }
        }
        return sb.toString();
    }

    /* renamed from: m */
    public static /* synthetic */ boolean m29343m(Object obj) {
        return obj == null;
    }

    /* renamed from: m */
    public static /* synthetic */ boolean m29344m(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static /* synthetic */ boolean m29345m(AtomicReferenceArray atomicReferenceArray, int i2, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
            if (atomicReferenceArray.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static /* synthetic */ boolean m29346m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, Object obj2, Object obj3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, obj2, obj3)) {
            if (atomicReferenceFieldUpdater.get(obj) != obj2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static /* synthetic */ boolean m29347m(Unsafe unsafe, Object obj, long j2, Object obj2, Object obj3) {
        while (!unsafe.compareAndSwapObject(obj, j2, obj2, obj3)) {
            if (unsafe.getObject(obj, j2) != obj2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int m$1(int i2, int i3) {
        return (int) ((i2 & 4294967295L) / (i3 & 4294967295L));
    }

    public static /* synthetic */ long m$1(long j2, long j3) {
        if (j3 < 0) {
            return (j2 ^ Long.MIN_VALUE) < (j3 ^ Long.MIN_VALUE) ? 0L : 1L;
        }
        if (j2 >= 0) {
            return j2 / j3;
        }
        long j4 = ((j2 >>> 1) / j3) << 1;
        return j4 + (((j2 - (j4 * j3)) ^ Long.MIN_VALUE) < (j3 ^ Long.MIN_VALUE) ? 0 : 1);
    }

    public static /* synthetic */ String m$1(long j2, int i2) {
        if (j2 == 0) {
            return "0";
        }
        if (j2 > 0) {
            return Long.toString(j2, i2);
        }
        if (i2 < 2 || i2 > 36) {
            i2 = 10;
        }
        int i3 = 64;
        char[] cArr = new char[64];
        int i4 = i2 - 1;
        if ((i2 & i4) == 0) {
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i2);
            do {
                i3--;
                cArr[i3] = Character.forDigit(((int) j2) & i4, i2);
                j2 >>>= numberOfTrailingZeros;
            } while (j2 != 0);
        } else {
            long m$1 = (i2 & 1) == 0 ? (j2 >>> 1) / (i2 >>> 1) : m$1(j2, i2);
            long j3 = i2;
            cArr[63] = Character.forDigit((int) (j2 - (m$1 * j3)), i2);
            i3 = 63;
            while (m$1 > 0) {
                i3--;
                cArr[i3] = Character.forDigit((int) (m$1 % j3), i2);
                m$1 /= j3;
            }
        }
        return new String(cArr, i3, 64 - i3);
    }
}
