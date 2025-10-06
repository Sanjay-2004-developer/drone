package com.iab.omid.library.vungle.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.devicevolume.C6790b;
import com.iab.omid.library.vungle.devicevolume.C6792d;
import com.iab.omid.library.vungle.devicevolume.C6793e;
import com.iab.omid.library.vungle.devicevolume.InterfaceC6791c;
import com.iab.omid.library.vungle.internal.C6797d;
import com.iab.omid.library.vungle.walking.TreeWalker;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.vungle.internal.h */
/* loaded from: classes3.dex */
public class C6801h implements C6797d.a, InterfaceC6791c {

    /* renamed from: f */
    private static C6801h f14466f;

    /* renamed from: a */
    private float f14467a = 0.0f;

    /* renamed from: b */
    private final C6793e f14468b;

    /* renamed from: c */
    private final C6790b f14469c;

    /* renamed from: d */
    private C6792d f14470d;

    /* renamed from: e */
    private C6796c f14471e;

    public C6801h(C6793e c6793e, C6790b c6790b) {
        this.f14468b = c6793e;
        this.f14469c = c6790b;
    }

    /* renamed from: a */
    private C6796c m20354a() {
        if (this.f14471e == null) {
            this.f14471e = C6796c.m20314c();
        }
        return this.f14471e;
    }

    /* renamed from: c */
    public static C6801h m20355c() {
        if (f14466f == null) {
            f14466f = new C6801h(new C6793e(), new C6790b());
        }
        return f14466f;
    }

    @Override // com.iab.omid.library.vungle.devicevolume.InterfaceC6791c
    /* renamed from: a */
    public void mo20298a(float f2) {
        this.f14467a = f2;
        Iterator<C6786a> it = m20354a().m20315a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m20369a(f2);
        }
    }

    /* renamed from: a */
    public void m20356a(Context context) {
        this.f14470d = this.f14468b.m20304a(new Handler(), context, this.f14469c.m20297a(), this);
    }

    @Override // com.iab.omid.library.vungle.internal.C6797d.a
    /* renamed from: a */
    public void mo20308a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m20463h();
        } else {
            TreeWalker.getInstance().m20462g();
        }
    }

    /* renamed from: b */
    public float m20357b() {
        return this.f14467a;
    }

    /* renamed from: d */
    public void m20358d() {
        C6795b.m20311g().m20324a(this);
        C6795b.m20311g().m20327e();
        TreeWalker.getInstance().m20463h();
        this.f14470d.m20302c();
    }

    /* renamed from: e */
    public void m20359e() {
        TreeWalker.getInstance().m20464j();
        C6795b.m20311g().m20328f();
        this.f14470d.m20303d();
    }
}
