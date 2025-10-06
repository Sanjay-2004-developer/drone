package sg.bigo.ads.common.p471l;

/* renamed from: sg.bigo.ads.common.l.h */
/* loaded from: classes4.dex */
public class C9101h extends Exception {

    /* renamed from: a */
    public final int f26427a;

    /* renamed from: b */
    private String f26428b;

    /* renamed from: c */
    private Exception f26429c;

    public C9101h(int i2, Exception exc) {
        this.f26427a = i2;
        this.f26429c = exc;
    }

    public C9101h(int i2, String str) {
        this.f26427a = i2;
        this.f26428b = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Exception exc = this.f26429c;
        return exc != null ? exc.getMessage() : this.f26428b;
    }
}
