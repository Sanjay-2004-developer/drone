package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.devicevolume.C6698b;
import com.iab.omid.library.ironsrc.devicevolume.C6700d;
import com.iab.omid.library.ironsrc.devicevolume.C6701e;
import com.iab.omid.library.ironsrc.devicevolume.InterfaceC6699c;
import com.iab.omid.library.ironsrc.internal.C6705d;
import com.iab.omid.library.ironsrc.walking.TreeWalker;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.ironsrc.internal.h */
/* loaded from: classes3.dex */
public class C6709h implements C6705d.a, InterfaceC6699c {

    /* renamed from: f */
    private static C6709h f14215f;

    /* renamed from: a */
    private float f14216a = 0.0f;

    /* renamed from: b */
    private final C6701e f14217b;

    /* renamed from: c */
    private final C6698b f14218c;

    /* renamed from: d */
    private C6700d f14219d;

    /* renamed from: e */
    private C6704c f14220e;

    public C6709h(C6701e c6701e, C6698b c6698b) {
        this.f14217b = c6701e;
        this.f14218c = c6698b;
    }

    /* renamed from: a */
    private C6704c m19884a() {
        if (this.f14220e == null) {
            this.f14220e = C6704c.m19844c();
        }
        return this.f14220e;
    }

    /* renamed from: c */
    public static C6709h m19885c() {
        if (f14215f == null) {
            f14215f = new C6709h(new C6701e(), new C6698b());
        }
        return f14215f;
    }

    @Override // com.iab.omid.library.ironsrc.devicevolume.InterfaceC6699c
    /* renamed from: a */
    public void mo19828a(float f2) {
        this.f14216a = f2;
        Iterator<C6694a> it = m19884a().m19845a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19899a(f2);
        }
    }

    /* renamed from: a */
    public void m19886a(Context context) {
        this.f14219d = this.f14217b.m19834a(new Handler(), context, this.f14218c.m19827a(), this);
    }

    @Override // com.iab.omid.library.ironsrc.internal.C6705d.a
    /* renamed from: a */
    public void mo19838a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m19993h();
        } else {
            TreeWalker.getInstance().m19992g();
        }
    }

    /* renamed from: b */
    public float m19887b() {
        return this.f14216a;
    }

    /* renamed from: d */
    public void m19888d() {
        C6703b.m19841g().m19854a(this);
        C6703b.m19841g().m19857e();
        TreeWalker.getInstance().m19993h();
        this.f14219d.m19832c();
    }

    /* renamed from: e */
    public void m19889e() {
        TreeWalker.getInstance().m19994j();
        C6703b.m19841g().m19858f();
        this.f14219d.m19833d();
    }
}
