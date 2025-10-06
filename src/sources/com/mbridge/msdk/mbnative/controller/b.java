package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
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
/* loaded from: classes3.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    private static final String f14793d = "b";

    /* renamed from: e, reason: collision with root package name */
    private static Map<String, Map<Long, Object>> f14794e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private static Map<String, Boolean> f14795f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private static Map<String, k> f14796g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    private static Map<String, Integer> f14797h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private static Map<String, Integer> f14798i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private static b f14799j = null;
    private static int u = -1;
    private static int v = -2;

    /* renamed from: c, reason: collision with root package name */
    protected List<Integer> f14802c;

    /* renamed from: k, reason: collision with root package name */
    private g f14803k;

    /* renamed from: l, reason: collision with root package name */
    private com.mbridge.msdk.click.a f14804l;

    /* renamed from: m, reason: collision with root package name */
    private h f14805m;

    /* renamed from: n, reason: collision with root package name */
    private String f14806n;

    /* renamed from: o, reason: collision with root package name */
    private Handler f14807o;

    /* renamed from: q, reason: collision with root package name */
    private Map<String, Object> f14809q;

    /* renamed from: r, reason: collision with root package name */
    private List<Integer> f14810r;

    /* renamed from: s, reason: collision with root package name */
    private List<Integer> f14811s;
    private boolean t;
    private boolean w;
    private int x;
    private int y;

    /* renamed from: a, reason: collision with root package name */
    Queue<Integer> f14800a = null;

    /* renamed from: b, reason: collision with root package name */
    Queue<Long> f14801b = null;

    /* renamed from: p, reason: collision with root package name */
    private int f14808p = 0;
    private com.mbridge.msdk.foundation.same.e.b z = new com.mbridge.msdk.foundation.same.e.b(com.mbridge.msdk.foundation.controller.b.d().g());

    public b() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.f14807o = new Handler() { // from class: com.mbridge.msdk.mbnative.controller.b.1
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.Map<java.lang.String, java.lang.Object> r24, int r25) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.b.a(java.util.Map, int):void");
    }

    private int a(String str) {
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
            aa.d(f14793d, com.mbridge.msdk.mbnative.b.a.a(e2));
        }
        return 0;
    }

    private void a(int i2, h hVar, String str, String str2, com.mbridge.msdk.b.a.a aVar) {
        Queue<Integer> queue = this.f14800a;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int intValue = this.f14800a.poll().intValue();
            long j2 = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.f14801b;
            if (queue2 != null && queue2.size() > 0) {
                j2 = this.f14801b.poll().longValue();
            }
            aa.b(f14793d, "preload start queue adsource = " + intValue);
            a(intValue, j2, str, str2, this.f14809q, i2, hVar, aVar);
        } catch (Throwable unused) {
            aa.d(f14793d, "queue poll exception");
        }
    }

    private void a(int i2, long j2, String str, String str2, Map<String, Object> map, int i3, h hVar, com.mbridge.msdk.b.a.a aVar) {
        com.mbridge.msdk.mbnative.a.b<String, List<Campaign>> a2;
        if (i2 != 1 && (a2 = com.mbridge.msdk.mbnative.a.c.a(i2)) != null) {
            List<Campaign> b2 = a2.b(str, this.y);
            if (b2 != null && b2.size() > 0) {
                a(true, aVar, (String) null);
                return;
            }
        }
        if (i2 == 1) {
            a(i2, j2, i3, hVar, str, str2, aVar, true);
        } else if (i2 == 2) {
            a(2, j2, i3, hVar, str, str2, aVar, false);
        } else {
            a(i2, j2, i3, hVar, str, str2, aVar, false);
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(int r25, long r26, int r28, com.mbridge.msdk.c.h r29, java.lang.String r30, java.lang.String r31, com.mbridge.msdk.b.a.a r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.b.a(int, long, int, com.mbridge.msdk.c.h, java.lang.String, java.lang.String, com.mbridge.msdk.b.a.a, boolean):void");
    }

    public static void a(int i2, String str) {
        k kVar;
        if (f14796g.containsKey(str)) {
            kVar = f14796g.get(str);
        } else {
            kVar = new k();
        }
        int intValue = f14797h.get(str).intValue();
        int intValue2 = f14798i.containsKey(str) ? f14798i.get(str).intValue() : 1;
        if (i2 == 1) {
            int b2 = intValue + kVar.b();
            kVar.b(b2 <= intValue2 ? b2 : 0);
        } else if (i2 == 2) {
            int a2 = intValue + kVar.a();
            kVar.a(a2 <= intValue2 ? a2 : 0);
        }
        f14796g.put(str, kVar);
    }

    public static void b(int i2, String str) {
        if (f14796g.containsKey(str)) {
            k kVar = f14796g.get(str);
            if (i2 == 1) {
                kVar.b(0);
            } else if (i2 == 2) {
                kVar.a(0);
            }
            f14796g.put(str, kVar);
        }
    }

    /* compiled from: NativePreloadController.java */
    public class a extends com.mbridge.msdk.mbnative.e.a.b implements com.mbridge.msdk.foundation.same.e.d {

        /* renamed from: b, reason: collision with root package name */
        private int f14814b;

        /* renamed from: c, reason: collision with root package name */
        private int f14815c;

        /* renamed from: d, reason: collision with root package name */
        private int f14816d;

        /* renamed from: e, reason: collision with root package name */
        private int f14817e;

        /* renamed from: f, reason: collision with root package name */
        private int f14818f;

        /* renamed from: i, reason: collision with root package name */
        private Runnable f14821i;

        /* renamed from: k, reason: collision with root package name */
        private com.mbridge.msdk.b.a.a f14823k;

        /* renamed from: g, reason: collision with root package name */
        private List<String> f14819g = null;

        /* renamed from: h, reason: collision with root package name */
        private boolean f14820h = false;

        /* renamed from: j, reason: collision with root package name */
        private boolean f14822j = true;

        public final void a(List<String> list) {
            this.f14819g = list;
        }

        public final void a(int i2) {
            this.f14818f = i2;
        }

        public final void b(int i2) {
            this.f14816d = i2;
        }

        public final void c(int i2) {
            this.f14817e = i2;
        }

        public final void d(int i2) {
            this.f14815c = i2;
        }

        public a(int i2) {
            this.f14814b = i2;
        }

        public final void a(com.mbridge.msdk.b.a.a aVar) {
            this.f14823k = aVar;
        }

        public final void b(boolean z) {
            this.f14822j = z;
        }

        @Override // com.mbridge.msdk.foundation.same.e.d
        public final void a(boolean z) {
            this.f14820h = z;
        }

        @Override // com.mbridge.msdk.mbnative.e.a.b
        public final void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, final CampaignUnit campaignUnit) {
            b.this.w = true;
            b.this.a(true, this.f14823k, (String) null);
            b.this.a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.b.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a.this.f14821i != null) {
                        b.this.f14807o.removeCallbacks(a.this.f14821i);
                    }
                    if (b.f14794e.containsKey("0_" + a.this.unitId)) {
                        b.f14794e.remove("0_" + a.this.unitId);
                    }
                    if (a.this.f14818f > 0) {
                        if (campaignUnit.ads.size() <= a.this.f14818f) {
                            a.this.f14815c = campaignUnit.ads.size();
                        } else {
                            a aVar = a.this;
                            aVar.f14815c = aVar.f14818f;
                        }
                    } else if (a.this.f14818f == -1) {
                        a.this.f14815c = 0;
                    } else if (a.this.f14818f == -3) {
                        a.this.f14815c = campaignUnit.ads.size();
                    } else if (a.this.f14818f == -2) {
                        if (campaignUnit.getTemplate() == 3) {
                            if (a.this.f14817e != 0) {
                                a aVar2 = a.this;
                                aVar2.f14815c = aVar2.f14817e;
                            }
                        } else if (a.this.f14816d != 0) {
                            a aVar3 = a.this;
                            aVar3.f14815c = aVar3.f14816d;
                        }
                        if (a.this.f14815c <= 0) {
                            a.this.f14815c = ((Integer) b.f14797h.get(a.this.unitId)).intValue();
                        }
                    }
                    if (campaignUnit.ads.size() < a.this.f14815c) {
                        a.this.f14815c = campaignUnit.ads.size();
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < campaignUnit.ads.size(); i2++) {
                        CampaignEx campaignEx = campaignUnit.ads.get(i2);
                        campaignEx.setCampaignUnitId(a.this.unitId);
                        if (arrayList.size() < a.this.f14815c && campaignEx.getOfferType() != 99) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        }
                        b.this.a(b.this.t, campaignEx);
                    }
                    b.a(b.this, arrayList2, a.this.unitId);
                    com.mbridge.msdk.mbnative.a.b<String, List<Campaign>> a2 = com.mbridge.msdk.mbnative.a.c.a(campaignUnit.getAds().get(0) != null ? campaignUnit.getAds().get(0).getType() : 1);
                    if (a2 != null) {
                        a2.a((com.mbridge.msdk.mbnative.a.b<String, List<Campaign>>) a.this.unitId, (String) arrayList);
                    }
                    b.a(a.this.f14814b, a.this.unitId);
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                    if (campaignUnit.getAds().get(0) != null) {
                        com.mbridge.msdk.click.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignUnit.getAds().get(0).getMaitve(), campaignUnit.getAds().get(0).getMaitve_src());
                    }
                }
            }));
        }

        @Override // com.mbridge.msdk.mbnative.e.a.b
        public final void a(final int i2, final String str) {
            b.this.a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.b.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a.this.f14820h) {
                        if (a.this.f14821i != null) {
                            b.this.f14807o.removeCallbacks(a.this.f14821i);
                        }
                        if (a.this.b() == 1 || a.this.f14822j) {
                            b.this.a(str, a.this.b(), a.this.unitId, a.this.placementId, a.this.f14823k);
                        }
                    } else if (a.this.f14822j) {
                        b.this.a(str, a.this.b(), a.this.unitId, a.this.placementId, a.this.f14823k);
                    }
                    if (i2 == -1) {
                        b.b(a.this.f14814b, a.this.unitId);
                    }
                    if (Looper.myLooper() == null || !z) {
                        return;
                    }
                    Looper.loop();
                }
            }));
        }

        public final void a(Runnable runnable) {
            this.f14821i = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.e.a.b
        public final void b(final List<Frame> list) {
            b.this.a(new Thread(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.b.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a.this.f14820h && a.this.f14821i != null) {
                        b.this.f14807o.removeCallbacks(a.this.f14821i);
                    }
                    List list2 = list;
                    if (list2 != null && list2.size() > 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Iterator<CampaignEx> it2 = ((Frame) it.next()).getCampaigns().iterator();
                            while (it2.hasNext()) {
                                b.this.a(b.this.t, it2.next());
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put(Long.valueOf(System.currentTimeMillis()), list);
                        if (b.f14794e.containsKey("1_" + a.this.unitId)) {
                            b.f14794e.remove("1_" + a.this.unitId);
                        }
                        b.f14794e.put("1_" + a.this.unitId, hashMap);
                    }
                    if (Looper.myLooper() == null || !z) {
                        return;
                    }
                    Looper.loop();
                }
            }));
        }
    }

    public final void a(String str, int i2, String str2, String str3, com.mbridge.msdk.b.a.a aVar) {
        Log.e(f14793d, str);
        try {
            Queue<Integer> queue = this.f14800a;
            if ((queue != null && queue.size() <= 0) || this.f14800a == null) {
                a(false, aVar, str);
            } else {
                a(i2, this.f14805m, str2, str3, aVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: NativePreloadController.java */
    /* renamed from: com.mbridge.msdk.mbnative.controller.b$b, reason: collision with other inner class name */
    public class RunnableC0275b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private int f14832b;

        /* renamed from: c, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.e.d f14833c;

        /* renamed from: d, reason: collision with root package name */
        private int f14834d;

        /* renamed from: e, reason: collision with root package name */
        private String f14835e;

        /* renamed from: f, reason: collision with root package name */
        private String f14836f;

        /* renamed from: g, reason: collision with root package name */
        private com.mbridge.msdk.b.a.a f14837g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f14838h = false;

        public final void a(boolean z) {
            this.f14838h = z;
        }

        public final void a(com.mbridge.msdk.b.a.a aVar) {
            this.f14837g = aVar;
        }

        public final void a(String str) {
            this.f14835e = str;
        }

        public RunnableC0275b(int i2, com.mbridge.msdk.foundation.same.e.d dVar, int i3, String str, String str2) {
            this.f14832b = i2;
            this.f14833c = dVar;
            this.f14834d = i3;
            this.f14835e = str;
            this.f14836f = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f14833c.a(true);
            int i2 = this.f14832b;
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                b.this.a("REQUEST_TIMEOUT", this.f14834d, this.f14835e, this.f14836f, this.f14837g);
            } else {
                b.this.w = true;
                if (this.f14838h || this.f14834d == 1) {
                    b.this.a("REQUEST_TIMEOUT", this.f14834d, this.f14835e, this.f14836f, this.f14837g);
                }
            }
        }
    }

    public static Map<String, Map<Long, Object>> a() {
        return f14794e;
    }

    public static Map<String, Boolean> b() {
        return f14795f;
    }

    public static Map<String, k> c() {
        return f14796g;
    }

    public static Map<String, Integer> d() {
        return f14797h;
    }

    public static Map<String, Integer> e() {
        return f14798i;
    }

    public final void a(boolean z, com.mbridge.msdk.b.a.a aVar, String str) {
        if (z) {
            if (aVar == null || aVar.a()) {
                return;
            }
            aVar.a(true);
            aVar.onPreloadSucceed();
            return;
        }
        if (aVar == null || aVar.a()) {
            return;
        }
        aVar.a(true);
        aVar.onPreloadFaild(str);
    }

    public final void a(boolean z, Campaign campaign) {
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

    public final void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    static /* synthetic */ void a(b bVar, List list, String str) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        Class.forName("com.mbridge.msdk.nativex.view.MBMediaView");
                        Class.forName("com.mbridge.msdk.videocommon.download.c");
                        Class<?> cls = Class.forName("com.mbridge.msdk.videocommon.download.c");
                        Object invoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                        if (invoke != null) {
                            cls.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, Class.forName("com.mbridge.msdk.videocommon.listener.a")).invoke(invoke, com.mbridge.msdk.foundation.controller.b.d().g(), str, new CopyOnWriteArrayList(list), 1, null);
                            cls.getMethod("load", String.class).invoke(invoke, str);
                        }
                    } catch (Exception unused) {
                        aa.d(f14793d, "please import the videocommon aar");
                    }
                }
            } catch (Exception e2) {
                aa.d(f14793d, com.mbridge.msdk.mbnative.b.a.a(e2));
            }
        }
    }
}
