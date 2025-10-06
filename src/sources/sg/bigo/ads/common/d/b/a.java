package sg.bigo.ads.common.d.b;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    String f18441a;

    /* renamed from: b, reason: collision with root package name */
    sg.bigo.ads.common.d.a f18442b;

    /* renamed from: c, reason: collision with root package name */
    d f18443c;

    /* renamed from: d, reason: collision with root package name */
    float f18444d;

    /* renamed from: e, reason: collision with root package name */
    int f18445e;

    /* renamed from: f, reason: collision with root package name */
    String f18446f;

    public a(sg.bigo.ads.common.d.a aVar) {
        this.f18442b = aVar;
        this.f18441a = aVar.f18397a;
    }

    protected final void a(long j2) {
        this.f18442b.f18404h = j2;
    }

    protected final void b(long j2) {
        this.f18442b.f18402f = j2;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != a.class) {
            return false;
        }
        a aVar = (a) obj;
        return this.f18441a.equals(aVar.f18441a) && this.f18442b.f18400d.equals(aVar.f18442b.f18400d) && this.f18442b.f18399c.equals(aVar.f18442b.f18399c);
    }

    public String toString() {
        return this.f18442b.toString();
    }
}
