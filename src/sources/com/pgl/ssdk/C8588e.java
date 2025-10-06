package com.pgl.ssdk;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: com.pgl.ssdk.e */
/* loaded from: classes4.dex */
public class C8588e {

    /* renamed from: a */
    public static int f24655a;

    /* renamed from: b */
    public static int f24656b;

    /* renamed from: c */
    public static int f24657c;

    /* renamed from: a */
    private static void m29053a(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f24655a = point.x;
            f24656b = point.y;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static String m29054b(Context context) {
        try {
            m29053a(context);
            if (context != null) {
                try {
                    new DisplayMetrics();
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    float f2 = displayMetrics.density;
                    f24657c = displayMetrics.densityDpi;
                } catch (Throwable unused) {
                }
            }
            new DisplayMetrics();
            float f3 = context.getResources().getDisplayMetrics().xdpi;
        } catch (Throwable unused2) {
        }
        return "" + f24657c + "[<!>]" + f24655a + "," + f24656b + "[<!>]";
    }
}
