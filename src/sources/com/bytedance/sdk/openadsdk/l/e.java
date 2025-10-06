package com.bytedance.sdk.openadsdk.l;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;

/* compiled from: PlayableHub.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    protected static String f7403a = "images";

    /* renamed from: b, reason: collision with root package name */
    protected static String f7404b = null;

    /* renamed from: c, reason: collision with root package name */
    protected static int f7405c = 1;

    /* renamed from: d, reason: collision with root package name */
    protected static int f7406d = 30;

    /* renamed from: e, reason: collision with root package name */
    protected static long f7407e = 15360;

    /* renamed from: f, reason: collision with root package name */
    public static int f7408f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f7409g = 1;

    /* renamed from: h, reason: collision with root package name */
    public static int f7410h = 2;

    /* renamed from: i, reason: collision with root package name */
    public static int f7411i = 4;

    /* renamed from: j, reason: collision with root package name */
    public static int f7412j = 8;

    /* renamed from: k, reason: collision with root package name */
    public static int f7413k = 16;

    /* renamed from: l, reason: collision with root package name */
    public static int f7414l = 32;

    protected static boolean a(Context context, String str) {
        return false;
    }

    protected static Bitmap a(String str) {
        byte[] decode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public static boolean a(Context context, int i2) {
        boolean a2;
        boolean a3;
        if (f7408f == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                a2 = a(context, "android.permission.READ_MEDIA_IMAGES");
                a3 = true;
            } else {
                a2 = a(context, "android.permission.READ_EXTERNAL_STORAGE");
                a3 = a(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean a4 = a(context, "android.permission.CAMERA");
            boolean a5 = a(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (a2 && a3) {
                f7408f |= f7409g;
            }
            if (a4 && packageManager.hasSystemFeature("android.hardware.camera")) {
                f7408f |= f7410h;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                f7408f |= f7411i;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                f7408f |= f7412j;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                f7408f |= f7413k;
            }
            if (a5 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                f7408f |= f7414l;
            }
        }
        return (f7408f & i2) != 0;
    }

    public static boolean a(Context context) {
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

    public static boolean b(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }
}
