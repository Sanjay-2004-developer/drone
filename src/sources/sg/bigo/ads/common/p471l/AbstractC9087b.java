package sg.bigo.ads.common.p471l;

import sg.bigo.ads.common.p471l.p473b.AbstractC9090c;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p471l.p474c.InterfaceC9095c;

/* renamed from: sg.bigo.ads.common.l.b */
/* loaded from: classes4.dex */
public abstract class AbstractC9087b<Req extends AbstractC9090c, Res extends InterfaceC9095c> {

    /* renamed from: c */
    public static AbstractC9087b<AbstractC9090c, C9093a> f26392c = new a();

    /* renamed from: sg.bigo.ads.common.l.b$a */
    static class a<Req extends AbstractC9090c> extends AbstractC9087b<Req, C9093a> {

        /* renamed from: a */
        Req f26393a;

        /* renamed from: b */
        C9093a f26394b;

        /* renamed from: d */
        C9101h f26395d;

        a() {
        }

        @Override // sg.bigo.ads.common.p471l.AbstractC9087b
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ C9093a mo30373a(C9093a c9093a) {
            return c9093a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // sg.bigo.ads.common.p471l.AbstractC9087b
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ void mo30374a(AbstractC9090c abstractC9090c, C9093a c9093a) {
            this.f26393a = abstractC9090c;
            this.f26394b = c9093a;
        }

        @Override // sg.bigo.ads.common.p471l.AbstractC9087b
        /* renamed from: a */
        public final void mo30375a(Req req, C9101h c9101h) {
            this.f26393a = req;
            this.f26395d = c9101h;
        }
    }

    /* renamed from: a */
    public abstract Res mo30373a(C9093a c9093a);

    /* renamed from: a */
    public void mo30570a(Req req) {
    }

    /* renamed from: a */
    public void mo30571a(Req req, String str, int i2) {
    }

    /* renamed from: a */
    public abstract void mo30374a(Req req, Res res);

    /* renamed from: a */
    public abstract void mo30375a(Req req, C9101h c9101h);

    /* renamed from: a */
    public boolean mo30572a(Req req, int i2) {
        return i2 >= 200 && i2 < 300;
    }
}
