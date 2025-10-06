package com.applovin.exoplayer2.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.base.b */
/* loaded from: classes.dex */
abstract class AbstractC1060b<T> implements Iterator<T> {

    /* renamed from: nA */
    private a f2597nA = a.NOT_READY;

    /* renamed from: nB */
    @NullableDecl
    private T f2598nB;

    /* renamed from: com.applovin.exoplayer2.common.base.b$a */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: eT */
    protected abstract T mo3612eT();

    protected AbstractC1060b() {
    }

    @NullableDecl
    /* renamed from: eU */
    protected final T m3632eU() {
        this.f2597nA = a.DONE;
        return null;
    }

    /* renamed from: com.applovin.exoplayer2.common.base.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: nC */
        static final /* synthetic */ int[] f2599nC;

        static {
            int[] iArr = new int[a.values().length];
            f2599nC = iArr;
            try {
                iArr[a.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2599nC[a.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.checkState(this.f2597nA != a.FAILED);
        int i2 = AnonymousClass1.f2599nC[this.f2597nA.ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 != 2) {
            return m3631eV();
        }
        return false;
    }

    /* renamed from: eV */
    private boolean m3631eV() {
        this.f2597nA = a.FAILED;
        this.f2598nB = mo3612eT();
        if (this.f2597nA == a.DONE) {
            return false;
        }
        this.f2597nA = a.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2597nA = a.NOT_READY;
        T t = this.f2598nB;
        this.f2598nB = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
