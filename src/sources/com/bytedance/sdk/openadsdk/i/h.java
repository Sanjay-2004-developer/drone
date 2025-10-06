package com.bytedance.sdk.openadsdk.i;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* compiled from: VolumeChangeObserver.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final AudioManager f7301a;

    /* renamed from: b, reason: collision with root package name */
    private int f7302b = -1;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7303c = false;

    public h(Context context) {
        this.f7301a = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public int a() {
        return this.f7302b;
    }

    public void a(int i2) {
        this.f7302b = i2;
    }

    public boolean b() {
        if (!this.f7303c) {
            return false;
        }
        this.f7303c = false;
        return true;
    }

    public void a(boolean z) {
        a(z, false);
    }

    public void a(boolean z, boolean z2) {
        if (this.f7301a == null) {
            return;
        }
        int i2 = 0;
        if (z) {
            int f2 = DeviceUtils.f();
            if (f2 != 0) {
                this.f7302b = f2;
            }
            l.b("VolumeChangeObserver", "mute set volume to 0");
            a(3, 0, 0);
            this.f7303c = true;
            return;
        }
        int i3 = this.f7302b;
        if (i3 == 0) {
            i3 = DeviceUtils.h() / 15;
        } else {
            if (i3 == -1) {
                if (!z2) {
                    return;
                } else {
                    i3 = DeviceUtils.h() / 15;
                }
            }
            l.b("VolumeChangeObserver", "not mute set volume to " + i3 + " mLastVolume=" + this.f7302b);
            this.f7302b = -1;
            a(3, i3, i2);
            this.f7303c = true;
        }
        i2 = 1;
        l.b("VolumeChangeObserver", "not mute set volume to " + i3 + " mLastVolume=" + this.f7302b);
        this.f7302b = -1;
        a(3, i3, i2);
        this.f7303c = true;
    }

    private void a(int i2, int i3, int i4) {
        try {
            this.f7301a.setStreamVolume(i2, i3, i4);
        } catch (Throwable unused) {
        }
    }
}
