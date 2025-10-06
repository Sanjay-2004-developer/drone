package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.mmadbridge.internal.d;
import com.iab.omid.library.mmadbridge.walking.TreeWalker;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class h implements d.a, com.iab.omid.library.mmadbridge.devicevolume.c {

    /* renamed from: f, reason: collision with root package name */
    private static h f8648f;

    /* renamed from: a, reason: collision with root package name */
    private float f8649a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.devicevolume.e f8650b;

    /* renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.devicevolume.b f8651c;

    /* renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.mmadbridge.devicevolume.d f8652d;

    /* renamed from: e, reason: collision with root package name */
    private c f8653e;

    public h(com.iab.omid.library.mmadbridge.devicevolume.e eVar, com.iab.omid.library.mmadbridge.devicevolume.b bVar) {
        this.f8650b = eVar;
        this.f8651c = bVar;
    }

    private c a() {
        if (this.f8653e == null) {
            this.f8653e = c.c();
        }
        return this.f8653e;
    }

    public static h c() {
        if (f8648f == null) {
            f8648f = new h(new com.iab.omid.library.mmadbridge.devicevolume.e(), new com.iab.omid.library.mmadbridge.devicevolume.b());
        }
        return f8648f;
    }

    @Override // com.iab.omid.library.mmadbridge.devicevolume.c
    public void a(float f2) {
        this.f8649a = f2;
        Iterator<com.iab.omid.library.mmadbridge.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f2);
        }
    }

    public void a(Context context) {
        this.f8652d = this.f8650b.a(new Handler(), context, this.f8651c.a(), this);
    }

    @Override // com.iab.omid.library.mmadbridge.internal.d.a
    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }

    public float b() {
        return this.f8649a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f8652d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f8652d.d();
    }
}
