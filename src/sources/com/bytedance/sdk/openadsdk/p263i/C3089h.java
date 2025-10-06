package com.bytedance.sdk.openadsdk.p263i;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* compiled from: VolumeChangeObserver.java */
/* renamed from: com.bytedance.sdk.openadsdk.i.h */
/* loaded from: classes2.dex */
public class C3089h {

    /* renamed from: a */
    private final AudioManager f12580a;

    /* renamed from: b */
    private int f12581b = -1;

    /* renamed from: c */
    private boolean f12582c = false;

    public C3089h(Context context) {
        this.f12580a = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    /* renamed from: a */
    public int m17745a() {
        return this.f12581b;
    }

    /* renamed from: a */
    public void m17746a(int i2) {
        this.f12581b = i2;
    }

    /* renamed from: b */
    public boolean m17749b() {
        if (!this.f12582c) {
            return false;
        }
        this.f12582c = false;
        return true;
    }

    /* renamed from: a */
    public void m17747a(boolean z) {
        m17748a(z, false);
    }

    /* renamed from: a */
    public void m17748a(boolean z, boolean z2) {
        if (this.f12580a == null) {
            return;
        }
        int i2 = 0;
        if (z) {
            int m18211f = DeviceUtils.m18211f();
            if (m18211f != 0) {
                this.f12581b = m18211f;
            }
            C2528l.m13477b("VolumeChangeObserver", "mute set volume to 0");
            m17744a(3, 0, 0);
            this.f12582c = true;
            return;
        }
        int i3 = this.f12581b;
        if (i3 == 0) {
            i3 = DeviceUtils.m18215h() / 15;
        } else {
            if (i3 == -1) {
                if (!z2) {
                    return;
                } else {
                    i3 = DeviceUtils.m18215h() / 15;
                }
            }
            C2528l.m13477b("VolumeChangeObserver", "not mute set volume to " + i3 + " mLastVolume=" + this.f12581b);
            this.f12581b = -1;
            m17744a(3, i3, i2);
            this.f12582c = true;
        }
        i2 = 1;
        C2528l.m13477b("VolumeChangeObserver", "not mute set volume to " + i3 + " mLastVolume=" + this.f12581b);
        this.f12581b = -1;
        m17744a(3, i3, i2);
        this.f12582c = true;
    }

    /* renamed from: a */
    private void m17744a(int i2, int i3, int i4) {
        try {
            this.f12580a.setStreamVolume(i2, i3, i4);
        } catch (Throwable unused) {
        }
    }
}
