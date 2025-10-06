package sg.bigo.ads.core.f.a;

/* loaded from: classes4.dex */
public final class c extends n implements Comparable<c> {

    /* renamed from: a, reason: collision with root package name */
    public final int f19636a;

    public c(String str, int i2) {
        super(str);
        this.f19636a = i2;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(c cVar) {
        return this.f19636a - cVar.f19636a;
    }

    @Override // sg.bigo.ads.core.f.a.n
    public final String toString() {
        return "{\"Content\":\"" + this.f19670b + "\",\"pro_ms\":\"" + this.f19636a + "\"}";
    }
}
