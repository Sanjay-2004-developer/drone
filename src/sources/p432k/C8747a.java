package p432k;

/* renamed from: k.a */
/* loaded from: classes4.dex */
public class C8747a {

    /* renamed from: e */
    public static final int f25068e = -1;

    /* renamed from: a */
    private final a f25069a;

    /* renamed from: b */
    private final long f25070b;

    /* renamed from: c */
    private final long f25071c;

    /* renamed from: d */
    private final long f25072d;

    /* renamed from: k.a$a */
    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public C8747a(a aVar, long j2, long j3, long j4) {
        this.f25069a = aVar;
        this.f25070b = j2;
        this.f25071c = j3;
        this.f25072d = j4;
    }

    /* renamed from: a */
    public a m29316a() {
        return this.f25069a;
    }

    /* renamed from: b */
    public long m29317b() {
        return this.f25072d;
    }

    /* renamed from: c */
    public long m29318c() {
        return this.f25071c;
    }

    /* renamed from: d */
    public long m29319d() {
        return this.f25070b;
    }

    /* renamed from: e */
    public boolean m29320e() {
        a aVar = this.f25069a;
        return aVar == a.AUTOMATIC_LOAD_AFTER_CLOSE || aVar == a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    /* renamed from: f */
    public boolean m29321f() {
        a aVar = this.f25069a;
        return aVar == a.MANUAL || aVar == a.MANUAL_WITH_AUTOMATIC_RELOAD;
    }
}
