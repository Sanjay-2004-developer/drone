package sg.bigo.ads.common.p475m;

/* renamed from: sg.bigo.ads.common.m.d */
/* loaded from: classes4.dex */
final class C9106d {

    /* renamed from: a */
    static final C9106d f26465a;

    /* renamed from: b */
    final float[] f26466b;

    /* renamed from: c */
    final float[] f26467c;

    /* renamed from: d */
    final float[] f26468d = {0.24f, 0.52f, 0.24f};

    /* renamed from: e */
    boolean f26469e = true;

    static {
        C9106d c9106d = new C9106d();
        f26465a = c9106d;
        float[] fArr = c9106d.f26467c;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
        float[] fArr2 = c9106d.f26466b;
        fArr2[0] = 0.35f;
        fArr2[1] = 1.0f;
    }

    C9106d() {
        float[] fArr = new float[3];
        this.f26466b = fArr;
        float[] fArr2 = new float[3];
        this.f26467c = fArr2;
        m30617a(fArr);
        m30617a(fArr2);
    }

    /* renamed from: a */
    private static void m30617a(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }
}
