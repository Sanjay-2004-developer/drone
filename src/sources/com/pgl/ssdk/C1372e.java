package com.pgl.ssdk;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: com.pgl.ssdk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1372e {

    /* renamed from: a, reason: collision with root package name */
    public static int f17085a;

    /* renamed from: b, reason: collision with root package name */
    public static int f17086b;

    /* renamed from: c, reason: collision with root package name */
    public static int f17087c;

    private static void a(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f17085a = point.x;
            f17086b = point.y;
        } catch (Throwable unused) {
        }
    }

    public static String b(Context context) {
        try {
            a(context);
            if (context != null) {
                try {
                    new DisplayMetrics();
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    float f2 = displayMetrics.density;
                    f17087c = displayMetrics.densityDpi;
                } catch (Throwable unused) {
                }
            }
            new DisplayMetrics();
            float f3 = context.getResources().getDisplayMetrics().xdpi;
        } catch (Throwable unused2) {
        }
        return "" + f17087c + "[<!>]" + f17085a + "," + f17086b + "[<!>]";
    }
}
