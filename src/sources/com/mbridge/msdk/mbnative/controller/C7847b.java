package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7598k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.p343e.C7626b;
import com.mbridge.msdk.foundation.same.p343e.InterfaceC7628d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbnative.p372a.AbstractC7823b;
import com.mbridge.msdk.mbnative.p372a.C7824c;
import com.mbridge.msdk.mbnative.p373b.C7825a;
import com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.p310b.p311a.C7342a;
import com.mbridge.msdk.p312c.C7355g;
import com.mbridge.msdk.p312c.C7356h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: NativePreloadController.java */
/* renamed from: com.mbridge.msdk.mbnative.controller.b */
/* loaded from: classes3.dex */
public class C7847b {

    /* renamed from: d */
    private static final String f21772d = "b";

    /* renamed from: e */
    private static Map<String, Map<Long, Object>> f21773e = new HashMap();

    /* renamed from: f */
    private static Map<String, Boolean> f21774f = new HashMap();

    /* renamed from: g */
    private static Map<String, C7598k> f21775g = new HashMap();

    /* renamed from: h */
    private static Map<String, Integer> f21776h = new HashMap();

    /* renamed from: i */
    private static Map<String, Integer> f21777i = new HashMap();

    /* renamed from: j */
    private static C7847b f21778j = null;

    /* renamed from: u */
    private static int f21779u = -1;

    /* renamed from: v */
    private static int f21780v = -2;

    /* renamed from: c */
    protected List<Integer> f21783c;

    /* renamed from: k */
    private C7355g f21784k;

    /* renamed from: l */
    private C7357a f21785l;

    /* renamed from: m */
    private C7356h f21786m;

    /* renamed from: n */
    private String f21787n;

    /* renamed from: o */
    private Handler f21788o;

    /* renamed from: q */
    private Map<String, Object> f21790q;

    /* renamed from: r */
    private List<Integer> f21791r;

    /* renamed from: s */
    private List<Integer> f21792s;

    /* renamed from: t */
    private boolean f21793t;

    /* renamed from: w */
    private boolean f21794w;

    /* renamed from: x */
    private int f21795x;

    /* renamed from: y */
    private int f21796y;

    /* renamed from: a */
    Queue<Integer> f21781a = null;

    /* renamed from: b */
    Queue<Long> f21782b = null;

    /* renamed from: p */
    private int f21789p = 0;

    /* renamed from: z */
    private C7626b f21797z = new C7626b(C7535b.m25216d().m25238g());

