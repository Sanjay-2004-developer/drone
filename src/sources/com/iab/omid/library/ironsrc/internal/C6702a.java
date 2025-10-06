package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.internal.C6705d;
import com.iab.omid.library.ironsrc.utils.C6722f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.ironsrc.internal.a */
/* loaded from: classes3.dex */
public class C6702a implements C6705d.a {

    /* renamed from: f */
    private static C6702a f14193f = new C6702a(new C6705d());

    /* renamed from: a */
    protected C6722f f14194a = new C6722f();

    /* renamed from: b */
    private Date f14195b;

    /* renamed from: c */
    private boolean f14196c;

    /* renamed from: d */
    private C6705d f14197d;

    /* renamed from: e */
    private boolean f14198e;

    private C6702a(C6705d c6705d) {
        this.f14197d = c6705d;
    }

    /* renamed from: a */
    public static C6702a m19835a() {
        return f14193f;
    }

    /* renamed from: c */
    private void m19836c() {
        if (!this.f14196c || this.f14195b == null) {
            return;
        }
        Iterator<C6694a> it = C6704c.m19844c().m19845a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19910a(m19839b());
        }
    }

    /* renamed from: a */
    public void m19837a(Context context) {
        if (this.f14196c) {
            return;
        }
        this.f14197d.m19853a(context);
        this.f14197d.m19854a(this);
        this.f14197d.m19857e();
        this.f14198e = this.f14197d.m19856c();
        this.f14196c = true;
    }

    @Override // com.iab.omid.library.ironsrc.internal.C6705d.a
    /* renamed from: a */
    public void mo19838a(boolean z) {
        if (!this.f14198e && z) {
            m19840d();
        }
        this.f14198e = z;
    }

    /* renamed from: b */
    public Date m19839b() {
        Date date = this.f14195b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m19840d() {
        Date m19957a = this.f14194a.m19957a();
        Date date = this.f14195b;
        if (date == null || m19957a.after(date)) {
            this.f14195b = m19957a;
            m19836c();
        }
    }
}
