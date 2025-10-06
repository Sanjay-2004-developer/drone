package com.applovin.exoplayer2.p063l;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.exoplayer2.l.i */
/* loaded from: classes.dex */
public final class C1401i<E> implements Iterable<E> {

    /* renamed from: rT */
    private final Object f5088rT = new Object();
    private final Map<E, Integer> abR = new HashMap();
    private Set<E> abS = Collections.emptySet();
    private List<E> abT = Collections.emptyList();

    public void add(E e2) {
        synchronized (this.f5088rT) {
            ArrayList arrayList = new ArrayList(this.abT);
            arrayList.add(e2);
            this.abT = Collections.unmodifiableList(arrayList);
            Integer num = this.abR.get(e2);
            if (num == null) {
                HashSet hashSet = new HashSet(this.abS);
                hashSet.add(e2);
                this.abS = Collections.unmodifiableSet(hashSet);
            }
            this.abR.put(e2, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        }
    }

    /* renamed from: O */
    public void m5954O(E e2) {
        synchronized (this.f5088rT) {
            Integer num = this.abR.get(e2);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.abT);
            arrayList.remove(e2);
            this.abT = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.abR.remove(e2);
                HashSet hashSet = new HashSet(this.abS);
                hashSet.remove(e2);
                this.abS = Collections.unmodifiableSet(hashSet);
            } else {
                this.abR.put(e2, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    /* renamed from: gN */
    public Set<E> m5956gN() {
        Set<E> set;
        synchronized (this.f5088rT) {
            set = this.abS;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f5088rT) {
            it = this.abT.iterator();
        }
        return it;
    }

    /* renamed from: P */
    public int m5955P(E e2) {
        int intValue;
        synchronized (this.f5088rT) {
            intValue = this.abR.containsKey(e2) ? this.abR.get(e2).intValue() : 0;
        }
        return intValue;
    }
}
