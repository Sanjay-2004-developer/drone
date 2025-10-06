package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.NoSuchElementException;

/* renamed from: com.applovin.exoplayer2.common.a.a */
/* loaded from: classes.dex */
abstract class AbstractC0949a<E> extends AbstractC0974ay<E> {

    /* renamed from: oW */
    private final int f2330oW;

    /* renamed from: oX */
    private int f2331oX;

    protected abstract E get(int i2);

    protected AbstractC0949a(int i2, int i3) {
        Preconditions.checkPositionIndex(i3, i2);
        this.f2330oW = i2;
        this.f2331oX = i3;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f2331oX < this.f2330oW;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2331oX;
        this.f2331oX = i2 + 1;
        return get(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2331oX;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2331oX > 0;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2331oX - 1;
        this.f2331oX = i2;
        return get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2331oX - 1;
    }
}
