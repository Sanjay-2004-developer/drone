package com.applovin.exoplayer2.common.base;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
public abstract class Equivalence<T> {
    protected abstract boolean doEquivalent(T t, T t2);

    protected abstract int doHash(T t);

    protected Equivalence() {
    }

    public final boolean equivalent(@NullableDecl T t, @NullableDecl T t2) {
        if (t == t2) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return doEquivalent(t, t2);
    }

    public final int hash(@NullableDecl T t) {
        if (t == null) {
            return 0;
        }
        return doHash(t);
    }

    public final <S extends T> Wrapper<S> wrap(@NullableDecl S s2) {
        return new Wrapper<>(s2);
    }

    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence<? super T> equivalence;

        @NullableDecl
        private final T reference;

        private Wrapper(Equivalence<? super T> equivalence, @NullableDecl T t) {
            this.equivalence = (Equivalence) Preconditions.checkNotNull(equivalence);
            this.reference = t;
        }

        @NullableDecl
        public T get() {
            return this.reference;
        }

        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) obj;
            if (this.equivalence.equals(wrapper.equivalence)) {
                return this.equivalence.equivalent(this.reference, wrapper.reference);
            }
            return false;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            return this.equivalence + ".wrap(" + this.reference + ")";
        }
    }

    public final Predicate<T> equivalentTo(@NullableDecl T t) {
        return new C1038b(this, t);
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Equivalence$b */
    private static final class C1038b<T> implements Predicate<T>, Serializable {
        private final Equivalence<T> equivalence;

        /* renamed from: ow */
        @NullableDecl
        private final T f2566ow;

        C1038b(Equivalence<T> equivalence, @NullableDecl T t) {
            this.equivalence = (Equivalence) Preconditions.checkNotNull(equivalence);
            this.f2566ow = t;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(@NullableDecl T t) {
            return this.equivalence.equivalent(t, this.f2566ow);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1038b)) {
                return false;
            }
            C1038b c1038b = (C1038b) obj;
            return this.equivalence.equals(c1038b.equivalence) && Objects.equal(this.f2566ow, c1038b.f2566ow);
        }

        public int hashCode() {
            return Objects.hashCode(this.equivalence, this.f2566ow);
        }

        public String toString() {
            return this.equivalence + ".equivalentTo(" + this.f2566ow + ")";
        }
    }

    public static Equivalence<Object> equals() {
        return C1037a.f2565ov;
    }

    public static Equivalence<Object> identity() {
        return C1039c.f2567ox;
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Equivalence$a */
    static final class C1037a extends Equivalence<Object> implements Serializable {

        /* renamed from: ov */
        static final C1037a f2565ov = new C1037a();

        C1037a() {
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected boolean doEquivalent(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected int doHash(Object obj) {
            return obj.hashCode();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Equivalence$c */
    static final class C1039c extends Equivalence<Object> implements Serializable {

        /* renamed from: ox */
        static final C1039c f2567ox = new C1039c();

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected boolean doEquivalent(Object obj, Object obj2) {
            return false;
        }

        C1039c() {
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected int doHash(Object obj) {
            return System.identityHashCode(obj);
        }
    }
}
