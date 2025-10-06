package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.p025a.AbstractC0994u;
import com.applovin.exoplayer2.common.p025a.AbstractC0995v;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.t */
/* loaded from: classes.dex */
public class C0993t<K, V> extends AbstractC0995v<K, V> implements InterfaceC0999z<K, V> {
    /* renamed from: ge */
    public static <K, V> C0993t<K, V> m3525ge() {
        return C0988o.f2465qa;
    }

    /* renamed from: gf */
    public static <K, V> a<K, V> m3526gf() {
        return new a<>();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.t$a */
    public static final class a<K, V> extends AbstractC0995v.a<K, V> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0995v.a
        /* renamed from: b */
        public /* synthetic */ AbstractC0995v.a mo3531b(Object obj, Iterable iterable) {
            return m3529a((a<K, V>) obj, iterable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0995v.a
        /* renamed from: b */
        public /* synthetic */ AbstractC0995v.a mo3532b(Object obj, Object[] objArr) {
            return m3530a((a<K, V>) obj, objArr);
        }

        /* renamed from: a */
        public a<K, V> m3529a(K k2, Iterable<? extends V> iterable) {
            super.mo3531b((a<K, V>) k2, iterable);
            return this;
        }

        /* renamed from: a */
        public a<K, V> m3530a(K k2, V... vArr) {
            super.mo3532b((a<K, V>) k2, vArr);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0995v.a
        /* renamed from: gg, reason: merged with bridge method [inline-methods] */
        public C0993t<K, V> mo3534gh() {
            return (C0993t) super.mo3534gh();
        }
    }

    /* renamed from: a */
    static <K, V> C0993t<K, V> m3524a(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @NullableDecl Comparator<? super V> comparator) {
        AbstractC0992s m3508a;
        if (collection.isEmpty()) {
            return m3525ge();
        }
        AbstractC0994u.a aVar = new AbstractC0994u.a(collection.size());
        int i2 = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                m3508a = AbstractC0992s.m3512d(value);
            } else {
                m3508a = AbstractC0992s.m3508a(comparator, value);
            }
            if (!m3508a.isEmpty()) {
                aVar.m3547l(key, m3508a);
                i2 += m3508a.size();
            }
        }
        return new C0993t<>(aVar.m3545gq(), i2);
    }

    C0993t(AbstractC0994u<K, AbstractC0992s<V>> abstractC0994u, int i2) {
        super(abstractC0994u, i2);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0995v
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC0992s<V> mo3331k(@NullableDecl K k2) {
        AbstractC0992s<V> abstractC0992s = (AbstractC0992s) this.f2486qn.get(k2);
        return abstractC0992s == null ? AbstractC0992s.m3514ga() : abstractC0992s;
    }
}
