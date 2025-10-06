package com.mbridge.msdk.foundation.tools;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.amazon.aps.ads.util.adview.ApsAdWebViewSupportClient;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.C7759a;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: SameSDKTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.ae */
/* loaded from: classes3.dex */
public final class C7716ae extends C7734i {

    /* renamed from: a */
    public static boolean f21089a = false;

    /* renamed from: b */
    public static char[] f21090b = {'a', 'n', 'd', 'r', 'o', 'i', 'd', 'c', 'o', 'n', 't', 'e', 'n', 't', 'p', 'm', 'g', 'e', 't', 'C', 'o', 'n', 't', 'e', 'x', 't'};

    /* renamed from: c */
    public static LinearLayout f21091c;

    /* compiled from: SameSDKTool.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.ae$a */
    public static class a {
        /* renamed from: a */
        private static Intent m26236a(Context context) {
            return new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.package.name"));
        }

        /* renamed from: b */
        private static List<ResolveInfo> m26239b(Context context) {
            try {
                return context.getPackageManager().queryIntentActivities(m26236a(context), 0);
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public static boolean m26238a(String str) {
            return m26240b(str) || m26241c(str);
        }

        /* renamed from: b */
        public static boolean m26240b(String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return Uri.parse(str).getScheme().equals(ApsAdWebViewSupportClient.MARKET_SCHEME);
            } catch (Throwable th) {
                C7712aa.m26198d("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }

        /* renamed from: c */
        private static boolean m26241c(String str) {
            Uri parse;
            try {
                if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || TextUtils.isEmpty(parse.getHost())) {
                    return false;
                }
                if (!parse.getHost().equals("play.google.com")) {
                    if (!parse.getHost().equals("market.android.com")) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                C7712aa.m26198d("SDKUtil", Log.getStackTraceString(th));
            }
            return false;
        }

        /* renamed from: a */
        public static boolean m26237a(Context context, String str, NativeListener.NativeTrackingListener nativeTrackingListener) {
            try {
                List<ResolveInfo> m26239b = m26239b(context);
                if (m26239b != null && m26239b.size() > 0) {
                    if (!m26240b(str)) {
                        if (m26241c(str)) {
                            str = "market://" + str.substring(str.indexOf("details?id="));
                        } else {
                            str = null;
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        return false;
                    }
                    Intent m26236a = m26236a(context);
                    m26236a.setData(Uri.parse(str));
                    m26236a.addFlags(268435456);
                    Iterator<ResolveInfo> it = m26239b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                            m26236a.setPackage("com.android.vending");
                            break;
                        }
                    }
                    context.startActivity(m26236a);
                    C7716ae.m26232a(nativeTrackingListener);
                    return true;
                }
                return false;
            } catch (Throwable th) {
                C7712aa.m26198d("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }
    }

    /* renamed from: a */
    public static void m26232a(BaseTrackingListener baseTrackingListener) {
        if (baseTrackingListener instanceof NativeListener.TrackingExListener) {
            ((NativeListener.TrackingExListener) baseTrackingListener).onLeaveApp();
        }
    }

    /* renamed from: a */
    public static void m26231a(Context context, String str, NativeListener.NativeTrackingListener nativeTrackingListener) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            boolean z = queryIntentActivities.size() > 0;
            if (!str.startsWith("market://")) {
                if (str.startsWith("https://play.google.com/")) {
                    m26231a(context, "market://details?id=" + str.replace("https://play.google.com/store/apps/details?id=", ""), nativeTrackingListener);
                    return;
                }
                return;
            }
            if (!z) {
                m26229a(context, "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", ""), (BaseTrackingListener) nativeTrackingListener);
                return;
            }
            Iterator<ResolveInfo> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                    intent.setClassName("com.android.vending", "com.android.vending.AssetBrowserActivity");
                    break;
                }
            }
            try {
                context.startActivity(intent);
                m26232a(nativeTrackingListener);
            } catch (Exception unused) {
                m26229a(context, "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", ""), (BaseTrackingListener) nativeTrackingListener);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("SDKUtil", e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m26227a(Context context, String str, CampaignEx campaignEx, C7357a c7357a, BaseTrackingListener baseTrackingListener) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "4");
        try {
            BrowserView browserView = new BrowserView(C7535b.m25216d().m25238g(), campaignEx);
            browserView.setLayoutParams(new LinearLayout.LayoutParams(C7748w.m26444l(context), C7748w.m26446m(context)));
            browserView.setListener(new C7759a(context, campaignEx, c7357a, browserView, baseTrackingListener));
            browserView.loadUrl(str);
            hashMap.put("result", "1");
        } catch (Exception e2) {
            C7712aa.m26198d("SDKUtil", e2.getMessage());
            hashMap.put("result", "2");
        }
        try {
            C7697m.m26065a().m26083a("2000150", campaignEx, hashMap);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m26228a(Context context, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener) {
        Intent intent;
        if (context == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        String currentLRid = campaignEx != null ? campaignEx.getCurrentLRid() : "";
        if (f21089a) {
            m26230a(context, str, nativeTrackingListener, currentLRid);
            return;
        }
        try {
            Class.forName("com.mbridge.msdk.activity.MBCommonActivity");
            intent = new Intent(context, Class.forName("com.mbridge.msdk.activity.MBCommonActivity"));
        } catch (Exception unused) {
            hashMap.put("result", "2");
            m26230a(context, str, nativeTrackingListener, currentLRid);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (a.m26240b(str)) {
            str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
        }
        intent.putExtra("url", str);
        C7712aa.m26195b("url", "webview url = " + str);
        intent.setFlags(268435456);
        intent.putExtra("mvcommon", campaignEx);
        context.startActivity(intent);
        hashMap.put("result", "1");
        try {
            hashMap.put("type", CampaignEx.CLICKMODE_ON);
            C7697m.m26065a().m26090a("2000150", currentLRid, hashMap);
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public static void m26229a(Context context, String str, BaseTrackingListener baseTrackingListener) {
        m26230a(context, str, baseTrackingListener, "");
    }

    /* renamed from: a */
    public static void m26230a(Context context, String str, BaseTrackingListener baseTrackingListener, String str2) {
        if (str == null || context == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        try {
            if (a.m26240b(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveActivity != null) {
                intent.setClassName(resolveActivity.activityInfo.packageName, resolveActivity.activityInfo.name);
            }
            context.startActivity(intent);
            m26232a(baseTrackingListener);
            hashMap.put("result", "1");
        } catch (Exception e2) {
            e2.printStackTrace();
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.addFlags(268468224);
                context.startActivity(intent2);
                m26232a(baseTrackingListener);
                hashMap.put("result", "1");
            } catch (Exception e3) {
                e3.printStackTrace();
                hashMap.put("result", "2");
            }
        }
        try {
            hashMap.put("type", CampaignEx.CLICKMODE_ON);
            C7697m.m26065a().m26090a("2000150", str2, hashMap);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static String m26226a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File m25684a = C7614e.m25684a(EnumC7612c.MBRIDGE_700_IMG);
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            if (str.lastIndexOf("/") == -1) {
                str2 = str.hashCode() + "";
            } else {
                str2 = (str.hashCode() + str.substring(str.lastIndexOf("/") + 1).hashCode()) + "";
            }
        }
        return new File(m25684a, str2).getAbsolutePath();
    }

    /* renamed from: a */
    public static void m26233a(Campaign campaign, ViewGroup viewGroup) {
        m26234a(campaign, viewGroup, 0, 0);
    }

    /* renamed from: a */
    public static void m26234a(Campaign campaign, ViewGroup viewGroup, int i2, int i3) {
        if (campaign != null) {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (campaignEx.getLinkType() == 8 && campaignEx.getAabEntity() != null && campaignEx.getAabEntity().getHlp() == 1) {
                if (viewGroup == null) {
                    C7712aa.m26197c("SDKUtil", "show linkType==8 loading view failed. viewGroup is null");
                    return;
                }
                try {
                    if (f21091c == null) {
                        Context m25238g = C7535b.m25216d().m25238g();
                        if (m25238g instanceof Activity) {
                            f21091c = (LinearLayout) LayoutInflater.from(m25238g.getApplicationContext()).inflate(C7745t.m26412a(m25238g.getApplicationContext(), "mbridge_cm_loading_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                        } else {
                            f21091c = (LinearLayout) LayoutInflater.from(m25238g).inflate(C7745t.m26412a(m25238g, "mbridge_cm_loading_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                        }
                    }
                    int min = Math.min(viewGroup.getWidth(), viewGroup.getHeight());
                    int min2 = Math.min(Math.max(min / 4, 70), min);
                    if (viewGroup instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(min2, min2);
                        layoutParams.gravity = 17;
                        C7726ao.m26337a(f21091c);
                        viewGroup.addView(f21091c, layoutParams);
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(min2, min2);
                    if (i3 == 0 && i2 == 0) {
                        layoutParams2.addRule(13);
                    } else {
                        layoutParams2.leftMargin = i3;
                        layoutParams2.topMargin = i2;
                    }
                    C7726ao.m26337a(f21091c);
                    viewGroup.addView(f21091c, layoutParams2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: b */
    public static void m26235b(Campaign campaign, ViewGroup viewGroup) {
        if (campaign != null) {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (campaignEx.getLinkType() == 8 && campaignEx.getAabEntity() != null && campaignEx.getAabEntity().getHlp() == 1) {
                if (viewGroup == null) {
                    C7712aa.m26197c("SDKUtil", "hide linkType==8 loading view failed. viewGroup is null");
                    return;
                }
                try {
                    LinearLayout linearLayout = f21091c;
                    if (linearLayout == null) {
                        return;
                    }
                    viewGroup.removeView(linearLayout);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
