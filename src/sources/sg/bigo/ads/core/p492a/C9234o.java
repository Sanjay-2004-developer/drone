package sg.bigo.ads.core.p492a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: sg.bigo.ads.core.a.o */
/* loaded from: classes4.dex */
public final class C9234o<E> extends ArrayList<E> {
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        int indexOf = indexOf(e2);
        if (indexOf < 0) {
            return super.add(e2);
        }
        set(indexOf, e2);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }
}
