package com.applovin.exoplayer2.p062k;

import com.applovin.exoplayer2.p062k.C1380y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: com.applovin.exoplayer2.k.y */
/* loaded from: classes.dex */
public class C1380y {
    private static final Comparator<a> abn = new Comparator() { // from class: com.applovin.exoplayer2.k.y$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int m5779b;
            m5779b = C1380y.m5779b((C1380y.a) obj, (C1380y.a) obj2);
            return m5779b;
        }
    };
    private static final Comparator<a> abo = new Comparator() { // from class: com.applovin.exoplayer2.k.y$$ExternalSyntheticLambda1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int m5778a;
            m5778a = C1380y.m5778a((C1380y.a) obj, (C1380y.a) obj2);
            return m5778a;
        }
    };
    private final int abp;
    private int abt;
    private int abu;
    private int abv;
    private final a[] abr = new a[5];
    private final ArrayList<a> abq = new ArrayList<>();
    private int abs = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ int m5779b(a aVar, a aVar2) {
        return aVar.f5065Y - aVar2.f5065Y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m5778a(a aVar, a aVar2) {
        return Float.compare(aVar.abx, aVar2.abx);
    }

    public C1380y(int i2) {
        this.abp = i2;
    }

    /* renamed from: Y */
    public void m5782Y() {
        this.abq.clear();
        this.abs = -1;
        this.abt = 0;
        this.abu = 0;
    }

    /* renamed from: e */
    public void m5783e(int i2, float f2) {
        a aVar;
        m5780oF();
        int i3 = this.abv;
        if (i3 > 0) {
            a[] aVarArr = this.abr;
            int i4 = i3 - 1;
            this.abv = i4;
            aVar = aVarArr[i4];
        } else {
            aVar = new a();
        }
        int i5 = this.abt;
        this.abt = i5 + 1;
        aVar.f5065Y = i5;
        aVar.abw = i2;
        aVar.abx = f2;
        this.abq.add(aVar);
        this.abu += i2;
        while (true) {
            int i6 = this.abu;
            int i7 = this.abp;
            if (i6 <= i7) {
                return;
            }
            int i8 = i6 - i7;
            a aVar2 = this.abq.get(0);
            if (aVar2.abw <= i8) {
                this.abu -= aVar2.abw;
                this.abq.remove(0);
                int i9 = this.abv;
                if (i9 < 5) {
                    a[] aVarArr2 = this.abr;
                    this.abv = i9 + 1;
                    aVarArr2[i9] = aVar2;
                }
            } else {
                aVar2.abw -= i8;
                this.abu -= i8;
            }
        }
    }

    /* renamed from: x */
    public float m5784x(float f2) {
        m5781oG();
        float f3 = f2 * this.abu;
        int i2 = 0;
        for (int i3 = 0; i3 < this.abq.size(); i3++) {
            a aVar = this.abq.get(i3);
            i2 += aVar.abw;
            if (i2 >= f3) {
                return aVar.abx;
            }
        }
        if (this.abq.isEmpty()) {
            return Float.NaN;
        }
        return this.abq.get(r5.size() - 1).abx;
    }

    /* renamed from: oF */
    private void m5780oF() {
        if (this.abs != 1) {
            Collections.sort(this.abq, abn);
            this.abs = 1;
        }
    }

    /* renamed from: oG */
    private void m5781oG() {
        if (this.abs != 0) {
            Collections.sort(this.abq, abo);
            this.abs = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.k.y$a */
    static class a {

        /* renamed from: Y */
        public int f5065Y;
        public int abw;
        public float abx;

        private a() {
        }
    }
}
