package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Function;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.ai */
/* loaded from: classes.dex */
public abstract class AbstractC0958ai<T> implements Comparator<T> {
    @Override // java.util.Comparator
    public abstract int compare(@NullableDecl T t, @NullableDecl T t2);

    /* renamed from: gP */
    public static <C extends Comparable> AbstractC0958ai<C> m3354gP() {
        return C0956ag.f2346qN;
    }

    /* renamed from: b */
    public static <T> AbstractC0958ai<T> m3353b(Comparator<T> comparator) {
        if (comparator instanceof AbstractC0958ai) {
            return (AbstractC0958ai) comparator;
        }
        return new C0986m(comparator);
    }

    protected AbstractC0958ai() {
    }

    /* renamed from: gO */
    public <S extends T> AbstractC0958ai<S> mo3348gO() {
        return new C0964ao(this);
    }

    /* renamed from: a */
    public <F> AbstractC0958ai<F> m3355a(Function<F, ? extends T> function) {
        return new C0982i(function, this);
    }

    /* renamed from: gQ */
    <T2 extends T> AbstractC0958ai<Map.Entry<T2, ?>> m3357gQ() {
        return (AbstractC0958ai<Map.Entry<T2, ?>>) m3355a(C0951ab.m3311gF());
    }

    /* renamed from: g */
    public <E extends T> AbstractC0992s<E> m3356g(Iterable<E> iterable) {
        return AbstractC0992s.m3508a(this, iterable);
    }
}
