package sg.bigo.ads.core.f.a;

/* loaded from: classes4.dex */
public final class l extends n implements Comparable<l> {

    /* renamed from: a, reason: collision with root package name */
    public final float f19667a;

    public l(String str, float f2) {
        super(str);
        this.f19667a = f2;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(l lVar) {
        return Double.compare(this.f19667a, lVar.f19667a);
    }

    @Override // sg.bigo.ads.core.f.a.n
    public final String toString() {
        return "{\"Content\":\"" + this.f19670b + "\",\"progress\":\"" + this.f19667a + "\"}";
    }
}
