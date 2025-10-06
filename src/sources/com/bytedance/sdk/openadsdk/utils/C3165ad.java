package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2520d;
import com.bytedance.sdk.component.utils.C2523g;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.video.p253b.C3011a;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UIUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.ad */
/* loaded from: classes2.dex */
public class C3165ad {

    /* renamed from: a */
    private static float f13051a = -1.0f;

    /* renamed from: b */
    private static int f13052b = -1;

    /* renamed from: c */
    private static float f13053c = -1.0f;

    /* renamed from: d */
    private static int f13054d = -1;

    /* renamed from: e */
    private static int f13055e = -1;

    /* renamed from: f */
    private static WindowManager f13056f = null;

    /* renamed from: g */
    private static float f13057g = -1.0f;

    /* renamed from: h */
    private static Boolean f13058h;

    /* renamed from: i */
    private static final Object f13059i = new Object();

    /* renamed from: a */
    private static boolean m18370a(int i2) {
        return i2 == 0 || i2 == 8 || i2 == 4;
    }

    /* renamed from: b */
    private static boolean m18379b() {
        return f13051a < 0.0f || f13052b < 0 || f13053c < 0.0f || f13054d < 0 || f13055e < 0;
    }

    /* renamed from: a */
    public static void m18355a(Context context) {
        m18356a(context, false);
    }

    /* renamed from: a */
    public static void m18356a(Context context, boolean z) {
        Context m16723a = context == null ? C2985o.m16723a() : context;
        if (m16723a == null) {
            return;
        }
        f13056f = (WindowManager) m16723a.getSystemService("window");
        if (m18379b() || z) {
            DisplayMetrics displayMetrics = m16723a.getResources().getDisplayMetrics();
            f13051a = displayMetrics.density;
            f13052b = displayMetrics.densityDpi;
            f13053c = displayMetrics.scaledDensity;
            f13054d = displayMetrics.widthPixels;
            f13055e = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i2 = f13054d;
            int i3 = f13055e;
            if (i2 > i3) {
                f13054d = i3;
                f13055e = i2;
                return;
            }
            return;
        }
        int i4 = f13054d;
        int i5 = f13055e;
        if (i4 < i5) {
            f13054d = i5;
            f13055e = i4;
        }
    }

    /* renamed from: a */
    public static int m18349a(Context context, float f2) {
        m18355a(context);
        float m18392f = m18392f(context);
        if (m18392f <= 0.0f) {
            m18392f = 1.0f;
        }
        return (int) ((f2 / m18392f) + 0.5f);
    }

    /* renamed from: b */
    public static int m18372b(Context context, float f2) {
        return Float.valueOf(m18348a(context, f2, true)).intValue();
    }

    /* renamed from: a */
    public static float m18348a(Context context, float f2, boolean z) {
        m18355a(context);
        return (f2 * m18390e(context)) + (z ? 0.5f : 0.0f);
    }

    /* renamed from: c */
    public static int m18383c(Context context, float f2) {
        m18356a(context, true);
        float m18390e = m18390e(context);
        if (m18390e <= 0.0f) {
            m18390e = 1.0f;
        }
        return (int) ((f2 / m18390e) + 0.5f);
    }

