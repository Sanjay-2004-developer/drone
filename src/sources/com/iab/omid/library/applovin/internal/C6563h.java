package com.iab.omid.library.applovin.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.devicevolume.C6552b;
import com.iab.omid.library.applovin.devicevolume.C6554d;
import com.iab.omid.library.applovin.devicevolume.C6555e;
import com.iab.omid.library.applovin.devicevolume.InterfaceC6553c;
import com.iab.omid.library.applovin.internal.C6559d;
import com.iab.omid.library.applovin.walking.TreeWalker;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.applovin.internal.h */
/* loaded from: classes3.dex */
public class C6563h implements InterfaceC6553c, C6559d.a {

    /* renamed from: f */
    private static C6563h f13783f;

    /* renamed from: a */
    private float f13784a = 0.0f;

    /* renamed from: b */
    private final C6555e f13785b;

    /* renamed from: c */
    private final C6552b f13786c;

    /* renamed from: d */
    private C6554d f13787d;

    /* renamed from: e */
    private C6558c f13788e;

    public C6563h(C6555e c6555e, C6552b c6552b) {
        this.f13785b = c6555e;
        this.f13786c = c6552b;
    }

    /* renamed from: a */
    private C6558c m19300a() {
        if (this.f13788e == null) {
            this.f13788e = C6558c.m19261c();
        }
        return this.f13788e;
    }

    /* renamed from: c */
    public static C6563h m19301c() {
        if (f13783f == null) {
            f13783f = new C6563h(new C6555e(), new C6552b());
        }
        return f13783f;
    }

    @Override // com.iab.omid.library.applovin.devicevolume.InterfaceC6553c
    /* renamed from: a */
    public void mo19245a(float f2) {
        this.f13784a = f2;
        Iterator<C6548a> it = m19300a().m19262a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19315a(f2);
        }
    }

    /* renamed from: a */
    public void m19302a(Context context) {
        this.f13787d = this.f13785b.m19251a(new Handler(), context, this.f13786c.m19244a(), this);
    }

    @Override // com.iab.omid.library.applovin.internal.C6559d.a
    /* renamed from: a */
    public void mo19255a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m19409h();
        } else {
            TreeWalker.getInstance().m19408g();
        }
    }

    /* renamed from: b */
    public float m19303b() {
        return this.f13784a;
    }

    /* renamed from: d */
    public void m19304d() {
        C6557b.m19258g().m19271a(this);
        C6557b.m19258g().m19274e();
        TreeWalker.getInstance().m19409h();
        this.f13787d.m19249c();
    }

    /* renamed from: e */
    public void m19305e() {
        TreeWalker.getInstance().m19410j();
        C6557b.m19258g().m19275f();
        this.f13787d.m19250d();
    }
}
