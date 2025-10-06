package com.applovin.impl.sdk.utils;

import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.utils.o */
/* loaded from: classes.dex */
public class C1806o<T extends Comparable<? super T>> implements RandomAccess, Set<T> {
    private final ArrayList<T> aVQ = new ArrayList<>();
    private final HashSet<T> aVR = new HashSet<>();

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.aVQ.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.aVQ.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.aVR.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return this.aVQ.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return this.aVQ.toArray();
    }

    @Override // java.util.Set, java.util.Collection
    public <T1> T1[] toArray(T1[] t1Arr) {
        return (T1[]) this.aVQ.toArray(t1Arr);
    }

    @Override // java.util.Set, java.util.Collection
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(T t) {
        if (contains(t)) {
            return false;
        }
        if (isEmpty() || t.compareTo(m9818Lp()) > 0) {
            this.aVQ.add(t);
        } else {
            this.aVQ.add(m9822c(t), t);
        }
        return this.aVR.add(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        int m9821b = m9821b((Comparable) obj);
        if (m9821b == -1) {
            return false;
        }
        this.aVQ.remove(m9821b);
        return this.aVR.remove(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.aVR.containsAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        boolean z;
        Iterator<? extends T> it = collection.iterator();
        while (true) {
            while (it.hasNext()) {
                z = add(it.next()) || z;
            }
            return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int size = size() - 1; size >= 0; size--) {
            T t = this.aVQ.get(size);
            if (!collection.contains(t)) {
                this.aVQ.remove(size);
                this.aVR.remove(t);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (true) {
            while (it.hasNext()) {
                boolean z = z || remove(it.next());
            }
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.aVQ.clear();
        this.aVR.clear();
    }

    /* renamed from: gU */
    public T m9824gU(int i2) {
        return this.aVQ.get(i2);
    }

    /* renamed from: a */
    public void m9819a(int i2, T t) {
        this.aVR.remove(this.aVQ.get(i2));
        this.aVQ.set(i2, t);
        this.aVR.add(t);
    }

    /* renamed from: gV */
    public T m9825gV(int i2) {
        T remove = this.aVQ.remove(i2);
        this.aVR.remove(remove);
        return remove;
    }

    /* renamed from: b */
    public int m9821b(T t) {
        if (t == null || !contains(t)) {
            return -1;
        }
        return m9822c(t);
    }

    /* renamed from: Lp */
    public T m9818Lp() {
        return this.aVQ.get(size() - 1);
    }

    /* renamed from: c */
    public int m9822c(T t) {
        int binarySearch = Collections.binarySearch(this.aVQ, t);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        T m9824gU = m9824gU(binarySearch);
        while (binarySearch >= 0 && m9824gU == m9824gU(binarySearch)) {
            binarySearch--;
        }
        return binarySearch + 1;
    }

    /* renamed from: d */
    public int m9823d(T t) {
        int binarySearch = Collections.binarySearch(this.aVQ, t);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        T m9824gU = m9824gU(binarySearch);
        while (binarySearch < size() && m9824gU == m9824gU(binarySearch)) {
            binarySearch++;
        }
        return binarySearch;
    }
}
