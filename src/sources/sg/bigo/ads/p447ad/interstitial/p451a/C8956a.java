package sg.bigo.ads.p447ad.interstitial.p451a;

import android.content.Context;
import android.view.View;
import java.util.Iterator;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p504f.p505a.C9269a;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.player.C9347c;
import sg.bigo.ads.p447ad.interstitial.p451a.p452a.C8958b;
import sg.bigo.ads.p447ad.interstitial.p451a.p452a.C8959c;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c;

/* renamed from: sg.bigo.ads.ad.interstitial.a.a */
/* loaded from: classes4.dex */
public final class C8956a implements InterfaceC8962b, InterfaceC8963c {

    /* renamed from: a */
    public boolean f25489a;

    /* renamed from: b */
    public InterfaceC8961a f25490b;

    /* renamed from: c */
    final InterfaceC8961a.a f25491c = new InterfaceC8961a.a();

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a$a */
    final class a implements InterfaceC8962b.a {
        private a() {
        }

        /* synthetic */ a(C8956a c8956a, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: a */
        public final void mo29758a() {
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: a */
        public final void mo29759a(InterfaceC9007c interfaceC9007c) {
            C8956a.this.f25491c.m29782a(interfaceC9007c, 6, 0L);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: a */
        public final void mo29760a(InterfaceC9007c interfaceC9007c, long j2) {
            C8956a.this.f25491c.m29782a(interfaceC9007c, 0, j2);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: b */
        public final void mo29761b() {
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: b */
        public final void mo29762b(InterfaceC9007c interfaceC9007c, long j2) {
            C8956a.this.f25491c.m29782a(interfaceC9007c, 2, j2);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: c */
        public final void mo29763c(InterfaceC9007c interfaceC9007c, long j2) {
            C8956a.this.f25491c.m29782a(interfaceC9007c, 1, j2);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: c */
        public final boolean mo29764c() {
            return true;
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: d */
        public final void mo29765d(InterfaceC9007c interfaceC9007c, long j2) {
            C8956a.this.f25491c.m29782a(interfaceC9007c, 5, j2);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a$b */
    final class b implements InterfaceC8963c.b {
        private b() {
        }

        /* synthetic */ b(C8956a c8956a, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c.b
        /* renamed from: a */
        public final void mo29767a(InterfaceC9007c interfaceC9007c) {
            C8956a.this.f25491c.m29782a(interfaceC9007c, 6, 0L);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c.b
        /* renamed from: a */
        public final void mo29768a(InterfaceC9007c interfaceC9007c, long j2) {
            C8956a.this.f25491c.m29782a(interfaceC9007c, 5, j2);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c.b
        /* renamed from: a */
        public final void mo29769a(InterfaceC9007c interfaceC9007c, long j2, String str, int i2, String str2) {
            C8956a.this.f25491c.m29783a(interfaceC9007c, 3, j2, str, i2, str2, null);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c.b
        /* renamed from: a */
        public final void mo29770a(InterfaceC9007c interfaceC9007c, long j2, String str, int i2, String str2, String str3) {
            C8956a.this.f25491c.m29783a(interfaceC9007c, 4, j2, str, i2, str2, str3);
        }
    }

    public C8956a(boolean z, InterfaceC8983Ad interfaceC8983Ad, InterfaceC8999i interfaceC8999i, InterfaceC9007c interfaceC9007c, C9347c c9347c, C9299p c9299p) {
        C9269a.a aVar;
        C9269a.a aVar2;
        C9269a next;
        String str;
        byte b2 = 0;
        if (!interfaceC8999i.mo30023s()) {
            str = "render companion disable due to slot switch off";
        } else if (z) {
            str = "render companion disable due to playable";
        } else if (interfaceC9007c.mo30123u() == 3 || interfaceC9007c.mo30123u() == 4) {
            if (interfaceC8983Ad instanceof InterfaceC9018n) {
                InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC8983Ad;
                aVar = interfaceC9018n.mo30201al();
                aVar2 = interfaceC9018n.mo30200ak();
            } else {
                aVar = null;
                aVar2 = null;
            }
            if ((aVar2 == null || !aVar2.m31273a()) && ((aVar == null || !aVar.m31273a()) && c9299p != null)) {
                Iterator<C9269a> it = c9299p.f27541A.iterator();
                while (it.hasNext() && ((next = it.next()) == null || (((aVar2 = C9269a.m31271a(next.f27469b)) == null || !aVar2.m31273a()) && ((aVar = next.m31272a()) == null || !aVar.m31273a())))) {
                }
            }
            C9269a.a aVar3 = aVar;
            if (aVar2 != null && aVar2.m31273a()) {
                C9080a.m30531a(0, 3, "EndPageVastCompanion", "render companion init with image.");
                this.f25490b = new C8959c(interfaceC8983Ad, interfaceC9007c, c9347c, c9299p, new b(this, b2));
            }
            if (this.f25490b == null && aVar3 != null && aVar3.m31273a()) {
                C9080a.m30531a(0, 3, "EndPageVastCompanion", "render companion init with html.");
                this.f25490b = new C8958b(interfaceC8983Ad, interfaceC9007c, c9347c, c9299p, aVar3, new a(this, b2));
            }
            this.f25489a = this.f25490b != null;
            str = "The ad with slot: " + interfaceC8999i.mo30015k() + ", pid: " + interfaceC8999i.mo30017m() + " isRenderable: " + this.f25489a;
        } else {
            str = "render companion disable due to invalid type";
        }
        C9080a.m30531a(0, 3, "EndPageVastCompanion", str);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final View mo29752a() {
        InterfaceC8961a interfaceC8961a;
        if (this.f25489a && (interfaceC8961a = this.f25490b) != null) {
            return interfaceC8961a.mo29752a();
        }
        return null;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final void mo29753a(int i2) {
        InterfaceC8961a interfaceC8961a;
        if (this.f25489a && (interfaceC8961a = this.f25490b) != null) {
            interfaceC8961a.mo29753a(i2);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final boolean mo29754a(Context context) {
        C9080a.m30531a(0, 3, "EndPageVastCompanion", "tyr to start preload end page resource.");
        if (!this.f25489a) {
            C9080a.m30531a(0, 3, "EndPageVastCompanion", "end page resource is unavailable.");
            return false;
        }
        InterfaceC8961a interfaceC8961a = this.f25490b;
        if (interfaceC8961a != null) {
            return interfaceC8961a.mo29754a(context);
        }
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: b */
    public final boolean mo29755b() {
        InterfaceC8961a interfaceC8961a;
        if (this.f25489a && (interfaceC8961a = this.f25490b) != null) {
            return interfaceC8961a.mo29755b();
        }
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: c */
    public final void mo29756c() {
        InterfaceC8961a interfaceC8961a = this.f25490b;
        if (interfaceC8961a != null) {
            interfaceC8961a.mo29756c();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: d */
    public final void mo29757d() {
        InterfaceC8961a interfaceC8961a = this.f25490b;
        if (interfaceC8961a != null) {
            interfaceC8961a.mo29757d();
        }
    }
}
