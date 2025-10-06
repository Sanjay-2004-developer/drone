package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.text.TextUtils;
import com.cooingdv.rcufo.tools.IConstants;
import com.ironsource.environment.n;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DynamicLayoutBrick.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Map<String, Integer> f2664a;

    /* renamed from: b, reason: collision with root package name */
    private String f2665b;

    /* renamed from: c, reason: collision with root package name */
    private String f2666c;

    /* renamed from: d, reason: collision with root package name */
    private f f2667d;

    /* renamed from: e, reason: collision with root package name */
    private f f2668e;

    /* renamed from: f, reason: collision with root package name */
    private String f2669f;

    static {
        HashMap hashMap = new HashMap();
        f2664a = hashMap;
        hashMap.put(n.y, 8);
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

    public int a() {
        if (TextUtils.isEmpty(this.f2665b)) {
            return 0;
        }
        if (this.f2665b.equals("logo")) {
            String str = this.f2665b + this.f2666c;
            this.f2665b = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.f2665b.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = f2664a;
        if (map.get(this.f2665b) != null) {
            return map.get(this.f2665b).intValue();
        }
        return -1;
    }

    public String b() {
        return this.f2665b;
    }

    public void a(String str) {
        this.f2665b = str;
    }

    public String c() {
        return this.f2666c;
    }

    public void b(String str) {
        this.f2666c = str;
    }

    public void c(String str) {
        this.f2669f = str;
    }

    public String d() {
        return this.f2669f;
    }

    public f e() {
        return this.f2667d;
    }

    public int f() {
        return this.f2667d.al();
    }

    public void a(f fVar) {
        this.f2667d = fVar;
    }

    public void b(f fVar) {
        this.f2668e = fVar;
    }

    public f g() {
        return this.f2668e;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.f2665b + "', data='" + this.f2666c + "', value=" + this.f2667d + ", themeValue=" + this.f2668e + ", dataExtraInfo='" + this.f2669f + "'}";
    }
}
