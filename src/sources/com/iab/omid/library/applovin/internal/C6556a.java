package com.iab.omid.library.applovin.internal;

import android.content.Context;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.internal.C6559d;
import com.iab.omid.library.applovin.utils.C6576f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.applovin.internal.a */
/* loaded from: classes3.dex */
public class C6556a implements C6559d.a {

    /* renamed from: f */
    private static C6556a f13760f = new C6556a(new C6559d());

    /* renamed from: a */
    protected C6576f f13761a = new C6576f();

    /* renamed from: b */
    private Date f13762b;

    /* renamed from: c */
    private boolean f13763c;

    /* renamed from: d */
    private C6559d f13764d;

    /* renamed from: e */
    private boolean f13765e;

    private C6556a(C6559d c6559d) {
        this.f13764d = c6559d;
    }

    /* renamed from: a */
    public static C6556a m19252a() {
        return f13760f;
    }

    /* renamed from: c */
    private void m19253c() {
        if (!this.f13763c || this.f13762b == null) {
            return;
        }
        Iterator<C6548a> it = C6558c.m19261c().m19262a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19326a(m19256b());
        }
    }

    /* renamed from: a */
    public void m19254a(Context context) {
        if (this.f13763c) {
            return;
        }
        this.f13764d.m19270a(context);
        this.f13764d.m19271a(this);
        this.f13764d.m19274e();
        this.f13765e = this.f13764d.m19273c();
        this.f13763c = true;
    }

    @Override // com.iab.omid.library.applovin.internal.C6559d.a
    /* renamed from: a */
    public void mo19255a(boolean z) {
        if (!this.f13765e && z) {
            m19257d();
        }
        this.f13765e = z;
    }

    /* renamed from: b */
    public Date m19256b() {
        Date date = this.f13762b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m19257d() {
        Date m19373a = this.f13761a.m19373a();
        Date date = this.f13762b;
        if (date == null || m19373a.after(date)) {
            this.f13762b = m19373a;
            m19253c();
        }
    }
}
