package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.d;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a implements d.a {

    /* renamed from: f, reason: collision with root package name */
    private static a f8375f = new a(new d());

    /* renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.bytedance2.utils.f f8376a = new com.iab.omid.library.bytedance2.utils.f();

    /* renamed from: b, reason: collision with root package name */
    private Date f8377b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8378c;

    /* renamed from: d, reason: collision with root package name */
    private d f8379d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8380e;

    private a(d dVar) {
        this.f8379d = dVar;
    }

    public static a a() {
        return f8375f;
    }

    private void c() {
        if (!this.f8378c || this.f8377b == null) {
            return;
        }
        Iterator<com.iab.omid.library.bytedance2.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public void a(Context context) {
        if (this.f8378c) {
            return;
        }
        this.f8379d.a(context);
        this.f8379d.a(this);
        this.f8379d.e();
        this.f8380e = this.f8379d.c();
        this.f8378c = true;
    }

    @Override // com.iab.omid.library.bytedance2.internal.d.a
    public void a(boolean z) {
        if (!this.f8380e && z) {
            d();
        }
        this.f8380e = z;
    }

    public Date b() {
        Date date = this.f8377b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a2 = this.f8376a.a();
        Date date = this.f8377b;
        if (date == null || a2.after(date)) {
            this.f8377b = a2;
            c();
        }
    }
}
