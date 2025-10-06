package com.applovin.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.ImageView;
import com.applovin.impl.privacy.p099b.C1659d;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1803l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppLovinSdkUtils {
    private static final Handler aZA = new Handler(Looper.getMainLooper());

    public static final class Size {
        public static final Size ZERO = new Size(0, 0);

        /* renamed from: dE */
        private int f5796dE;
        private int height;

        private Size() {
        }

        public Size(int i2, int i3) {
            this.f5796dE = i2;
            this.height = i3;
        }

        public int getWidth() {
            return this.f5796dE;
        }

        public int getHeight() {
            return this.height;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Size)) {
                return false;
            }
            Size size = (Size) obj;
            return this.f5796dE == size.getWidth() && this.height == size.getHeight();
        }

        public String toString() {
            return this.f5796dE + "x" + this.height;
        }

        public int hashCode() {
            int i2 = this.height;
            int i3 = this.f5796dE;
            return i2 ^ ((i3 >>> 16) | (i3 << 16));
        }
    }

    public static int dpToPx(Context context, int i2) {
        return (int) TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static int pxToDp(Context context, int i2) {
        return (int) Math.ceil(i2 / context.getResources().getDisplayMetrics().density);
    }

    public static boolean isTablet(Context context) {
        Point m9661Y = C1799h.m9661Y(context);
        return Math.min(m9661Y.x, m9661Y.y) >= dpToPx(context, 600);
    }

    public static boolean isEmulator() {
        return m10097O(Build.DEVICE, "goldfish,vbox") || m10097O(Build.HARDWARE, "ranchu,generic,vbox") || m10097O(Build.MANUFACTURER, "Genymotion") || m10097O(Build.MODEL, "Android SDK built for x86");
    }

    /* renamed from: O */
    private static boolean m10097O(String str, String str2) {
        return StringUtils.startsWithAtLeastOnePrefix(str, CollectionUtils.explode(str2));
    }

    public static int getOrientation(Context context) {
        Resources resources;
        Configuration configuration;
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return 0;
        }
        return configuration.orientation;
    }

    public static boolean isValidString(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static void runOnUiThread(Runnable runnable) {
        runOnUiThread(false, runnable);
    }

    public static void runOnUiThread(boolean z, Runnable runnable) {
        if (!z && AbstractC1812u.m9882Lx()) {
            runnable.run();
        } else {
            aZA.post(runnable);
        }
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long j2) {
        runOnUiThreadDelayed(runnable, j2, aZA);
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long j2, Handler handler) {
        if (j2 > 0) {
            handler.postDelayed(runnable, j2);
        } else if (AbstractC1812u.m9882Lx()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public static Map<String, String> toMap(JSONObject jSONObject) throws JSONException {
        return JsonUtils.toStringMap(jSONObject);
    }

    public static boolean isSdkVersionGreaterThanOrEqualTo(String str) {
        return AppLovinSdk.VERSION_CODE >= AbstractC1812u.m9961dG(str);
    }

    public static boolean isFireOS(Context context) {
        return "amazon".equalsIgnoreCase(Build.MANUFACTURER) || isFireTv(context);
    }

    public static boolean isFireTv(Context context) {
        return context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
    }

    public static boolean isTv(Context context) {
        if (isFireTv(context)) {
            return true;
        }
        PackageManager packageManager = context.getPackageManager();
        if (C1799h.m9651KX()) {
            return packageManager.hasSystemFeature("android.software.leanback");
        }
        return packageManager.hasSystemFeature("android.hardware.type.television");
    }

    public static void setImageUrl(String str, ImageView imageView, AppLovinSdk appLovinSdk) {
        C1803l.m9703a(imageView, str, appLovinSdk.m10095a());
    }

    public static Boolean getTcfConsentStatus(int i2, Context context) {
        String str = (String) C1712e.m8721a((C1711d<Object>) C1711d.aRz, (Object) null, PreferenceManager.getDefaultSharedPreferences(context), false);
        if (str != null) {
            return Boolean.valueOf(C1659d.m8349e(str, i2 - 1));
        }
        return null;
    }

    public static Boolean getAdditionalConsentStatus(int i2, Context context) {
        return C1659d.m8350f(i2, (String) C1712e.m8721a((C1711d<Object>) C1711d.aRy, (Object) null, PreferenceManager.getDefaultSharedPreferences(context), false));
    }
}