    public C7847b() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.f21788o = new Handler() { // from class: com.mbridge.msdk.mbnative.controller.b.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02e5 A[Catch: Exception -> 0x0427, TryCatch #2 {Exception -> 0x0427, blocks: (B:3:0x001c, B:7:0x0028, B:9:0x0051, B:12:0x006c, B:15:0x0073, B:17:0x0079, B:18:0x0085, B:20:0x0089, B:21:0x009c, B:23:0x00a2, B:24:0x00ae, B:26:0x00b4, B:27:0x00bc, B:29:0x00c5, B:31:0x00d3, B:33:0x00ff, B:35:0x0105, B:37:0x0119, B:38:0x0121, B:40:0x0132, B:43:0x0139, B:54:0x016a, B:56:0x017b, B:58:0x0181, B:59:0x018b, B:61:0x0191, B:63:0x0197, B:65:0x019f, B:66:0x01ae, B:68:0x01b2, B:69:0x01b9, B:71:0x01d2, B:72:0x01d8, B:75:0x01e2, B:77:0x01ea, B:81:0x01fe, B:83:0x021a, B:85:0x0220, B:86:0x022d, B:88:0x0233, B:90:0x023f, B:92:0x0243, B:94:0x0249, B:95:0x0256, B:97:0x025c, B:99:0x0273, B:115:0x02d5, B:117:0x02e5, B:118:0x02ef, B:161:0x0416, B:174:0x0421, B:180:0x0163, B:181:0x0099, B:120:0x02f8, B:122:0x0314, B:124:0x032f, B:125:0x0337, B:127:0x033d, B:128:0x033f, B:130:0x034d, B:131:0x0353, B:133:0x035d, B:135:0x0363, B:137:0x036f, B:139:0x0375, B:141:0x037f, B:142:0x0385, B:144:0x038b, B:146:0x039b, B:148:0x039e, B:151:0x03a1, B:153:0x03a7, B:45:0x0144, B:47:0x014a, B:49:0x0158, B:50:0x015a, B:52:0x0160), top: B:2:0x001c, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0314 A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:120:0x02f8, B:122:0x0314, B:124:0x032f, B:125:0x0337, B:127:0x033d, B:128:0x033f, B:130:0x034d, B:131:0x0353, B:133:0x035d, B:135:0x0363, B:137:0x036f, B:139:0x0375, B:141:0x037f, B:142:0x0385, B:144:0x038b, B:146:0x039b, B:148:0x039e, B:151:0x03a1, B:153:0x03a7), top: B:119:0x02f8, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0421 A[Catch: Exception -> 0x0427, TRY_LEAVE, TryCatch #2 {Exception -> 0x0427, blocks: (B:3:0x001c, B:7:0x0028, B:9:0x0051, B:12:0x006c, B:15:0x0073, B:17:0x0079, B:18:0x0085, B:20:0x0089, B:21:0x009c, B:23:0x00a2, B:24:0x00ae, B:26:0x00b4, B:27:0x00bc, B:29:0x00c5, B:31:0x00d3, B:33:0x00ff, B:35:0x0105, B:37:0x0119, B:38:0x0121, B:40:0x0132, B:43:0x0139, B:54:0x016a, B:56:0x017b, B:58:0x0181, B:59:0x018b, B:61:0x0191, B:63:0x0197, B:65:0x019f, B:66:0x01ae, B:68:0x01b2, B:69:0x01b9, B:71:0x01d2, B:72:0x01d8, B:75:0x01e2, B:77:0x01ea, B:81:0x01fe, B:83:0x021a, B:85:0x0220, B:86:0x022d, B:88:0x0233, B:90:0x023f, B:92:0x0243, B:94:0x0249, B:95:0x0256, B:97:0x025c, B:99:0x0273, B:115:0x02d5, B:117:0x02e5, B:118:0x02ef, B:161:0x0416, B:174:0x0421, B:180:0x0163, B:181:0x0099, B:120:0x02f8, B:122:0x0314, B:124:0x032f, B:125:0x0337, B:127:0x033d, B:128:0x033f, B:130:0x034d, B:131:0x0353, B:133:0x035d, B:135:0x0363, B:137:0x036f, B:139:0x0375, B:141:0x037f, B:142:0x0385, B:144:0x038b, B:146:0x039b, B:148:0x039e, B:151:0x03a1, B:153:0x03a7, B:45:0x0144, B:47:0x014a, B:49:0x0158, B:50:0x015a, B:52:0x0160), top: B:2:0x001c, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m26949a(java.util.Map<java.lang.String, java.lang.Object> r24, int r25) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.C7847b.m26949a(java.util.Map, int):void");
    }

