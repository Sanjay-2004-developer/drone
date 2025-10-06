package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC0975b<T> extends AbstractC0973ax<T> {

    /* renamed from: nB */
    @NullableDecl
    private T f2384nB;

    /* renamed from: oY */
    private a f2385oY = a.NOT_READY;

    /* renamed from: com.applovin.exoplayer2.common.a.b$a */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: eT */
    protected abstract T mo3393eT();

    protected AbstractC0975b() {
    }

    /* renamed from: eU */
    protected final T m3398eU() {
        this.f2385oY = a.DONE;
        return null;
    }

    /* renamed from: com.applovin.exoplayer2.common.a.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: oZ */
        static final /* synthetic */ int[] f2386oZ;

        static {
            int[] iArr = new int[a.values().length];
            f2386oZ = iArr;
            try {
                iArr[a.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2386oZ[a.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.checkState(this.f2385oY != a.FAILED);
        int i2 = AnonymousClass1.f2386oZ[this.f2385oY.ordinal()];
        if (i2 == 1) {
            return false;
        }
        if (i2 != 2) {
            return m3397eV();
        }
        return true;
    }

    /* renamed from: eV */
    private boolean m3397eV() {
        this.f2385oY = a.FAILED;
        this.f2384nB = mo3393eT();
        if (this.f2385oY == a.DONE) {
            return false;
        }
        this.f2385oY = a.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2385oY = a.NOT_READY;
        T t = this.f2384nB;
        this.f2384nB = null;
        return t;
    }
}
