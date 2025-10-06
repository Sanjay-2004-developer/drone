package sg.bigo.ads.controller.a;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f18898a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18899b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f18900c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18901d;

    /* renamed from: e, reason: collision with root package name */
    public final String f18902e;

    public g(String str, boolean z) {
        this(str, true, z, 0, "success");
    }

    public g(String str, boolean z, boolean z2, int i2, String str2) {
        this.f18898a = str;
        this.f18899b = z;
        this.f18900c = z2;
        this.f18901d = i2;
        this.f18902e = str2;
    }

    public static g a(String str, boolean z, int i2, String str2) {
        return new g(str, false, z, i2, str2);
    }

    public final String toString() {
        return super.toString();
    }
}
