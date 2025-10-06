package com.iab.omid.library.adcolony.b;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.adcolony.b.b;
import com.iab.omid.library.adcolony.walking.TreeWalker;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class f implements com.iab.omid.library.adcolony.a.c, b.a {

    /* renamed from: a, reason: collision with root package name */
    private static f f7835a;

    /* renamed from: b, reason: collision with root package name */
    private float f7836b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.adcolony.a.e f7837c;

    /* renamed from: d, reason: collision with root package name */
    private final com.iab.omid.library.adcolony.a.b f7838d;

    /* renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.adcolony.a.d f7839e;

    /* renamed from: f, reason: collision with root package name */
    private a f7840f;

    public f(com.iab.omid.library.adcolony.a.e eVar, com.iab.omid.library.adcolony.a.b bVar) {
        this.f7837c = eVar;
        this.f7838d = bVar;
    }

    public static f a() {
        if (f7835a == null) {
            f7835a = new f(new com.iab.omid.library.adcolony.a.e(), new com.iab.omid.library.adcolony.a.b());
        }
        return f7835a;
    }

    private a e() {
        if (this.f7840f == null) {
            this.f7840f = a.a();
        }
        return this.f7840f;
    }

    @Override // com.iab.omid.library.adcolony.a.c
    public void a(float f2) {
        this.f7836b = f2;
        Iterator<com.iab.omid.library.adcolony.adsession.a> it = e().c().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f2);
        }
    }

    public void a(Context context) {
        this.f7839e = this.f7837c.a(new Handler(), context, this.f7838d.a(), this);
    }

    @Override // com.iab.omid.library.adcolony.b.b.a
    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().a();
        } else {
            TreeWalker.getInstance().c();
        }
    }

    public void b() {
        b.a().a(this);
        b.a().b();
        TreeWalker.getInstance().a();
        this.f7839e.a();
    }

    public void c() {
        TreeWalker.getInstance().b();
        b.a().c();
        this.f7839e.b();
    }

    public float d() {
        return this.f7836b;
    }
}
