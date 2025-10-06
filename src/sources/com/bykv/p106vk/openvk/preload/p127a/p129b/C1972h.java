package com.bykv.p106vk.openvk.preload.p127a.p129b;

import com.ironsource.sdk.constants.C7198a;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: LinkedTreeMap.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.h */
/* loaded from: classes.dex */
public final class C1972h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: f */
    static final /* synthetic */ boolean f6393f = true;

    /* renamed from: g */
    private static final Comparator<Comparable> f6394g = new Comparator<Comparable>() { // from class: com.bykv.vk.openvk.preload.a.b.h.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* renamed from: a */
    Comparator<? super K> f6395a;

    /* renamed from: b */
    d<K, V> f6396b;

    /* renamed from: c */
    int f6397c;

    /* renamed from: d */
    int f6398d;

    /* renamed from: e */
    final d<K, V> f6399e;

    /* renamed from: h */
    private C1972h<K, V>.a f6400h;

    /* renamed from: i */
    private C1972h<K, V>.b f6401i;

    public C1972h() {
        this(f6394g);
    }

    private C1972h(Comparator<? super K> comparator) {
        this.f6397c = 0;
        this.f6398d = 0;
        this.f6399e = new d<>();
        this.f6395a = comparator == null ? f6394g : comparator;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6397c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        d<K, V> m10834b = m10834b(obj);
        if (m10834b != null) {
            return m10834b.f6416g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return m10834b(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k2, V v) {
        if (k2 == null) {
            throw new NullPointerException("key == null");
        }
        d<K, V> m10831a = m10831a((C1972h<K, V>) k2, true);
        V v2 = m10831a.f6416g;
        m10831a.f6416g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f6396b = null;
        this.f6397c = 0;
        this.f6398d++;
        d<K, V> dVar = this.f6399e;
        dVar.f6414e = dVar;
        dVar.f6413d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d<K, V> m10837a = m10837a(obj);
        if (m10837a != null) {
            return m10837a.f6416g;
        }
        return null;
    }

    /* renamed from: a */
    private d<K, V> m10831a(K k2, boolean z) {
        int i2;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.f6395a;
        d<K, V> dVar2 = this.f6396b;
        if (dVar2 != null) {
            Comparable comparable = comparator == f6394g ? (Comparable) k2 : null;
            while (true) {
                if (comparable != null) {
                    i2 = comparable.compareTo(dVar2.f6415f);
                } else {
                    i2 = comparator.compare(k2, dVar2.f6415f);
                }
                if (i2 != 0) {
                    d<K, V> dVar3 = i2 < 0 ? dVar2.f6411b : dVar2.f6412c;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar2 = dVar3;
                } else {
                    return dVar2;
                }
            }
        } else {
            i2 = 0;
        }
        if (!z) {
            return null;
        }
        d<K, V> dVar4 = this.f6399e;
        if (dVar2 == null) {
            if (comparator == f6394g && !(k2 instanceof Comparable)) {
                throw new ClassCastException(k2.getClass().getName() + " is not Comparable");
            }
            dVar = new d<>(dVar2, k2, dVar4, dVar4.f6414e);
            this.f6396b = dVar;
        } else {
            dVar = new d<>(dVar2, k2, dVar4, dVar4.f6414e);
            if (i2 < 0) {
                dVar2.f6411b = dVar;
            } else {
                dVar2.f6412c = dVar;
            }
            m10836b(dVar2, true);
        }
        this.f6397c++;
        this.f6398d++;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private d<K, V> m10834b(Object obj) {
        if (obj != 0) {
            try {
                return m10831a((C1972h<K, V>) obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    final d<K, V> m10838a(Map.Entry<?, ?> entry) {
        d<K, V> m10834b = m10834b(entry.getKey());
        boolean z = false;
        if (m10834b != null) {
            V v = m10834b.f6416g;
            Object value = entry.getValue();
            if (v == value || (v != null && v.equals(value))) {
                z = true;
            }
        }
        if (z) {
            return m10834b;
        }
        return null;
    }

    /* renamed from: a */
    final void m10839a(d<K, V> dVar, boolean z) {
        int i2;
        if (z) {
            dVar.f6414e.f6413d = dVar.f6413d;
            dVar.f6413d.f6414e = dVar.f6414e;
        }
        d<K, V> dVar2 = dVar.f6411b;
        d<K, V> dVar3 = dVar.f6412c;
        d<K, V> dVar4 = dVar.f6410a;
        int i3 = 0;
        if (dVar2 != null && dVar3 != null) {
            if (dVar2.f6417h > dVar3.f6417h) {
                d<K, V> dVar5 = dVar2.f6412c;
                while (true) {
                    d<K, V> dVar6 = dVar5;
                    dVar3 = dVar2;
                    dVar2 = dVar6;
                    if (dVar2 == null) {
                        break;
                    } else {
                        dVar5 = dVar2.f6412c;
                    }
                }
            } else {
                while (true) {
                    d<K, V> dVar7 = dVar3.f6411b;
                    if (dVar7 == null) {
                        break;
                    } else {
                        dVar3 = dVar7;
                    }
                }
            }
            m10839a((d) dVar3, false);
            d<K, V> dVar8 = dVar.f6411b;
            if (dVar8 != null) {
                i2 = dVar8.f6417h;
                dVar3.f6411b = dVar8;
                dVar8.f6410a = dVar3;
                dVar.f6411b = null;
            } else {
                i2 = 0;
            }
            d<K, V> dVar9 = dVar.f6412c;
            if (dVar9 != null) {
                i3 = dVar9.f6417h;
                dVar3.f6412c = dVar9;
                dVar9.f6410a = dVar3;
                dVar.f6412c = null;
            }
            dVar3.f6417h = Math.max(i2, i3) + 1;
            m10833a(dVar, dVar3);
            return;
        }
        if (dVar2 != null) {
            m10833a(dVar, dVar2);
            dVar.f6411b = null;
        } else if (dVar3 != null) {
            m10833a(dVar, dVar3);
            dVar.f6412c = null;
        } else {
            m10833a(dVar, (d) null);
        }
        m10836b(dVar4, false);
        this.f6397c--;
        this.f6398d++;
    }

    /* renamed from: a */
    final d<K, V> m10837a(Object obj) {
        d<K, V> m10834b = m10834b(obj);
        if (m10834b != null) {
            m10839a((d) m10834b, true);
        }
        return m10834b;
    }

    /* renamed from: a */
    private void m10833a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.f6410a;
        dVar.f6410a = null;
        if (dVar2 != null) {
            dVar2.f6410a = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.f6411b == dVar) {
                dVar3.f6411b = dVar2;
                return;
            } else {
                if (!f6393f && dVar3.f6412c != dVar) {
                    throw new AssertionError();
                }
                dVar3.f6412c = dVar2;
                return;
            }
        }
        this.f6396b = dVar2;
    }

    /* renamed from: b */
    private void m10836b(d<K, V> dVar, boolean z) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f6411b;
            d<K, V> dVar3 = dVar.f6412c;
            int i2 = dVar2 != null ? dVar2.f6417h : 0;
            int i3 = dVar3 != null ? dVar3.f6417h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                d<K, V> dVar4 = dVar3.f6411b;
                d<K, V> dVar5 = dVar3.f6412c;
                int i5 = (dVar4 != null ? dVar4.f6417h : 0) - (dVar5 != null ? dVar5.f6417h : 0);
                if (i5 == -1 || (i5 == 0 && !z)) {
                    m10832a((d) dVar);
                } else {
                    if (!f6393f && i5 != 1) {
                        throw new AssertionError();
                    }
                    m10835b((d) dVar3);
                    m10832a((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                d<K, V> dVar6 = dVar2.f6411b;
                d<K, V> dVar7 = dVar2.f6412c;
                int i6 = (dVar6 != null ? dVar6.f6417h : 0) - (dVar7 != null ? dVar7.f6417h : 0);
                if (i6 == 1 || (i6 == 0 && !z)) {
                    m10835b((d) dVar);
                } else {
                    if (!f6393f && i6 != -1) {
                        throw new AssertionError();
                    }
                    m10832a((d) dVar2);
                    m10835b((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                dVar.f6417h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                if (!f6393f && i4 != -1 && i4 != 1) {
                    throw new AssertionError();
                }
                dVar.f6417h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            dVar = dVar.f6410a;
        }
    }

    /* renamed from: a */
    private void m10832a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f6411b;
        d<K, V> dVar3 = dVar.f6412c;
        d<K, V> dVar4 = dVar3.f6411b;
        d<K, V> dVar5 = dVar3.f6412c;
        dVar.f6412c = dVar4;
        if (dVar4 != null) {
            dVar4.f6410a = dVar;
        }
        m10833a(dVar, dVar3);
        dVar3.f6411b = dVar;
        dVar.f6410a = dVar3;
        dVar.f6417h = Math.max(dVar2 != null ? dVar2.f6417h : 0, dVar4 != null ? dVar4.f6417h : 0) + 1;
        dVar3.f6417h = Math.max(dVar.f6417h, dVar5 != null ? dVar5.f6417h : 0) + 1;
    }

    /* renamed from: b */
    private void m10835b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f6411b;
        d<K, V> dVar3 = dVar.f6412c;
        d<K, V> dVar4 = dVar2.f6411b;
        d<K, V> dVar5 = dVar2.f6412c;
        dVar.f6411b = dVar5;
        if (dVar5 != null) {
            dVar5.f6410a = dVar;
        }
        m10833a(dVar, dVar2);
        dVar2.f6412c = dVar;
        dVar.f6410a = dVar2;
        dVar.f6417h = Math.max(dVar3 != null ? dVar3.f6417h : 0, dVar5 != null ? dVar5.f6417h : 0) + 1;
        dVar2.f6417h = Math.max(dVar.f6417h, dVar4 != null ? dVar4.f6417h : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C1972h<K, V>.a aVar = this.f6400h;
        if (aVar != null) {
            return aVar;
        }
        C1972h<K, V>.a aVar2 = new a();
        this.f6400h = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        C1972h<K, V>.b bVar = this.f6401i;
        if (bVar != null) {
            return bVar;
        }
        C1972h<K, V>.b bVar2 = new b();
        this.f6401i = bVar2;
        return bVar2;
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.h$d */
    static final class d<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        d<K, V> f6410a;

        /* renamed from: b */
        d<K, V> f6411b;

        /* renamed from: c */
        d<K, V> f6412c;

        /* renamed from: d */
        d<K, V> f6413d;

        /* renamed from: e */
        d<K, V> f6414e;

        /* renamed from: f */
        final K f6415f;

        /* renamed from: g */
        V f6416g;

        /* renamed from: h */
        int f6417h;

        d() {
            this.f6415f = null;
            this.f6414e = this;
            this.f6413d = this;
        }

        d(d<K, V> dVar, K k2, d<K, V> dVar2, d<K, V> dVar3) {
            this.f6410a = dVar;
            this.f6415f = k2;
            this.f6417h = 1;
            this.f6413d = dVar2;
            this.f6414e = dVar3;
            dVar3.f6413d = this;
            dVar2.f6414e = this;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f6415f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f6416g;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = this.f6416g;
            this.f6416g = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k2 = this.f6415f;
                if (k2 != null ? k2.equals(entry.getKey()) : entry.getKey() == null) {
                    V v = this.f6416g;
                    if (v == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k2 = this.f6415f;
            int hashCode = k2 == null ? 0 : k2.hashCode();
            V v = this.f6416g;
            return hashCode ^ (v != null ? v.hashCode() : 0);
        }

        public final String toString() {
            return this.f6415f + C7198a.i.f17663b + this.f6416g;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.h$c */
    abstract class c<T> implements Iterator<T> {

        /* renamed from: b */
        d<K, V> f6406b;

        /* renamed from: c */
        d<K, V> f6407c = null;

        /* renamed from: d */
        int f6408d;

        c() {
            this.f6406b = C1972h.this.f6399e.f6413d;
            this.f6408d = C1972h.this.f6398d;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f6406b != C1972h.this.f6399e;
        }

        /* renamed from: a */
        final d<K, V> m10840a() {
            d<K, V> dVar = this.f6406b;
            if (dVar == C1972h.this.f6399e) {
                throw new NoSuchElementException();
            }
            if (C1972h.this.f6398d != this.f6408d) {
                throw new ConcurrentModificationException();
            }
            this.f6406b = dVar.f6413d;
            this.f6407c = dVar;
            return dVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.f6407c;
            if (dVar == null) {
                throw new IllegalStateException();
            }
            C1972h.this.m10839a((d) dVar, true);
            this.f6407c = null;
            this.f6408d = C1972h.this.f6398d;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.h$a */
    class a extends AbstractSet<Map.Entry<K, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C1972h.this.f6397c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new C1972h<K, V>.c<Map.Entry<K, V>>() { // from class: com.bykv.vk.openvk.preload.a.b.h.a.1
                {
                    C1972h c1972h = C1972h.this;
                }

                @Override // java.util.Iterator
                public final /* synthetic */ Object next() {
                    return m10840a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C1972h.this.m10838a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            d<K, V> m10838a;
            if (!(obj instanceof Map.Entry) || (m10838a = C1972h.this.m10838a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            C1972h.this.m10839a((d) m10838a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C1972h.this.clear();
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.h$b */
    final class b extends AbstractSet<K> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C1972h.this.f6397c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new C1972h<K, V>.c<K>() { // from class: com.bykv.vk.openvk.preload.a.b.h.b.1
                {
                    C1972h c1972h = C1972h.this;
                }

                @Override // java.util.Iterator
                public final K next() {
                    return m10840a().f6415f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return C1972h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return C1972h.this.m10837a(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C1972h.this.clear();
        }
    }
}
