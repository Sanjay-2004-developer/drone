package com.iab.omid.library.amazon.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7937a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f7938b;

    /* renamed from: c, reason: collision with root package name */
    private final a f7939c;

    /* renamed from: d, reason: collision with root package name */
    private final c f7940d;

    /* renamed from: e, reason: collision with root package name */
    private float f7941e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f7937a = context;
        this.f7938b = (AudioManager) context.getSystemService("audio");
        this.f7939c = aVar;
        this.f7940d = cVar;
    }

    private float a() {
        return this.f7939c.a(this.f7938b.getStreamVolume(3), this.f7938b.getStreamMaxVolume(3));
    }

    private boolean a(float f2) {
        return f2 != this.f7941e;
    }

    private void b() {
        this.f7940d.a(this.f7941e);
    }

    public void c() {
        this.f7941e = a();
        b();
        this.f7937a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f7937a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float a2 = a();
        if (a(a2)) {
            this.f7941e = a2;
            b();
        }
    }
}
