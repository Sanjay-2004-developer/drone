package com.applovin.exoplayer2.k;

import com.applovin.exoplayer2.k.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes.dex */
public class y {
    private static final Comparator<a> abn = new Comparator() { // from class: com.applovin.exoplayer2.k.y$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int b2;
            b2 = y.b((y.a) obj, (y.a) obj2);
            return b2;
        }
    };
    private static final Comparator<a> abo = new Comparator() { // from class: com.applovin.exoplayer2.k.y$$ExternalSyntheticLambda1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int a2;
            a2 = y.a((y.a) obj, (y.a) obj2);
            return a2;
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
    public static /* synthetic */ int b(a aVar, a aVar2) {
        return aVar.Y - aVar2.Y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(a aVar, a aVar2) {
        return Float.compare(aVar.abx, aVar2.abx);
    }

    public y(int i2) {
        this.abp = i2;
    }

    public void Y() {
        this.abq.clear();
        this.abs = -1;
        this.abt = 0;
        this.abu = 0;
    }

    public void e(int i2, float f2) {
        a aVar;
        oF();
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
        aVar.Y = i5;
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

    public float x(float f2) {
        oG();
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

    private void oF() {
        if (this.abs != 1) {
            Collections.sort(this.abq, abn);
            this.abs = 1;
        }
    }

    private void oG() {
        if (this.abs != 0) {
            Collections.sort(this.abq, abo);
            this.abs = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a {
        public int Y;
        public int abw;
        public float abx;

        private a() {
        }
    }
}
