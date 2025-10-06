package sg.bigo.ads.common.p475m;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.ArrayMap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: sg.bigo.ads.common.m.c */
/* loaded from: classes4.dex */
public final class C9105c {

    /* renamed from: b */
    static final b f26447b = new b() { // from class: sg.bigo.ads.common.m.c.1
        @Override // sg.bigo.ads.common.p475m.C9105c.b
        /* renamed from: a */
        public final boolean mo30612a(float[] fArr) {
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

    /* renamed from: c */
    private final List<c> f26449c;

    /* renamed from: d */
    private final List<C9106d> f26450d;

    /* renamed from: f */
    private final SparseBooleanArray f26452f = new SparseBooleanArray();

    /* renamed from: e */
    private final Map<C9106d, c> f26451e = new ArrayMap();

    /* renamed from: a */
    public final c f26448a = m30610b();

    /* renamed from: sg.bigo.ads.common.m.c$a */
    public static final class a {

        /* renamed from: a */
        private final Bitmap f26453a;

        /* renamed from: b */
        private final List<C9106d> f26454b;

        /* renamed from: c */
        private int f26455c;

        /* renamed from: d */
        private int f26456d;

        /* renamed from: e */
        private int f26457e;

        /* renamed from: f */
        private final List<b> f26458f;

        public a(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.f26454b = arrayList;
            this.f26455c = 16;
            this.f26456d = 12544;
            this.f26457e = -1;
            ArrayList arrayList2 = new ArrayList();
            this.f26458f = arrayList2;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(C9105c.f26447b);
            this.f26453a = bitmap;
            arrayList.add(C9106d.f26465a);
        }

        /* renamed from: a */
        private static int[] m30613a(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            return iArr;
        }

        /* renamed from: b */
        private Bitmap m30614b(Bitmap bitmap) {
            int max;
            int i2;
            double d2 = -1.0d;
            if (this.f26456d > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i3 = this.f26456d;
                if (width > i3) {
                    d2 = Math.sqrt(i3 / width);
                }
            } else if (this.f26457e > 0 && (max = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i2 = this.f26457e)) {
                d2 = i2 / max;
            }
            return d2 <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d2), (int) Math.ceil(bitmap.getHeight() * d2), false);
        }

        /* renamed from: a */
        public final C9105c m30615a() {
            b[] bVarArr;
            Bitmap bitmap = this.f26453a;
            if (bitmap == null) {
                throw new AssertionError();
            }
            Bitmap m30614b = m30614b(bitmap);
            int[] m30613a = m30613a(m30614b);
            int i2 = this.f26455c;
            if (this.f26458f.isEmpty()) {
                bVarArr = null;
            } else {
                List<b> list = this.f26458f;
                bVarArr = (b[]) list.toArray(new b[list.size()]);
            }
            C9103a c9103a = new C9103a(m30613a, i2, bVarArr);
            if (m30614b != this.f26453a) {
                m30614b.recycle();
            }
            C9105c c9105c = new C9105c(c9103a.f26433c, this.f26454b);
            c9105c.m30611a();
            return c9105c;
        }
    }

    /* renamed from: sg.bigo.ads.common.m.c$b */
    interface b {
        /* renamed from: a */
        boolean mo30612a(float[] fArr);
    }

    /* renamed from: sg.bigo.ads.common.m.c$c */
    public static final class c {

        /* renamed from: a */
        public final int f26459a;

        /* renamed from: b */
        final int f26460b;

        /* renamed from: c */
        private final int f26461c;

        /* renamed from: d */
        private final int f26462d;

        /* renamed from: e */
        private final int f26463e;

        /* renamed from: f */
        private float[] f26464f;

        public c(int i2, int i3) {
            this.f26461c = Color.red(i2);
            this.f26462d = Color.green(i2);
            this.f26463e = Color.blue(i2);
            this.f26459a = i2;
            this.f26460b = i3;
        }

        /* renamed from: a */
        public final float[] m30616a() {
            if (this.f26464f == null) {
                this.f26464f = new float[3];
            }
            C9104b.m30608a(this.f26461c, this.f26462d, this.f26463e, this.f26464f);
            return this.f26464f;
        }
    }

    C9105c(List<c> list, List<C9106d> list2) {
        this.f26449c = list;
        this.f26450d = list2;
    }

    /* renamed from: a */
    public static a m30609a(Bitmap bitmap) {
        return new a(bitmap);
    }

    /* renamed from: b */
    private c m30610b() {
        int size = this.f26449c.size();
        int i2 = Integer.MIN_VALUE;
        c cVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            c cVar2 = this.f26449c.get(i3);
            if (cVar2.f26460b > i2) {
                i2 = cVar2.f26460b;
                cVar = cVar2;
            }
        }
        return cVar;
    }

    /* renamed from: a */
    final void m30611a() {
        int size = this.f26450d.size();
        char c2 = 0;
        int i2 = 0;
        while (i2 < size) {
            C9106d c9106d = this.f26450d.get(i2);
            int length = c9106d.f26468d.length;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i3 = 0; i3 < length; i3++) {
                float f4 = c9106d.f26468d[i3];
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                int length2 = c9106d.f26468d.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    if (c9106d.f26468d[i4] > 0.0f) {
                        float[] fArr = c9106d.f26468d;
                        fArr[i4] = fArr[i4] / f3;
                    }
                }
            }
            Map<C9106d, c> map = this.f26451e;
            int size2 = this.f26449c.size();
            c cVar = null;
            int i5 = 0;
            float f5 = 0.0f;
            while (i5 < size2) {
                c cVar2 = this.f26449c.get(i5);
                float[] m30616a = cVar2.m30616a();
                if (m30616a[1] >= c9106d.f26466b[c2] && m30616a[1] <= c9106d.f26466b[2] && m30616a[2] >= c9106d.f26467c[c2] && m30616a[2] <= c9106d.f26467c[2] && !this.f26452f.get(cVar2.f26459a)) {
                    float[] m30616a2 = cVar2.m30616a();
                    c cVar3 = this.f26448a;
                    float abs = (c9106d.f26468d[c2] > f2 ? c9106d.f26468d[c2] * (1.0f - Math.abs(m30616a2[1] - c9106d.f26466b[1])) : 0.0f) + (c9106d.f26468d[1] > f2 ? c9106d.f26468d[1] * (1.0f - Math.abs(m30616a2[2] - c9106d.f26467c[1])) : 0.0f) + (c9106d.f26468d[2] > 0.0f ? c9106d.f26468d[2] * (cVar2.f26460b / (cVar3 != null ? cVar3.f26460b : 1)) : 0.0f);
                    if (cVar == null || abs > f5) {
                        cVar = cVar2;
                        f5 = abs;
                    }
                }
                i5++;
                c2 = 0;
                f2 = 0.0f;
            }
            if (cVar != null && c9106d.f26469e) {
                this.f26452f.append(cVar.f26459a, true);
            }
            map.put(c9106d, cVar);
            i2++;
            c2 = 0;
        }
        this.f26452f.clear();
    }
}
