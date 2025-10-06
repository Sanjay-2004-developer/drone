package com.mbridge.msdk.dycreator.p318a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.p323e.C7443b;
import com.mbridge.msdk.dycreator.p323e.C7446e;
import com.mbridge.msdk.dycreator.p323e.C7448g;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: MBResource.java */
/* renamed from: com.mbridge.msdk.dycreator.a.b */
/* loaded from: classes3.dex */
public class C7380b {

    /* renamed from: g */
    private static volatile C7380b f19326g;

    /* renamed from: a */
    private SoftReference<HashMap<String, EnumC7381c>> f19327a;

    /* renamed from: b */
    private SoftReference<HashMap<String, String>> f19328b;

    /* renamed from: c */
    private SoftReference<HashMap<String, EnumC7381c>> f19329c;

    /* renamed from: d */
    private String f19330d;

    /* renamed from: e */
    private String f19331e;

    /* renamed from: f */
    private Context f19332f;

    private C7380b() {
    }

    /* renamed from: a */
    public static C7380b m24649a() {
        if (f19326g == null) {
            synchronized (C7380b.class) {
                if (f19326g == null) {
                    f19326g = new C7380b();
                }
            }
        }
        return f19326g;
    }

    /* renamed from: a */
    public final void m24654a(Context context, String str) {
        try {
            if (C7448g.f19782a) {
                this.f19330d = context.getFilesDir().toString();
            } else {
                this.f19330d = str;
            }
            if (C7446e.m24764a(context).heightPixels > 320 && !C7448g.f19782a) {
                this.f19331e = "/drawable-hdpi/";
                this.f19332f = context;
                C7443b.f19779a = m24649a().m24650d();
            }
            this.f19331e = "/drawable-mdpi/";
            this.f19332f = context;
            C7443b.f19779a = m24649a().m24650d();
        } catch (Exception e2) {
            C7712aa.m26198d("MBResource", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m24653a(Context context) {
        try {
            if (C7446e.m24764a(context).heightPixels > 320 && !C7448g.f19782a) {
                this.f19331e = "/drawable-hdpi/";
                this.f19332f = context;
                C7443b.f19779a = m24649a().m24650d();
            }
            this.f19331e = "/drawable-mdpi/";
            this.f19332f = context;
            C7443b.f19779a = m24649a().m24650d();
        } catch (Exception e2) {
            C7712aa.m26198d("MBResource", e2.getMessage());
        }
    }

    /* renamed from: b */
    public final HashMap m24657b() {
        SoftReference<HashMap<String, EnumC7381c>> softReference = this.f19327a;
        if (softReference == null || softReference.get() == null) {
            HashMap hashMap = new HashMap(45);
            hashMap.put("layout_width", EnumC7381c.layout_width);
            hashMap.put("layout_height", EnumC7381c.layout_height);
            hashMap.put("orientation", EnumC7381c.orientation);
            hashMap.put("layout_centerHorizontal", EnumC7381c.layout_centerHorizontal);
            hashMap.put("layout_centerVertical", EnumC7381c.layout_centerVertical);
            hashMap.put("layout_marginLeft", EnumC7381c.layout_marginLeft);
            hashMap.put("layout_marginRight", EnumC7381c.layout_marginRight);
            hashMap.put("layout_margin", EnumC7381c.layout_margin);
            hashMap.put("layout_gravity", EnumC7381c.layout_gravity);
            hashMap.put("layout_alignParentRight", EnumC7381c.layout_alignParentRight);
            hashMap.put("layout_weight", EnumC7381c.layout_weight);
            hashMap.put("contentDescription", EnumC7381c.contentDescription);
            hashMap.put("gravity", EnumC7381c.gravity);
            hashMap.put("id", EnumC7381c.id);
            hashMap.put("layout_below", EnumC7381c.layout_below);
            hashMap.put("layout_above", EnumC7381c.layout_above);
            hashMap.put("layout_toLeftOf", EnumC7381c.layout_toLeftOf);
            hashMap.put("layout_toRightOf", EnumC7381c.layout_toRightOf);
            hashMap.put("layout_toEndOf", EnumC7381c.layout_toEndOf);
            hashMap.put("background", EnumC7381c.background);
            hashMap.put("layout_marginTop", EnumC7381c.layout_marginTop);
            hashMap.put("layout_marginBottom", EnumC7381c.layout_marginBottom);
            hashMap.put("layout_marginLeft", EnumC7381c.layout_marginLeft);
            hashMap.put("layout_marginRight", EnumC7381c.layout_marginRight);
            hashMap.put("layout_alignParentBottom", EnumC7381c.layout_alignParentBottom);
            hashMap.put("layout_alignParentTop", EnumC7381c.layout_alignParentTop);
            hashMap.put("layout_alignParentLeft", EnumC7381c.layout_alignParentLeft);
            hashMap.put("layout_alignWithParentIfMissing", EnumC7381c.layout_alignWithParentIfMissing);
            hashMap.put("layout_alignTop", EnumC7381c.layout_alignTop);
            hashMap.put("layout_alignBottom", EnumC7381c.layout_alignBottom);
            hashMap.put("layout_alignLeft", EnumC7381c.layout_alignLeft);
            hashMap.put("layout_alignRight", EnumC7381c.layout_alignRight);
            hashMap.put("layout_centerInParent", EnumC7381c.layout_centerInParent);
            hashMap.put("layout_alignParentEnd", EnumC7381c.layout_alignParentEnd);
            this.f19327a = new SoftReference<>(hashMap);
        }
        return this.f19327a.get();
    }

    /* renamed from: c */
    public final HashMap<String, EnumC7381c> m24659c() {
        SoftReference<HashMap<String, EnumC7381c>> softReference = this.f19329c;
        if (softReference == null || softReference.get() == null) {
            HashMap hashMap = new HashMap(55);
            hashMap.put("id", EnumC7381c.id);
            hashMap.put("text", EnumC7381c.text);
            hashMap.put("ellipsize", EnumC7381c.ellipsize);
            hashMap.put("singleLine", EnumC7381c.singleLine);
            hashMap.put("lines", EnumC7381c.lines);
            hashMap.put("maxLength", EnumC7381c.maxLength);
            hashMap.put("drawableLeft", EnumC7381c.drawableLeft);
            hashMap.put("drawablePadding", EnumC7381c.drawablePadding);
            hashMap.put("fadingEdge", EnumC7381c.fadingEdge);
            hashMap.put("scrollHorizontally", EnumC7381c.scrollHorizontally);
            hashMap.put("textColor", EnumC7381c.textColor);
            hashMap.put("textSize", EnumC7381c.textSize);
            hashMap.put("visibility", EnumC7381c.visibility);
            hashMap.put("background", EnumC7381c.background);
            hashMap.put("textStyle", EnumC7381c.textStyle);
            hashMap.put(TtmlNode.TAG_STYLE, EnumC7381c.style);
            hashMap.put("layout_width", EnumC7381c.layout_width);
            hashMap.put("layout_height", EnumC7381c.layout_height);
            hashMap.put("layout_below", EnumC7381c.layout_below);
            hashMap.put("layout_centerInParent", EnumC7381c.layout_centerInParent);
            hashMap.put("contentDescription", EnumC7381c.contentDescription);
            hashMap.put("src", EnumC7381c.src);
            hashMap.put("gravity", EnumC7381c.gravity);
            hashMap.put("orientation", EnumC7381c.orientation);
            hashMap.put("numColumns", EnumC7381c.numColumns);
            hashMap.put("verticalSpacing", EnumC7381c.verticalSpacing);
            hashMap.put("horizontalSpacing", EnumC7381c.horizontalSpacing);
            hashMap.put("background", EnumC7381c.background);
            hashMap.put("layout_marginBottom", EnumC7381c.layout_marginBottom);
            hashMap.put("scaleType", EnumC7381c.scaleType);
            hashMap.put("tag", EnumC7381c.tag);
            hashMap.put("layout_gravity", EnumC7381c.layout_gravity);
            hashMap.put("parent_view", EnumC7381c.parent_view);
            hashMap.put("padding", EnumC7381c.padding);
            hashMap.put("paddingTop", EnumC7381c.paddingTop);
            hashMap.put("paddingBottom", EnumC7381c.paddingBottom);
            hashMap.put("paddingLeft", EnumC7381c.paddingLeft);
            hashMap.put("paddingRight", EnumC7381c.paddingRight);
            hashMap.put("divider", EnumC7381c.divider);
            hashMap.put("scrollbars", EnumC7381c.scrollbars);
            hashMap.put("listSelector", EnumC7381c.listSelector);
            this.f19329c = new SoftReference<>(hashMap);
        }
        return this.f19329c.get();
    }

    /* renamed from: a */
    public final int m24651a(String str) {
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.startsWith("#")) {
            int length = str.length();
            if (length == 7) {
                return (int) Long.decode(str.replace("#", "#FF")).longValue();
            }
            if (length == 9) {
                return (int) Long.decode(str).longValue();
            }
            C7448g.m24768a("返回白色背景");
            return -1;
        }
        if (str.startsWith("@color/")) {
            return Build.VERSION.SDK_INT >= 23 ? C7535b.m25216d().m25238g().getColor(C7745t.m26412a(C7535b.m25216d().m25238g(), str.substring(7), "color")) : ViewCompat.MEASURED_STATE_MASK;
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    /* renamed from: a */
    public final GradientDrawable m24652a(String[] strArr) {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArr[2]), new int[]{Color.parseColor(strArr[0]), Color.parseColor(strArr[1])});
            gradientDrawable.setGradientType(0);
            return gradientDrawable;
        } catch (Exception e2) {
            C7712aa.m26198d("MBResource", e2.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public final int m24656b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            int indexOf = str.indexOf("d");
            int indexOf2 = str.indexOf(ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
            if (indexOf == -1) {
                indexOf = indexOf2;
            }
            int parseInt = Integer.parseInt(str.substring(0, indexOf));
            if (!str.contains("d")) {
                str.contains(ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
                return parseInt;
            }
            return (int) TypedValue.applyDimension(1, parseInt, this.f19332f.getResources().getDisplayMetrics());
        }
    }

    /* renamed from: c */
    public final int m24658c(String str) {
        String[] split = str.toUpperCase().split("\\|");
        int i2 = 48;
        try {
            Class<?> cls = Class.forName("android.view.Gravity");
            for (String str2 : split) {
                i2 = cls.getField(str2).getInt(null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return i2;
    }

    /* renamed from: d */
    public final int m24660d(String str) {
        Context context = this.f19332f;
        if (context != null) {
            String packageName = context.getPackageName();
            StringBuilder sb = new StringBuilder();
            sb.append(packageName);
            sb.append(".R$");
            String[] split = str.split("\\.");
            sb.append(split[1]);
            try {
                Class<?> cls = Class.forName(sb.toString());
                Object newInstance = cls.newInstance();
                Field declaredField = cls.getDeclaredField(split[2]);
                declaredField.setAccessible(true);
                return ((Integer) declaredField.get(newInstance)).intValue();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return 0;
    }

    /* renamed from: e */
    public final String m24661e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("@")) {
            return str;
        }
        SoftReference<HashMap<String, String>> softReference = this.f19328b;
        if (softReference == null || softReference.get() == null) {
            this.f19328b = new SoftReference<>(m24650d());
        }
        String substring = str.substring(8);
        if (this.f19328b.get() == null || this.f19328b.get().size() <= 0) {
            return null;
        }
        String str2 = this.f19328b.get().get(substring);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        try {
            return C7535b.m25216d().m25238g().getString(C7745t.m26412a(C7535b.m25216d().m25238g(), substring, "string"));
        } catch (Exception e2) {
            C7712aa.m26198d("MBResource", e2.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    private HashMap<String, String> m24650d() {
        InputStream inputStream;
        try {
            inputStream = this.f19332f.getAssets().open("rv_binddatas.xml");
        } catch (IOException e2) {
            e2.printStackTrace();
            inputStream = null;
        }
        XmlPullParser newPullParser = Xml.newPullParser();
        try {
            newPullParser.setInput(inputStream, C7199b.f17716L);
            HashMap<String, String> hashMap = new HashMap<>();
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                if (eventType == 2) {
                    if ("string".equals(newPullParser.getName())) {
                        hashMap.put(newPullParser.getAttributeValue(0), newPullParser.nextText());
                    }
                }
            }
            return hashMap;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public final void m24655a(String str, ImageView imageView) {
        Context context;
        if (str == null || !str.startsWith("@drawable/") || (context = this.f19332f) == null) {
            return;
        }
        try {
            imageView.setImageResource(context.getResources().getIdentifier(str, "drawable", this.f19332f.getPackageName()));
        } catch (Exception e2) {
            C7712aa.m26198d("MBResource", e2.getMessage());
        }
    }

    /* renamed from: f */
    public final View m24662f(String str) {
        if (this.f19332f != null) {
            try {
                C7379a c7379a = new C7379a(this.f19332f);
                new String();
                C7448g.m24768a(str.toString());
                return c7379a.m24646a(str.toString(), (ViewGroup) null);
            } catch (Exception e2) {
                C7712aa.m26198d("MBResource", e2.getMessage());
            }
        }
        return null;
    }
}