    /* renamed from: b */
    public static int[] m18380b(Context context) {
        if (context == null) {
            return null;
        }
        if (f13056f == null) {
            f13056f = (WindowManager) C2985o.m16723a().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = f13056f;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                i2 = point.x;
                i3 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i2;
            iArr[1] = i3;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    /* renamed from: c */
    public static int m18382c(Context context) {
        m18355a(context);
        return f13054d;
    }

    /* renamed from: d */
    public static int m18387d(Context context) {
        m18355a(context);
        return f13055e;
    }

    /* renamed from: e */
    public static float m18390e(Context context) {
        m18356a(context, true);
        return f13051a;
    }

    /* renamed from: f */
    public static float m18392f(Context context) {
        m18355a(context);
        return f13053c;
    }

    /* renamed from: g */
    public static int m18394g(Context context) {
        m18355a(context);
        return f13052b;
    }

    /* renamed from: a */
    public static void m18359a(View view, int i2, int i3, int i4, int i5) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i2;
        rect.bottom += i3;
        rect.left -= i4;
        rect.right += i5;
        ((View) view.getParent()).setTouchDelegate(new C2523g(rect, view));
    }

    /* renamed from: a */
    public static int[] m18371a(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    /* renamed from: b */
    public static int[] m18381b(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    /* renamed from: c */
    public static int[] m18386c(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    /* renamed from: a */
    public static void m18358a(View view, int i2) {
        if (view == null || view.getVisibility() == i2 || !m18370a(i2)) {
            return;
        }
        view.setVisibility(i2);
    }

    /* renamed from: d */
    public static boolean m18389d(View view) {
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: a */
    public static void m18367a(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    /* renamed from: b */
    public static void m18377b(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        m18362a(view, (ViewGroup.MarginLayoutParams) layoutParams, i2, i3, i4, i5);
    }

    /* renamed from: a */
    private static void m18362a(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3, int i4, int i5) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i2 && marginLayoutParams.topMargin == i3 && marginLayoutParams.rightMargin == i4 && marginLayoutParams.bottomMargin == i5) {
            return;
        }
        if (i2 != -3) {
            marginLayoutParams.leftMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.topMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.rightMargin = i4;
        }
        if (i5 != -3) {
            marginLayoutParams.bottomMargin = i5;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: a */
    private static Bitmap m18352a(WebView webView) {
        Bitmap bitmap = null;
        try {
            Picture capturePicture = webView.capturePicture();
            bitmap = Bitmap.createBitmap(capturePicture.getWidth(), capturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            capturePicture.draw(new Canvas(bitmap));
            return bitmap;
        } catch (Throwable th) {
            C2528l.m13490e("UIUtils", th.getMessage());
            return bitmap;
        }
    }

    /* renamed from: e */
    public static void m18391e(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.ad.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    C3165ad.m18358a(view2, 8);
                    view2.setAlpha(1.0f);
                }
            }
        });
        ofFloat.setDuration(800L);
        ofFloat.start();
    }

    /* renamed from: f */
    public static void m18393f(View view) {
        if (view == null) {
            return;
        }
        m18358a(view, 0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.ad.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        ofFloat.setDuration(300L);
        ofFloat.start();
    }

    /* renamed from: h */
    public static Pair<Integer, Integer> m18395h(Context context) {
        if (context == null) {
            context = C2985o.m16723a();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    /* renamed from: i */
    public static int m18396i(Context context) {
        return ((Integer) m18395h(context).second).intValue();
    }

    /* renamed from: j */
    public static int m18397j(Context context) {
        return ((Integer) m18395h(context).first).intValue();
    }

    /* renamed from: a */
    public static float m18347a() {
        float f2 = f13057g;
        if (f2 > 0.0f) {
            return f2;
        }
        Resources resources = C2985o.m16723a().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME);
        if (identifier <= 0) {
            return 0.0f;
        }
        float dimensionPixelSize = resources.getDimensionPixelSize(identifier);
        f13057g = dimensionPixelSize;
        return dimensionPixelSize;
    }

    /* renamed from: a */
    public static void m18354a(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            activity.getWindow().addFlags(1792);
        } catch (Exception e2) {
            C2528l.m13490e("UIUtils", e2.getMessage());
        }
    }

    /* renamed from: b */
    public static void m18375b(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static boolean m18385c(Activity activity) {
        if (f13058h == null) {
            synchronized (f13059i) {
                if (f13058h == null) {
                    boolean z = true;
                    if (!m18388d(activity) && m18351a("ro.miui.notch", activity) != 1 && !m18398k(activity) && !m18402o(activity) && !m18399l(activity) && !m18400m(activity) && !m18401n(activity)) {
                        z = false;
                    }
                    f13058h = Boolean.valueOf(z);
                }
            }
        }
        return f13058h.booleanValue();
    }

    /* renamed from: d */
    public static boolean m18388d(Activity activity) {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            return (rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null) != null;
        } catch (Exception e2) {
            C2528l.m13490e("UIUtils", e2.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static int m18351a(String str, Activity activity) {
        if (!C3185t.m18462e()) {
            return 0;
        }
        try {
            Class<?> loadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
            return ((Integer) loadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(loadClass, new String(str), new Integer(0))).intValue();
        } catch (ClassNotFoundException e2) {
            C2528l.m13490e("UIUtils", e2.getMessage());
            return 0;
        } catch (IllegalAccessException e3) {
            C2528l.m13490e("UIUtils", e3.getMessage());
            return 0;
        } catch (IllegalArgumentException e4) {
            C2528l.m13490e("UIUtils", e4.getMessage());
            return 0;
        } catch (NoSuchMethodException e5) {
            C2528l.m13490e("UIUtils", e5.getMessage());
            return 0;
        } catch (InvocationTargetException e6) {
            C2528l.m13490e("UIUtils", e6.getMessage());
            return 0;
        }
    }

    /* renamed from: k */
    public static boolean m18398k(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: l */
    public static boolean m18399l(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: m */
    public static boolean m18400m(Context context) {
        return Build.MODEL.equals("IN2010") || Build.MODEL.equals("IN2020") || Build.MODEL.equals("KB2000") || Build.MODEL.startsWith("ONEPLUS");
    }

    /* renamed from: n */
    public static boolean m18401n(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", DtbConstants.NATIVE_OS_NAME);
            String string = identifier > 0 ? resources.getString(identifier) : null;
            if (string != null) {
                return !TextUtils.isEmpty(string);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: o */
    public static boolean m18402o(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* renamed from: a */
    public static void m18360a(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            C2528l.m13490e("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    /* renamed from: a */
    public static void m18361a(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            C2528l.m13490e("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    /* renamed from: a */
    public static void m18357a(View view, float f2) {
        if (view == null) {
            return;
        }
        view.setAlpha(f2);
    }

    /* renamed from: a */
    public static void m18366a(TextView textView, TTRatingBar2 tTRatingBar2, AbstractC2944q abstractC2944q) {
        m18365a(textView, tTRatingBar2, (abstractC2944q == null || abstractC2944q.mo16301aa() == null) ? -1.0d : abstractC2944q.mo16301aa().m16021d());
    }

    /* renamed from: a */
    public static void m18365a(TextView textView, TTRatingBar2 tTRatingBar2, double d2) {
        if (d2 == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            tTRatingBar2.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d2)));
            }
            m18369a(tTRatingBar2, d2, 0, 14);
        }
    }

    /* renamed from: a */
    public static void m18369a(TTRatingBar2 tTRatingBar2, double d2, int i2, int i3) {
        if (d2 < 0.0d) {
            tTRatingBar2.setVisibility(8);
        } else {
            tTRatingBar2.setVisibility(0);
            tTRatingBar2.m17433a(d2, i2, i3);
        }
    }

    /* renamed from: a */
    public static void m18364a(TextView textView, AbstractC2944q abstractC2944q, Context context, String str) {
        m18363a(textView, abstractC2944q.mo16301aa() != null ? abstractC2944q.mo16301aa().m16022e() : -1, context, str);
    }

    /* renamed from: a */
    public static void m18363a(TextView textView, int i2, Context context, String str) {
        String valueOf;
        String m13523a = C2535s.m13523a(context, str);
        if (i2 > 10000) {
            valueOf = (i2 / 1000) + CampaignEx.JSON_KEY_AD_K;
        } else {
            valueOf = String.valueOf(i2);
        }
        textView.setText(String.format(m13523a, valueOf));
        if (i2 == -1) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: a */
    public static Bitmap m18353a(SSWebView sSWebView) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        WebView webView = sSWebView.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap m18373b = m18373b(sSWebView);
        if (m18373b == null) {
            m18373b = m18352a(webView);
        }
        webView.setLayerType(layerType, null);
        if (m18373b == null) {
            return null;
        }
        return C2520d.m13439a(m18373b, m18373b.getWidth() / 6, m18373b.getHeight() / 6);
    }

    /* renamed from: a */
    public static void m18368a(final AbstractC2944q abstractC2944q, final String str, final String str2, final Bitmap bitmap, final String str3, final long j2) {
        C3162aa.m18256b(new AbstractRunnableC2513h("startCheckPlayableStatusPercentage") { // from class: com.bytedance.sdk.openadsdk.utils.ad.3
            @Override // java.lang.Runnable
            public void run() {
                C3165ad.m18384c(abstractC2944q, str, str2, bitmap, str3, j2);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m18384c(AbstractC2944q abstractC2944q, String str, String str2, Bitmap bitmap, String str3, long j2) {
        JSONObject jSONObject;
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !bitmap.isRecycled()) {
                    int m18350a = m18350a(bitmap);
                    JSONObject jSONObject2 = null;
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("url", str3);
                        if (j2 != -1) {
                            jSONObject3.put("page_id", j2);
                        }
                        jSONObject3.put("render_type", "h5");
                        jSONObject3.put("render_type_2", 0);
                        jSONObject3.put("is_blank", m18350a == 100 ? 1 : 0);
                        jSONObject3.put("is_playable", C2947t.m16460b(abstractC2944q) ? 1 : 0);
                        jSONObject3.put("usecache", C3011a.m17032a().m17054a(abstractC2944q) ? 1 : 0);
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("ad_extra_data", jSONObject3.toString());
                        } catch (JSONException unused) {
                            jSONObject2 = jSONObject;
                            jSONObject = jSONObject2;
                            C2703c.m14245c(abstractC2944q, str, str2, jSONObject);
                        }
                    } catch (JSONException unused2) {
                    }
                    C2703c.m14245c(abstractC2944q, str, str2, jSONObject);
                }
            } catch (Throwable th) {
                C2528l.m13490e("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>" + th);
            }
        }
    }

    /* renamed from: b */
    private static Bitmap m18373b(SSWebView sSWebView) {
        if (sSWebView == null) {
            return null;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(sSWebView.getWidth(), sSWebView.getHeight(), Bitmap.Config.RGB_565);
            sSWebView.draw(new Canvas(createBitmap));
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static int m18350a(Bitmap bitmap) {
        try {
            ArrayList<Integer> m18374b = m18374b(bitmap);
            if (m18374b == null) {
                return -1;
            }
            HashMap hashMap = new HashMap();
            Iterator<Integer> it = m18374b.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                if (hashMap.containsKey(next)) {
                    Integer valueOf = Integer.valueOf(((Integer) hashMap.get(next)).intValue() + 1);
                    hashMap.remove(next);
                    hashMap.put(next, valueOf);
                } else {
                    hashMap.put(next, 1);
                }
            }
            int i2 = 0;
            int i3 = 0;
            for (Map.Entry entry : hashMap.entrySet()) {
                int intValue = ((Integer) entry.getValue()).intValue();
                if (i3 < intValue) {
                    i2 = ((Integer) entry.getKey()).intValue();
                    i3 = intValue;
                }
            }
            if (i2 == 0) {
                return -1;
            }
            return (int) ((i3 / ((bitmap.getWidth() * bitmap.getHeight()) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: b */
    private static ArrayList<Integer> m18374b(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i2 = width * height;
            int[] iArr = new int[i2];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = iArr[i3];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i4) >> 16, (65280 & i4) >> 8, i4 & 255)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m18376b(View view, final float f2) {
        if (view != null && f2 > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.utils.ad.4
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f2);
                }
            });
            view.setClipToOutline(true);
        }
    }
}
