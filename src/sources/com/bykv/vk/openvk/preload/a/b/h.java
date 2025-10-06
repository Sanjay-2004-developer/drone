package com.bykv.vk.openvk.preload.a.b;

import com.ironsource.sdk.constants.a;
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
/* loaded from: classes.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    static final /* synthetic */ boolean f1893f = true;

    /* renamed from: g, reason: collision with root package name */
    private static final Comparator<Comparable> f1894g = new Comparator<Comparable>() { // from class: com.bykv.vk.openvk.preload.a.b.h.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    Comparator<? super K> f1895a;

    /* renamed from: b, reason: collision with root package name */
    d<K, V> f1896b;

    /* renamed from: c, reason: collision with root package name */
    int f1897c;

    /* renamed from: d, reason: collision with root package name */
    int f1898d;

    /* renamed from: e, reason: collision with root package name */
    final d<K, V> f1899e;

    /* renamed from: h, reason: collision with root package name */
    private h<K, V>.a f1900h;

    /* renamed from: i, reason: collision with root package name */
    private h<K, V>.b f1901i;

    public h() {
        this(f1894g);
    }

    private h(Comparator<? super K> comparator) {
        this.f1897c = 0;
        this.f1898d = 0;
        this.f1899e = new d<>();
        this.f1895a = comparator == null ? f1894g : comparator;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f1897c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        d<K, V> b2 = b(obj);
        if (b2 != null) {
            return b2.f1916g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return b(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k2, V v) {
        if (k2 == null) {
            throw new NullPointerException("key == null");
        }
        d<K, V> a2 = a((h<K, V>) k2, true);
        V v2 = a2.f1916g;
        a2.f1916g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f1896b = null;
        this.f1897c = 0;
        this.f1898d++;
        d<K, V> dVar = this.f1899e;
        dVar.f1914e = dVar;
        dVar.f1913d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d<K, V> a2 = a(obj);
        if (a2 != null) {
            return a2.f1916g;
        }
        return null;
    }

    private d<K, V> a(K k2, boolean z) {
        int i2;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.f1895a;
        d<K, V> dVar2 = this.f1896b;
        if (dVar2 != null) {
            Comparable comparable = comparator == f1894g ? (Comparable) k2 : null;
            while (true) {
                if (comparable != null) {
                    i2 = comparable.compareTo(dVar2.f1915f);
                } else {
                    i2 = comparator.compare(k2, dVar2.f1915f);
                }
                if (i2 != 0) {
                    d<K, V> dVar3 = i2 < 0 ? dVar2.f1911b : dVar2.f1912c;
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
        d<K, V> dVar4 = this.f1899e;
        if (dVar2 == null) {
            if (comparator == f1894g && !(k2 instanceof Comparable)) {
                throw new ClassCastException(k2.getClass().getName() + " is not Comparable");
            }
            dVar = new d<>(dVar2, k2, dVar4, dVar4.f1914e);
            this.f1896b = dVar;
        } else {
            dVar = new d<>(dVar2, k2, dVar4, dVar4.f1914e);
            if (i2 < 0) {
                dVar2.f1911b = dVar;
            } else {
                dVar2.f1912c = dVar;
            }
            b(dVar2, true);
        }
        this.f1897c++;
        this.f1898d++;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d<K, V> b(Object obj) {
        if (obj != 0) {
            try {
                return a((h<K, V>) obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    final d<K, V> a(Map.Entry<?, ?> entry) {
        d<K, V> b2 = b(entry.getKey());
        boolean z = false;
        if (b2 != null) {
            V v = b2.f1916g;
            Object value = entry.getValue();
            if (v == value || (v != null && v.equals(value))) {
                z = true;
            }
        }
        if (z) {
            return b2;
        }
        return null;
    }

    final void a(d<K, V> dVar, boolean z) {
        int i2;
        if (z) {
            dVar.f1914e.f1913d = dVar.f1913d;
            dVar.f1913d.f1914e = dVar.f1914e;
        }
        d<K, V> dVar2 = dVar.f1911b;
        d<K, V> dVar3 = dVar.f1912c;
        d<K, V> dVar4 = dVar.f1910a;
        int i3 = 0;
        if (dVar2 != null && dVar3 != null) {
            if (dVar2.f1917h > dVar3.f1917h) {
                d<K, V> dVar5 = dVar2.f1912c;
                while (true) {
                    d<K, V> dVar6 = dVar5;
                    dVar3 = dVar2;
                    dVar2 = dVar6;
                    if (dVar2 == null) {
                        break;
                    } else {
                        dVar5 = dVar2.f1912c;
                    }
                }
            } else {
                while (true) {
                    d<K, V> dVar7 = dVar3.f1911b;
                    if (dVar7 == null) {
                        break;
                    } else {
                        dVar3 = dVar7;
                    }
                }
            }
            a((d) dVar3, false);
            d<K, V> dVar8 = dVar.f1911b;
            if (dVar8 != null) {
                i2 = dVar8.f1917h;
                dVar3.f1911b = dVar8;
                dVar8.f1910a = dVar3;
                dVar.f1911b = null;
            } else {
                i2 = 0;
            }
            d<K, V> dVar9 = dVar.f1912c;
            if (dVar9 != null) {
                i3 = dVar9.f1917h;
                dVar3.f1912c = dVar9;
                dVar9.f1910a = dVar3;
                dVar.f1912c = null;
            }
            dVar3.f1917h = Math.max(i2, i3) + 1;
            a(dVar, dVar3);
            return;
        }
        if (dVar2 != null) {
            a(dVar, dVar2);
            dVar.f1911b = null;
        } else if (dVar3 != null) {
            a(dVar, dVar3);
            dVar.f1912c = null;
        } else {
            a(dVar, (d) null);
        }
        b(dVar4, false);
        this.f1897c--;
        this.f1898d++;
    }

    final d<K, V> a(Object obj) {
        d<K, V> b2 = b(obj);
        if (b2 != null) {
            a((d) b2, true);
        }
        return b2;
    }

    private void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.f1910a;
        dVar.f1910a = null;
        if (dVar2 != null) {
            dVar2.f1910a = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.f1911b == dVar) {
                dVar3.f1911b = dVar2;
                return;
            } else {
                if (!f1893f && dVar3.f1912c != dVar) {
                    throw new AssertionError();
                }
                dVar3.f1912c = dVar2;
                return;
            }
        }
        this.f1896b = dVar2;
    }

    private void b(d<K, V> dVar, boolean z) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f1911b;
            d<K, V> dVar3 = dVar.f1912c;
            int i2 = dVar2 != null ? dVar2.f1917h : 0;
            int i3 = dVar3 != null ? dVar3.f1917h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                d<K, V> dVar4 = dVar3.f1911b;
                d<K, V> dVar5 = dVar3.f1912c;
                int i5 = (dVar4 != null ? dVar4.f1917h : 0) - (dVar5 != null ? dVar5.f1917h : 0);
                if (i5 == -1 || (i5 == 0 && !z)) {
                    a((d) dVar);
                } else {
                    if (!f1893f && i5 != 1) {
                        throw new AssertionError();
                    }
                    b((d) dVar3);
                    a((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                d<K, V> dVar6 = dVar2.f1911b;
                d<K, V> dVar7 = dVar2.f1912c;
                int i6 = (dVar6 != null ? dVar6.f1917h : 0) - (dVar7 != null ? dVar7.f1917h : 0);
                if (i6 == 1 || (i6 == 0 && !z)) {
                    b((d) dVar);
                } else {
                    if (!f1893f && i6 != -1) {
                        throw new AssertionError();
                    }
                    a((d) dVar2);
                    b((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                dVar.f1917h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                if (!f1893f && i4 != -1 && i4 != 1) {
                    throw new AssertionError();
                }
                dVar.f1917h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            dVar = dVar.f1910a;
        }
    }

    private void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f1911b;
        d<K, V> dVar3 = dVar.f1912c;
        d<K, V> dVar4 = dVar3.f1911b;
        d<K, V> dVar5 = dVar3.f1912c;
        dVar.f1912c = dVar4;
        if (dVar4 != null) {
            dVar4.f1910a = dVar;
        }
        a(dVar, dVar3);
        dVar3.f1911b = dVar;
        dVar.f1910a = dVar3;
        dVar.f1917h = Math.max(dVar2 != null ? dVar2.f1917h : 0, dVar4 != null ? dVar4.f1917h : 0) + 1;
        dVar3.f1917h = Math.max(dVar.f1917h, dVar5 != null ? dVar5.f1917h : 0) + 1;
    }

    private void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f1911b;
        d<K, V> dVar3 = dVar.f1912c;
        d<K, V> dVar4 = dVar2.f1911b;
        d<K, V> dVar5 = dVar2.f1912c;
        dVar.f1911b = dVar5;
        if (dVar5 != null) {
            dVar5.f1910a = dVar;
        }
        a(dVar, dVar2);
        dVar2.f1912c = dVar;
        dVar.f1910a = dVar2;
        dVar.f1917h = Math.max(dVar3 != null ? dVar3.f1917h : 0, dVar5 != null ? dVar5.f1917h : 0) + 1;
        dVar2.f1917h = Math.max(dVar.f1917h, dVar4 != null ? dVar4.f1917h : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.a aVar = this.f1900h;
        if (aVar != null) {
            return aVar;
        }
        h<K, V>.a aVar2 = new a();
        this.f1900h = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        h<K, V>.b bVar = this.f1901i;
        if (bVar != null) {
            return bVar;
        }
        h<K, V>.b bVar2 = new b();
        this.f1901i = bVar2;
        return bVar2;
    }

    /* compiled from: LinkedTreeMap.java */
    static final class d<K, V> implements Map.Entry<K, V> {

        /* renamed from: a, reason: collision with root package name */
        d<K, V> f1910a;

        /* renamed from: b, reason: collision with root package name */
        d<K, V> f1911b;

        /* renamed from: c, reason: collision with root package name */
        d<K, V> f1912c;

        /* renamed from: d, reason: collision with root package name */
        d<K, V> f1913d;

        /* renamed from: e, reason: collision with root package name */
        d<K, V> f1914e;

        /* renamed from: f, reason: collision with root package name */
        final K f1915f;

        /* renamed from: g, reason: collision with root package name */
        V f1916g;

        /* renamed from: h, reason: collision with root package name */
        int f1917h;

        d() {
            this.f1915f = null;
            this.f1914e = this;
            this.f1913d = this;
        }

        d(d<K, V> dVar, K k2, d<K, V> dVar2, d<K, V> dVar3) {
            this.f1910a = dVar;
            this.f1915f = k2;
            this.f1917h = 1;
            this.f1913d = dVar2;
            this.f1914e = dVar3;
            dVar3.f1913d = this;
            dVar2.f1914e = this;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f1915f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f1916g;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = this.f1916g;
            this.f1916g = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k2 = this.f1915f;
                if (k2 != null ? k2.equals(entry.getKey()) : entry.getKey() == null) {
                    V v = this.f1916g;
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
            K k2 = this.f1915f;
            int hashCode = k2 == null ? 0 : k2.hashCode();
            V v = this.f1916g;
            return hashCode ^ (v != null ? v.hashCode() : 0);
        }

        public final String toString() {
            return this.f1915f + a.i.f11173b + this.f1916g;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    abstract class c<T> implements Iterator<T> {

        /* renamed from: b, reason: collision with root package name */
        d<K, V> f1906b;

        /* renamed from: c, reason: collision with root package name */
        d<K, V> f1907c = null;

        /* renamed from: d, reason: collision with root package name */
        int f1908d;

        c() {
            this.f1906b = h.this.f1899e.f1913d;
            this.f1908d = h.this.f1898d;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f1906b != h.this.f1899e;
        }

        final d<K, V> a() {
            d<K, V> dVar = this.f1906b;
            if (dVar == h.this.f1899e) {
                throw new NoSuchElementException();
            }
            if (h.this.f1898d != this.f1908d) {
                throw new ConcurrentModificationException();
            }
            this.f1906b = dVar.f1913d;
            this.f1907c = dVar;
            return dVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.f1907c;
            if (dVar == null) {
                throw new IllegalStateException();
            }
            h.this.a((d) dVar, true);
            this.f1907c = null;
            this.f1908d = h.this.f1898d;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    class a extends AbstractSet<Map.Entry<K, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return h.this.f1897c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new h<K, V>.c<Map.Entry<K, V>>() { // from class: com.bykv.vk.openvk.preload.a.b.h.a.1
                {
                    h hVar = h.this;
                }

                @Override // java.util.Iterator
                public final /* synthetic */ Object next() {
                    return a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            d<K, V> a2;
            if (!(obj instanceof Map.Entry) || (a2 = h.this.a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            h.this.a((d) a2, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            h.this.clear();
        }
    }

    /* compiled from: LinkedTreeMap.java */
    final class b extends AbstractSet<K> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return h.this.f1897c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new h<K, V>.c<K>() { // from class: com.bykv.vk.openvk.preload.a.b.h.b.1
                {
                    h hVar = h.this;
                }

                @Override // java.util.Iterator
                public final K next() {
                    return a().f1915f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return h.this.a(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            h.this.clear();
        }
    }
}
