package com.bytedance.sdk.openadsdk.component.p236h;

import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.p235g.C2779a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.video.p252a.C3010b;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;

/* compiled from: TTAppOpenVideoManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.h.c */
/* loaded from: classes2.dex */
public class C2782c implements C2856a.a {

    /* renamed from: a */
    private Context f10063a;

    /* renamed from: b */
    private FrameLayout f10064b;

    /* renamed from: c */
    private AbstractC2944q f10065c;

    /* renamed from: d */
    private C2781b f10066d;

    public C2782c(Context context) {
        this.f10063a = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m14703a(FrameLayout frameLayout, AbstractC2944q abstractC2944q) {
        this.f10064b = frameLayout;
        this.f10065c = abstractC2944q;
        this.f10066d = new C2781b(this.f10063a, frameLayout, abstractC2944q);
    }

    /* renamed from: a */
    public boolean m14705a() {
        String str;
        if (Build.VERSION.SDK_INT >= 23) {
            str = CacheDirFactory.getICacheDir(0).mo10123b();
        } else {
            try {
                str = C2779a.m14690a();
            } catch (Throwable unused) {
                str = "";
            }
        }
        C3010b m16205a = AbstractC2944q.m16205a(str, this.f10065c);
        m16205a.m10586b(this.f10065c.mo16250Y());
        m16205a.m10579a(this.f10064b.getWidth());
        m16205a.m10585b(this.f10064b.getHeight());
        m16205a.m10589c(this.f10065c.mo16303ac());
        m16205a.m10580a(0L);
        m16205a.m10583a(true);
        return this.f10066d.mo10643a(m16205a);
    }

    /* renamed from: b */
    public boolean m14706b() {
        C2781b c2781b = this.f10066d;
        return (c2781b == null || c2781b.mo10661l() == null || !this.f10066d.mo10661l().mo10483f()) ? false : true;
    }

    /* renamed from: c */
    public boolean m14707c() {
        C2781b c2781b = this.f10066d;
        return (c2781b == null || c2781b.mo10661l() == null || !this.f10066d.mo10661l().mo10484g()) ? false : true;
    }

    /* renamed from: a */
    public void m14704a(InterfaceC1930c.a aVar) {
        C2781b c2781b = this.f10066d;
        if (c2781b != null) {
            c2781b.mo10637a(aVar);
        }
    }

    /* renamed from: d */
    public void m14708d() {
        try {
            if (m14706b()) {
                this.f10066d.mo10635a();
            }
        } catch (Throwable th) {
            C2528l.m13487d("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage());
        }
    }

    /* renamed from: e */
    public void m14709e() {
        C2781b c2781b = this.f10066d;
        if (c2781b != null) {
            c2781b.mo10644b();
        }
    }

    /* renamed from: f */
    public void m14710f() {
        C2781b c2781b = this.f10066d;
        if (c2781b == null) {
            return;
        }
        this.f10063a = null;
        c2781b.mo10648c();
        this.f10066d = null;
    }

    /* renamed from: g */
    public long m14711g() {
        C2781b c2781b = this.f10066d;
        if (c2781b != null) {
            return c2781b.mo10653e();
        }
        return 0L;
    }

    /* renamed from: h */
    public long m14712h() {
        C2781b c2781b = this.f10066d;
        if (c2781b != null) {
            return c2781b.mo10655f();
        }
        return 0L;
    }

    /* renamed from: i */
    public long m14713i() {
        C2781b c2781b = this.f10066d;
        if (c2781b != null) {
            return c2781b.mo10657h() + this.f10066d.mo10655f();
        }
        return 0L;
    }

    /* renamed from: a */
    public void m14702a(int i2) {
        if (this.f10066d != null) {
            C2726o.a aVar = new C2726o.a();
            aVar.m14353a(m14711g());
            aVar.m14361c(m14713i());
            aVar.m14358b(m14712h());
            aVar.m14360c(i2);
            aVar.m14363d(this.f10066d.mo10656g());
            this.f10066d.m14700a(aVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a.a
    public long getVideoProgress() {
        return m14711g();
    }
}
