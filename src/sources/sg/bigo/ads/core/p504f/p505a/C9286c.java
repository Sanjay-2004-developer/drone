package sg.bigo.ads.core.p504f.p505a;

/* renamed from: sg.bigo.ads.core.f.a.c */
/* loaded from: classes4.dex */
public final class C9286c extends C9297n implements Comparable<C9286c> {

    /* renamed from: a */
    public final int f27502a;

    public C9286c(String str, int i2) {
        super(str);
        this.f27502a = i2;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C9286c c9286c) {
        return this.f27502a - c9286c.f27502a;
    }

    @Override // sg.bigo.ads.core.p504f.p505a.C9297n
    public final String toString() {
        return "{\"Content\":\"" + this.f27536b + "\",\"pro_ms\":\"" + this.f27502a + "\"}";
    }
}
