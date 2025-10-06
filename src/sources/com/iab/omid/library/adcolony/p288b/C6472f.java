package com.iab.omid.library.adcolony.p288b;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.p287a.C6461b;
import com.iab.omid.library.adcolony.p287a.C6463d;
import com.iab.omid.library.adcolony.p287a.C6464e;
import com.iab.omid.library.adcolony.p287a.InterfaceC6462c;
import com.iab.omid.library.adcolony.p288b.C6468b;
import com.iab.omid.library.adcolony.walking.TreeWalker;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.adcolony.b.f */
/* loaded from: classes3.dex */
public class C6472f implements InterfaceC6462c, C6468b.a {

    /* renamed from: a */
    private static C6472f f13527a;

    /* renamed from: b */
    private float f13528b = 0.0f;

    /* renamed from: c */
    private final C6464e f13529c;

    /* renamed from: d */
    private final C6461b f13530d;

    /* renamed from: e */
    private C6463d f13531e;

    /* renamed from: f */
    private C6467a f13532f;

    public C6472f(C6464e c6464e, C6461b c6461b) {
        this.f13529c = c6464e;
        this.f13530d = c6461b;
    }

    /* renamed from: a */
    public static C6472f m18835a() {
        if (f13527a == null) {
            f13527a = new C6472f(new C6464e(), new C6461b());
        }
        return f13527a;
    }

    /* renamed from: e */
    private C6467a m18836e() {
        if (this.f13532f == null) {
            this.f13532f = C6467a.m18795a();
        }
        return this.f13532f;
    }

    @Override // com.iab.omid.library.adcolony.p287a.InterfaceC6462c
    /* renamed from: a */
    public void mo18763a(float f2) {
        this.f13528b = f2;
        Iterator<C6465a> it = m18836e().m18799c().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m18899a(f2);
        }
    }

    /* renamed from: a */
    public void m18837a(Context context) {
        this.f13531e = this.f13529c.m18769a(new Handler(), context, this.f13530d.m18762a(), this);
    }

    @Override // com.iab.omid.library.adcolony.p288b.C6468b.a
    /* renamed from: a */
    public void mo18810a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m18938a();
        } else {
            TreeWalker.getInstance().m18940c();
        }
    }

    /* renamed from: b */
    public void m18838b() {
        C6468b.m18802a().m18806a(this);
        C6468b.m18802a().m18807b();
        TreeWalker.getInstance().m18938a();
        this.f13531e.m18767a();
    }

    /* renamed from: c */
    public void m18839c() {
        TreeWalker.getInstance().m18939b();
        C6468b.m18802a().m18808c();
        this.f13531e.m18768b();
    }

    /* renamed from: d */
    public float m18840d() {
        return this.f13528b;
    }
}
