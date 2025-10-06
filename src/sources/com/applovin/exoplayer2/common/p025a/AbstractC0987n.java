package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.p026b.C1000a;
import com.applovin.exoplayer2.common.p026b.C1002c;
import com.applovin.exoplayer2.common.p026b.C1003d;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.n */
/* loaded from: classes.dex */
public abstract class AbstractC0987n {

    /* renamed from: pW */
    private static final AbstractC0987n f2461pW = new AbstractC0987n() { // from class: com.applovin.exoplayer2.common.a.n.1
        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: fQ */
        public int mo3496fQ() {
            return 0;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: a */
        public <T> AbstractC0987n mo3493a(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator) {
            return m3499bf(comparator.compare(t, t2));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: r */
        public AbstractC0987n mo3498r(int i2, int i3) {
            return m3499bf(C1002c.m3596w(i2, i3));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: i */
        public AbstractC0987n mo3497i(long j2, long j3) {
            return m3499bf(C1003d.m3602j(j2, j3));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: c */
        public AbstractC0987n mo3494c(boolean z, boolean z2) {
            return m3499bf(C1000a.m3586e(z2, z));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: d */
        public AbstractC0987n mo3495d(boolean z, boolean z2) {
            return m3499bf(C1000a.m3586e(z, z2));
        }

        /* renamed from: bf */
        AbstractC0987n m3499bf(int i2) {
            if (i2 < 0) {
                return AbstractC0987n.f2462pX;
            }
            return i2 > 0 ? AbstractC0987n.f2463pY : AbstractC0987n.f2461pW;
        }
    };

    /* renamed from: pX */
    private static final AbstractC0987n f2462pX = new a(-1);

    /* renamed from: pY */
    private static final AbstractC0987n f2463pY = new a(1);

    /* renamed from: a */
    public abstract <T> AbstractC0987n mo3493a(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator);

    /* renamed from: c */
    public abstract AbstractC0987n mo3494c(boolean z, boolean z2);

    /* renamed from: d */
    public abstract AbstractC0987n mo3495d(boolean z, boolean z2);

    /* renamed from: fQ */
    public abstract int mo3496fQ();

    /* renamed from: i */
    public abstract AbstractC0987n mo3497i(long j2, long j3);

    /* renamed from: r */
    public abstract AbstractC0987n mo3498r(int i2, int i3);

    private AbstractC0987n() {
    }

    /* renamed from: fP */
    public static AbstractC0987n m3489fP() {
        return f2461pW;
    }

    /* renamed from: com.applovin.exoplayer2.common.a.n$a */
    private static final class a extends AbstractC0987n {

        /* renamed from: pZ */
        final int f2464pZ;

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: a */
        public <T> AbstractC0987n mo3493a(@NullableDecl T t, @NullableDecl T t2, @NullableDecl Comparator<T> comparator) {
            return this;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: c */
        public AbstractC0987n mo3494c(boolean z, boolean z2) {
            return this;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: d */
        public AbstractC0987n mo3495d(boolean z, boolean z2) {
            return this;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: i */
        public AbstractC0987n mo3497i(long j2, long j3) {
            return this;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: r */
        public AbstractC0987n mo3498r(int i2, int i3) {
            return this;
        }

        a(int i2) {
            super();
            this.f2464pZ = i2;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0987n
        /* renamed from: fQ */
        public int mo3496fQ() {
            return this.f2464pZ;
        }
    }
}
