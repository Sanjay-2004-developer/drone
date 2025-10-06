package sg.bigo.ads.common.l;

/* loaded from: classes4.dex */
public class h extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final int f18655a;

    /* renamed from: b, reason: collision with root package name */
    private String f18656b;

    /* renamed from: c, reason: collision with root package name */
    private Exception f18657c;

    public h(int i2, Exception exc) {
        this.f18655a = i2;
        this.f18657c = exc;
    }

    public h(int i2, String str) {
        this.f18655a = i2;
        this.f18656b = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Exception exc = this.f18657c;
        return exc != null ? exc.getMessage() : this.f18656b;
    }
}
