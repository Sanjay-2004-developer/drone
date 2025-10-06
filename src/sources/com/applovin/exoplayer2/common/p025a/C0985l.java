package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.l */
/* loaded from: classes.dex */
class C0985l<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: oW */
    private transient int f2436oW;

    /* renamed from: pG */
    @MonotonicNonNullDecl
    private transient int[] f2437pG;

    /* renamed from: pH */
    @MonotonicNonNullDecl
    transient long[] f2438pH;

    /* renamed from: pI */
    @MonotonicNonNullDecl
    transient Object[] f2439pI;

    /* renamed from: pJ */
    @MonotonicNonNullDecl
    transient Object[] f2440pJ;

    /* renamed from: pK */
    transient float f2441pK;

    /* renamed from: pL */
    transient int f2442pL;

    /* renamed from: pM */
    private transient int f2443pM;

    /* renamed from: pN */
    @MonotonicNonNullDecl
    private transient Set<K> f2444pN;

    /* renamed from: pO */
    @MonotonicNonNullDecl
    private transient Set<Map.Entry<K, V>> f2445pO;

    /* renamed from: pP */
    @MonotonicNonNullDecl
    private transient Collection<V> f2446pP;

    /* renamed from: ab */
    private static int m3465ab(long j2) {
        return (int) (j2 >>> 32);
    }

    /* renamed from: ac */
    private static int m3466ac(long j2) {
        return (int) j2;
    }

    /* renamed from: b */
    private static long m3467b(long j2, int i2) {
        return (j2 & (-4294967296L)) | (4294967295L & i2);
    }

    /* renamed from: aW */
    void m3473aW(int i2) {
    }

    /* renamed from: q */
    int m3484q(int i2, int i3) {
        return i2 - 1;
    }

    /* renamed from: fH */
    public static <K, V> C0985l<K, V> m3469fH() {
        return new C0985l<>();
    }

    /* renamed from: aT */
    public static <K, V> C0985l<K, V> m3460aT(int i2) {
        return new C0985l<>(i2);
    }

    C0985l() {
        m3471a(3, 1.0f);
    }

    C0985l(int i2) {
        this(i2, 1.0f);
    }

    C0985l(int i2, float f2) {
        m3471a(i2, f2);
    }

    /* renamed from: a */
    void m3471a(int i2, float f2) {
        Preconditions.checkArgument(i2 >= 0, "Initial capacity must be non-negative");
        Preconditions.checkArgument(f2 > 0.0f, "Illegal load factor");
        int m3500a = C0989p.m3500a(i2, f2);
        this.f2437pG = m3461aU(m3500a);
        this.f2441pK = f2;
        this.f2439pI = new Object[i2];
        this.f2440pJ = new Object[i2];
        this.f2438pH = m3462aV(i2);
        this.f2443pM = Math.max(1, (int) (m3500a * f2));
    }

    /* renamed from: aU */
    private static int[] m3461aU(int i2) {
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* renamed from: aV */
    private static long[] m3462aV(int i2) {
        long[] jArr = new long[i2];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: fI */
    private int m3470fI() {
        return this.f2437pG.length - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public V put(@NullableDecl K k2, @NullableDecl V v) {
        long[] jArr = this.f2438pH;
        Object[] objArr = this.f2439pI;
        Object[] objArr2 = this.f2440pJ;
        int m3502s = C0989p.m3502s(k2);
        int m3470fI = m3470fI() & m3502s;
        int i2 = this.f2436oW;
        int[] iArr = this.f2437pG;
        int i3 = iArr[m3470fI];
        if (i3 == -1) {
            iArr[m3470fI] = i2;
        } else {
            while (true) {
                long j2 = jArr[i3];
                if (m3465ab(j2) == m3502s && Objects.equal(k2, objArr[i3])) {
                    V v2 = (V) objArr2[i3];
                    objArr2[i3] = v;
                    m3473aW(i3);
                    return v2;
                }
                int m3466ac = m3466ac(j2);
                if (m3466ac == -1) {
                    jArr[i3] = m3467b(j2, i2);
                    break;
                }
                i3 = m3466ac;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i4 = i2 + 1;
        m3463aX(i4);
        m3472a(i2, k2, v, m3502s);
        this.f2436oW = i4;
        if (i2 >= this.f2443pM) {
            m3464aZ(this.f2437pG.length * 2);
        }
        this.f2442pL++;
        return null;
    }

    /* renamed from: a */
    void m3472a(int i2, @NullableDecl K k2, @NullableDecl V v, int i3) {
        this.f2438pH[i2] = (i3 << 32) | 4294967295L;
        this.f2439pI[i2] = k2;
        this.f2440pJ[i2] = v;
    }

    /* renamed from: aX */
    private void m3463aX(int i2) {
        int length = this.f2438pH.length;
        if (i2 > length) {
            int max = Math.max(1, length >>> 1) + length;
            if (max < 0) {
                max = Integer.MAX_VALUE;
            }
            if (max != length) {
                m3474aY(max);
            }
        }
    }

    /* renamed from: aY */
    void m3474aY(int i2) {
        this.f2439pI = Arrays.copyOf(this.f2439pI, i2);
        this.f2440pJ = Arrays.copyOf(this.f2440pJ, i2);
        long[] jArr = this.f2438pH;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i2);
        if (i2 > length) {
            Arrays.fill(copyOf, length, i2, -1L);
        }
        this.f2438pH = copyOf;
    }

    /* renamed from: aZ */
    private void m3464aZ(int i2) {
        if (this.f2437pG.length >= 1073741824) {
            this.f2443pM = Integer.MAX_VALUE;
            return;
        }
        int i3 = ((int) (i2 * this.f2441pK)) + 1;
        int[] m3461aU = m3461aU(i2);
        long[] jArr = this.f2438pH;
        int length = m3461aU.length - 1;
        for (int i4 = 0; i4 < this.f2436oW; i4++) {
            int m3465ab = m3465ab(jArr[i4]);
            int i5 = m3465ab & length;
            int i6 = m3461aU[i5];
            m3461aU[i5] = i4;
            jArr[i4] = (m3465ab << 32) | (i6 & 4294967295L);
        }
        this.f2443pM = i3;
        this.f2437pG = m3461aU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int indexOf(@NullableDecl Object obj) {
        int m3502s = C0989p.m3502s(obj);
        int i2 = this.f2437pG[m3470fI() & m3502s];
        while (i2 != -1) {
            long j2 = this.f2438pH[i2];
            if (m3465ab(j2) == m3502s && Objects.equal(obj, this.f2439pI[i2])) {
                return i2;
            }
            i2 = m3466ac(j2);
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@NullableDecl Object obj) {
        int indexOf = indexOf(obj);
        m3473aW(indexOf);
        if (indexOf == -1) {
            return null;
        }
        return (V) this.f2440pJ[indexOf];
    }

    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public V remove(@NullableDecl Object obj) {
        return m3459a(obj, C0989p.m3502s(obj));
    }

    @NullableDecl
    /* renamed from: a */
    private V m3459a(@NullableDecl Object obj, int i2) {
        int m3470fI = m3470fI() & i2;
        int i3 = this.f2437pG[m3470fI];
        if (i3 == -1) {
            return null;
        }
        int i4 = -1;
        while (true) {
            if (m3465ab(this.f2438pH[i3]) == i2 && Objects.equal(obj, this.f2439pI[i3])) {
                V v = (V) this.f2440pJ[i3];
                if (i4 == -1) {
                    this.f2437pG[m3470fI] = m3466ac(this.f2438pH[i3]);
                } else {
                    long[] jArr = this.f2438pH;
                    jArr[i4] = m3467b(jArr[i4], m3466ac(jArr[i3]));
                }
                m3475bb(i3);
                this.f2436oW--;
                this.f2442pL++;
                return v;
            }
            int m3466ac = m3466ac(this.f2438pH[i3]);
            if (m3466ac == -1) {
                return null;
            }
            i4 = i3;
            i3 = m3466ac;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public V m3468ba(int i2) {
        return m3459a(this.f2439pI[i2], m3465ab(this.f2438pH[i2]));
    }

    /* renamed from: bb */
    void m3475bb(int i2) {
        int size = size() - 1;
        if (i2 < size) {
            Object[] objArr = this.f2439pI;
            objArr[i2] = objArr[size];
            Object[] objArr2 = this.f2440pJ;
            objArr2[i2] = objArr2[size];
            objArr[size] = null;
            objArr2[size] = null;
            long[] jArr = this.f2438pH;
            long j2 = jArr[size];
            jArr[i2] = j2;
            jArr[size] = -1;
            int m3465ab = m3465ab(j2) & m3470fI();
            int[] iArr = this.f2437pG;
            int i3 = iArr[m3465ab];
            if (i3 == size) {
                iArr[m3465ab] = i2;
                return;
            }
            while (true) {
                long j3 = this.f2438pH[i3];
                int m3466ac = m3466ac(j3);
                if (m3466ac == size) {
                    this.f2438pH[i3] = m3467b(j3, i2);
                    return;
                }
                i3 = m3466ac;
            }
        } else {
            this.f2439pI[i2] = null;
            this.f2440pJ[i2] = null;
            this.f2438pH[i2] = -1;
        }
    }

    /* renamed from: fJ */
    int m3477fJ() {
        return isEmpty() ? -1 : 0;
    }

    /* renamed from: bc */
    int m3476bc(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.f2436oW) {
            return i3;
        }
        return -1;
    }

    /* renamed from: com.applovin.exoplayer2.common.a.l$b */
    private abstract class b<T> implements Iterator<T> {

        /* renamed from: pR */
        int f2452pR;

        /* renamed from: pS */
        int f2453pS;

        /* renamed from: pT */
        int f2454pT;

        /* renamed from: bd */
        abstract T mo3485bd(int i2);

        private b() {
            this.f2452pR = C0985l.this.f2442pL;
            this.f2453pS = C0985l.this.m3477fJ();
            this.f2454pT = -1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2453pS >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m3487fN();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i2 = this.f2453pS;
            this.f2454pT = i2;
            T mo3485bd = mo3485bd(i2);
            this.f2453pS = C0985l.this.m3476bc(this.f2453pS);
            return mo3485bd;
        }

        @Override // java.util.Iterator
        public void remove() {
            m3487fN();
            C0983j.m3451I(this.f2454pT >= 0);
            this.f2452pR++;
            C0985l.this.m3468ba(this.f2454pT);
            this.f2453pS = C0985l.this.m3484q(this.f2453pS, this.f2454pT);
            this.f2454pT = -1;
        }

        /* renamed from: fN */
        private void m3487fN() {
            if (C0985l.this.f2442pL != this.f2452pR) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f2444pN;
        if (set != null) {
            return set;
        }
        Set<K> m3481fe = m3481fe();
        this.f2444pN = m3481fe;
        return m3481fe;
    }

    /* renamed from: fe */
    Set<K> m3481fe() {
        return new c();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.l$c */
    class c extends AbstractSet<K> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0985l.this.f2436oW;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C0985l.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            int indexOf = C0985l.this.indexOf(obj);
            if (indexOf == -1) {
                return false;
            }
            C0985l.this.m3468ba(indexOf);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C0985l.this.m3478fK();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0985l.this.clear();
        }
    }

    /* renamed from: fK */
    Iterator<K> m3478fK() {
        return new C0985l<K, V>.b<K>() { // from class: com.applovin.exoplayer2.common.a.l.1
            @Override // com.applovin.exoplayer2.common.p025a.C0985l.b
            /* renamed from: bd */
            K mo3485bd(int i2) {
                return (K) C0985l.this.f2439pI[i2];
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f2445pO;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> m3483fn = m3483fn();
        this.f2445pO = m3483fn;
        return m3483fn;
    }

    /* renamed from: fn */
    Set<Map.Entry<K, V>> m3483fn() {
        return new a();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.l$a */
    class a extends AbstractSet<Map.Entry<K, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0985l.this.f2436oW;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0985l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C0985l.this.m3479fL();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int indexOf = C0985l.this.indexOf(entry.getKey());
            return indexOf != -1 && Objects.equal(C0985l.this.f2440pJ[indexOf], entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int indexOf = C0985l.this.indexOf(entry.getKey());
            if (indexOf == -1 || !Objects.equal(C0985l.this.f2440pJ[indexOf], entry.getValue())) {
                return false;
            }
            C0985l.this.m3468ba(indexOf);
            return true;
        }
    }

    /* renamed from: fL */
    Iterator<Map.Entry<K, V>> m3479fL() {
        return new C0985l<K, V>.b<Map.Entry<K, V>>() { // from class: com.applovin.exoplayer2.common.a.l.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.applovin.exoplayer2.common.p025a.C0985l.b
            /* renamed from: be, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> mo3485bd(int i2) {
                return new d(i2);
            }
        };
    }

    /* renamed from: com.applovin.exoplayer2.common.a.l$d */
    final class d extends AbstractC0978e<K, V> {

        /* renamed from: pU */
        private int f2457pU;

        /* renamed from: pn */
        @NullableDecl
        private final K f2458pn;

        d(int i2) {
            this.f2458pn = (K) C0985l.this.f2439pI[i2];
            this.f2457pU = i2;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0978e, java.util.Map.Entry
        public K getKey() {
            return this.f2458pn;
        }

        /* renamed from: fO */
        private void m3488fO() {
            int i2 = this.f2457pU;
            if (i2 == -1 || i2 >= C0985l.this.size() || !Objects.equal(this.f2458pn, C0985l.this.f2439pI[this.f2457pU])) {
                this.f2457pU = C0985l.this.indexOf(this.f2458pn);
            }
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0978e, java.util.Map.Entry
        public V getValue() {
            m3488fO();
            if (this.f2457pU == -1) {
                return null;
            }
            return (V) C0985l.this.f2440pJ[this.f2457pU];
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0978e, java.util.Map.Entry
        public V setValue(V v) {
            m3488fO();
            if (this.f2457pU == -1) {
                C0985l.this.put(this.f2458pn, v);
                return null;
            }
            V v2 = (V) C0985l.this.f2440pJ[this.f2457pU];
            C0985l.this.f2440pJ[this.f2457pU] = v;
            return v2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f2436oW;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f2436oW == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        for (int i2 = 0; i2 < this.f2436oW; i2++) {
            if (Objects.equal(obj, this.f2440pJ[i2])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f2446pP;
        if (collection != null) {
            return collection;
        }
        Collection<V> m3482fg = m3482fg();
        this.f2446pP = m3482fg;
        return m3482fg;
    }

    /* renamed from: fg */
    Collection<V> m3482fg() {
        return new e();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.l$e */
    class e extends AbstractCollection<V> {
        e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C0985l.this.f2436oW;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C0985l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C0985l.this.m3480fM();
        }
    }

    /* renamed from: fM */
    Iterator<V> m3480fM() {
        return new C0985l<K, V>.b<V>() { // from class: com.applovin.exoplayer2.common.a.l.3
            @Override // com.applovin.exoplayer2.common.p025a.C0985l.b
            /* renamed from: bd */
            V mo3485bd(int i2) {
                return (V) C0985l.this.f2440pJ[i2];
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f2442pL++;
        Arrays.fill(this.f2439pI, 0, this.f2436oW, (Object) null);
        Arrays.fill(this.f2440pJ, 0, this.f2436oW, (Object) null);
        Arrays.fill(this.f2437pG, -1);
        Arrays.fill(this.f2438pH, -1L);
        this.f2436oW = 0;
    }
}
