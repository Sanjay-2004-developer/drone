package com.iab.omid.library.amazon.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.devicevolume.C6506b;
import com.iab.omid.library.amazon.devicevolume.C6508d;
import com.iab.omid.library.amazon.devicevolume.C6509e;
import com.iab.omid.library.amazon.devicevolume.InterfaceC6507c;
import com.iab.omid.library.amazon.internal.C6513d;
import com.iab.omid.library.amazon.walking.TreeWalker;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.amazon.internal.h */
/* loaded from: classes3.dex */
public class C6517h implements C6513d.a, InterfaceC6507c {

    /* renamed from: f */
    private static C6517h f13657f;

    /* renamed from: a */
    private float f13658a = 0.0f;

    /* renamed from: b */
    private final C6509e f13659b;

    /* renamed from: c */
    private final C6506b f13660c;

    /* renamed from: d */
    private C6508d f13661d;

    /* renamed from: e */
    private C6512c f13662e;

    public C6517h(C6509e c6509e, C6506b c6506b) {
        this.f13659b = c6509e;
        this.f13660c = c6506b;
    }

    /* renamed from: a */
    private C6512c m19066a() {
        if (this.f13662e == null) {
            this.f13662e = C6512c.m19026c();
        }
        return this.f13662e;
    }

    /* renamed from: c */
    public static C6517h m19067c() {
        if (f13657f == null) {
            f13657f = new C6517h(new C6509e(), new C6506b());
        }
        return f13657f;
    }

    @Override // com.iab.omid.library.amazon.devicevolume.InterfaceC6507c
    /* renamed from: a */
    public void mo19010a(float f2) {
        this.f13658a = f2;
        Iterator<C6502a> it = m19066a().m19027a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19081a(f2);
        }
    }

    /* renamed from: a */
    public void m19068a(Context context) {
        this.f13661d = this.f13659b.m19016a(new Handler(), context, this.f13660c.m19009a(), this);
    }

    @Override // com.iab.omid.library.amazon.internal.C6513d.a
    /* renamed from: a */
    public void mo19020a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m19175h();
        } else {
            TreeWalker.getInstance().m19174g();
        }
    }

    /* renamed from: b */
    public float m19069b() {
        return this.f13658a;
    }

    /* renamed from: d */
    public void m19070d() {
        C6511b.m19023g().m19036a(this);
        C6511b.m19023g().m19039e();
        TreeWalker.getInstance().m19175h();
        this.f13661d.m19014c();
    }

    /* renamed from: e */
    public void m19071e() {
        TreeWalker.getInstance().m19176j();
        C6511b.m19023g().m19040f();
        this.f13661d.m19015d();
    }
}
