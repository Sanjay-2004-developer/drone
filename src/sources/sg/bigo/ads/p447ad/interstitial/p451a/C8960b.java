package sg.bigo.ads.p447ad.interstitial.p451a;

import android.content.Context;
import android.view.View;
import java.util.Iterator;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p504f.p505a.C9269a;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.player.C9347c;
import sg.bigo.ads.p447ad.banner.InterfaceC8949f;
import sg.bigo.ads.p447ad.interstitial.p451a.p452a.C8958b;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b;

/* renamed from: sg.bigo.ads.ad.interstitial.a.b */
/* loaded from: classes4.dex */
public final class C8960b implements InterfaceC8962b {

    /* renamed from: a */
    public final boolean f25554a;

    /* renamed from: c */
    public Runnable f25556c;

    /* renamed from: d */
    public b f25557d;

    /* renamed from: f */
    public final C8958b f25559f;

    /* renamed from: b */
    public boolean f25555b = false;

    /* renamed from: e */
    final InterfaceC8961a.a f25558e = new InterfaceC8961a.a();

    /* renamed from: sg.bigo.ads.ad.interstitial.a.b$a */
    final class a implements InterfaceC8962b.a {
        private a() {
        }

        /* synthetic */ a(C8960b c8960b, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: a */
        public final void mo29758a() {
            if (C8960b.this.f25556c != null) {
                C8960b.this.f25556c.run();
            }
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: a */
        public final void mo29759a(InterfaceC9007c interfaceC9007c) {
            C8960b.this.f25558e.m29782a(interfaceC9007c, 6, 0L);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: a */
        public final void mo29760a(InterfaceC9007c interfaceC9007c, long j2) {
            C8960b.this.f25558e.m29782a(interfaceC9007c, 0, j2);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: b */
        public final void mo29761b() {
            if (C8960b.this.f25557d != null) {
                C8960b.this.f25557d.mo29784a();
            }
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: b */
        public final void mo29762b(InterfaceC9007c interfaceC9007c, long j2) {
            C8960b.this.f25558e.m29782a(interfaceC9007c, 2, j2);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: c */
        public final void mo29763c(InterfaceC9007c interfaceC9007c, long j2) {
            C8960b.this.f25558e.m29782a(interfaceC9007c, 1, j2);
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: c */
        public final boolean mo29764c() {
            return false;
        }

        @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b.a
        /* renamed from: d */
        public final void mo29765d(InterfaceC9007c interfaceC9007c, long j2) {
            C8960b.this.f25558e.m29782a(interfaceC9007c, 5, j2);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.a.b$b */
    public interface b {
        /* renamed from: a */
        void mo29784a();
    }

    public C8960b(InterfaceC8983Ad interfaceC8983Ad, InterfaceC8999i interfaceC8999i, InterfaceC9007c interfaceC9007c, C9347c c9347c, C9299p c9299p) {
        C9269a next;
        byte b2 = 0;
        C9269a.a mo30201al = interfaceC8983Ad instanceof InterfaceC9018n ? ((InterfaceC9018n) interfaceC8983Ad).mo30201al() : null;
        if ((mo30201al == null || !mo30201al.m31273a()) && c9299p != null) {
            Iterator<C9269a> it = c9299p.f27541A.iterator();
            while (it.hasNext() && ((next = it.next()) == null || (mo30201al = next.m31272a()) == null || !mo30201al.m31273a())) {
            }
        }
        C9269a.a aVar = mo30201al;
        boolean z = interfaceC8999i.mo30022r() && interfaceC9007c.mo30087R() && (aVar != null && aVar.m31273a()) && (interfaceC9007c.mo30123u() == 3 || interfaceC9007c.mo30123u() == 4);
        this.f25554a = z;
        this.f25559f = z ? new C8958b(interfaceC8983Ad, interfaceC9007c, c9347c, c9299p, aVar, new a(this, b2)) : new C8958b(interfaceC8983Ad, interfaceC9007c, null, null, null, null);
        C9080a.m30531a(0, 3, "PlayableAdCompanion", "The ad with slot: " + interfaceC8999i.mo30015k() + ", pid: " + interfaceC8999i.mo30017m() + " is playable: " + z);
    }

    public C8960b(InterfaceC8983Ad interfaceC8983Ad, InterfaceC8999i interfaceC8999i, C9269a.a aVar, InterfaceC9007c interfaceC9007c, C9347c c9347c, C9299p c9299p) {
        byte b2 = 0;
        boolean z = interfaceC9007c.mo30123u() == 3 || interfaceC9007c.mo30123u() == 4;
        this.f25554a = z;
        if (z) {
            this.f25559f = new C8958b(interfaceC8983Ad, interfaceC9007c, c9347c, c9299p, aVar, new a(this, b2));
        } else {
            this.f25559f = new C8958b(interfaceC8983Ad, interfaceC9007c, null, null, null, null);
        }
        C9080a.m30531a(0, 3, "PlayableAdCompanion", "The ad with slot: " + interfaceC8999i.mo30015k() + ", pid: " + interfaceC8999i.mo30017m() + " is playable: " + z);
    }

    /* renamed from: e */
    public static boolean m29778e() {
        return C8996f.f26026a.mo29997k().mo29985a();
    }

    /* renamed from: f */
    public static int m29779f() {
        return C8996f.f26026a.mo29997k().mo29986b();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final View mo29752a() {
        return this.f25559f.f25507n;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final void mo29753a(int i2) {
        if (i2 == 1) {
            this.f25555b = true;
        }
        this.f25559f.mo29753a(i2);
    }

    /* renamed from: a */
    public final void m29780a(Runnable runnable) {
        if (this.f25556c == runnable) {
            this.f25556c = null;
        }
    }

    /* renamed from: a */
    public final void m29781a(InterfaceC8949f interfaceC8949f) {
        this.f25559f.f25504k = interfaceC8949f;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final boolean mo29754a(Context context) {
        if (this.f25554a) {
            return this.f25559f.mo29754a(context);
        }
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: b */
    public final boolean mo29755b() {
        if (this.f25554a) {
            return this.f25559f.mo29755b();
        }
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: c */
    public final void mo29756c() {
        this.f25559f.mo29756c();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: d */
    public final void mo29757d() {
        this.f25559f.mo29757d();
    }
}
