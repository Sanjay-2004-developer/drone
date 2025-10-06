package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8370a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f8371b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8372c;

    /* renamed from: d, reason: collision with root package name */
    private final c f8373d;

    /* renamed from: e, reason: collision with root package name */
    private float f8374e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f8370a = context;
        this.f8371b = (AudioManager) context.getSystemService("audio");
        this.f8372c = aVar;
        this.f8373d = cVar;
    }

    private float a() {
        return this.f8372c.a(this.f8371b.getStreamVolume(3), this.f8371b.getStreamMaxVolume(3));
    }

    private boolean a(float f2) {
        return f2 != this.f8374e;
    }

    private void b() {
        this.f8373d.a(this.f8374e);
    }

    public void c() {
        this.f8374e = a();
        b();
        this.f8370a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f8370a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float a2 = a();
        if (a(a2)) {
            this.f8374e = a2;
            b();
        }
    }
}
