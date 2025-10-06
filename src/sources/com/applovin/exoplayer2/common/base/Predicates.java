package com.applovin.exoplayer2.common.base;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
public final class Predicates {

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$g */
    enum EnumC1050g implements Predicate<Object> {
        ALWAYS_TRUE { // from class: com.applovin.exoplayer2.common.base.Predicates.g.1
            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(@NullableDecl Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.applovin.exoplayer2.common.base.Predicates.g.2
            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(@NullableDecl Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.applovin.exoplayer2.common.base.Predicates.g.3
            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(@NullableDecl Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.applovin.exoplayer2.common.base.Predicates.g.4
            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(@NullableDecl Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        /* renamed from: eZ */
        <T> Predicate<T> m3617eZ() {
            return this;
        }
    }

    private Predicates() {
    }

    public static <T> Predicate<T> alwaysTrue() {
        return EnumC1050g.ALWAYS_TRUE.m3617eZ();
    }

    public static <T> Predicate<T> alwaysFalse() {
        return EnumC1050g.ALWAYS_FALSE.m3617eZ();
    }

    public static <T> Predicate<T> isNull() {
        return EnumC1050g.IS_NULL.m3617eZ();
    }

    public static <T> Predicate<T> notNull() {
        return EnumC1050g.NOT_NULL.m3617eZ();
    }

    public static <T> Predicate<T> not(Predicate<T> predicate) {
        return new C1049f(predicate);
    }

    public static <T> Predicate<T> and(Iterable<? extends Predicate<? super T>> iterable) {
        return new C1044a(defensiveCopy(iterable));
    }

    @SafeVarargs
    public static <T> Predicate<T> and(Predicate<? super T>... predicateArr) {
        return new C1044a(defensiveCopy(predicateArr));
    }

    public static <T> Predicate<T> and(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        return new C1044a(asList((Predicate) Preconditions.checkNotNull(predicate), (Predicate) Preconditions.checkNotNull(predicate2)));
    }

    /* renamed from: or */
    public static <T> Predicate<T> m3615or(Iterable<? extends Predicate<? super T>> iterable) {
        return new C1051h(defensiveCopy(iterable));
    }

    @SafeVarargs
    /* renamed from: or */
    public static <T> Predicate<T> m3616or(Predicate<? super T>... predicateArr) {
        return new C1051h(defensiveCopy(predicateArr));
    }

    /* renamed from: or */
    public static <T> Predicate<T> m3614or(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        return new C1051h(asList((Predicate) Preconditions.checkNotNull(predicate), (Predicate) Preconditions.checkNotNull(predicate2)));
    }

    public static <T> Predicate<T> equalTo(@NullableDecl T t) {
        return t == null ? isNull() : new C1048e(t);
    }

    public static Predicate<Object> instanceOf(Class<?> cls) {
        return new C1047d(cls);
    }

    public static Predicate<Class<?>> subtypeOf(Class<?> cls) {
        return new C1052i(cls);
    }

    /* renamed from: in */
    public static <T> Predicate<T> m3613in(Collection<? extends T> collection) {
        return new C1046c(collection);
    }

    public static <A, B> Predicate<A> compose(Predicate<B> predicate, Function<A, ? extends B> function) {
        return new C1045b(predicate, function);
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$f */
    private static class C1049f<T> implements Predicate<T>, Serializable {

        /* renamed from: nP */
        final Predicate<T> f2579nP;

        C1049f(Predicate<T> predicate) {
            this.f2579nP = (Predicate) Preconditions.checkNotNull(predicate);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(@NullableDecl T t) {
            return !this.f2579nP.apply(t);
        }

        public int hashCode() {
            return ~this.f2579nP.hashCode();
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            if (obj instanceof C1049f) {
                return this.f2579nP.equals(((C1049f) obj).f2579nP);
            }
            return false;
        }

        public String toString() {
            return "Predicates.not(" + this.f2579nP + ")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$a */
    private static class C1044a<T> implements Predicate<T>, Serializable {

        /* renamed from: oD */
        private final List<? extends Predicate<? super T>> f2573oD;

        private C1044a(List<? extends Predicate<? super T>> list) {
            this.f2573oD = list;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(@NullableDecl T t) {
            for (int i2 = 0; i2 < this.f2573oD.size(); i2++) {
                if (!this.f2573oD.get(i2).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return this.f2573oD.hashCode() + 306654252;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            if (obj instanceof C1044a) {
                return this.f2573oD.equals(((C1044a) obj).f2573oD);
            }
            return false;
        }

        public String toString() {
            return Predicates.toStringHelper("and", this.f2573oD);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$h */
    private static class C1051h<T> implements Predicate<T>, Serializable {

        /* renamed from: oD */
        private final List<? extends Predicate<? super T>> f2585oD;

        private C1051h(List<? extends Predicate<? super T>> list) {
            this.f2585oD = list;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(@NullableDecl T t) {
            for (int i2 = 0; i2 < this.f2585oD.size(); i2++) {
                if (this.f2585oD.get(i2).apply(t)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f2585oD.hashCode() + 87855567;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            if (obj instanceof C1051h) {
                return this.f2585oD.equals(((C1051h) obj).f2585oD);
            }
            return false;
        }

        public String toString() {
            return Predicates.toStringHelper("or", this.f2585oD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toStringHelper(String str, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$e */
    private static class C1048e<T> implements Predicate<T>, Serializable {

        /* renamed from: ow */
        private final T f2578ow;

        private C1048e(T t) {
            this.f2578ow = t;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(T t) {
            return this.f2578ow.equals(t);
        }

        public int hashCode() {
            return this.f2578ow.hashCode();
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            if (obj instanceof C1048e) {
                return this.f2578ow.equals(((C1048e) obj).f2578ow);
            }
            return false;
        }

        public String toString() {
            return "Predicates.equalTo(" + this.f2578ow + ")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$d */
    private static class C1047d implements Predicate<Object>, Serializable {

        /* renamed from: oH */
        private final Class<?> f2577oH;

        private C1047d(Class<?> cls) {
            this.f2577oH = (Class) Preconditions.checkNotNull(cls);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(@NullableDecl Object obj) {
            return this.f2577oH.isInstance(obj);
        }

        public int hashCode() {
            return this.f2577oH.hashCode();
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            return (obj instanceof C1047d) && this.f2577oH == ((C1047d) obj).f2577oH;
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.f2577oH.getName() + ")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$i */
    private static class C1052i implements Predicate<Class<?>>, Serializable {

        /* renamed from: oH */
        private final Class<?> f2586oH;

        private C1052i(Class<?> cls) {
            this.f2586oH = (Class) Preconditions.checkNotNull(cls);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Class<?> cls) {
            return this.f2586oH.isAssignableFrom(cls);
        }

        public int hashCode() {
            return this.f2586oH.hashCode();
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            return (obj instanceof C1052i) && this.f2586oH == ((C1052i) obj).f2586oH;
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.f2586oH.getName() + ")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$c */
    private static class C1046c<T> implements Predicate<T>, Serializable {

        /* renamed from: oG */
        private final Collection<?> f2576oG;

        private C1046c(Collection<?> collection) {
            this.f2576oG = (Collection) Preconditions.checkNotNull(collection);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(@NullableDecl T t) {
            try {
                return this.f2576oG.contains(t);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            if (obj instanceof C1046c) {
                return this.f2576oG.equals(((C1046c) obj).f2576oG);
            }
            return false;
        }

        public int hashCode() {
            return this.f2576oG.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.f2576oG + ")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Predicates$b */
    private static class C1045b<A, B> implements Predicate<A>, Serializable {

        /* renamed from: oE */
        final Predicate<B> f2574oE;

        /* renamed from: oF */
        final Function<A, ? extends B> f2575oF;

        private C1045b(Predicate<B> predicate, Function<A, ? extends B> function) {
            this.f2574oE = (Predicate) Preconditions.checkNotNull(predicate);
            this.f2575oF = (Function) Preconditions.checkNotNull(function);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(@NullableDecl A a2) {
            return this.f2574oE.apply(this.f2575oF.apply(a2));
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(@NullableDecl Object obj) {
            if (!(obj instanceof C1045b)) {
                return false;
            }
            C1045b c1045b = (C1045b) obj;
            return this.f2575oF.equals(c1045b.f2575oF) && this.f2574oE.equals(c1045b.f2574oE);
        }

        public int hashCode() {
            return this.f2575oF.hashCode() ^ this.f2574oE.hashCode();
        }

        public String toString() {
            return this.f2574oE + "(" + this.f2575oF + ")";
        }
    }

    private static <T> List<Predicate<? super T>> asList(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        return Arrays.asList(predicate, predicate2);
    }

    private static <T> List<T> defensiveCopy(T... tArr) {
        return defensiveCopy(Arrays.asList(tArr));
    }

    static <T> List<T> defensiveCopy(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Preconditions.checkNotNull(it.next()));
        }
        return arrayList;
    }
}
