package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.devicevolume.C6652b;
import com.iab.omid.library.bytedance2.devicevolume.C6654d;
import com.iab.omid.library.bytedance2.devicevolume.C6655e;
import com.iab.omid.library.bytedance2.devicevolume.InterfaceC6653c;
import com.iab.omid.library.bytedance2.internal.C6659d;
import com.iab.omid.library.bytedance2.walking.TreeWalker;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.bytedance2.internal.h */
/* loaded from: classes3.dex */
public class C6663h implements InterfaceC6653c, C6659d.a {

    /* renamed from: f */
    private static C6663h f14090f;

    /* renamed from: a */
    private float f14091a = 0.0f;

    /* renamed from: b */
    private final C6655e f14092b;

    /* renamed from: c */
    private final C6652b f14093c;

    /* renamed from: d */
    private C6654d f14094d;

    /* renamed from: e */
    private C6658c f14095e;

    public C6663h(C6655e c6655e, C6652b c6652b) {
        this.f14092b = c6655e;
        this.f14093c = c6652b;
    }

    /* renamed from: a */
    private C6658c m19649a() {
        if (this.f14095e == null) {
            this.f14095e = C6658c.m19609c();
        }
        return this.f14095e;
    }

    /* renamed from: c */
    public static C6663h m19650c() {
        if (f14090f == null) {
            f14090f = new C6663h(new C6655e(), new C6652b());
        }
        return f14090f;
    }

    @Override // com.iab.omid.library.bytedance2.devicevolume.InterfaceC6653c
    /* renamed from: a */
    public void mo19593a(float f2) {
        this.f14091a = f2;
        Iterator<C6648a> it = m19649a().m19610a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19664a(f2);
        }
    }

    /* renamed from: a */
    public void m19651a(Context context) {
        this.f14094d = this.f14092b.m19599a(new Handler(), context, this.f14093c.m19592a(), this);
    }

    @Override // com.iab.omid.library.bytedance2.internal.C6659d.a
    /* renamed from: a */
    public void mo19603a(boolean z) {
        if (z) {
            TreeWalker.getInstance().m19758h();
        } else {
            TreeWalker.getInstance().m19757g();
        }
    }

    /* renamed from: b */
    public float m19652b() {
        return this.f14091a;
    }

    /* renamed from: d */
    public void m19653d() {
        C6657b.m19606g().m19619a(this);
        C6657b.m19606g().m19622e();
        TreeWalker.getInstance().m19758h();
        this.f14094d.m19597c();
    }

    /* renamed from: e */
    public void m19654e() {
        TreeWalker.getInstance().m19759j();
        C6657b.m19606g().m19623f();
        this.f14094d.m19598d();
    }
}
