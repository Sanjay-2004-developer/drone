package com.bytedance.sdk.openadsdk.component.h;

import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: TTAppOpenVideoManager.java */
/* loaded from: classes2.dex */
public class c implements a.InterfaceC0137a {

    /* renamed from: a, reason: collision with root package name */
    private Context f5210a;

    /* renamed from: b, reason: collision with root package name */
    private FrameLayout f5211b;

    /* renamed from: c, reason: collision with root package name */
    private q f5212c;

    /* renamed from: d, reason: collision with root package name */
    private b f5213d;

    public c(Context context) {
        this.f5210a = context.getApplicationContext();
    }

    public void a(FrameLayout frameLayout, q qVar) {
        this.f5211b = frameLayout;
        this.f5212c = qVar;
        this.f5213d = new b(this.f5210a, frameLayout, qVar);
    }

    public boolean a() {
        String str;
        if (Build.VERSION.SDK_INT >= 23) {
            str = CacheDirFactory.getICacheDir(0).b();
        } else {
            try {
                str = com.bytedance.sdk.openadsdk.component.g.a.a();
            } catch (Throwable unused) {
                str = "";
            }
        }
        com.bytedance.sdk.openadsdk.core.video.a.b a2 = q.a(str, this.f5212c);
        a2.b(this.f5212c.Y());
        a2.a(this.f5211b.getWidth());
        a2.b(this.f5211b.getHeight());
        a2.c(this.f5212c.ac());
        a2.a(0L);
        a2.a(true);
        return this.f5213d.a(a2);
    }

    public boolean b() {
        b bVar = this.f5213d;
        return (bVar == null || bVar.l() == null || !this.f5213d.l().f()) ? false : true;
    }

    public boolean c() {
        b bVar = this.f5213d;
        return (bVar == null || bVar.l() == null || !this.f5213d.l().g()) ? false : true;
    }

    public void a(c.a aVar) {
        b bVar = this.f5213d;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    public void d() {
        try {
            if (b()) {
                this.f5213d.a();
            }
        } catch (Throwable th) {
            l.d("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage());
        }
    }

    public void e() {
        b bVar = this.f5213d;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void f() {
        b bVar = this.f5213d;
        if (bVar == null) {
            return;
        }
        this.f5210a = null;
        bVar.c();
        this.f5213d = null;
    }

    public long g() {
        b bVar = this.f5213d;
        if (bVar != null) {
            return bVar.e();
        }
        return 0L;
    }

    public long h() {
        b bVar = this.f5213d;
        if (bVar != null) {
            return bVar.f();
        }
        return 0L;
    }

    public long i() {
        b bVar = this.f5213d;
        if (bVar != null) {
            return bVar.h() + this.f5213d.f();
        }
        return 0L;
    }

    public void a(int i2) {
        if (this.f5213d != null) {
            o.a aVar = new o.a();
            aVar.a(g());
            aVar.c(i());
            aVar.b(h());
            aVar.c(i2);
            aVar.d(this.f5213d.g());
            this.f5213d.a(aVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.a.InterfaceC0137a
    public long getVideoProgress() {
        return g();
    }
}
