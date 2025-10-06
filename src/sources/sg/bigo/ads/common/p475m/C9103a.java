package sg.bigo.ads.common.p475m;

import android.graphics.Color;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import sg.bigo.ads.common.p475m.C9105c;

/* renamed from: sg.bigo.ads.common.m.a */
/* loaded from: classes4.dex */
final class C9103a {

    /* renamed from: g */
    private static final Comparator<a> f26430g = new Comparator<a>() { // from class: sg.bigo.ads.common.m.a.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(a aVar, a aVar2) {
            return aVar2.m30602a() - aVar.m30602a();
        }
    };

    /* renamed from: a */
    final int[] f26431a;

    /* renamed from: b */
    final int[] f26432b;

    /* renamed from: c */
    final List<C9105c.c> f26433c;

    /* renamed from: e */
    final C9105c.b[] f26435e;

    /* renamed from: f */
    private final float[] f26436f = new float[3];

    /* renamed from: d */
    final TimingLogger f26434d = null;

    /* renamed from: sg.bigo.ads.common.m.a$a */
    class a {

        /* renamed from: a */
        int f26437a;

        /* renamed from: c */
        private int f26439c;

        /* renamed from: d */
        private int f26440d;

        /* renamed from: e */
        private int f26441e;

        /* renamed from: f */
        private int f26442f;

        /* renamed from: g */
        private int f26443g;

        /* renamed from: h */
        private int f26444h;

        /* renamed from: i */
        private int f26445i;

        /* renamed from: j */
        private int f26446j;

        a(int i2, int i3) {
            this.f26439c = i2;
            this.f26437a = i3;
            m30604c();
        }

        /* renamed from: f */
        private int m30601f() {
            return (this.f26437a + 1) - this.f26439c;
        }

        /* renamed from: a */
        final int m30602a() {
            return ((this.f26442f - this.f26441e) + 1) * ((this.f26444h - this.f26443g) + 1) * ((this.f26446j - this.f26445i) + 1);
        }

        /* renamed from: b */
        final boolean m30603b() {
            return m30601f() > 1;
        }

        /* renamed from: c */
        final void m30604c() {
            int[] iArr = C9103a.this.f26431a;
            int[] iArr2 = C9103a.this.f26432b;
            int i2 = Integer.MAX_VALUE;
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MIN_VALUE;
            int i7 = Integer.MIN_VALUE;
            int i8 = 0;
            for (int i9 = this.f26439c; i9 <= this.f26437a; i9++) {
                int i10 = iArr[i9];
                i8 += iArr2[i10];
                int m30591a = C9103a.m30591a(i10);
                int m30597b = C9103a.m30597b(i10);
                int m30599c = C9103a.m30599c(i10);
                if (m30591a > i5) {
                    i5 = m30591a;
                }
                if (m30591a < i2) {
                    i2 = m30591a;
                }
                if (m30597b > i6) {
                    i6 = m30597b;
                }
                if (m30597b < i3) {
                    i3 = m30597b;
                }
                if (m30599c > i7) {
                    i7 = m30599c;
                }
                if (m30599c < i4) {
                    i4 = m30599c;
                }
            }
            this.f26441e = i2;
            this.f26442f = i5;
            this.f26443g = i3;
            this.f26444h = i6;
            this.f26445i = i4;
            this.f26446j = i7;
            this.f26440d = i8;
        }

        /* renamed from: d */
        final int m30605d() {
            int i2 = this.f26442f - this.f26441e;
            int i3 = this.f26444h - this.f26443g;
            int i4 = this.f26446j - this.f26445i;
            int i5 = (i2 < i3 || i2 < i4) ? (i3 < i2 || i3 < i4) ? -1 : -2 : -3;
            int[] iArr = C9103a.this.f26431a;
            int[] iArr2 = C9103a.this.f26432b;
            C9103a.m30595a(iArr, i5, this.f26439c, this.f26437a);
            Arrays.sort(iArr, this.f26439c, this.f26437a + 1);
            C9103a.m30595a(iArr, i5, this.f26439c, this.f26437a);
            int i6 = this.f26440d / 2;
            int i7 = this.f26439c;
            int i8 = 0;
            while (true) {
                int i9 = this.f26437a;
                if (i7 > i9) {
                    return this.f26439c;
                }
                i8 += iArr2[iArr[i7]];
                if (i8 >= i6) {
                    return Math.min(i9 - 1, i7);
                }
                i7++;
            }
        }

        /* renamed from: e */
        final C9105c.c m30606e() {
            int[] iArr = C9103a.this.f26431a;
            int[] iArr2 = C9103a.this.f26432b;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = this.f26439c; i6 <= this.f26437a; i6++) {
                int i7 = iArr[i6];
                int i8 = iArr2[i7];
                i3 += i8;
                i2 += C9103a.m30591a(i7) * i8;
                i4 += C9103a.m30597b(i7) * i8;
                i5 += i8 * C9103a.m30599c(i7);
            }
            float f2 = i3;
            return new C9105c.c(C9103a.m30592a(Math.round(i2 / f2), Math.round(i4 / f2), Math.round(i5 / f2)), i3);
        }
    }

    C9103a(int[] iArr, int i2, C9105c.b[] bVarArr) {
        this.f26435e = bVarArr;
        int[] iArr2 = new int[32768];
        this.f26432b = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int m30598b = m30598b(Color.blue(i4), 8, 5) | (m30598b(Color.red(i4), 8, 5) << 10) | (m30598b(Color.green(i4), 8, 5) << 5);
            iArr[i3] = m30598b;
            iArr2[m30598b] = iArr2[m30598b] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int m30600d = m30600d(i6);
                C9104b.m30608a(Color.red(m30600d), Color.green(m30600d), Color.blue(m30600d), this.f26436f);
                if (m30596a(this.f26436f)) {
                    iArr2[i6] = 0;
                }
            }
            if (iArr2[i6] > 0) {
                i5++;
            }
        }
        int[] iArr3 = new int[i5];
        this.f26431a = iArr3;
        int i7 = 0;
        for (int i8 = 0; i8 < 32768; i8++) {
            if (iArr2[i8] > 0) {
                iArr3[i7] = i8;
                i7++;
            }
        }
        if (i5 > i2) {
            PriorityQueue priorityQueue = new PriorityQueue(i2, f26430g);
            priorityQueue.offer(new a(0, this.f26431a.length - 1));
            m30594a(priorityQueue, i2);
            this.f26433c = m30593a(priorityQueue);
            return;
        }
        this.f26433c = new ArrayList();
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = iArr3[i9];
            this.f26433c.add(new C9105c.c(m30600d(i10), iArr2[i10]));
        }
    }

    /* renamed from: a */
    static int m30591a(int i2) {
        return (i2 >> 10) & 31;
    }

    /* renamed from: a */
    static int m30592a(int i2, int i3, int i4) {
        return Color.rgb(m30598b(i2, 5, 8), m30598b(i3, 5, 8), m30598b(i4, 5, 8));
    }

    /* renamed from: a */
    private List<C9105c.c> m30593a(Collection<a> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<a> it = collection.iterator();
        while (it.hasNext()) {
            C9105c.c m30606e = it.next().m30606e();
            if (!m30596a(m30606e.m30616a())) {
                arrayList.add(m30606e);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void m30594a(PriorityQueue<a> priorityQueue, int i2) {
        a poll;
        while (priorityQueue.size() < i2 && (poll = priorityQueue.poll()) != null && poll.m30603b()) {
            if (!poll.m30603b()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int m30605d = poll.m30605d();
            a aVar = C9103a.this.new a(m30605d + 1, poll.f26437a);
            poll.f26437a = m30605d;
            poll.m30604c();
            priorityQueue.offer(aVar);
            priorityQueue.offer(poll);
        }
    }

    /* renamed from: a */
    static void m30595a(int[] iArr, int i2, int i3, int i4) {
        if (i2 == -2) {
            while (i3 <= i4) {
                int i5 = iArr[i3];
                iArr[i3] = (i5 & 31) | (((i5 >> 5) & 31) << 10) | (((i5 >> 10) & 31) << 5);
                i3++;
            }
            return;
        }
        if (i2 != -1) {
            return;
        }
        while (i3 <= i4) {
            int i6 = iArr[i3];
            iArr[i3] = ((i6 >> 10) & 31) | ((i6 & 31) << 10) | (((i6 >> 5) & 31) << 5);
            i3++;
        }
    }

    /* renamed from: a */
    private boolean m30596a(float[] fArr) {
        C9105c.b[] bVarArr = this.f26435e;
        if (bVarArr != null && bVarArr.length > 0) {
            int length = bVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (!this.f26435e[i2].mo30612a(fArr)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    static int m30597b(int i2) {
        return (i2 >> 5) & 31;
    }

    /* renamed from: b */
    private static int m30598b(int i2, int i3, int i4) {
        return (i4 > i3 ? i2 << (i4 - i3) : i2 >> (i3 - i4)) & ((1 << i4) - 1);
    }

    /* renamed from: c */
    static int m30599c(int i2) {
        return i2 & 31;
    }

    /* renamed from: d */
    private static int m30600d(int i2) {
        return m30592a((i2 >> 10) & 31, (i2 >> 5) & 31, i2 & 31);
    }
}
