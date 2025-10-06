package sg.bigo.ads.common.l;

import sg.bigo.ads.common.l.b.c;
import sg.bigo.ads.common.l.c.c;

/* loaded from: classes4.dex */
public abstract class b<Req extends sg.bigo.ads.common.l.b.c, Res extends sg.bigo.ads.common.l.c.c> {

    /* renamed from: c, reason: collision with root package name */
    public static b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.a> f18620c = new a();

    static class a<Req extends sg.bigo.ads.common.l.b.c> extends b<Req, sg.bigo.ads.common.l.c.a> {

        /* renamed from: a, reason: collision with root package name */
        Req f18621a;

        /* renamed from: b, reason: collision with root package name */
        sg.bigo.ads.common.l.c.a f18622b;

        /* renamed from: d, reason: collision with root package name */
        h f18623d;

        a() {
        }

        @Override // sg.bigo.ads.common.l.b
        public final /* bridge */ /* synthetic */ sg.bigo.ads.common.l.c.a a(sg.bigo.ads.common.l.c.a aVar) {
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // sg.bigo.ads.common.l.b
        public final /* bridge */ /* synthetic */ void a(sg.bigo.ads.common.l.b.c cVar, sg.bigo.ads.common.l.c.a aVar) {
            this.f18621a = cVar;
            this.f18622b = aVar;
        }

        @Override // sg.bigo.ads.common.l.b
        public final void a(Req req, h hVar) {
            this.f18621a = req;
            this.f18623d = hVar;
        }
    }

    public abstract Res a(sg.bigo.ads.common.l.c.a aVar);

    public void a(Req req) {
    }

    public void a(Req req, String str, int i2) {
    }

    public abstract void a(Req req, Res res);

    public abstract void a(Req req, h hVar);

    public boolean a(Req req, int i2) {
        return i2 >= 200 && i2 < 300;
    }
}
