package com.applovin.exoplayer2.p028e.p035g;

import androidx.core.view.ViewCompat;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.g.a */
/* loaded from: classes.dex */
abstract class AbstractC1119a {

    /* renamed from: bs */
    public final int f3057bs;

    /* renamed from: cf */
    public static int m4062cf(int i2) {
        return (i2 >> 24) & 255;
    }

    /* renamed from: cg */
    public static int m4063cg(int i2) {
        return i2 & ViewCompat.MEASURED_SIZE_MASK;
    }

    public AbstractC1119a(int i2) {
        this.f3057bs = i2;
    }

    public String toString() {
        return m4064ch(this.f3057bs);
    }

    /* renamed from: com.applovin.exoplayer2.e.g.a$b */
    static final class b extends AbstractC1119a {

        /* renamed from: zo */
        public final C1417y f3061zo;

        public b(int i2, C1417y c1417y) {
            super(i2);
            this.f3061zo = c1417y;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.a$a */
    static final class a extends AbstractC1119a {

        /* renamed from: zl */
        public final long f3058zl;

        /* renamed from: zm */
        public final List<b> f3059zm;

        /* renamed from: zn */
        public final List<a> f3060zn;

        public a(int i2, long j2) {
            super(i2);
            this.f3058zl = j2;
            this.f3059zm = new ArrayList();
            this.f3060zn = new ArrayList();
        }

        /* renamed from: a */
        public void m4066a(b bVar) {
            this.f3059zm.add(bVar);
        }

        /* renamed from: a */
        public void m4065a(a aVar) {
            this.f3060zn.add(aVar);
        }

        /* renamed from: ci */
        public b m4067ci(int i2) {
            int size = this.f3059zm.size();
            for (int i3 = 0; i3 < size; i3++) {
                b bVar = this.f3059zm.get(i3);
                if (bVar.f3057bs == i2) {
                    return bVar;
                }
            }
            return null;
        }

        /* renamed from: cj */
        public a m4068cj(int i2) {
            int size = this.f3060zn.size();
            for (int i3 = 0; i3 < size; i3++) {
                a aVar = this.f3060zn.get(i3);
                if (aVar.f3057bs == i2) {
                    return aVar;
                }
            }
            return null;
        }

        @Override // com.applovin.exoplayer2.p028e.p035g.AbstractC1119a
        public String toString() {
            return m4064ch(this.f3057bs) + " leaves: " + Arrays.toString(this.f3059zm.toArray()) + " containers: " + Arrays.toString(this.f3060zn.toArray());
        }
    }

    /* renamed from: ch */
    public static String m4064ch(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }
}
