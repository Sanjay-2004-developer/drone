package com.applovin.impl.mediation.p078c;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.applovin.impl.mediation.c.a */
/* loaded from: classes.dex */
public class C1570a {
    private final String advertiser;
    private final String avb;
    private final int avc;
    private final int avd;
    private final String ave;
    private final JSONArray avf;
    private final List<String> avg;
    private final String body;
    private final List<String> jsTrackers;
    private final String title;
    private final String version;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yT */
    public static String m7504yT() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yU */
    public static String m7505yU() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yV */
    public static String m7506yV() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yW */
    public static String m7507yW() {
        return "";
    }

    /* renamed from: com.applovin.impl.mediation.c.a$a */
    public static class a {
        private String avb;
        private int avc;
        private int avd;
        private String ave;
        private boolean avh;
        private String avi;
        private boolean avj;
        private String avk;
        private boolean avl;
        private String avm;
        private boolean avn;
        private String avo;
        private boolean avp;
        private JSONArray avq;
        private boolean avr;
        private List<String> avs;
        private boolean avt;
        private List<String> avu;

        a() {
        }

        /* renamed from: D */
        public a m7526D(List<String> list) {
            this.avs = list;
            this.avr = true;
            return this;
        }

        /* renamed from: E */
        public a m7527E(List<String> list) {
            this.avu = list;
            this.avt = true;
            return this;
        }

        /* renamed from: b */
        public a m7528b(JSONArray jSONArray) {
            this.avq = jSONArray;
            this.avp = true;
            return this;
        }

        /* renamed from: cb */
        public a m7529cb(String str) {
            this.avi = str;
            this.avh = true;
            return this;
        }

        /* renamed from: cc */
        public a m7530cc(String str) {
            this.avk = str;
            this.avj = true;
            return this;
        }

        /* renamed from: cd */
        public a m7531cd(String str) {
            this.avm = str;
            this.avl = true;
            return this;
        }

        /* renamed from: ce */
        public a m7532ce(String str) {
            this.avo = str;
            this.avn = true;
            return this;
        }

        /* renamed from: cf */
        public a m7533cf(String str) {
            this.avb = str;
            return this;
        }

        /* renamed from: cg */
        public a m7534cg(String str) {
            this.ave = str;
            return this;
        }

        /* renamed from: gs */
        public a m7535gs(int i2) {
            this.avc = i2;
            return this;
        }

        /* renamed from: gt */
        public a m7536gt(int i2) {
            this.avd = i2;
            return this;
        }

        public String toString() {
            return "OpenRtbAdConfiguration.Builder(version$value=" + this.avi + ", title$value=" + this.avk + ", advertiser$value=" + this.avm + ", body$value=" + this.avo + ", mainImageUrl=" + this.avb + ", mainImageWidth=" + this.avc + ", mainImageHeight=" + this.avd + ", clickDestinationUrl=" + this.ave + ", clickTrackingUrls$value=" + this.avq + ", jsTrackers$value=" + this.avs + ", impressionUrls$value=" + this.avu + ")";
        }

        /* renamed from: zp */
        public C1570a m7537zp() {
            String str = this.avi;
            if (!this.avh) {
                str = C1570a.m7504yT();
            }
            String str2 = str;
            String str3 = this.avk;
            if (!this.avj) {
                str3 = C1570a.m7505yU();
            }
            String str4 = str3;
            String str5 = this.avm;
            if (!this.avl) {
                str5 = C1570a.m7506yV();
            }
            String str6 = str5;
            String str7 = this.avo;
            if (!this.avn) {
                str7 = C1570a.m7507yW();
            }
            String str8 = str7;
            JSONArray jSONArray = this.avq;
            if (!this.avp) {
                jSONArray = C1570a.m7508yX();
            }
            JSONArray jSONArray2 = jSONArray;
            List<String> list = this.avs;
            if (!this.avr) {
                list = C1570a.m7509yY();
            }
            List<String> list2 = list;
            List<String> list3 = this.avu;
            if (!this.avt) {
                list3 = C1570a.m7510yZ();
            }
            return new C1570a(str2, str4, str6, str8, this.avb, this.avc, this.avd, this.ave, jSONArray2, list2, list3);
        }
    }

    C1570a(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, JSONArray jSONArray, List<String> list, List<String> list2) {
        this.version = str;
        this.title = str2;
        this.advertiser = str3;
        this.body = str4;
        this.avb = str5;
        this.avc = i2;
        this.avd = i3;
        this.ave = str6;
        this.avf = jSONArray;
        this.jsTrackers = list;
        this.avg = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yX */
    public static JSONArray m7508yX() {
        return new JSONArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yY */
    public static List<String> m7509yY() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yZ */
    public static List<String> m7510yZ() {
        return new ArrayList();
    }

    /* renamed from: za */
    public static a m7511za() {
        return new a();
    }

    public String getVersion() {
        return this.version;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAdvertiser() {
        return this.advertiser;
    }

    public String getBody() {
        return this.body;
    }

    /* renamed from: zb */
    public String m7519zb() {
        return this.avb;
    }

    /* renamed from: zc */
    public int m7520zc() {
        return this.avc;
    }

    /* renamed from: zd */
    public int m7521zd() {
        return this.avd;
    }

    /* renamed from: ze */
    public String m7522ze() {
        return this.ave;
    }

    /* renamed from: zf */
    public JSONArray m7523zf() {
        return this.avf;
    }

    /* renamed from: zg */
    public List<String> m7524zg() {
        return this.jsTrackers;
    }

    /* renamed from: zh */
    public List<String> m7525zh() {
        return this.avg;
    }
}
