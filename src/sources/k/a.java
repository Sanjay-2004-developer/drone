package k;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    public static final int f17411e = -1;

    /* renamed from: a, reason: collision with root package name */
    private final EnumC0316a f17412a;

    /* renamed from: b, reason: collision with root package name */
    private final long f17413b;

    /* renamed from: c, reason: collision with root package name */
    private final long f17414c;

    /* renamed from: d, reason: collision with root package name */
    private final long f17415d;

    /* renamed from: k.a$a, reason: collision with other inner class name */
    public enum EnumC0316a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public a(EnumC0316a enumC0316a, long j2, long j3, long j4) {
        this.f17412a = enumC0316a;
        this.f17413b = j2;
        this.f17414c = j3;
        this.f17415d = j4;
    }

    public EnumC0316a a() {
        return this.f17412a;
    }

    public long b() {
        return this.f17415d;
    }

    public long c() {
        return this.f17414c;
    }

    public long d() {
        return this.f17413b;
    }

    public boolean e() {
        EnumC0316a enumC0316a = this.f17412a;
        return enumC0316a == EnumC0316a.AUTOMATIC_LOAD_AFTER_CLOSE || enumC0316a == EnumC0316a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    public boolean f() {
        EnumC0316a enumC0316a = this.f17412a;
        return enumC0316a == EnumC0316a.MANUAL || enumC0316a == EnumC0316a.MANUAL_WITH_AUTOMATIC_RELOAD;
    }
}
