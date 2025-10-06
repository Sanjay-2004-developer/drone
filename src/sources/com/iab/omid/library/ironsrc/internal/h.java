package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.ironsrc.internal.d;
import com.iab.omid.library.ironsrc.walking.TreeWalker;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class h implements d.a, com.iab.omid.library.ironsrc.devicevolume.c {

    /* renamed from: f, reason: collision with root package name */
    private static h f8523f;

    /* renamed from: a, reason: collision with root package name */
    private float f8524a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.devicevolume.e f8525b;

    /* renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.devicevolume.b f8526c;

    /* renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.ironsrc.devicevolume.d f8527d;

    /* renamed from: e, reason: collision with root package name */
    private c f8528e;

    public h(com.iab.omid.library.ironsrc.devicevolume.e eVar, com.iab.omid.library.ironsrc.devicevolume.b bVar) {
        this.f8525b = eVar;
        this.f8526c = bVar;
    }

    private c a() {
        if (this.f8528e == null) {
            this.f8528e = c.c();
        }
        return this.f8528e;
    }

    public static h c() {
        if (f8523f == null) {
            f8523f = new h(new com.iab.omid.library.ironsrc.devicevolume.e(), new com.iab.omid.library.ironsrc.devicevolume.b());
        }
        return f8523f;
    }

    @Override // com.iab.omid.library.ironsrc.devicevolume.c
    public void a(float f2) {
        this.f8524a = f2;
        Iterator<com.iab.omid.library.ironsrc.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f2);
        }
    }

    public void a(Context context) {
        this.f8527d = this.f8525b.a(new Handler(), context, this.f8526c.a(), this);
    }

    @Override // com.iab.omid.library.ironsrc.internal.d.a
    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }

    public float b() {
        return this.f8524a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f8527d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f8527d.d();
    }
}
