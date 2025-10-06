package com.iab.omid.library.vungle.internal;

import android.content.Context;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.internal.C6797d;
import com.iab.omid.library.vungle.utils.C6814f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.vungle.internal.a */
/* loaded from: classes3.dex */
public class C6794a implements C6797d.a {

    /* renamed from: f */
    private static C6794a f14443f = new C6794a(new C6797d());

    /* renamed from: a */
    protected C6814f f14444a = new C6814f();

    /* renamed from: b */
    private Date f14445b;

    /* renamed from: c */
    private boolean f14446c;

    /* renamed from: d */
    private C6797d f14447d;

    /* renamed from: e */
    private boolean f14448e;

    private C6794a(C6797d c6797d) {
        this.f14447d = c6797d;
    }

    /* renamed from: a */
    public static C6794a m20305a() {
        return f14443f;
    }

    /* renamed from: c */
    private void m20306c() {
        if (!this.f14446c || this.f14445b == null) {
            return;
        }
        Iterator<C6786a> it = C6796c.m20314c().m20315a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m20380a(m20309b());
        }
    }

    /* renamed from: a */
    public void m20307a(Context context) {
        if (this.f14446c) {
            return;
        }
        this.f14447d.m20323a(context);
        this.f14447d.m20324a(this);
        this.f14447d.m20327e();
        this.f14448e = this.f14447d.m20326c();
        this.f14446c = true;
    }

    @Override // com.iab.omid.library.vungle.internal.C6797d.a
    /* renamed from: a */
    public void mo20308a(boolean z) {
        if (!this.f14448e && z) {
            m20310d();
        }
        this.f14448e = z;
    }

    /* renamed from: b */
    public Date m20309b() {
        Date date = this.f14445b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m20310d() {
        Date m20427a = this.f14444a.m20427a();
        Date date = this.f14445b;
        if (date == null || m20427a.after(date)) {
            this.f14445b = m20427a;
            m20306c();
        }
    }
}
