package sg.bigo.ads.common.m;

/* loaded from: classes4.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    static final d f18693a;

    /* renamed from: b, reason: collision with root package name */
    final float[] f18694b;

    /* renamed from: c, reason: collision with root package name */
    final float[] f18695c;

    /* renamed from: d, reason: collision with root package name */
    final float[] f18696d = {0.24f, 0.52f, 0.24f};

    /* renamed from: e, reason: collision with root package name */
    boolean f18697e = true;

    static {
        d dVar = new d();
        f18693a = dVar;
        float[] fArr = dVar.f18695c;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
        float[] fArr2 = dVar.f18694b;
        fArr2[0] = 0.35f;
        fArr2[1] = 1.0f;
    }

    d() {
        float[] fArr = new float[3];
        this.f18694b = fArr;
        float[] fArr2 = new float[3];
        this.f18695c = fArr2;
        a(fArr);
        a(fArr2);
    }

    private static void a(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }
}
