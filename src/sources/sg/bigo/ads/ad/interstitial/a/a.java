package sg.bigo.ads.ad.interstitial.a;

import android.content.Context;
import android.view.View;
import java.util.Iterator;
import sg.bigo.ads.ad.interstitial.a.b.a;
import sg.bigo.ads.ad.interstitial.a.b.b;
import sg.bigo.ads.ad.interstitial.a.b.c;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.core.f.a.a;
import sg.bigo.ads.core.f.a.p;

/* loaded from: classes4.dex */
public final class a implements sg.bigo.ads.ad.interstitial.a.b.b, c {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17764a;

    /* renamed from: b, reason: collision with root package name */
    public sg.bigo.ads.ad.interstitial.a.b.a f17765b;

    /* renamed from: c, reason: collision with root package name */
    final a.C0333a f17766c = new a.C0333a();

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a$a, reason: collision with other inner class name */
    final class C0330a implements b.a {
        private C0330a() {
        }

        /* synthetic */ C0330a(a aVar, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(sg.bigo.ads.api.core.c cVar) {
            a.this.f17766c.a(cVar, 6, 0L);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.f17766c.a(cVar, 0, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b(sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.f17766c.a(cVar, 2, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void c(sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.f17766c.a(cVar, 1, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final boolean c() {
            return true;
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void d(sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.f17766c.a(cVar, 5, j2);
        }
    }

    final class b implements c.b {
        private b() {
        }

        /* synthetic */ b(a aVar, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(sg.bigo.ads.api.core.c cVar) {
            a.this.f17766c.a(cVar, 6, 0L);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(sg.bigo.ads.api.core.c cVar, long j2) {
            a.this.f17766c.a(cVar, 5, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(sg.bigo.ads.api.core.c cVar, long j2, String str, int i2, String str2) {
            a.this.f17766c.a(cVar, 3, j2, str, i2, str2, null);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(sg.bigo.ads.api.core.c cVar, long j2, String str, int i2, String str2, String str3) {
            a.this.f17766c.a(cVar, 4, j2, str, i2, str2, str3);
        }
    }

    public a(boolean z, Ad ad, i iVar, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.core.player.c cVar2, p pVar) {
        a.C0366a c0366a;
        a.C0366a c0366a2;
        sg.bigo.ads.core.f.a.a next;
        String str;
        byte b2 = 0;
        if (!iVar.s()) {
            str = "render companion disable due to slot switch off";
        } else if (z) {
            str = "render companion disable due to playable";
        } else if (cVar.u() == 3 || cVar.u() == 4) {
            if (ad instanceof n) {
                n nVar = (n) ad;
                c0366a = nVar.al();
                c0366a2 = nVar.ak();
            } else {
                c0366a = null;
                c0366a2 = null;
            }
            if ((c0366a2 == null || !c0366a2.a()) && ((c0366a == null || !c0366a.a()) && pVar != null)) {
                Iterator<sg.bigo.ads.core.f.a.a> it = pVar.A.iterator();
                while (it.hasNext() && ((next = it.next()) == null || (((c0366a2 = sg.bigo.ads.core.f.a.a.a(next.f19603b)) == null || !c0366a2.a()) && ((c0366a = next.a()) == null || !c0366a.a())))) {
                }
            }
            a.C0366a c0366a3 = c0366a;
            if (c0366a2 != null && c0366a2.a()) {
                sg.bigo.ads.common.k.a.a(0, 3, "EndPageVastCompanion", "render companion init with image.");
                this.f17765b = new sg.bigo.ads.ad.interstitial.a.a.c(ad, cVar, cVar2, pVar, new b(this, b2));
            }
            if (this.f17765b == null && c0366a3 != null && c0366a3.a()) {
                sg.bigo.ads.common.k.a.a(0, 3, "EndPageVastCompanion", "render companion init with html.");
                this.f17765b = new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, cVar2, pVar, c0366a3, new C0330a(this, b2));
            }
            this.f17764a = this.f17765b != null;
            str = "The ad with slot: " + iVar.k() + ", pid: " + iVar.m() + " isRenderable: " + this.f17764a;
        } else {
            str = "render companion disable due to invalid type";
        }
        sg.bigo.ads.common.k.a.a(0, 3, "EndPageVastCompanion", str);
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final View a() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.f17764a && (aVar = this.f17765b) != null) {
            return aVar.a();
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i2) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.f17764a && (aVar = this.f17765b) != null) {
            aVar.a(i2);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean a(Context context) {
        sg.bigo.ads.common.k.a.a(0, 3, "EndPageVastCompanion", "tyr to start preload end page resource.");
        if (!this.f17764a) {
            sg.bigo.ads.common.k.a.a(0, 3, "EndPageVastCompanion", "end page resource is unavailable.");
            return false;
        }
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.f17765b;
        if (aVar != null) {
            return aVar.a(context);
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean b() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.f17764a && (aVar = this.f17765b) != null) {
            return aVar.b();
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void c() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.f17765b;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void d() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.f17765b;
        if (aVar != null) {
            aVar.d();
        }
    }
}
