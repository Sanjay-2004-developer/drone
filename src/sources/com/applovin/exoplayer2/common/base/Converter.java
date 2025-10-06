package com.applovin.exoplayer2.common.base;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
public abstract class Converter<A, B> implements Function<A, B> {
    private final boolean handleNullAutomatically;

    @LazyInit
    @MonotonicNonNullDecl
    private transient Converter<B, A> reverse;

    protected abstract A doBackward(B b2);

    protected abstract B doForward(A a2);

    protected Converter() {
        this(true);
    }

    Converter(boolean z) {
        this.handleNullAutomatically = z;
    }

    @NullableDecl
    public final B convert(@NullableDecl A a2) {
        return correctedDoForward(a2);
    }

    @NullableDecl
    B correctedDoForward(@NullableDecl A a2) {
        if (!this.handleNullAutomatically) {
            return doForward(a2);
        }
        if (a2 == null) {
            return null;
        }
        return (B) Preconditions.checkNotNull(doForward(a2));
    }

    @NullableDecl
    A correctedDoBackward(@NullableDecl B b2) {
        if (!this.handleNullAutomatically) {
            return doBackward(b2);
        }
        if (b2 == null) {
            return null;
        }
        return (A) Preconditions.checkNotNull(doBackward(b2));
    }

    public Iterable<B> convertAll(final Iterable<? extends A> iterable) {
        Preconditions.checkNotNull(iterable, "fromIterable");
        return new Iterable<B>() { // from class: com.applovin.exoplayer2.common.base.Converter.1
            @Override // java.lang.Iterable
            public Iterator<B> iterator() {
                return new Iterator<B>() { // from class: com.applovin.exoplayer2.common.base.Converter.1.1

                    /* renamed from: om */
                    private final Iterator<? extends A> f2557om;

                    {
                        this.f2557om = iterable.iterator();
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.f2557om.hasNext();
                    }

                    @Override // java.util.Iterator
                    public B next() {
                        return (B) Converter.this.convert(this.f2557om.next());
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        this.f2557om.remove();
                    }
                };
            }
        };
    }

    public Converter<B, A> reverse() {
        Converter<B, A> converter = this.reverse;
        if (converter != null) {
            return converter;
        }
        C1035d c1035d = new C1035d(this);
        this.reverse = c1035d;
        return c1035d;
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Converter$d */
    private static final class C1035d<A, B> extends Converter<B, A> implements Serializable {

        /* renamed from: ou */
        final Converter<A, B> f2564ou;

        C1035d(Converter<A, B> converter) {
            this.f2564ou = converter;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected A doForward(B b2) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected B doBackward(A a2) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        @NullableDecl
        A correctedDoForward(@NullableDecl B b2) {
            return this.f2564ou.correctedDoBackward(b2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        @NullableDecl
        B correctedDoBackward(@NullableDecl A a2) {
            return this.f2564ou.correctedDoForward(a2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        public Converter<A, B> reverse() {
            return this.f2564ou;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(@NullableDecl Object obj) {
            if (obj instanceof C1035d) {
                return this.f2564ou.equals(((C1035d) obj).f2564ou);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f2564ou.hashCode();
        }

        public String toString() {
            return this.f2564ou + ".reverse()";
        }
    }

    public final <C> Converter<A, C> andThen(Converter<B, C> converter) {
        return doAndThen(converter);
    }

    <C> Converter<A, C> doAndThen(Converter<B, C> converter) {
        return new C1032a(this, (Converter) Preconditions.checkNotNull(converter));
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Converter$a */
    private static final class C1032a<A, B, C> extends Converter<A, C> implements Serializable {

        /* renamed from: op */
        final Converter<A, B> f2559op;

        /* renamed from: oq */
        final Converter<B, C> f2560oq;

        C1032a(Converter<A, B> converter, Converter<B, C> converter2) {
            this.f2559op = converter;
            this.f2560oq = converter2;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected C doForward(A a2) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected A doBackward(C c2) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        @NullableDecl
        C correctedDoForward(@NullableDecl A a2) {
            return (C) this.f2560oq.correctedDoForward(this.f2559op.correctedDoForward(a2));
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        @NullableDecl
        A correctedDoBackward(@NullableDecl C c2) {
            return (A) this.f2559op.correctedDoBackward(this.f2560oq.correctedDoBackward(c2));
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(@NullableDecl Object obj) {
            if (!(obj instanceof C1032a)) {
                return false;
            }
            C1032a c1032a = (C1032a) obj;
            return this.f2559op.equals(c1032a.f2559op) && this.f2560oq.equals(c1032a.f2560oq);
        }

        public int hashCode() {
            return (this.f2559op.hashCode() * 31) + this.f2560oq.hashCode();
        }

        public String toString() {
            return this.f2559op + ".andThen(" + this.f2560oq + ")";
        }
    }

    @Override // com.applovin.exoplayer2.common.base.Function
    @NullableDecl
    @Deprecated
    public final B apply(@NullableDecl A a2) {
        return convert(a2);
    }

    @Override // com.applovin.exoplayer2.common.base.Function
    public boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    public static <A, B> Converter<A, B> from(Function<? super A, ? extends B> function, Function<? super B, ? extends A> function2) {
        return new C1033b(function, function2);
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Converter$b */
    private static final class C1033b<A, B> extends Converter<A, B> implements Serializable {

        /* renamed from: or */
        private final Function<? super A, ? extends B> f2561or;

        /* renamed from: os */
        private final Function<? super B, ? extends A> f2562os;

        private C1033b(Function<? super A, ? extends B> function, Function<? super B, ? extends A> function2) {
            this.f2561or = (Function) Preconditions.checkNotNull(function);
            this.f2562os = (Function) Preconditions.checkNotNull(function2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected B doForward(A a2) {
            return this.f2561or.apply(a2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected A doBackward(B b2) {
            return this.f2562os.apply(b2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(@NullableDecl Object obj) {
            if (!(obj instanceof C1033b)) {
                return false;
            }
            C1033b c1033b = (C1033b) obj;
            return this.f2561or.equals(c1033b.f2561or) && this.f2562os.equals(c1033b.f2562os);
        }

        public int hashCode() {
            return (this.f2561or.hashCode() * 31) + this.f2562os.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.f2561or + ", " + this.f2562os + ")";
        }
    }

    public static <T> Converter<T, T> identity() {
        return C1034c.f2563ot;
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Converter$c */
    private static final class C1034c<T> extends Converter<T, T> implements Serializable {

        /* renamed from: ot */
        static final C1034c f2563ot = new C1034c();

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected T doBackward(T t) {
            return t;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected T doForward(T t) {
            return t;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        /* renamed from: eY, reason: merged with bridge method [inline-methods] */
        public C1034c<T> reverse() {
            return this;
        }

        public String toString() {
            return "Converter.identity()";
        }

        private C1034c() {
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        <S> Converter<T, S> doAndThen(Converter<T, S> converter) {
            return (Converter) Preconditions.checkNotNull(converter, "otherConverter");
        }
    }
}
