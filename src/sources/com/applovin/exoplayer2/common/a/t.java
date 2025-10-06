package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.u;
import com.applovin.exoplayer2.common.a.v;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
public class t<K, V> extends v<K, V> implements z<K, V> {
    public static <K, V> t<K, V> ge() {
        return o.qa;
    }

    public static <K, V> a<K, V> gf() {
        return new a<>();
    }

    public static final class a<K, V> extends v.a<K, V> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.a.v.a
        public /* synthetic */ v.a b(Object obj, Iterable iterable) {
            return a((a<K, V>) obj, iterable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.a.v.a
        public /* synthetic */ v.a b(Object obj, Object[] objArr) {
            return a((a<K, V>) obj, objArr);
        }

        public a<K, V> a(K k2, Iterable<? extends V> iterable) {
            super.b((a<K, V>) k2, iterable);
            return this;
        }

        public a<K, V> a(K k2, V... vArr) {
            super.b((a<K, V>) k2, vArr);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.a.v.a
        /* renamed from: gg, reason: merged with bridge method [inline-methods] */
        public t<K, V> gh() {
            return (t) super.gh();
        }
    }

    static <K, V> t<K, V> a(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @NullableDecl Comparator<? super V> comparator) {
        s a2;
        if (collection.isEmpty()) {
            return ge();
        }
        u.a aVar = new u.a(collection.size());
        int i2 = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                a2 = s.d(value);
            } else {
                a2 = s.a(comparator, value);
            }
            if (!a2.isEmpty()) {
                aVar.l(key, a2);
                i2 += a2.size();
            }
        }
        return new t<>(aVar.gq(), i2);
    }

    t(u<K, s<V>> uVar, int i2) {
        super(uVar, i2);
    }

    @Override // com.applovin.exoplayer2.common.a.v
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public s<V> k(@NullableDecl K k2) {
        s<V> sVar = (s) this.qn.get(k2);
        return sVar == null ? s.ga() : sVar;
    }
}
