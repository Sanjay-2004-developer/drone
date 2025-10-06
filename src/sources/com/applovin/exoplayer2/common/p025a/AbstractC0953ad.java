package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.applovin.exoplayer2.common.a.ad */
/* loaded from: classes.dex */
public abstract class AbstractC0953ad<K0, V0> {
    /* synthetic */ AbstractC0953ad(AnonymousClass1 anonymousClass1) {
        this();
    }

    private AbstractC0953ad() {
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ad$1, reason: invalid class name */
    class AnonymousClass1 extends c<Object> {

        /* renamed from: qH */
        final /* synthetic */ int f2340qH;

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0953ad.c
        /* renamed from: gJ */
        <K, V> Map<K, Collection<V>> mo3334gJ() {
            return C0959aj.m3359bn(this.f2340qH);
        }
    }

    /* renamed from: gI */
    public static c<Comparable> m3333gI() {
        return m3332a(AbstractC0958ai.m3354gP());
    }

    /* renamed from: a */
    public static <K0> c<K0> m3332a(final Comparator<K0> comparator) {
        Preconditions.checkNotNull(comparator);
        return new c<K0>() { // from class: com.applovin.exoplayer2.common.a.ad.2
            @Override // com.applovin.exoplayer2.common.p025a.AbstractC0953ad.c
            /* renamed from: gJ */
            <K extends K0, V> Map<K, Collection<V>> mo3334gJ() {
                return new TreeMap(comparator);
            }
        };
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ad$a */
    private static final class a<V> implements Supplier<List<V>>, Serializable {

        /* renamed from: qJ */
        private final int f2342qJ;

        a(int i2) {
            this.f2342qJ = C0983j.m3452a(i2, "expectedValuesPerKey");
        }

        @Override // com.applovin.exoplayer2.common.base.Supplier
        /* renamed from: gK, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.f2342qJ);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ad$c */
    public static abstract class c<K0> {
        /* renamed from: gJ */
        abstract <K extends K0, V> Map<K, Collection<V>> mo3334gJ();

        c() {
        }

        /* renamed from: gM */
        public b<K0, Object> m3338gM() {
            return m3337bm(2);
        }

        /* renamed from: bm */
        public b<K0, Object> m3337bm(final int i2) {
            C0983j.m3452a(i2, "expectedValuesPerKey");
            return new b<K0, Object>() { // from class: com.applovin.exoplayer2.common.a.ad.c.1
                @Override // com.applovin.exoplayer2.common.p025a.AbstractC0953ad.b
                /* renamed from: gL */
                public <K extends K0, V> InterfaceC0999z<K, V> mo3336gL() {
                    return C0954ae.m3339a(c.this.mo3334gJ(), new a(i2));
                }
            };
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.ad$b */
    public static abstract class b<K0, V0> extends AbstractC0953ad<K0, V0> {
        /* renamed from: gL */
        public abstract <K extends K0, V extends V0> InterfaceC0999z<K, V> mo3336gL();

        b() {
            super(null);
        }
    }
}
