package sg.bigo.ads.api.core;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final c f18298a;

    /* renamed from: b, reason: collision with root package name */
    public final sg.bigo.ads.api.a.i f18299b;

    /* renamed from: c, reason: collision with root package name */
    public final sg.bigo.ads.api.b f18300c;

    /* renamed from: d, reason: collision with root package name */
    public sg.bigo.ads.common.e f18301d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public sg.bigo.ads.common.e f18302a;

        /* renamed from: b, reason: collision with root package name */
        private final c f18303b;

        /* renamed from: c, reason: collision with root package name */
        private final sg.bigo.ads.api.a.i f18304c;

        /* renamed from: d, reason: collision with root package name */
        private final sg.bigo.ads.api.b f18305d;

        public a(c cVar, sg.bigo.ads.api.a.i iVar, sg.bigo.ads.api.b bVar) {
            this.f18303b = cVar;
            this.f18304c = iVar;
            this.f18305d = bVar;
        }

        public final g a() {
            g gVar = new g(this.f18303b, this.f18304c, this.f18305d, (byte) 0);
            gVar.f18301d = this.f18302a;
            return gVar;
        }
    }

    private g(c cVar, sg.bigo.ads.api.a.i iVar, sg.bigo.ads.api.b bVar) {
        this.f18298a = cVar;
        this.f18299b = iVar;
        this.f18300c = bVar;
    }

    /* synthetic */ g(c cVar, sg.bigo.ads.api.a.i iVar, sg.bigo.ads.api.b bVar, byte b2) {
        this(cVar, iVar, bVar);
    }

    public final g a(c cVar) {
        g gVar = new g(cVar, this.f18299b, this.f18300c);
        gVar.f18301d = this.f18301d;
        return gVar;
    }
}
