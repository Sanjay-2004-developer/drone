package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public static final String f10426a = "BANNER";

    /* renamed from: b, reason: collision with root package name */
    public static final String f10427b = "LARGE";

    /* renamed from: c, reason: collision with root package name */
    public static final String f10428c = "RECTANGLE";

    /* renamed from: d, reason: collision with root package name */
    public static final String f10429d = "LEADERBOARD";

    /* renamed from: e, reason: collision with root package name */
    public static final String f10430e = "SMART";

    /* renamed from: f, reason: collision with root package name */
    public static final String f10431f = "CUSTOM";

    /* renamed from: g, reason: collision with root package name */
    public static final String f10432g = "bannerAdSize";

    /* renamed from: h, reason: collision with root package name */
    public static final int f10433h = 1;

    /* renamed from: i, reason: collision with root package name */
    public static final int f10434i = 2;

    /* renamed from: j, reason: collision with root package name */
    public static final int f10435j = 3;

    /* renamed from: k, reason: collision with root package name */
    public static final int f10436k = 5;

    /* renamed from: l, reason: collision with root package name */
    public static final int f10437l = 6;

    /* renamed from: m, reason: collision with root package name */
    public static final String f10438m = "Adaptive=true";

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceBannerLayout f10439a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f10440b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f10441c;

        a(IronSourceBannerLayout ironSourceBannerLayout, View view, FrameLayout.LayoutParams layoutParams) {
            this.f10439a = ironSourceBannerLayout;
            this.f10440b = view;
            this.f10441c = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10439a.removeAllViews();
            ViewParent parent = this.f10440b.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f10440b);
            }
            this.f10439a.addView(this.f10440b, 0, this.f10441c);
        }
    }

    interface b {
        void a(Map<String, Object> map, List<String> list, StringBuilder sb);
    }

    interface c {
        void a();

        void a(String str);
    }

    static long a(long j2, long j3) {
        return j3 - (new Date().getTime() - j2);
    }

    public static ISBannerSize a() {
        return new ISBannerSize(f10429d, 728, 90);
    }

    public static ISBannerSize a(String str, int i2, int i3) {
        return new ISBannerSize(str, i2, i3);
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout) {
        if (ironSourceBannerLayout != null) {
            ironSourceBannerLayout.a();
        }
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout, View view, FrameLayout.LayoutParams layoutParams) {
        if (ironSourceBannerLayout == null || view == null || layoutParams == null) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(ironSourceBannerLayout, view, layoutParams));
    }

    static void a(IronSourceBannerLayout ironSourceBannerLayout, com.ironsource.mediationsdk.model.i iVar, c cVar) {
        String str;
        if (b(ironSourceBannerLayout)) {
            str = null;
        } else {
            Object[] objArr = new Object[1];
            objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            str = String.format("can't load banner - %s", objArr);
        }
        if (iVar == null || TextUtils.isEmpty(iVar.getPlacementName())) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = iVar == null ? "placement is null" : "placement name is empty";
            str = String.format("can't load banner - %s", objArr2);
        }
        if (TextUtils.isEmpty(str)) {
            cVar.a();
        } else {
            IronLog.INTERNAL.error(str);
            cVar.a(str);
        }
    }

    static void a(IronSourceBannerLayout ironSourceBannerLayout, c cVar) {
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            cVar.a();
            return;
        }
        Object[] objArr = new Object[1];
        objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
        cVar.a(String.format("can't destroy banner - %s", objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009d A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:4:0x0006, B:5:0x0012, B:15:0x0057, B:16:0x0097, B:18:0x009d, B:20:0x00a5, B:21:0x00b8, B:26:0x0080, B:27:0x0094, B:28:0x0086, B:29:0x008b, B:30:0x0090, B:31:0x0016, B:34:0x0020, B:37:0x002a, B:40:0x0034, B:43:0x003e), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.util.Map<java.lang.String, java.lang.Object> r8, com.ironsource.mediationsdk.ISBannerSize r9) {
        /*
            java.lang.String r0 = "ext1"
            java.lang.String r1 = " , Adaptive=true"
            if (r9 == 0) goto Lc6
            java.lang.String r2 = r9.getDescription()     // Catch: java.lang.Exception -> Lbc
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> Lbc
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            switch(r3) {
                case -387072689: goto L3e;
                case 72205083: goto L34;
                case 79011241: goto L2a;
                case 1951953708: goto L20;
                case 1999208305: goto L16;
                default: goto L15;
            }     // Catch: java.lang.Exception -> Lbc
        L15:
            goto L48
        L16:
            java.lang.String r3 = "CUSTOM"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lbc
            if (r2 == 0) goto L48
            r2 = 4
            goto L49
        L20:
            java.lang.String r3 = "BANNER"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lbc
            if (r2 == 0) goto L48
            r2 = 0
            goto L49
        L2a:
            java.lang.String r3 = "SMART"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lbc
            if (r2 == 0) goto L48
            r2 = 3
            goto L49
        L34:
            java.lang.String r3 = "LARGE"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lbc
            if (r2 == 0) goto L48
            r2 = 1
            goto L49
        L3e:
            java.lang.String r3 = "RECTANGLE"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lbc
            if (r2 == 0) goto L48
            r2 = 2
            goto L49
        L48:
            r2 = -1
        L49:
            java.lang.String r3 = "bannerAdSize"
            if (r2 == 0) goto L90
            if (r2 == r7) goto L8b
            if (r2 == r6) goto L86
            if (r2 == r5) goto L80
            if (r2 == r4) goto L56
            goto L97
        L56:
            r2 = 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> Lbc
            r8.put(r3, r2)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r2 = "custom_banner_size"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbc
            r3.<init>()     // Catch: java.lang.Exception -> Lbc
            int r4 = r9.getWidth()     // Catch: java.lang.Exception -> Lbc
            r3.append(r4)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r4 = "x"
            r3.append(r4)     // Catch: java.lang.Exception -> Lbc
            int r4 = r9.getHeight()     // Catch: java.lang.Exception -> Lbc
            r3.append(r4)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> Lbc
            r8.put(r2, r3)     // Catch: java.lang.Exception -> Lbc
            goto L97
        L80:
            r2 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> Lbc
            goto L94
        L86:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> Lbc
            goto L94
        L8b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> Lbc
            goto L94
        L90:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> Lbc
        L94:
            r8.put(r3, r2)     // Catch: java.lang.Exception -> Lbc
        L97:
            boolean r9 = r9.isAdaptive()     // Catch: java.lang.Exception -> Lbc
            if (r9 == 0) goto Lc6
            java.lang.String r9 = "Adaptive=true"
            boolean r2 = r8.containsKey(r0)     // Catch: java.lang.Exception -> Lbc
            if (r2 == 0) goto Lb8
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbc
            r9.<init>()     // Catch: java.lang.Exception -> Lbc
            java.lang.Object r2 = r8.get(r0)     // Catch: java.lang.Exception -> Lbc
            r9.append(r2)     // Catch: java.lang.Exception -> Lbc
            r9.append(r1)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Lbc
        Lb8:
            r8.put(r0, r9)     // Catch: java.lang.Exception -> Lbc
            goto Lc6
        Lbc:
            r8 = move-exception
            com.ironsource.mediationsdk.logger.IronLog r9 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            r9.error(r8)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.t.a(java.util.Map, com.ironsource.mediationsdk.ISBannerSize):void");
    }

    static boolean b(IronSourceBannerLayout ironSourceBannerLayout) {
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }
}
