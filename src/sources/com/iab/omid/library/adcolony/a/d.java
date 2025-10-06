package com.iab.omid.library.adcolony.a;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7796a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f7797b;

    /* renamed from: c, reason: collision with root package name */
    private final a f7798c;

    /* renamed from: d, reason: collision with root package name */
    private final c f7799d;

    /* renamed from: e, reason: collision with root package name */
    private float f7800e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f7796a = context;
        this.f7797b = (AudioManager) context.getSystemService("audio");
        this.f7798c = aVar;
        this.f7799d = cVar;
    }

    private boolean a(float f2) {
        return f2 != this.f7800e;
    }

    private float c() {
        return this.f7798c.a(this.f7797b.getStreamVolume(3), this.f7797b.getStreamMaxVolume(3));
    }

    private void d() {
        this.f7799d.a(this.f7800e);
    }

    public void a() {
        this.f7800e = c();
        d();
        this.f7796a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void b() {
        this.f7796a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float c2 = c();
        if (a(c2)) {
            this.f7800e = c2;
            d();
        }
    }
}
