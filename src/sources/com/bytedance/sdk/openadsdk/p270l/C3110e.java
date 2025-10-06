package com.bytedance.sdk.openadsdk.p270l;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;

/* compiled from: PlayableHub.java */
/* renamed from: com.bytedance.sdk.openadsdk.l.e */
/* loaded from: classes2.dex */
public class C3110e {

    /* renamed from: a */
    protected static String f12682a = "images";

    /* renamed from: b */
    protected static String f12683b = null;

    /* renamed from: c */
    protected static int f12684c = 1;

    /* renamed from: d */
    protected static int f12685d = 30;

    /* renamed from: e */
    protected static long f12686e = 15360;

    /* renamed from: f */
    public static int f12687f = 0;

    /* renamed from: g */
    public static int f12688g = 1;

    /* renamed from: h */
    public static int f12689h = 2;

    /* renamed from: i */
    public static int f12690i = 4;

    /* renamed from: j */
    public static int f12691j = 8;

    /* renamed from: k */
    public static int f12692k = 16;

    /* renamed from: l */
    public static int f12693l = 32;

    /* renamed from: a */
    protected static boolean m17869a(Context context, String str) {
        return false;
    }

    /* renamed from: a */
    protected static Bitmap m17866a(String str) {
        byte[] decode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    /* renamed from: a */
    public static boolean m17868a(Context context, int i2) {
        boolean m17869a;
        boolean m17869a2;
        if (f12687f == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                m17869a = m17869a(context, "android.permission.READ_MEDIA_IMAGES");
                m17869a2 = true;
            } else {
                m17869a = m17869a(context, "android.permission.READ_EXTERNAL_STORAGE");
                m17869a2 = m17869a(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean m17869a3 = m17869a(context, "android.permission.CAMERA");
            boolean m17869a4 = m17869a(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (m17869a && m17869a2) {
                f12687f |= f12688g;
            }
            if (m17869a3 && packageManager.hasSystemFeature("android.hardware.camera")) {
                f12687f |= f12689h;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                f12687f |= f12690i;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                f12687f |= f12691j;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                f12687f |= f12692k;
            }
            if (m17869a4 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                f12687f |= f12693l;
            }
        }
        return (f12687f & i2) != 0;
    }

    /* renamed from: a */
    public static boolean m17867a(Context context) {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33) {
            z = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
        } else {
            z = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z2 = false;
                return z2 && z;
            }
        }
        z2 = true;
        if (z2) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m17870b(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }
}
