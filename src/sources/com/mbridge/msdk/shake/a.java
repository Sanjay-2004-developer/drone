package com.mbridge.msdk.shake;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;

/* compiled from: NativeShakeManager.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private SensorManager f15510a;

    /* compiled from: NativeShakeManager.java */
    /* renamed from: com.mbridge.msdk.shake.a$a, reason: collision with other inner class name */
    private static class C0292a {

        /* renamed from: a, reason: collision with root package name */
        static a f15511a = new a();
    }

    private a() {
    }

    public static a a() {
        return C0292a.f15511a;
    }

    public final void b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.f15510a;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(SensorEventListener sensorEventListener) {
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        if (g2 != null) {
            try {
                if (this.f15510a == null) {
                    this.f15510a = (SensorManager) g2.getSystemService("sensor");
                }
                this.f15510a.registerListener(sensorEventListener, this.f15510a.getDefaultSensor(1), 2);
            } catch (Exception e2) {
                e2.printStackTrace();
                String message = e2.getMessage();
                if (g2 != null) {
                    try {
                        if (TextUtils.isEmpty(message)) {
                            return;
                        }
                        StringBuffer stringBuffer = new StringBuffer("key=2000106&");
                        if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l)) {
                            stringBuffer.append("b=" + com.mbridge.msdk.foundation.same.a.f13632l + a.i.f11174c);
                        }
                        if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                            stringBuffer.append("c=" + com.mbridge.msdk.foundation.same.a.f13633m + a.i.f11174c);
                        }
                        stringBuffer.append("reason=" + message);
                        if (k.a().c()) {
                            k.a().a(stringBuffer.toString());
                        } else {
                            q.b(g2, stringBuffer.toString());
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }
}
