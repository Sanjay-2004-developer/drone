package com.iab.omid.library.applovin.internal;

import android.content.Context;
import com.iab.omid.library.applovin.internal.d;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a implements d.a {

    /* renamed from: f, reason: collision with root package name */
    private static a f8068f = new a(new d());

    /* renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.applovin.utils.f f8069a = new com.iab.omid.library.applovin.utils.f();

    /* renamed from: b, reason: collision with root package name */
    private Date f8070b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8071c;

    /* renamed from: d, reason: collision with root package name */
    private d f8072d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8073e;

    private a(d dVar) {
        this.f8072d = dVar;
    }

    public static a a() {
        return f8068f;
    }

    private void c() {
        if (!this.f8071c || this.f8070b == null) {
            return;
        }
        Iterator<com.iab.omid.library.applovin.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public void a(Context context) {
        if (this.f8071c) {
            return;
        }
        this.f8072d.a(context);
        this.f8072d.a(this);
        this.f8072d.e();
        this.f8073e = this.f8072d.c();
        this.f8071c = true;
    }

    @Override // com.iab.omid.library.applovin.internal.d.a
    public void a(boolean z) {
        if (!this.f8073e && z) {
            d();
        }
        this.f8073e = z;
    }

    public Date b() {
        Date date = this.f8070b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a2 = this.f8069a.a();
        Date date = this.f8070b;
        if (date == null || a2.after(date)) {
            this.f8070b = a2;
            c();
        }
    }
}
