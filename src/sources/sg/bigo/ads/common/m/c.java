package sg.bigo.ads.common.m;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.ArrayMap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    static final b f18675b = new b() { // from class: sg.bigo.ads.common.m.c.1
        @Override // sg.bigo.ads.common.m.c.b
        public final boolean a(float[] fArr) {
            float f2 = fArr[2];
            if (!(f2 >= 0.95f)) {
                if (!(f2 <= 0.05f)) {
                    float f3 = fArr[1];
                    if (!((f3 <= 0.1f && f2 >= 0.55f) || (f3 <= 0.5f && f2 >= 0.75f) || (f3 <= 0.2f && f2 >= 0.7f))) {
                        float f4 = fArr[0];
                        if (!(f4 >= 10.0f && f4 <= 37.0f && f3 <= 0.82f)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private final List<C0350c> f18677c;

    /* renamed from: d, reason: collision with root package name */
    private final List<d> f18678d;

    /* renamed from: f, reason: collision with root package name */
    private final SparseBooleanArray f18680f = new SparseBooleanArray();

    /* renamed from: e, reason: collision with root package name */
    private final Map<d, C0350c> f18679e = new ArrayMap();

    /* renamed from: a, reason: collision with root package name */
    public final C0350c f18676a = b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Bitmap f18681a;

        /* renamed from: b, reason: collision with root package name */
        private final List<d> f18682b;

        /* renamed from: c, reason: collision with root package name */
        private int f18683c;

        /* renamed from: d, reason: collision with root package name */
        private int f18684d;

        /* renamed from: e, reason: collision with root package name */
        private int f18685e;

        /* renamed from: f, reason: collision with root package name */
        private final List<b> f18686f;

        public a(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.f18682b = arrayList;
            this.f18683c = 16;
            this.f18684d = 12544;
            this.f18685e = -1;
            ArrayList arrayList2 = new ArrayList();
            this.f18686f = arrayList2;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(c.f18675b);
            this.f18681a = bitmap;
            arrayList.add(d.f18693a);
        }

        private static int[] a(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            return iArr;
        }

        private Bitmap b(Bitmap bitmap) {
            int max;
            int i2;
            double d2 = -1.0d;
            if (this.f18684d > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i3 = this.f18684d;
                if (width > i3) {
                    d2 = Math.sqrt(i3 / width);
                }
            } else if (this.f18685e > 0 && (max = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i2 = this.f18685e)) {
                d2 = i2 / max;
            }
            return d2 <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d2), (int) Math.ceil(bitmap.getHeight() * d2), false);
        }

        public final c a() {
            b[] bVarArr;
            Bitmap bitmap = this.f18681a;
            if (bitmap == null) {
                throw new AssertionError();
            }
            Bitmap b2 = b(bitmap);
            int[] a2 = a(b2);
            int i2 = this.f18683c;
            if (this.f18686f.isEmpty()) {
                bVarArr = null;
            } else {
                List<b> list = this.f18686f;
                bVarArr = (b[]) list.toArray(new b[list.size()]);
            }
            sg.bigo.ads.common.m.a aVar = new sg.bigo.ads.common.m.a(a2, i2, bVarArr);
            if (b2 != this.f18681a) {
                b2.recycle();
            }
            c cVar = new c(aVar.f18661c, this.f18682b);
            cVar.a();
            return cVar;
        }
    }

    interface b {
        boolean a(float[] fArr);
    }

    /* renamed from: sg.bigo.ads.common.m.c$c, reason: collision with other inner class name */
    public static final class C0350c {

        /* renamed from: a, reason: collision with root package name */
        public final int f18687a;

        /* renamed from: b, reason: collision with root package name */
        final int f18688b;

        /* renamed from: c, reason: collision with root package name */
        private final int f18689c;

        /* renamed from: d, reason: collision with root package name */
        private final int f18690d;

        /* renamed from: e, reason: collision with root package name */
        private final int f18691e;

        /* renamed from: f, reason: collision with root package name */
        private float[] f18692f;

        public C0350c(int i2, int i3) {
            this.f18689c = Color.red(i2);
            this.f18690d = Color.green(i2);
            this.f18691e = Color.blue(i2);
            this.f18687a = i2;
            this.f18688b = i3;
        }

        public final float[] a() {
            if (this.f18692f == null) {
                this.f18692f = new float[3];
            }
            sg.bigo.ads.common.m.b.a(this.f18689c, this.f18690d, this.f18691e, this.f18692f);
            return this.f18692f;
        }
    }

    c(List<C0350c> list, List<d> list2) {
        this.f18677c = list;
        this.f18678d = list2;
    }

    public static a a(Bitmap bitmap) {
        return new a(bitmap);
    }

    private C0350c b() {
        int size = this.f18677c.size();
        int i2 = Integer.MIN_VALUE;
        C0350c c0350c = null;
        for (int i3 = 0; i3 < size; i3++) {
            C0350c c0350c2 = this.f18677c.get(i3);
            if (c0350c2.f18688b > i2) {
                i2 = c0350c2.f18688b;
                c0350c = c0350c2;
            }
        }
        return c0350c;
    }

    final void a() {
        int size = this.f18678d.size();
        char c2 = 0;
        int i2 = 0;
        while (i2 < size) {
            d dVar = this.f18678d.get(i2);
            int length = dVar.f18696d.length;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i3 = 0; i3 < length; i3++) {
                float f4 = dVar.f18696d[i3];
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                int length2 = dVar.f18696d.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    if (dVar.f18696d[i4] > 0.0f) {
                        float[] fArr = dVar.f18696d;
                        fArr[i4] = fArr[i4] / f3;
                    }
                }
            }
            Map<d, C0350c> map = this.f18679e;
            int size2 = this.f18677c.size();
            C0350c c0350c = null;
            int i5 = 0;
            float f5 = 0.0f;
            while (i5 < size2) {
                C0350c c0350c2 = this.f18677c.get(i5);
                float[] a2 = c0350c2.a();
                if (a2[1] >= dVar.f18694b[c2] && a2[1] <= dVar.f18694b[2] && a2[2] >= dVar.f18695c[c2] && a2[2] <= dVar.f18695c[2] && !this.f18680f.get(c0350c2.f18687a)) {
                    float[] a3 = c0350c2.a();
                    C0350c c0350c3 = this.f18676a;
                    float abs = (dVar.f18696d[c2] > f2 ? dVar.f18696d[c2] * (1.0f - Math.abs(a3[1] - dVar.f18694b[1])) : 0.0f) + (dVar.f18696d[1] > f2 ? dVar.f18696d[1] * (1.0f - Math.abs(a3[2] - dVar.f18695c[1])) : 0.0f) + (dVar.f18696d[2] > 0.0f ? dVar.f18696d[2] * (c0350c2.f18688b / (c0350c3 != null ? c0350c3.f18688b : 1)) : 0.0f);
                    if (c0350c == null || abs > f5) {
                        c0350c = c0350c2;
                        f5 = abs;
                    }
                }
                i5++;
                c2 = 0;
                f2 = 0.0f;
            }
            if (c0350c != null && dVar.f18697e) {
                this.f18680f.append(c0350c.f18687a, true);
            }
            map.put(dVar, c0350c);
            i2++;
            c2 = 0;
        }
        this.f18680f.clear();
    }
}
