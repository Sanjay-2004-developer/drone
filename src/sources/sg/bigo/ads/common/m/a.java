package sg.bigo.ads.common.m;

import android.graphics.Color;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import sg.bigo.ads.common.m.c;

/* loaded from: classes4.dex */
final class a {

    /* renamed from: g, reason: collision with root package name */
    private static final Comparator<C0349a> f18658g = new Comparator<C0349a>() { // from class: sg.bigo.ads.common.m.a.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(C0349a c0349a, C0349a c0349a2) {
            return c0349a2.a() - c0349a.a();
        }
    };

    /* renamed from: a, reason: collision with root package name */
    final int[] f18659a;

    /* renamed from: b, reason: collision with root package name */
    final int[] f18660b;

    /* renamed from: c, reason: collision with root package name */
    final List<c.C0350c> f18661c;

    /* renamed from: e, reason: collision with root package name */
    final c.b[] f18663e;

    /* renamed from: f, reason: collision with root package name */
    private final float[] f18664f = new float[3];

    /* renamed from: d, reason: collision with root package name */
    final TimingLogger f18662d = null;

    /* renamed from: sg.bigo.ads.common.m.a$a, reason: collision with other inner class name */
    class C0349a {

        /* renamed from: a, reason: collision with root package name */
        int f18665a;

        /* renamed from: c, reason: collision with root package name */
        private int f18667c;

        /* renamed from: d, reason: collision with root package name */
        private int f18668d;

        /* renamed from: e, reason: collision with root package name */
        private int f18669e;

        /* renamed from: f, reason: collision with root package name */
        private int f18670f;

        /* renamed from: g, reason: collision with root package name */
        private int f18671g;

        /* renamed from: h, reason: collision with root package name */
        private int f18672h;

        /* renamed from: i, reason: collision with root package name */
        private int f18673i;

        /* renamed from: j, reason: collision with root package name */
        private int f18674j;

        C0349a(int i2, int i3) {
            this.f18667c = i2;
            this.f18665a = i3;
            c();
        }

        private int f() {
            return (this.f18665a + 1) - this.f18667c;
        }

        final int a() {
            return ((this.f18670f - this.f18669e) + 1) * ((this.f18672h - this.f18671g) + 1) * ((this.f18674j - this.f18673i) + 1);
        }

        final boolean b() {
            return f() > 1;
        }

        final void c() {
            int[] iArr = a.this.f18659a;
            int[] iArr2 = a.this.f18660b;
            int i2 = Integer.MAX_VALUE;
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MIN_VALUE;
            int i7 = Integer.MIN_VALUE;
            int i8 = 0;
            for (int i9 = this.f18667c; i9 <= this.f18665a; i9++) {
                int i10 = iArr[i9];
                i8 += iArr2[i10];
                int a2 = a.a(i10);
                int b2 = a.b(i10);
                int c2 = a.c(i10);
                if (a2 > i5) {
                    i5 = a2;
                }
                if (a2 < i2) {
                    i2 = a2;
                }
                if (b2 > i6) {
                    i6 = b2;
                }
                if (b2 < i3) {
                    i3 = b2;
                }
                if (c2 > i7) {
                    i7 = c2;
                }
                if (c2 < i4) {
                    i4 = c2;
                }
            }
            this.f18669e = i2;
            this.f18670f = i5;
            this.f18671g = i3;
            this.f18672h = i6;
            this.f18673i = i4;
            this.f18674j = i7;
            this.f18668d = i8;
        }

        final int d() {
            int i2 = this.f18670f - this.f18669e;
            int i3 = this.f18672h - this.f18671g;
            int i4 = this.f18674j - this.f18673i;
            int i5 = (i2 < i3 || i2 < i4) ? (i3 < i2 || i3 < i4) ? -1 : -2 : -3;
            int[] iArr = a.this.f18659a;
            int[] iArr2 = a.this.f18660b;
            a.a(iArr, i5, this.f18667c, this.f18665a);
            Arrays.sort(iArr, this.f18667c, this.f18665a + 1);
            a.a(iArr, i5, this.f18667c, this.f18665a);
            int i6 = this.f18668d / 2;
            int i7 = this.f18667c;
            int i8 = 0;
            while (true) {
                int i9 = this.f18665a;
                if (i7 > i9) {
                    return this.f18667c;
                }
                i8 += iArr2[iArr[i7]];
                if (i8 >= i6) {
                    return Math.min(i9 - 1, i7);
                }
                i7++;
            }
        }

        final c.C0350c e() {
            int[] iArr = a.this.f18659a;
            int[] iArr2 = a.this.f18660b;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = this.f18667c; i6 <= this.f18665a; i6++) {
                int i7 = iArr[i6];
                int i8 = iArr2[i7];
                i3 += i8;
                i2 += a.a(i7) * i8;
                i4 += a.b(i7) * i8;
                i5 += i8 * a.c(i7);
            }
            float f2 = i3;
            return new c.C0350c(a.a(Math.round(i2 / f2), Math.round(i4 / f2), Math.round(i5 / f2)), i3);
        }
    }

    a(int[] iArr, int i2, c.b[] bVarArr) {
        this.f18663e = bVarArr;
        int[] iArr2 = new int[32768];
        this.f18660b = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int b2 = b(Color.blue(i4), 8, 5) | (b(Color.red(i4), 8, 5) << 10) | (b(Color.green(i4), 8, 5) << 5);
            iArr[i3] = b2;
            iArr2[b2] = iArr2[b2] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int d2 = d(i6);
                b.a(Color.red(d2), Color.green(d2), Color.blue(d2), this.f18664f);
                if (a(this.f18664f)) {
                    iArr2[i6] = 0;
                }
            }
            if (iArr2[i6] > 0) {
                i5++;
            }
        }
        int[] iArr3 = new int[i5];
        this.f18659a = iArr3;
        int i7 = 0;
        for (int i8 = 0; i8 < 32768; i8++) {
            if (iArr2[i8] > 0) {
                iArr3[i7] = i8;
                i7++;
            }
        }
        if (i5 > i2) {
            PriorityQueue priorityQueue = new PriorityQueue(i2, f18658g);
            priorityQueue.offer(new C0349a(0, this.f18659a.length - 1));
            a(priorityQueue, i2);
            this.f18661c = a(priorityQueue);
            return;
        }
        this.f18661c = new ArrayList();
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = iArr3[i9];
            this.f18661c.add(new c.C0350c(d(i10), iArr2[i10]));
        }
    }

    static int a(int i2) {
        return (i2 >> 10) & 31;
    }

    static int a(int i2, int i3, int i4) {
        return Color.rgb(b(i2, 5, 8), b(i3, 5, 8), b(i4, 5, 8));
    }

    private List<c.C0350c> a(Collection<C0349a> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<C0349a> it = collection.iterator();
        while (it.hasNext()) {
            c.C0350c e2 = it.next().e();
            if (!a(e2.a())) {
                arrayList.add(e2);
            }
        }
        return arrayList;
    }

    private static void a(PriorityQueue<C0349a> priorityQueue, int i2) {
        C0349a poll;
        while (priorityQueue.size() < i2 && (poll = priorityQueue.poll()) != null && poll.b()) {
            if (!poll.b()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int d2 = poll.d();
            C0349a c0349a = a.this.new C0349a(d2 + 1, poll.f18665a);
            poll.f18665a = d2;
            poll.c();
            priorityQueue.offer(c0349a);
            priorityQueue.offer(poll);
        }
    }

    static void a(int[] iArr, int i2, int i3, int i4) {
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

    private boolean a(float[] fArr) {
        c.b[] bVarArr = this.f18663e;
        if (bVarArr != null && bVarArr.length > 0) {
            int length = bVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (!this.f18663e[i2].a(fArr)) {
                    return true;
                }
            }
        }
        return false;
    }

    static int b(int i2) {
        return (i2 >> 5) & 31;
    }

    private static int b(int i2, int i3, int i4) {
        return (i4 > i3 ? i2 << (i4 - i3) : i2 >> (i3 - i4)) & ((1 << i4) - 1);
    }

    static int c(int i2) {
        return i2 & 31;
    }

    private static int d(int i2) {
        return a((i2 >> 10) & 31, (i2 >> 5) & 31, i2 & 31);
    }
}
