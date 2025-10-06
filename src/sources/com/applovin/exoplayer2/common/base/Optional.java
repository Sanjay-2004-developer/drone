package com.applovin.exoplayer2.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public abstract Set<T> asSet();

    public abstract boolean equals(@NullableDecl Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    /* renamed from: or */
    public abstract Optional<T> mo3609or(Optional<? extends T> optional);

    /* renamed from: or */
    public abstract T mo3610or(Supplier<? extends T> supplier);

    /* renamed from: or */
    public abstract T mo3611or(T t);

    @NullableDecl
    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(Function<? super T, V> function);

    public static <T> Optional<T> absent() {
        return C1059a.m3630eS();
    }

    /* renamed from: of */
    public static <T> Optional<T> m3608of(T t) {
        return new C1062d(Preconditions.checkNotNull(t));
    }

    public static <T> Optional<T> fromNullable(@NullableDecl T t) {
        return t == null ? absent() : new C1062d(t);
    }

    Optional() {
    }

    public static <T> Iterable<T> presentInstances(final Iterable<? extends Optional<? extends T>> iterable) {
        Preconditions.checkNotNull(iterable);
        return new Iterable<T>() { // from class: com.applovin.exoplayer2.common.base.Optional.1
            @Override // java.lang.Iterable
            public Iterator<T> iterator() {
                return new AbstractC1060b<T>() { // from class: com.applovin.exoplayer2.common.base.Optional.1.1

                    /* renamed from: oB */
                    private final Iterator<? extends Optional<? extends T>> f2571oB;

                    {
                        this.f2571oB = (Iterator) Preconditions.checkNotNull(iterable.iterator());
                    }

                    @Override // com.applovin.exoplayer2.common.base.AbstractC1060b
                    /* renamed from: eT */
                    protected T mo3612eT() {
                        while (this.f2571oB.hasNext()) {
                            Optional<? extends T> next = this.f2571oB.next();
                            if (next.isPresent()) {
                                return next.get();
                            }
                        }
                        return m3632eU();
                    }
                };
            }
        };
    }
}