    /* renamed from: a */
    private int m26930a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i2);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d(f21772d, C7825a.m26837a(e2));
        }
        return 0;
    }

    /* renamed from: a */
    private void m26935a(int i2, C7356h c7356h, String str, String str2, C7342a c7342a) {
        Queue<Integer> queue = this.f21781a;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int intValue = this.f21781a.poll().intValue();
            long j2 = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.f21782b;
            if (queue2 != null && queue2.size() > 0) {
                j2 = this.f21782b.poll().longValue();
            }
            C7712aa.m26195b(f21772d, "preload start queue adsource = " + intValue);
            m26934a(intValue, j2, str, str2, this.f21790q, i2, c7356h, c7342a);
        } catch (Throwable unused) {
            C7712aa.m26198d(f21772d, "queue poll exception");
        }
    }

    /* renamed from: a */
    private void m26934a(int i2, long j2, String str, String str2, Map<String, Object> map, int i3, C7356h c7356h, C7342a c7342a) {
        AbstractC7823b<String, List<Campaign>> m26836a;
        if (i2 != 1 && (m26836a = C7824c.m26836a(i2)) != null) {
            List<Campaign> mo26835b = m26836a.mo26835b(str, this.f21796y);
            if (mo26835b != null && mo26835b.size() > 0) {
                m26950a(true, c7342a, (String) null);
                return;
            }
        }
        if (i2 == 1) {
            m26933a(i2, j2, i3, c7356h, str, str2, c7342a, true);
        } else if (i2 == 2) {
            m26933a(2, j2, i3, c7356h, str, str2, c7342a, false);
        } else {
            m26933a(i2, j2, i3, c7356h, str, str2, c7342a, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x029c A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ab A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02ce A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0362 A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0371 A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03a5 A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0430 A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0313 A[Catch: Exception -> 0x045e, TryCatch #0 {Exception -> 0x045e, blocks: (B:3:0x001c, B:6:0x006b, B:8:0x0071, B:10:0x0079, B:12:0x0081, B:14:0x0089, B:16:0x0093, B:17:0x009d, B:19:0x00a7, B:20:0x00b1, B:22:0x00bb, B:23:0x00c5, B:25:0x00cb, B:27:0x00d4, B:29:0x00ed, B:30:0x00f4, B:32:0x00fa, B:33:0x00ff, B:35:0x0126, B:36:0x012b, B:43:0x0144, B:46:0x014c, B:48:0x0154, B:50:0x015a, B:53:0x015f, B:55:0x0163, B:60:0x0177, B:62:0x017f, B:64:0x0185, B:68:0x0190, B:69:0x01a2, B:71:0x01a6, B:72:0x01bc, B:74:0x01c4, B:76:0x01d3, B:78:0x01e4, B:83:0x01f5, B:85:0x01fb, B:88:0x0203, B:90:0x020d, B:93:0x0213, B:98:0x0253, B:99:0x025e, B:101:0x0273, B:103:0x029c, B:104:0x02a3, B:106:0x02ab, B:108:0x02bd, B:109:0x02c6, B:111:0x02ce, B:117:0x02de, B:118:0x02ee, B:123:0x02fb, B:124:0x0327, B:126:0x0362, B:127:0x0367, B:129:0x0371, B:131:0x037b, B:132:0x039b, B:134:0x03a5, B:136:0x03af, B:137:0x03cf, B:140:0x0403, B:142:0x0430, B:143:0x0445, B:147:0x043c, B:148:0x0400, B:150:0x0313, B:152:0x02e3, B:153:0x02e8, B:158:0x021c, B:160:0x0222, B:169:0x023b, B:182:0x0269, B:188:0x044d), top: B:2:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0310  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m26933a(int r25, long r26, int r28, com.mbridge.msdk.p312c.C7356h r29, java.lang.String r30, java.lang.String r31, com.mbridge.msdk.p310b.p311a.C7342a r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.C7847b.m26933a(int, long, int, com.mbridge.msdk.c.h, java.lang.String, java.lang.String, com.mbridge.msdk.b.a.a, boolean):void");
    }

    /* renamed from: a */
    public static void m26936a(int i2, String str) {
        C7598k c7598k;
        if (f21775g.containsKey(str)) {
            c7598k = f21775g.get(str);
        } else {
            c7598k = new C7598k();
        }
        int intValue = f21776h.get(str).intValue();
        int intValue2 = f21777i.containsKey(str) ? f21777i.get(str).intValue() : 1;
        if (i2 == 1) {
            int m25560b = intValue + c7598k.m25560b();
            c7598k.m25561b(m25560b <= intValue2 ? m25560b : 0);
        } else if (i2 == 2) {
            int m25558a = intValue + c7598k.m25558a();
            c7598k.m25559a(m25558a <= intValue2 ? m25558a : 0);
        }
        f21775g.put(str, c7598k);
    }

    /* renamed from: b */
    public static void m26940b(int i2, String str) {
        if (f21775g.containsKey(str)) {
            C7598k c7598k = f21775g.get(str);
            if (i2 == 1) {
                c7598k.m25561b(0);
            } else if (i2 == 2) {
                c7598k.m25559a(0);
            }
            f21775g.put(str, c7598k);
        }
    }

    /* compiled from: NativePreloadController.java */
    /* renamed from: com.mbridge.msdk.mbnative.controller.b$a */
    public class a extends AbstractC7854b implements InterfaceC7628d {

        /* renamed from: b */
        private int f21800b;

        /* renamed from: c */
        private int f21801c;

        /* renamed from: d */
        private int f21802d;

        /* renamed from: e */
        private int f21803e;

        /* renamed from: f */
        private int f21804f;

        /* renamed from: i */
        private Runnable f21807i;

        /* renamed from: k */
        private C7342a f21809k;

        /* renamed from: g */
        private List<String> f21805g = null;

        /* renamed from: h */
        private boolean f21806h = false;

        /* renamed from: j */
        private boolean f21808j = true;

        /* renamed from: a */
        public final void m26965a(List<String> list) {
            this.f21805g = list;
        }

        /* renamed from: a */
        public final void m26962a(int i2) {
            this.f21804f = i2;
        }

        /* renamed from: b */
        public final void m26966b(int i2) {
            this.f21802d = i2;
        }

        /* renamed from: c */
        public final void m26968c(int i2) {
            this.f21803e = i2;
        }

        /* renamed from: d */
        public final void m26969d(int i2) {
            this.f21801c = i2;
        }

        public a(int i2) {
            this.f21800b = i2;
        }

        /* renamed from: a */
        public final void m26963a(C7342a c7342a) {
            this.f21809k = c7342a;
        }

        /* renamed from: b */
        public final void m26967b(boolean z) {
            this.f21808j = z;
        }

        @Override // com.mbridge.msdk.foundation.same.p343e.InterfaceC7628d
        /* renamed from: a */
        public final void mo25750a(boolean z) {
            this.f21806h = z;
        }

        @Override // com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b
        /* renamed from: a */
        public final void mo26918a(List<C7642b> list, final CampaignUnit campaignUnit) {
            C7847b.this.f21794w = true;
            C7847b.this.m26950a(true, this.f21809k, (String) null);
            C7847b.this.m26948a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.b.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a.this.f21807i != null) {
                        C7847b.this.f21788o.removeCallbacks(a.this.f21807i);
                    }
                    if (C7847b.f21773e.containsKey("0_" + a.this.unitId)) {
                        C7847b.f21773e.remove("0_" + a.this.unitId);
                    }
                    if (a.this.f21804f > 0) {
                        if (campaignUnit.ads.size() <= a.this.f21804f) {
                            a.this.f21801c = campaignUnit.ads.size();
                        } else {
                            a aVar = a.this;
                            aVar.f21801c = aVar.f21804f;
                        }
                    } else if (a.this.f21804f == -1) {
                        a.this.f21801c = 0;
                    } else if (a.this.f21804f == -3) {
                        a.this.f21801c = campaignUnit.ads.size();
                    } else if (a.this.f21804f == -2) {
                        if (campaignUnit.getTemplate() == 3) {
                            if (a.this.f21803e != 0) {
                                a aVar2 = a.this;
                                aVar2.f21801c = aVar2.f21803e;
                            }
                        } else if (a.this.f21802d != 0) {
                            a aVar3 = a.this;
                            aVar3.f21801c = aVar3.f21802d;
                        }
                        if (a.this.f21801c <= 0) {
                            a.this.f21801c = ((Integer) C7847b.f21776h.get(a.this.unitId)).intValue();
                        }
                    }
                    if (campaignUnit.ads.size() < a.this.f21801c) {
                        a.this.f21801c = campaignUnit.ads.size();
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < campaignUnit.ads.size(); i2++) {
                        CampaignEx campaignEx = campaignUnit.ads.get(i2);
                        campaignEx.setCampaignUnitId(a.this.unitId);
                        if (arrayList.size() < a.this.f21801c && campaignEx.getOfferType() != 99) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        }
                        C7847b.this.m26951a(C7847b.this.f21793t, campaignEx);
                    }
                    C7847b.m26937a(C7847b.this, arrayList2, a.this.unitId);
                    AbstractC7823b<String, List<Campaign>> m26836a = C7824c.m26836a(campaignUnit.getAds().get(0) != null ? campaignUnit.getAds().get(0).getType() : 1);
                    if (m26836a != null) {
                        m26836a.mo26832a((AbstractC7823b<String, List<Campaign>>) a.this.unitId, (String) arrayList);
                    }
                    C7847b.m26936a(a.this.f21800b, a.this.unitId);
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                    if (campaignUnit.getAds().get(0) != null) {
                        C7361b.m24531a(C7535b.m25216d().m25238g(), campaignUnit.getAds().get(0).getMaitve(), campaignUnit.getAds().get(0).getMaitve_src());
                    }
                }
            }));
        }

        @Override // com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b
        /* renamed from: a */
        public final void mo26915a(final int i2, final String str) {
            C7847b.this.m26948a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.b.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a.this.f21806h) {
                        if (a.this.f21807i != null) {
                            C7847b.this.f21788o.removeCallbacks(a.this.f21807i);
                        }
                        if (a.this.m27003b() == 1 || a.this.f21808j) {
                            C7847b.this.m26947a(str, a.this.m27003b(), a.this.unitId, a.this.placementId, a.this.f21809k);
                        }
                    } else if (a.this.f21808j) {
                        C7847b.this.m26947a(str, a.this.m27003b(), a.this.unitId, a.this.placementId, a.this.f21809k);
                    }
                    if (i2 == -1) {
                        C7847b.m26940b(a.this.f21800b, a.this.unitId);
                    }
                    if (Looper.myLooper() == null || !z) {
                        return;
                    }
                    Looper.loop();
                }
            }));
        }

        /* renamed from: a */
        public final void m26964a(Runnable runnable) {
            this.f21807i = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b
        /* renamed from: b */
        public final void mo26919b(final List<Frame> list) {
            C7847b.this.m26948a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.b.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a.this.f21806h && a.this.f21807i != null) {
                        C7847b.this.f21788o.removeCallbacks(a.this.f21807i);
                    }
                    List list2 = list;
                    if (list2 != null && list2.size() > 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Iterator<CampaignEx> it2 = ((Frame) it.next()).getCampaigns().iterator();
                            while (it2.hasNext()) {
                                C7847b.this.m26951a(C7847b.this.f21793t, it2.next());
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put(Long.valueOf(System.currentTimeMillis()), list);
                        if (C7847b.f21773e.containsKey("1_" + a.this.unitId)) {
                            C7847b.f21773e.remove("1_" + a.this.unitId);
                        }
                        C7847b.f21773e.put("1_" + a.this.unitId, hashMap);
                    }
                    if (Looper.myLooper() == null || !z) {
                        return;
                    }
                    Looper.loop();
                }
            }));
        }
    }

    /* renamed from: a */
    public final void m26947a(String str, int i2, String str2, String str3, C7342a c7342a) {
        Log.e(f21772d, str);
        try {
            Queue<Integer> queue = this.f21781a;
            if ((queue != null && queue.size() <= 0) || this.f21781a == null) {
                m26950a(false, c7342a, str);
            } else {
                m26935a(i2, this.f21786m, str2, str3, c7342a);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: NativePreloadController.java */
    /* renamed from: com.mbridge.msdk.mbnative.controller.b$b */
    public class b implements Runnable {

        /* renamed from: b */
        private int f21818b;

        /* renamed from: c */
        private InterfaceC7628d f21819c;

        /* renamed from: d */
        private int f21820d;

        /* renamed from: e */
        private String f21821e;

        /* renamed from: f */
        private String f21822f;

        /* renamed from: g */
        private C7342a f21823g;

        /* renamed from: h */
        private boolean f21824h = false;

        /* renamed from: a */
        public final void m26972a(boolean z) {
            this.f21824h = z;
        }

        /* renamed from: a */
        public final void m26970a(C7342a c7342a) {
            this.f21823g = c7342a;
        }

        /* renamed from: a */
        public final void m26971a(String str) {
            this.f21821e = str;
        }

        public b(int i2, InterfaceC7628d interfaceC7628d, int i3, String str, String str2) {
            this.f21818b = i2;
            this.f21819c = interfaceC7628d;
            this.f21820d = i3;
            this.f21821e = str;
            this.f21822f = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f21819c.mo25750a(true);
            int i2 = this.f21818b;
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                C7847b.this.m26947a("REQUEST_TIMEOUT", this.f21820d, this.f21821e, this.f21822f, this.f21823g);
            } else {
                C7847b.this.f21794w = true;
                if (this.f21824h || this.f21820d == 1) {
                    C7847b.this.m26947a("REQUEST_TIMEOUT", this.f21820d, this.f21821e, this.f21822f, this.f21823g);
                }
            }
        }
    }

    /* renamed from: a */
    public static Map<String, Map<Long, Object>> m26932a() {
        return f21773e;
    }

    /* renamed from: b */
    public static Map<String, Boolean> m26939b() {
        return f21774f;
    }

    /* renamed from: c */
    public static Map<String, C7598k> m26942c() {
        return f21775g;
    }

    /* renamed from: d */
    public static Map<String, Integer> m26943d() {
        return f21776h;
    }

    /* renamed from: e */
    public static Map<String, Integer> m26944e() {
        return f21777i;
    }

    /* renamed from: a */
    public final void m26950a(boolean z, C7342a c7342a, String str) {
        if (z) {
            if (c7342a == null || c7342a.m24194a()) {
                return;
            }
            c7342a.m24193a(true);
            c7342a.onPreloadSucceed();
            return;
        }
        if (c7342a == null || c7342a.m24194a()) {
            return;
        }
        c7342a.m24193a(true);
        c7342a.onPreloadFaild(str);
    }

    /* renamed from: a */
    public final void m26951a(boolean z, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (z && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (z && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    /* renamed from: a */
    public final void m26948a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m26937a(C7847b c7847b, List list, String str) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        Class.forName("com.mbridge.msdk.nativex.view.MBMediaView");
                        Class.forName("com.mbridge.msdk.videocommon.download.c");
                        Class<?> cls = Class.forName("com.mbridge.msdk.videocommon.download.c");
                        Object invoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                        if (invoke != null) {
                            cls.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, Class.forName("com.mbridge.msdk.videocommon.listener.a")).invoke(invoke, C7535b.m25216d().m25238g(), str, new CopyOnWriteArrayList(list), 1, null);
                            cls.getMethod("load", String.class).invoke(invoke, str);
                        }
                    } catch (Exception unused) {
                        C7712aa.m26198d(f21772d, "please import the videocommon aar");
                    }
                }
            } catch (Exception e2) {
                C7712aa.m26198d(f21772d, C7825a.m26837a(e2));
            }
        }
    }
}
