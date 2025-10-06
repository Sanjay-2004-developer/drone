package com.iab.omid.library.amazon.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.amazon.internal.d;
import com.iab.omid.library.amazon.walking.TreeWalker;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class h implements d.a, com.iab.omid.library.amazon.devicevolume.c {

    /* renamed from: f, reason: collision with root package name */
    private static h f7965f;

    /* renamed from: a, reason: collision with root package name */
    private float f7966a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.amazon.devicevolume.e f7967b;

    /* renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.amazon.devicevolume.b f7968c;

    /* renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.amazon.devicevolume.d f7969d;

    /* renamed from: e, reason: collision with root package name */
    private c f7970e;

    public h(com.iab.omid.library.amazon.devicevolume.e eVar, com.iab.omid.library.amazon.devicevolume.b bVar) {
        this.f7967b = eVar;
        this.f7968c = bVar;
    }

    private c a() {
        if (this.f7970e == null) {
            this.f7970e = c.c();
        }
        return this.f7970e;
    }

    public static h c() {
        if (f7965f == null) {
            f7965f = new h(new com.iab.omid.library.amazon.devicevolume.e(), new com.iab.omid.library.amazon.devicevolume.b());
        }
        return f7965f;
    }

    @Override // com.iab.omid.library.amazon.devicevolume.c
    public void a(float f2) {
        this.f7966a = f2;
        Iterator<com.iab.omid.library.amazon.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f2);
        }
    }

    public void a(Context context) {
        this.f7969d = this.f7967b.a(new Handler(), context, this.f7968c.a(), this);
    }

    @Override // com.iab.omid.library.amazon.internal.d.a
    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }

    public float b() {
        return this.f7966a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f7969d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f7969d.d();
    }
}
