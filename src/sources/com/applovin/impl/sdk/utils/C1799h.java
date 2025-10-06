package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.WindowManager;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.utils.h */
/* loaded from: classes.dex */
public class C1799h {
    private static final Map<Integer, Point> aVC = new HashMap(2);

    /* renamed from: KV */
    public static boolean m9649KV() {
        return true;
    }

    /* renamed from: KW */
    public static boolean m9650KW() {
        return true;
    }

    /* renamed from: KX */
    public static boolean m9651KX() {
        return true;
    }

    /* renamed from: com.applovin.impl.sdk.utils.h$a */
    public static class a {
        int aVD;
        int aVE;
        int aVF;
        int aVG;

        /* renamed from: com.applovin.impl.sdk.utils.h$a$a, reason: collision with other inner class name */
        public static class C9426a {
            private int aVD;
            private int aVE;
            private int aVF;
            private int aVG;

            C9426a() {
            }

            /* renamed from: Ll */
            public a m9670Ll() {
                return new a(this.aVD, this.aVE, this.aVF, this.aVG);
            }

            /* renamed from: gQ */
            public C9426a m9671gQ(int i2) {
                this.aVD = i2;
                return this;
            }

            /* renamed from: gR */
            public C9426a m9672gR(int i2) {
                this.aVE = i2;
                return this;
            }

            /* renamed from: gS */
            public C9426a m9673gS(int i2) {
                this.aVF = i2;
                return this;
            }

            /* renamed from: gT */
            public C9426a m9674gT(int i2) {
                this.aVG = i2;
                return this;
            }

            public String toString() {
                return "CompatibilityUtils.ScreenCornerRadii.ScreenCornerRadiiBuilder(topLeft=" + this.aVD + ", topRight=" + this.aVE + ", bottomLeft=" + this.aVF + ", bottomRight=" + this.aVG + ")";
            }
        }

        protected boolean canEqual(Object obj) {
            return obj instanceof a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.canEqual(this) && m9666Lh() == aVar.m9666Lh() && m9667Li() == aVar.m9667Li() && m9668Lj() == aVar.m9668Lj() && m9669Lk() == aVar.m9669Lk();
        }

        public int hashCode() {
            return ((((((m9666Lh() + 59) * 59) + m9667Li()) * 59) + m9668Lj()) * 59) + m9669Lk();
        }

        public String toString() {
            return "CompatibilityUtils.ScreenCornerRadii(topLeft=" + m9666Lh() + ", topRight=" + m9667Li() + ", bottomLeft=" + m9668Lj() + ", bottomRight=" + m9669Lk() + ")";
        }

        a(int i2, int i3, int i4, int i5) {
            this.aVD = i2;
            this.aVE = i3;
            this.aVF = i4;
            this.aVG = i5;
        }

        /* renamed from: Lh */
        public int m9666Lh() {
            return this.aVD;
        }

        /* renamed from: Li */
        public int m9667Li() {
            return this.aVE;
        }

        /* renamed from: Lj */
        public int m9668Lj() {
            return this.aVF;
        }

        /* renamed from: Lk */
        public int m9669Lk() {
            return this.aVG;
        }
    }

    /* renamed from: KU */
    public static void m9648KU() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: Y */
    public static Point m9661Y(Context context) {
        int orientation = AppLovinSdkUtils.getOrientation(context);
        Map<Integer, Point> map = aVC;
        if (map.containsKey(Integer.valueOf(orientation))) {
            return map.get(Integer.valueOf(orientation));
        }
        Point point = new Point();
        point.x = DtbConstants.DEFAULT_PLAYER_HEIGHT;
        point.y = DtbConstants.DEFAULT_PLAYER_WIDTH;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (m9657Ld()) {
                Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
                point = new Point(bounds.width(), bounds.height());
            } else if (m9649KV()) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
        }
        StrictMode.setVmPolicy(vmPolicy);
        map.put(Integer.valueOf(orientation), point);
        return point;
    }

    /* renamed from: Z */
    public static Point m9662Z(Context context) {
        Point point;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (m9657Ld()) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            point = new Point(bounds.width(), bounds.height());
        } else {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        StrictMode.setVmPolicy(vmPolicy);
        return point;
    }

    /* renamed from: a */
    public static a m9664a(Context context, C1760n c1760n) {
        a aVar = null;
        if (((Boolean) c1760n.m9165a(C1709b.aOO)).booleanValue() && m9658Le()) {
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                try {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    aVar = new a.C9426a().m9671gQ(m9663a(0, defaultDisplay)).m9672gR(m9663a(1, defaultDisplay)).m9673gS(m9663a(3, defaultDisplay)).m9674gT(m9663a(2, defaultDisplay)).m9670Ll();
                } catch (Throwable unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        return aVar;
    }

    /* renamed from: a */
    private static int m9663a(int i2, Display display) {
        RoundedCorner roundedCorner = display.getRoundedCorner(i2);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return -1;
    }

    /* renamed from: KY */
    public static boolean m9652KY() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: KZ */
    public static boolean m9653KZ() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: La */
    public static boolean m9654La() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: Lb */
    public static boolean m9655Lb() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: Lc */
    public static boolean m9656Lc() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* renamed from: Ld */
    public static boolean m9657Ld() {
        return Build.VERSION.SDK_INT >= 30;
    }

    /* renamed from: Le */
    public static boolean m9658Le() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* renamed from: Lf */
    public static boolean m9659Lf() {
        return Build.VERSION.SDK_INT >= 33;
    }

    /* renamed from: Lg */
    public static boolean m9660Lg() {
        return Build.VERSION.SDK_INT >= 34;
    }

    /* renamed from: d */
    public static boolean m9665d(String str, Context context) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
