package com.applovin.impl.sdk.utils;

import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: classes.dex */
public class o<T extends Comparable<? super T>> implements RandomAccess, Set<T> {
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
        if (isEmpty() || t.compareTo(Lp()) > 0) {
            this.aVQ.add(t);
        } else {
            this.aVQ.add(c(t), t);
        }
        return this.aVR.add(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        int b2 = b((Comparable) obj);
        if (b2 == -1) {
            return false;
        }
        this.aVQ.remove(b2);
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

    public T gU(int i2) {
        return this.aVQ.get(i2);
    }

    public void a(int i2, T t) {
        this.aVR.remove(this.aVQ.get(i2));
        this.aVQ.set(i2, t);
        this.aVR.add(t);
    }

    public T gV(int i2) {
        T remove = this.aVQ.remove(i2);
        this.aVR.remove(remove);
        return remove;
    }

    public int b(T t) {
        if (t == null || !contains(t)) {
            return -1;
        }
        return c(t);
    }

    public T Lp() {
        return this.aVQ.get(size() - 1);
    }

    public int c(T t) {
        int binarySearch = Collections.binarySearch(this.aVQ, t);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        T gU = gU(binarySearch);
        while (binarySearch >= 0 && gU == gU(binarySearch)) {
            binarySearch--;
        }
        return binarySearch + 1;
    }

    public int d(T t) {
        int binarySearch = Collections.binarySearch(this.aVQ, t);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        T gU = gU(binarySearch);
        while (binarySearch < size() && gU == gU(binarySearch)) {
            binarySearch++;
        }
        return binarySearch;
    }
}
