package com.applovin.exoplayer2.common.p025a;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.x */
/* loaded from: classes.dex */
public final class C0997x {
    /* renamed from: c */
    public static String m3569c(Iterable<?> iterable) {
        return C0998y.m3578b(iterable.iterator());
    }

    /* renamed from: d */
    static Object[] m3570d(Iterable<?> iterable) {
        return m3571e(iterable).toArray();
    }

    /* renamed from: e */
    private static <E> Collection<E> m3571e(Iterable<E> iterable) {
        if (iterable instanceof Collection) {
            return (Collection) iterable;
        }
        return C0950aa.m3302f(iterable.iterator());
    }

    @NullableDecl
    /* renamed from: a */
    public static <T> T m3568a(Iterable<? extends T> iterable, @NullableDecl T t) {
        return (T) C0998y.m3574a(iterable.iterator(), t);
    }

    /* renamed from: f */
    public static <T> T m3572f(Iterable<T> iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return (T) m3573f(list);
        }
        return (T) C0998y.m3579c(iterable.iterator());
    }

    /* renamed from: f */
    private static <T> T m3573f(List<T> list) {
        return list.get(list.size() - 1);
    }
}
