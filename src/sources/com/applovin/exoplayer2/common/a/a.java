package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
abstract class a<E> extends ay<E> {
    private final int oW;
    private int oX;

    protected abstract E get(int i2);

    protected a(int i2, int i3) {
        Preconditions.checkPositionIndex(i3, i2);
        this.oW = i2;
        this.oX = i3;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.oX < this.oW;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.oX;
        this.oX = i2 + 1;
        return get(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.oX;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.oX > 0;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.oX - 1;
        this.oX = i2;
        return get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.oX - 1;
    }
}
