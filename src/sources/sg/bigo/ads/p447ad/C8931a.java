package sg.bigo.ads.p447ad;

import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.core.p493b.C9242a;
import sg.bigo.ads.core.p493b.C9244b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p502e.p503a.C9261a;

/* renamed from: sg.bigo.ads.ad.a */
/* loaded from: classes4.dex */
public final class C8931a {

    /* renamed from: sg.bigo.ads.ad.a$a */
    static class a implements AdBid {

        /* renamed from: a */
        private final C9011g f25214a;

        /* renamed from: b */
        private final InterfaceC9007c f25215b;

        /* renamed from: c */
        private final C9261a f25216c;

        /* renamed from: d */
        private boolean f25217d = false;

        /* renamed from: e */
        private boolean f25218e = false;

        public a(C9011g c9011g, InterfaceC9007c interfaceC9007c, C9261a c9261a) {
            this.f25214a = c9011g;
            this.f25215b = interfaceC9007c;
            this.f25216c = c9261a;
        }

        @Override // sg.bigo.ads.api.AdBid
        public final double getPrice() {
            return this.f25215b.mo30093X();
        }

        @Override // sg.bigo.ads.api.AdBid
        public final void notifyLoss(Double d2, String str, int i2) {
            if (this.f25218e) {
                return;
            }
            this.f25218e = true;
            if (d2 != null) {
                this.f25216c.m31210a("first_price", String.valueOf(d2));
            }
            if (str != null) {
                this.f25216c.m31210a("first_bidder", str);
            }
            this.f25216c.m31210a("loss_reason", String.valueOf(i2));
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.4

                /* renamed from: a */
                final /* synthetic */ boolean f27387a = false;

                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C9261a.this.m31216d(this.f27387a);
                }
            });
            InterfaceC9007c interfaceC9007c = this.f25215b;
            C9252a.m31141a(interfaceC9007c, interfaceC9007c.mo30094Y(), d2, str, i2);
        }

        @Override // sg.bigo.ads.api.AdBid
        public final void notifyWin(Double d2, String str) {
            if (this.f25217d) {
                return;
            }
            this.f25217d = true;
            if (d2 != null) {
                this.f25216c.m31210a("sec_price", String.valueOf(d2));
            }
            if (str != null) {
                this.f25216c.m31210a("sec_bidder", str);
            }
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.a.3

                /* renamed from: a */
                final /* synthetic */ boolean f27385a = false;

                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C9261a.this.m31215c(this.f27385a);
                }
            });
            InterfaceC9007c interfaceC9007c = this.f25215b;
            C9252a.m31140a(interfaceC9007c, interfaceC9007c.mo30094Y(), d2, str);
            C9244b.m31074a().m31075a("win", C9242a.m31070a("win", this.f25214a, Integer.valueOf(this.f25215b.mo30094Y()), d2 == null ? null : String.valueOf(d2), str));
        }
    }
}
