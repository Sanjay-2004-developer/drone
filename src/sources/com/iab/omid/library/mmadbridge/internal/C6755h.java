package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.devicevolume.C6744b;
import com.iab.omid.library.mmadbridge.devicevolume.C6746d;
import com.iab.omid.library.mmadbridge.devicevolume.C6747e;
import com.iab.omid.library.mmadbridge.devicevolume.InterfaceC6745c;
import com.iab.omid.library.mmadbridge.internal.C6751d;
import com.iab.omid.library.mmadbridge.walking.TreeWalker;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.mmadbridge.internal.h */
/* loaded from: classes3.dex */
public class C6755h implements C6751d.a, InterfaceC6745c {

    /* renamed from: f */
    private static C6755h f14340f;

    /* renamed from: a */
    private float f14341a = 0.0f;

    /* renamed from: b */
    private final C6747e f14342b;

    /* renamed from: c */
    private final C6744b f14343c;

    /* renamed from: d */
    private C6746d f14344d;

    /* renamed from: e */
    private C6750c f14345e;

    public C6755h(C6747e c6747e, C6744b c6744b) {
        this.f14342b = c6747e;
        this.f14343c = c6744b;
    }

    /* renamed from: a */
    private C6750c m20119a() {
        if (this.f14345e == null) {
            this.f14345e = C6750c.m20079c();
        }
        return this.f14345e;
    }

    /* renamed from: c */
    public static C6755h m20120c() {
        if (f14340f == null) {
            f14340f = new C6755h(new C6747e(), new C6744b());
        }
        return f14340f;
    }

    @Override // com.iab.omid.library.mmadbridge.devicevolume.InterfaceC6745c
    /* renamed from: a */
    public void mo20063a(float f2) {
        this.f14341a = f2;
        Iterator<C6740a> it = m20119a().m20080a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m20134a(f2);
        }
    }

    /* renamed from: a */
    public void m20121a(Context context) {
        this.f14344d = this.f14342b.m20069a(new Handler(), context, this.f14343c.m20062a(), this);
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C6751d.a
    /* renamed from: a */
    public void mo20073a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m20228h();
        } else {
            TreeWalker.getInstance().m20227g();
        }
    }

    /* renamed from: b */
    public float m20122b() {
        return this.f14341a;
    }

    /* renamed from: d */
    public void m20123d() {
        C6749b.m20076g().m20089a(this);
        C6749b.m20076g().m20092e();
        TreeWalker.getInstance().m20228h();
        this.f14344d.m20067c();
    }

    /* renamed from: e */
    public void m20124e() {
        TreeWalker.getInstance().m20229j();
        C6749b.m20076g().m20093f();
        this.f14344d.m20068d();
    }
}
