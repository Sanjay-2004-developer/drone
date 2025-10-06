package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Supplier;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.ae */
/* loaded from: classes.dex */
public final class C0954ae {
    /* renamed from: a */
    public static <K, V> InterfaceC0999z<K, V> m3339a(Map<K, Collection<V>> map, Supplier<? extends List<V>> supplier) {
        return new a(map, supplier);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ae$a */
    private static class a<K, V> extends AbstractC0976c<K, V> {

        /* renamed from: qM */
        transient Supplier<? extends List<V>> f2345qM;

        a(Map<K, Collection<V>> map, Supplier<? extends List<V>> supplier) {
            super(map);
            this.f2345qM = (Supplier) Preconditions.checkNotNull(supplier);
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d, com.applovin.exoplayer2.common.p025a.AbstractC0979f
        /* renamed from: fe */
        Set<K> mo3343fe() {
            return m3412ff();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d, com.applovin.exoplayer2.common.p025a.AbstractC0979f
        /* renamed from: fl */
        Map<K, Collection<V>> mo3344fl() {
            return m3418fm();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0976c, com.applovin.exoplayer2.common.p025a.AbstractC0977d
        /* renamed from: fb, reason: merged with bridge method [inline-methods] */
        public List<V> mo3342fd() {
            return this.f2345qM.get();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ae$b */
    static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        /* renamed from: fF */
        abstract InterfaceC0952ac<K, V> mo3345fF();

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo3345fF().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo3345fF().mo3329h(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo3345fF().mo3330i(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo3345fF().clear();
        }
    }

    /* renamed from: a */
    static boolean m3340a(InterfaceC0952ac<?, ?> interfaceC0952ac, @NullableDecl Object obj) {
        if (obj == interfaceC0952ac) {
            return true;
        }
        if (obj instanceof InterfaceC0952ac) {
            return interfaceC0952ac.mo3328fc().equals(((InterfaceC0952ac) obj).mo3328fc());
        }
        return false;
    }
}
