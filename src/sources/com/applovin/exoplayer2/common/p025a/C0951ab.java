package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.p025a.C0966aq;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.ab */
/* loaded from: classes.dex */
public final class C0951ab {

    /* renamed from: com.applovin.exoplayer2.common.a.ab$a */
    private enum a implements Function<Map.Entry<?, ?>, Object> {
        KEY { // from class: com.applovin.exoplayer2.common.a.ab.a.1
            @Override // com.applovin.exoplayer2.common.base.Function
            @NullableDecl
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.applovin.exoplayer2.common.a.ab.a.2
            @Override // com.applovin.exoplayer2.common.base.Function
            @NullableDecl
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }
    }

    /* renamed from: gF */
    static <K> Function<Map.Entry<K, ?>, K> m3311gF() {
        return a.KEY;
    }

    /* renamed from: gG */
    static <V> Function<Map.Entry<?, V>, V> m3312gG() {
        return a.VALUE;
    }

    /* renamed from: g */
    static <K, V> Iterator<K> m3310g(Iterator<Map.Entry<K, V>> it) {
        return new AbstractC0972aw<Map.Entry<K, V>, K>(it) { // from class: com.applovin.exoplayer2.common.a.ab.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.applovin.exoplayer2.common.p025a.AbstractC0972aw
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public K mo3316A(Map.Entry<K, V> entry) {
                return entry.getKey();
            }
        };
    }

    /* renamed from: h */
    static <K, V> Iterator<V> m3314h(Iterator<Map.Entry<K, V>> it) {
        return new AbstractC0972aw<Map.Entry<K, V>, V>(it) { // from class: com.applovin.exoplayer2.common.a.ab.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.applovin.exoplayer2.common.p025a.AbstractC0972aw
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public V mo3316A(Map.Entry<K, V> entry) {
                return entry.getValue();
            }
        };
    }

    /* renamed from: bl */
    static int m3307bl(int i2) {
        if (i2 < 3) {
            C0983j.m3452a(i2, "expectedSize");
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: gH */
    public static <K, V> IdentityHashMap<K, V> m3313gH() {
        return new IdentityHashMap<>();
    }

    /* renamed from: n */
    public static <K, V> Map.Entry<K, V> m3315n(@NullableDecl K k2, @NullableDecl V v) {
        return new C0991r(k2, v);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ab$e */
    static abstract class e<K, V> extends AbstractMap<K, V> {

        /* renamed from: pA */
        @MonotonicNonNullDecl
        private transient Set<K> f2337pA;

        /* renamed from: pB */
        @MonotonicNonNullDecl
        private transient Collection<V> f2338pB;

        /* renamed from: qG */
        @MonotonicNonNullDecl
        private transient Set<Map.Entry<K, V>> f2339qG;

        /* renamed from: fn */
        abstract Set<Map.Entry<K, V>> mo3326fn();

        e() {
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f2339qG;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> mo3326fn = mo3326fn();
            this.f2339qG = mo3326fn;
            return mo3326fn;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            Set<K> set = this.f2337pA;
            if (set != null) {
                return set;
            }
            Set<K> mo3431ft = mo3431ft();
            this.f2337pA = mo3431ft;
            return mo3431ft;
        }

        /* renamed from: fe */
        Set<K> mo3431ft() {
            return new c(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f2338pB;
            if (collection != null) {
                return collection;
            }
            Collection<V> m3325fg = m3325fg();
            this.f2338pB = m3325fg;
            return m3325fg;
        }

        /* renamed from: fg */
        Collection<V> m3325fg() {
            return new d(this);
        }
    }

    /* renamed from: a */
    static <V> V m3304a(Map<?, V> map, @NullableDecl Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: b */
    static boolean m3306b(Map<?, ?> map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: c */
    static <V> V m3308c(Map<?, V> map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: d */
    static boolean m3309d(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: b */
    static String m3305b(Map<?, ?> map) {
        StringBuilder m3455aS = C0984k.m3455aS(map.size());
        m3455aS.append(AbstractJsonLexerKt.BEGIN_OBJ);
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                m3455aS.append(", ");
            }
            m3455aS.append(entry.getKey());
            m3455aS.append('=');
            m3455aS.append(entry.getValue());
            z = false;
        }
        m3455aS.append(AbstractJsonLexerKt.END_OBJ);
        return m3455aS.toString();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ab$c */
    static class c<K, V> extends C0966aq.a<K> {

        /* renamed from: pf */
        final Map<K, V> f2335pf;

        c(Map<K, V> map) {
            this.f2335pf = (Map) Preconditions.checkNotNull(map);
        }

        /* renamed from: fo */
        Map<K, V> m3322fo() {
            return this.f2335pf;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C0951ab.m3310g(m3322fo().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m3322fo().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m3322fo().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m3322fo().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            m3322fo().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            m3322fo().clear();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ab$d */
    static class d<K, V> extends AbstractCollection<V> {

        /* renamed from: pf */
        final Map<K, V> f2336pf;

        d(Map<K, V> map) {
            this.f2336pf = (Map) Preconditions.checkNotNull(map);
        }

        /* renamed from: fo */
        final Map<K, V> m3323fo() {
            return this.f2336pf;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C0951ab.m3314h(m3323fo().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : m3323fo().entrySet()) {
                    if (Objects.equal(obj, entry.getValue())) {
                        m3323fo().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m3390gS = C0966aq.m3390gS();
                for (Map.Entry<K, V> entry : m3323fo().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m3390gS.add(entry.getKey());
                    }
                }
                return m3323fo().keySet().removeAll(m3390gS);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m3390gS = C0966aq.m3390gS();
                for (Map.Entry<K, V> entry : m3323fo().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        m3390gS.add(entry.getKey());
                    }
                }
                return m3323fo().keySet().retainAll(m3390gS);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m3323fo().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m3323fo().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return m3323fo().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m3323fo().clear();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ab$b */
    static abstract class b<K, V> extends C0966aq.a<Map.Entry<K, V>> {
        /* renamed from: fo */
        abstract Map<K, V> mo3321fo();

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo3321fo().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo3321fo().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object m3304a = C0951ab.m3304a(mo3321fo(), key);
            if (Objects.equal(m3304a, entry.getValue())) {
                return m3304a != null || mo3321fo().containsKey(key);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo3321fo().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj)) {
                return mo3321fo().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0966aq.a, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                return C0966aq.m3388a((Set<?>) this, collection.iterator());
            }
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0966aq.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet m3389bp = C0966aq.m3389bp(collection.size());
                for (Object obj : collection) {
                    if (contains(obj)) {
                        m3389bp.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo3321fo().keySet().retainAll(m3389bp);
            }
        }
    }
}
