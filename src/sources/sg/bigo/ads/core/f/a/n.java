package sg.bigo.ads.core.f.a;

/* loaded from: classes4.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private boolean f19669a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19670b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19671c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f19672d;

    public n(String str) {
        this.f19672d = false;
        this.f19669a = true;
        this.f19670b = str;
    }

    public n(String str, byte b2) {
        this(str);
        this.f19672d = true;
    }

    public String toString() {
        return "{\"Content\":\"" + this.f19670b + "\"}";
    }
}
