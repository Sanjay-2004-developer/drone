package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import com.ironsource.sdk.constants.C7198a;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.y */
/* loaded from: classes.dex */
public final class C0998y {
    /* renamed from: gB */
    static <T> AbstractC0973ax<T> m3582gB() {
        return m3583gC();
    }

    /* renamed from: gC */
    static <T> AbstractC0974ay<T> m3583gC() {
        return (AbstractC0974ay<T>) a.f2502qz;
    }

    /* renamed from: com.applovin.exoplayer2.common.a.y$b */
    private enum b implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            C0983j.m3451I(false);
        }
    }

    /* renamed from: gD */
    static <T> Iterator<T> m3584gD() {
        return b.INSTANCE;
    }

    /* renamed from: a */
    public static boolean m3576a(Iterator<?> it, Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m3577a(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equal(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* renamed from: b */
    public static String m3578b(Iterator<?> it) {
        StringBuilder sb = new StringBuilder(C7198a.i.f17667d);
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    /* renamed from: a */
    public static <T> boolean m3575a(Collection<T> collection, Iterator<? extends T> it) {
        Preconditions.checkNotNull(collection);
        Preconditions.checkNotNull(it);
        boolean z = false;
        while (it.hasNext()) {
            z |= collection.add(it.next());
        }
        return z;
    }

    @NullableDecl
    /* renamed from: a */
    public static <T> T m3574a(Iterator<? extends T> it, @NullableDecl T t) {
        return it.hasNext() ? it.next() : t;
    }

    /* renamed from: c */
    public static <T> T m3579c(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @NullableDecl
    /* renamed from: d */
    static <T> T m3580d(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    /* renamed from: e */
    static void m3581e(Iterator<?> it) {
        Preconditions.checkNotNull(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.y$a */
    private static final class a<T> extends AbstractC0949a<T> {

        /* renamed from: qz */
        static final AbstractC0974ay<Object> f2502qz = new a(new Object[0], 0, 0, 0);

        /* renamed from: oU */
        private final int f2503oU;

        /* renamed from: qA */
        private final T[] f2504qA;

        a(T[] tArr, int i2, int i3, int i4) {
            super(i3, i4);
            this.f2504qA = tArr;
            this.f2503oU = i2;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0949a
        protected T get(int i2) {
            return this.f2504qA[this.f2503oU + i2];
        }
    }

    /* renamed from: z */
    public static <T> AbstractC0973ax<T> m3585z(@NullableDecl final T t) {
        return new AbstractC0973ax<T>() { // from class: com.applovin.exoplayer2.common.a.y.1

            /* renamed from: qx */
            boolean f2500qx;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.f2500qx;
            }

            @Override // java.util.Iterator
            public T next() {
                if (this.f2500qx) {
                    throw new NoSuchElementException();
                }
                this.f2500qx = true;
                return (T) t;
            }
        };
    }
}
