package com.bytedance.sdk.component.adexpress.dynamic.p169b;

import android.text.TextUtils;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.environment.C6905n;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DynamicLayoutBrick.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.b.e */
/* loaded from: classes2.dex */
public class C2203e {

    /* renamed from: a */
    public static final Map<String, Integer> f7215a;

    /* renamed from: b */
    private String f7216b;

    /* renamed from: c */
    private String f7217c;

    /* renamed from: d */
    private C2204f f7218d;

    /* renamed from: e */
    private C2204f f7219e;

    /* renamed from: f */
    private String f7220f;

    static {
        HashMap hashMap = new HashMap();
        f7215a = hashMap;
        hashMap.put(C6905n.f14884y, 8);
        hashMap.put("footer", 6);
        hashMap.put("empty", 6);
        hashMap.put("title", 0);
        hashMap.put("subtitle", 0);
        hashMap.put("source", 0);
        hashMap.put("score-count", 0);
        hashMap.put("text_star", 0);
        hashMap.put("text", 0);
        hashMap.put("tag-group", 17);
        hashMap.put("app-version", 0);
        hashMap.put("development-name", 0);
        hashMap.put("privacy-detail", 23);
        hashMap.put(IConstants.IMAGE, 1);
        hashMap.put("image-wide", 1);
        hashMap.put("image-square", 1);
        hashMap.put("image-long", 1);
        hashMap.put("image-splash", 1);
        hashMap.put("image-cover", 1);
        hashMap.put("app-icon", 1);
        hashMap.put("icon-download", 1);
        hashMap.put("logoad", 4);
        hashMap.put("logounion", 5);
        hashMap.put("logo-union", 9);
        hashMap.put("dislike", 3);
        hashMap.put("close", 3);
        hashMap.put("close-fill", 3);
        hashMap.put("webview-close", 22);
        hashMap.put("feedback-dislike", 12);
        hashMap.put("button", 2);
        hashMap.put("downloadWithIcon", 2);
        hashMap.put("downloadButton", 2);
        hashMap.put("fillButton", 2);
        hashMap.put("laceButton", 2);
        hashMap.put("cardButton", 2);
        hashMap.put("colourMixtureButton", 2);
        hashMap.put("arrowButton", 1);
        hashMap.put("download-progress-button", 2);
        hashMap.put("vessel", 6);
        hashMap.put("image-group", 6);
        hashMap.put("custom-component-vessel", 6);
        hashMap.put("carousel", 24);
        hashMap.put("carousel-vessel", 26);
        hashMap.put("leisure-interact", 25);
        hashMap.put("video-hd", 7);
        hashMap.put("video", 7);
        hashMap.put("video-vd", 7);
        hashMap.put("video-sq", 7);
        hashMap.put("muted", 10);
        hashMap.put("star", 11);
        hashMap.put("skip-countdowns", 19);
        hashMap.put("skip-with-countdowns-skip-btn", 21);
        hashMap.put("skip-with-countdowns-video-countdown", 13);
        hashMap.put("skip-with-countdowns-skip-countdown", 20);
        hashMap.put("skip-with-time", 14);
        hashMap.put("skip-with-time-countdown", 13);
        hashMap.put("skip-with-time-skip-btn", 15);
        hashMap.put("skip", 27);
        hashMap.put("timedown", 13);
        hashMap.put("icon", 16);
        hashMap.put("scoreCountWithIcon", 6);
        hashMap.put("split-line", 18);
        hashMap.put("creative-playable-bait", 0);
        hashMap.put("score-count-type-2", 0);
    }

    /* renamed from: a */
    public int m11691a() {
        if (TextUtils.isEmpty(this.f7216b)) {
            return 0;
        }
        if (this.f7216b.equals("logo")) {
            String str = this.f7216b + this.f7217c;
            this.f7216b = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.f7216b.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = f7215a;
        if (map.get(this.f7216b) != null) {
            return map.get(this.f7216b).intValue();
        }
        return -1;
    }

    /* renamed from: b */
    public String m11694b() {
        return this.f7216b;
    }

    /* renamed from: a */
    public void m11693a(String str) {
        this.f7216b = str;
    }

    /* renamed from: c */
    public String m11697c() {
        return this.f7217c;
    }

    /* renamed from: b */
    public void m11696b(String str) {
        this.f7217c = str;
    }

    /* renamed from: c */
    public void m11698c(String str) {
        this.f7220f = str;
    }

    /* renamed from: d */
    public String m11699d() {
        return this.f7220f;
    }

    /* renamed from: e */
    public C2204f m11700e() {
        return this.f7218d;
    }

    /* renamed from: f */
    public int m11701f() {
        return this.f7218d.m11762al();
    }

    /* renamed from: a */
    public void m11692a(C2204f c2204f) {
        this.f7218d = c2204f;
    }

    /* renamed from: b */
    public void m11695b(C2204f c2204f) {
        this.f7219e = c2204f;
    }

    /* renamed from: g */
    public C2204f m11702g() {
        return this.f7219e;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.f7216b + "', data='" + this.f7217c + "', value=" + this.f7218d + ", themeValue=" + this.f7219e + ", dataExtraInfo='" + this.f7220f + "'}";
    }
}
