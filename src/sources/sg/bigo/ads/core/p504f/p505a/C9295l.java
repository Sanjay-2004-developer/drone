package sg.bigo.ads.core.p504f.p505a;

/* renamed from: sg.bigo.ads.core.f.a.l */
/* loaded from: classes4.dex */
public final class C9295l extends C9297n implements Comparable<C9295l> {

    /* renamed from: a */
    public final float f27533a;

    public C9295l(String str, float f2) {
        super(str);
        this.f27533a = f2;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C9295l c9295l) {
        return Double.compare(this.f27533a, c9295l.f27533a);
    }

    @Override // sg.bigo.ads.core.p504f.p505a.C9297n
    public final String toString() {
        return "{\"Content\":\"" + this.f27536b + "\",\"progress\":\"" + this.f27533a + "\"}";
    }
}
