package sg.bigo.ads.ad;

import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.core.g;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: sg.bigo.ads.ad.a$a, reason: collision with other inner class name */
    static class C0322a implements AdBid {

        /* renamed from: a, reason: collision with root package name */
        private final g f17514a;

        /* renamed from: b, reason: collision with root package name */
        private final sg.bigo.ads.api.core.c f17515b;

        /* renamed from: c, reason: collision with root package name */
        private final sg.bigo.ads.core.e.a.a f17516c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f17517d = false;

        /* renamed from: e, reason: collision with root package name */
        private boolean f17518e = false;

        public C0322a(g gVar, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.core.e.a.a aVar) {
            this.f17514a = gVar;
            this.f17515b = cVar;
            this.f17516c = aVar;
        }

        @Override // sg.bigo.ads.api.AdBid
        public final double getPrice() {
            return this.f17515b.X();
        }

        @Override // sg.bigo.ads.api.AdBid
        public final void notifyLoss(Double d2, String str, int i2) {
            if (this.f17518e) {
                return;
            }
            this.f17518e = true;
            if (d2 != null) {
                this.f17516c.a("first_price", String.valueOf(d2));
            }
            if (str != null) {
                this.f17516c.a("first_bidder", str);
            }
            this.f17516c.a("loss_reason", String.valueOf(i2));
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.4

                /* renamed from: a */
                final /* synthetic */ boolean f19523a = false;

                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a.this.d(this.f19523a);
                }
            });
            sg.bigo.ads.api.core.c cVar = this.f17515b;
            sg.bigo.ads.core.d.a.a(cVar, cVar.Y(), d2, str, i2);
        }

        @Override // sg.bigo.ads.api.AdBid
        public final void notifyWin(Double d2, String str) {
            if (this.f17517d) {
                return;
            }
            this.f17517d = true;
            if (d2 != null) {
                this.f17516c.a("sec_price", String.valueOf(d2));
            }
            if (str != null) {
                this.f17516c.a("sec_bidder", str);
            }
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.3

                /* renamed from: a */
                final /* synthetic */ boolean f19521a = false;

                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a.this.c(this.f19521a);
                }
            });
            sg.bigo.ads.api.core.c cVar = this.f17515b;
            sg.bigo.ads.core.d.a.a(cVar, cVar.Y(), d2, str);
            sg.bigo.ads.core.b.b.a().a("win", sg.bigo.ads.core.b.a.a("win", this.f17514a, Integer.valueOf(this.f17515b.Y()), d2 == null ? null : String.valueOf(d2), str));
        }
    }
}
