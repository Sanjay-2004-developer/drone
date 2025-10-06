package sg.bigo.ads.ad.interstitial.a;

import android.content.Context;
import android.view.View;
import java.util.Iterator;
import sg.bigo.ads.ad.interstitial.a.b.a;
import sg.bigo.ads.ad.interstitial.a.b.b;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.a.f;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.core.f.a.a;
import sg.bigo.ads.core.f.a.p;

/* loaded from: classes4.dex */
public final class b implements sg.bigo.ads.ad.interstitial.a.b.b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f17827a;

    /* renamed from: c, reason: collision with root package name */
    public Runnable f17829c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0334b f17830d;

    /* renamed from: f, reason: collision with root package name */
    public final sg.bigo.ads.ad.interstitial.a.a.b f17832f;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17828b = false;

    /* renamed from: e, reason: collision with root package name */
    final a.C0333a f17831e = new a.C0333a();

    final class a implements b.a {
        private a() {
        }

        /* synthetic */ a(b bVar, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a() {
            if (b.this.f17829c != null) {
                b.this.f17829c.run();
            }
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(c cVar) {
            b.this.f17831e.a(cVar, 6, 0L);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(c cVar, long j2) {
            b.this.f17831e.a(cVar, 0, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b() {
            if (b.this.f17830d != null) {
                b.this.f17830d.a();
            }
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b(c cVar, long j2) {
            b.this.f17831e.a(cVar, 2, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void c(c cVar, long j2) {
            b.this.f17831e.a(cVar, 1, j2);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final boolean c() {
            return false;
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void d(c cVar, long j2) {
            b.this.f17831e.a(cVar, 5, j2);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0334b {
        void a();
    }

    public b(Ad ad, i iVar, c cVar, sg.bigo.ads.core.player.c cVar2, p pVar) {
        sg.bigo.ads.core.f.a.a next;
        byte b2 = 0;
        a.C0366a al = ad instanceof n ? ((n) ad).al() : null;
        if ((al == null || !al.a()) && pVar != null) {
            Iterator<sg.bigo.ads.core.f.a.a> it = pVar.A.iterator();
            while (it.hasNext() && ((next = it.next()) == null || (al = next.a()) == null || !al.a())) {
            }
        }
        a.C0366a c0366a = al;
        boolean z = iVar.r() && cVar.R() && (c0366a != null && c0366a.a()) && (cVar.u() == 3 || cVar.u() == 4);
        this.f17827a = z;
        this.f17832f = z ? new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, cVar2, pVar, c0366a, new a(this, b2)) : new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, null, null, null, null);
        sg.bigo.ads.common.k.a.a(0, 3, "PlayableAdCompanion", "The ad with slot: " + iVar.k() + ", pid: " + iVar.m() + " is playable: " + z);
    }

    public b(Ad ad, i iVar, a.C0366a c0366a, c cVar, sg.bigo.ads.core.player.c cVar2, p pVar) {
        byte b2 = 0;
        boolean z = cVar.u() == 3 || cVar.u() == 4;
        this.f17827a = z;
        if (z) {
            this.f17832f = new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, cVar2, pVar, c0366a, new a(this, b2));
        } else {
            this.f17832f = new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, null, null, null, null);
        }
        sg.bigo.ads.common.k.a.a(0, 3, "PlayableAdCompanion", "The ad with slot: " + iVar.k() + ", pid: " + iVar.m() + " is playable: " + z);
    }

    public static boolean e() {
        return f.f18255a.k().a();
    }

    public static int f() {
        return f.f18255a.k().b();
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final View a() {
        return this.f17832f.f17782n;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i2) {
        if (i2 == 1) {
            this.f17828b = true;
        }
        this.f17832f.a(i2);
    }

    public final void a(Runnable runnable) {
        if (this.f17829c == runnable) {
            this.f17829c = null;
        }
    }

    public final void a(sg.bigo.ads.ad.banner.f fVar) {
        this.f17832f.f17779k = fVar;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean a(Context context) {
        if (this.f17827a) {
            return this.f17832f.a(context);
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean b() {
        if (this.f17827a) {
            return this.f17832f.b();
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void c() {
        this.f17832f.c();
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void d() {
        this.f17832f.d();
    }
}
