package com.applovin.exoplayer2.e.g;

import androidx.core.view.ViewCompat;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
abstract class a {
    public final int bs;

    public static int cf(int i2) {
        return (i2 >> 24) & 255;
    }

    public static int cg(int i2) {
        return i2 & ViewCompat.MEASURED_SIZE_MASK;
    }

    public a(int i2) {
        this.bs = i2;
    }

    public String toString() {
        return ch(this.bs);
    }

    static final class b extends a {
        public final y zo;

        public b(int i2, y yVar) {
            super(i2);
            this.zo = yVar;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.g.a$a, reason: collision with other inner class name */
    static final class C0034a extends a {
        public final long zl;
        public final List<b> zm;
        public final List<C0034a> zn;

        public C0034a(int i2, long j2) {
            super(i2);
            this.zl = j2;
            this.zm = new ArrayList();
            this.zn = new ArrayList();
        }

        public void a(b bVar) {
            this.zm.add(bVar);
        }

        public void a(C0034a c0034a) {
            this.zn.add(c0034a);
        }

        public b ci(int i2) {
            int size = this.zm.size();
            for (int i3 = 0; i3 < size; i3++) {
                b bVar = this.zm.get(i3);
                if (bVar.bs == i2) {
                    return bVar;
                }
            }
            return null;
        }

        public C0034a cj(int i2) {
            int size = this.zn.size();
            for (int i3 = 0; i3 < size; i3++) {
                C0034a c0034a = this.zn.get(i3);
                if (c0034a.bs == i2) {
                    return c0034a;
                }
            }
            return null;
        }

        @Override // com.applovin.exoplayer2.e.g.a
        public String toString() {
            return ch(this.bs) + " leaves: " + Arrays.toString(this.zm.toArray()) + " containers: " + Arrays.toString(this.zn.toArray());
        }
    }

    public static String ch(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }
}
