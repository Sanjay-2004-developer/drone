package com.iab.omid.library.ironsrc.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8496a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f8497b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8498c;

    /* renamed from: d, reason: collision with root package name */
    private final c f8499d;

    /* renamed from: e, reason: collision with root package name */
    private float f8500e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f8496a = context;
        this.f8497b = (AudioManager) context.getSystemService("audio");
        this.f8498c = aVar;
        this.f8499d = cVar;
    }

    private float a() {
        return this.f8498c.a(this.f8497b.getStreamVolume(3), this.f8497b.getStreamMaxVolume(3));
    }

    private boolean a(float f2) {
        return f2 != this.f8500e;
    }

    private void b() {
        this.f8499d.a(this.f8500e);
    }

    public void c() {
        this.f8500e = a();
        b();
        this.f8496a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f8496a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float a2 = a();
        if (a(a2)) {
            this.f8500e = a2;
            b();
        }
    }
}
