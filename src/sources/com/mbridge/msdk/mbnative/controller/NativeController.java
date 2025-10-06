package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.room.RoomMasterTable;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.C7593f;
import com.mbridge.msdk.foundation.entity.C7594g;
import com.mbridge.msdk.foundation.entity.C7598k;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7548j;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.C7609b;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.same.p343e.C7626b;
import com.mbridge.msdk.foundation.same.p343e.InterfaceC7628d;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbnative.controller.C7846a;
import com.mbridge.msdk.mbnative.p372a.AbstractC7823b;
import com.mbridge.msdk.mbnative.p372a.C7824c;
import com.mbridge.msdk.mbnative.p373b.C7825a;
import com.mbridge.msdk.mbnative.p374c.C7826a;
import com.mbridge.msdk.mbnative.p375d.C7850a;
import com.mbridge.msdk.mbnative.p375d.C7851b;
import com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b;
import com.mbridge.msdk.mbnative.p376e.p377a.C7853a;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C7874a;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7355g;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.download.C8529h;
import com.mbridge.msdk.videocommon.download.C8535n;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes3.dex */
public class NativeController {

    /* renamed from: A */
    private static boolean f21648A = false;

    /* renamed from: c */
    public static Map<String, Long> f21649c = new HashMap();

    /* renamed from: e */
    private static final String f21650e = "NativeController";

    /* renamed from: B */
    private int f21651B;

    /* renamed from: C */
    private int f21652C;

    /* renamed from: D */
    private int f21653D;

    /* renamed from: E */
    private int f21654E;

    /* renamed from: F */
    private C7626b f21655F;

    /* renamed from: G */
    private List<C7846a> f21656G;

    /* renamed from: H */
    private List<C7846a.a> f21657H;

    /* renamed from: I */
    private CopyOnWriteArrayList<AbstractRunnableC7625a> f21658I;

    /* renamed from: J */
    private Hashtable<String, AdSession> f21659J;

    /* renamed from: K */
    private int f21660K;

    /* renamed from: L */
    private int f21661L;

    /* renamed from: M */
    private C7839a f21662M;

    /* renamed from: N */
    private boolean f21663N;

    /* renamed from: O */
    private boolean f21664O;

    /* renamed from: P */
    private Timer f21665P;

    /* renamed from: Q */
    private String f21666Q;

    /* renamed from: R */
    private String f21667R;

    /* renamed from: S */
    private List<Campaign> f21668S;

    /* renamed from: T */
    private ViewTreeObserver.OnGlobalLayoutListener f21669T;

    /* renamed from: U */
    private C7356h f21670U;

    /* renamed from: V */
    private long f21671V;

    /* renamed from: W */
    private int f21672W;

    /* renamed from: X */
    private int f21673X;

    /* renamed from: Y */
    private boolean f21674Y;

    /* renamed from: Z */
    private int f21675Z;

    /* renamed from: a */
    protected List<Integer> f21676a;

    /* renamed from: aa */
    private int f21677aa;

    /* renamed from: ab */
    private boolean f21678ab;

    /* renamed from: b */
    protected List<Integer> f21679b;

    /* renamed from: d */
    Map<String, Object> f21680d;

    /* renamed from: f */
    private C7355g f21681f;

    /* renamed from: g */
    private C7826a f21682g;

    /* renamed from: h */
    private NativeListener.NativeTrackingListener f21683h;

    /* renamed from: i */
    private Context f21684i;

    /* renamed from: j */
    private String f21685j;

    /* renamed from: k */
    private String f21686k;

    /* renamed from: l */
    private Queue<Integer> f21687l;

    /* renamed from: m */
    private Queue<Long> f21688m;

    /* renamed from: n */
    private String f21689n;

    /* renamed from: o */
    private HandlerC7843e f21690o;

    /* renamed from: p */
    private C7700p f21691p;

    /* renamed from: q */
    private String f21692q;

    /* renamed from: r */
    private C7357a f21693r;

    /* renamed from: s */
    private int f21694s;

    /* renamed from: t */
    private int f21695t;

    /* renamed from: u */
    private int f21696u;

    /* renamed from: v */
    private int f21697v;

    /* renamed from: w */
    private String f21698w;

    /* renamed from: x */
    private boolean f21699x;

    /* renamed from: y */
    private boolean f21700y;

    /* renamed from: z */
    private boolean f21701z;

    /* renamed from: com.mbridge.msdk.mbnative.controller.NativeController$b */
    public interface InterfaceC7840b {
        /* renamed from: a */
        void mo26912a();
    }

    /* renamed from: com.mbridge.msdk.mbnative.controller.NativeController$e */
    private static class HandlerC7843e extends Handler {

        /* renamed from: a */
        private WeakReference<NativeController> f21751a;

        public HandlerC7843e(NativeController nativeController) {
            this.f21751a = new WeakReference<>(nativeController);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            WeakReference<NativeController> weakReference;
            NativeController nativeController;
            super.handleMessage(message);
            try {
                if (message.what == 0 && (weakReference = this.f21751a) != null && (nativeController = weakReference.get()) != null) {
                    nativeController.f21691p.m26114a(message.arg1, (String) message.obj);
                }
                if (message.what == 1) {
                    WeakReference<NativeController> weakReference2 = this.f21751a;
                    NativeController nativeController2 = (weakReference2 == null || weakReference2.get() == null) ? null : this.f21751a.get();
                    if (nativeController2 != null) {
                        nativeController2.f21700y = true;
                        List<Campaign> m26902a = nativeController2.m26902a(nativeController2.f21685j, nativeController2.f21695t, nativeController2.f21666Q);
                        if (nativeController2.f21699x) {
                            return;
                        }
                        nativeController2.m26867a(m26902a);
                    }
                }
            } catch (Exception e2) {
                C7712aa.m26198d(NativeController.f21650e, C7825a.m26837a(e2));
            }
        }
    }

    public NativeController(C7826a c7826a, NativeListener.NativeTrackingListener nativeTrackingListener, Map<String, Object> map, Context context) {
        AbstractC7823b<String, List<Campaign>> m26836a;
        this.f21694s = 1;
        this.f21695t = 1;
        this.f21696u = -1;
        this.f21697v = 0;
        this.f21699x = false;
        this.f21700y = false;
        this.f21701z = false;
        this.f21651B = 0;
        this.f21652C = 0;
        this.f21653D = 0;
        this.f21654E = 0;
        this.f21658I = new CopyOnWriteArrayList<>();
        this.f21659J = new Hashtable<>();
        this.f21660K = 1;
        this.f21661L = 2;
        this.f21666Q = "";
        this.f21667R = "";
        this.f21684i = context;
        this.f21680d = map;
        this.f21681f = new C7355g();
        this.f21682g = c7826a;
        this.f21683h = nativeTrackingListener;
        this.f21656G = new ArrayList();
        this.f21657H = new ArrayList();
        String str = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
        this.f21685j = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (map.containsKey(MBridgeConstans.PLACEMENT_ID) && map.get(MBridgeConstans.PLACEMENT_ID) != null) {
            this.f21686k = (String) map.get(MBridgeConstans.PLACEMENT_ID);
        } else {
            this.f21686k = "";
        }
        if (map.containsKey(MBridgeConstans.PREIMAGE)) {
            f21648A = ((Boolean) map.get(MBridgeConstans.PREIMAGE)).booleanValue();
        }
        this.f21687l = new LinkedList();
        this.f21688m = new LinkedList();
        this.f21655F = new C7626b(this.f21684i);
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.f21690o = new HandlerC7843e(this);
        if (map.containsKey(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY)) {
            this.f21698w = (String) map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY);
        }
        try {
            if (!(C7847b.m26939b().containsKey(this.f21685j) ? C7847b.m26939b().get(this.f21685j).booleanValue() : false)) {
                if (map.containsKey("ad_num")) {
                    int intValue = ((Integer) map.get("ad_num")).intValue();
                    intValue = intValue < 1 ? 1 : intValue;
                    intValue = intValue > 10 ? 10 : intValue;
                    this.f21695t = intValue;
                    this.f21694s = intValue;
                }
                if (map.containsKey(MBridgeConstans.PROPERTIES_AD_FRAME_NUM)) {
                    this.f21653D = ((Integer) map.get(MBridgeConstans.PROPERTIES_AD_FRAME_NUM)).intValue();
                }
            } else if (C7847b.m26943d().containsKey(this.f21685j)) {
                this.f21695t = C7847b.m26943d().get(this.f21685j).intValue();
                if (map.containsKey("ad_num")) {
                    int intValue2 = ((Integer) map.get("ad_num")).intValue();
                    this.f21651B = intValue2;
                    this.f21694s = intValue2;
                }
                if (map.containsKey(MBridgeConstans.PROPERTIES_AD_FRAME_NUM)) {
                    int intValue3 = ((Integer) map.get(MBridgeConstans.PROPERTIES_AD_FRAME_NUM)).intValue();
                    this.f21652C = intValue3;
                    this.f21653D = intValue3;
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d(f21650e, C7825a.m26837a(e2));
        }
        this.f21691p = new C7700p(this.f21684i);
        this.f21693r = new C7357a(this.f21684i, this.f21685j);
        try {
            Class.forName("com.mbridge.msdk.nativex.view.MBMediaView");
            Class.forName("com.mbridge.msdk.videocommon.download.c");
            this.f21664O = true;
            Map<String, Object> map2 = this.f21680d;
            if (map2 != null && (map2.containsKey(MBridgeConstans.NATIVE_VIDEO_WIDTH) || this.f21680d.containsKey(MBridgeConstans.NATIVE_VIDEO_HEIGHT) || map.containsKey(MBridgeConstans.NATIVE_VIDEO_SUPPORT))) {
                this.f21663N = true;
            }
            C7848c.m26974a(this.f21684i, this.f21685j);
            C7750y.m26484b();
            if (TextUtils.isEmpty(this.f21685j)) {
                return;
            }
            C7544f.m25294a(C7546h.m25341a(this.f21684i)).m25302a();
            int m26845a = m26845a(map.containsKey(MBridgeConstans.NATIVE_INFO) ? (String) map.get(MBridgeConstans.NATIVE_INFO) : null);
            String str2 = this.f21685j;
            m26845a = m26845a <= 0 ? this.f21694s : m26845a;
            C7356h m24399e = C7354f.m24384a().m24399e("", str2);
            this.f21670U = m24399e;
            if (m24399e == null) {
                this.f21670U = C7356h.m24420d(str2);
            }
            List<Integer> m24445r = this.f21670U.m24445r();
            this.f21676a = m24445r;
            List<Campaign> mo26835b = (m24445r == null || m24445r.size() <= 0 || !this.f21676a.contains(1) || (m26836a = C7824c.m26836a(1)) == null) ? null : m26836a.mo26835b(str2, m26845a);
            if (mo26835b != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < mo26835b.size(); i2++) {
                    CampaignEx campaignEx = (CampaignEx) mo26835b.get(i2);
                    if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                        arrayList.add(campaignEx);
                    }
                }
                if (arrayList.size() > 0) {
                    Class<?> cls = Class.forName("com.mbridge.msdk.videocommon.download.c");
                    Class<?> cls2 = Class.forName("com.mbridge.msdk.videocommon.listener.a");
                    Object invoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                    cls.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, cls2).invoke(invoke, context, this.f21685j, new CopyOnWriteArrayList(arrayList), 1, null);
                    cls.getMethod("load", String.class).invoke(invoke, this.f21685j);
                }
            }
        } catch (Throwable unused) {
            C7712aa.m26198d(f21650e, "please import the nativex aar");
        }
    }

    public NativeController() {
        this.f21694s = 1;
        this.f21695t = 1;
        this.f21696u = -1;
        this.f21697v = 0;
        this.f21699x = false;
        this.f21700y = false;
        this.f21701z = false;
        this.f21651B = 0;
        this.f21652C = 0;
        this.f21653D = 0;
        this.f21654E = 0;
        this.f21658I = new CopyOnWriteArrayList<>();
        this.f21659J = new Hashtable<>();
        this.f21660K = 1;
        this.f21661L = 2;
        this.f21666Q = "";
        this.f21667R = "";
    }

    /* renamed from: a */
    private int m26845a(String str) {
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
            C7712aa.m26198d(f21650e, C7825a.m26837a(e2));
        }
        return 0;
    }

    /* renamed from: a */
    public final void m26904a(int i2, String str) {
        String str2;
        boolean z;
        this.f21699x = false;
        this.f21700y = false;
        this.f21701z = false;
        this.f21674Y = false;
        this.f21666Q = str;
        this.f21682g.m26840a(!TextUtils.isEmpty(str));
        String str3 = null;
        this.f21662M = null;
        Map<String, Long> map = f21649c;
        if (map != null && map.size() > 0) {
            f21649c.clear();
        }
        if (((C7847b.m26939b() == null || !C7847b.m26939b().containsKey(this.f21685j)) ? false : C7847b.m26939b().get(this.f21685j).booleanValue()) && i2 == 1 && m26864a(i2)) {
            return;
        }
        if (this.f21680d.containsKey("app_id") && this.f21680d.containsKey(MBridgeConstans.APP_KEY) && this.f21680d.containsKey(MBridgeConstans.KEY_WORD)) {
            str3 = (String) this.f21680d.get("app_id");
            str2 = (String) this.f21680d.get(MBridgeConstans.APP_KEY);
        } else {
            str2 = null;
        }
        this.f21681f.m24415a(this.f21684i, str3, str2, this.f21685j);
        C7356h m24399e = C7354f.m24384a().m24399e(str3, this.f21685j);
        this.f21670U = m24399e;
        if (m24399e == null) {
            this.f21670U = C7356h.m24420d(this.f21685j);
        }
        C7847b.m26944e().put(this.f21685j, Integer.valueOf(this.f21670U.m24449v() * this.f21695t));
        this.f21676a = this.f21670U.m24445r();
        this.f21679b = this.f21670U.m24446s();
        this.f21673X = this.f21670U.m24443p();
        this.f21672W = this.f21670U.m24444q();
        this.f21695t = this.f21694s;
        List<Integer> list = this.f21676a;
        if (list == null || list.size() == 0) {
            C7826a c7826a = this.f21682g;
            if (c7826a != null) {
                this.f21699x = true;
                c7826a.onAdLoadError("do not have sorceList");
                return;
            }
            return;
        }
        try {
            z = C7874a.m27063a(C7535b.m25216d().m25238g());
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            C7826a c7826a2 = this.f21682g;
            if (c7826a2 != null) {
                c7826a2.onAdLoadError("webview is not available");
                return;
            }
            return;
        }
        if (this.f21680d.containsKey(MBridgeConstans.NATIVE_INFO) && this.f21689n == null) {
            String str4 = (String) this.f21680d.get(MBridgeConstans.NATIVE_INFO);
            this.f21689n = str4;
            if (str4 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(this.f21689n);
                    if (jSONArray.length() > 0) {
                        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                            JSONObject jSONObject = (JSONObject) jSONArray.opt(i3);
                            int optInt = jSONObject.optInt("id", 0);
                            if (2 == optInt) {
                                this.f21675Z = jSONObject.optInt("ad_num");
                                if (this.f21673X > 0) {
                                    jSONObject.remove("ad_num");
                                    jSONObject.put("ad_num", this.f21673X);
                                }
                            } else if (3 == optInt) {
                                this.f21677aa = jSONObject.optInt("ad_num");
                                if (this.f21673X > 0) {
                                    jSONObject.remove("ad_num");
                                    jSONObject.put("ad_num", this.f21673X);
                                }
                            }
                        }
                    }
                    this.f21660K = Math.max(this.f21675Z, this.f21677aa);
                    this.f21689n = jSONArray.toString();
                } catch (JSONException e2) {
                    C7712aa.m26198d(f21650e, C7825a.m26837a(e2));
                }
            }
        }
        if ((!this.f21676a.contains(1) || this.f21676a.get(0).intValue() == 1) && i2 == 0 && m26867a(m26902a(this.f21685j, this.f21695t, this.f21666Q))) {
            return;
        }
        this.f21678ab = true;
        if (this.f21676a.contains(1) && i2 == 0 && this.f21676a.get(0).intValue() != 1) {
            int intValue = this.f21676a.get(0).intValue();
            AbstractC7823b<String, List<Campaign>> m26836a = C7824c.m26836a(intValue);
            if (intValue == 2 && this.f21680d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                this.f21695t = this.f21660K;
            } else {
                this.f21695t = this.f21694s;
            }
            if (m26836a != null && m26867a(m26849a(intValue, m26885d(m26836a.mo26835b(this.f21685j, this.f21695t))))) {
                return;
            }
            this.f21678ab = false;
            try {
                m26874b(1, this.f21679b.get(this.f21676a.indexOf(1)).intValue() * 1000, i2, this.f21666Q);
            } catch (Exception unused2) {
            }
        }
        this.f21690o.sendEmptyMessageDelayed(1, this.f21670U.m24440m() * 1000);
        List<Integer> list2 = this.f21676a;
        if (list2 != null && list2.size() > 0) {
            Queue<Integer> queue = this.f21687l;
            if (queue != null && queue.size() > 0) {
                this.f21687l.clear();
            }
            for (Integer num : this.f21676a) {
                Queue<Integer> queue2 = this.f21687l;
                if (queue2 != null) {
                    queue2.add(num);
                }
            }
        }
        List<Integer> list3 = this.f21679b;
        if (list3 != null && list3.size() > 0) {
            Queue<Long> queue3 = this.f21688m;
            if (queue3 != null && queue3.size() > 0) {
                this.f21688m.clear();
            }
            for (Integer num2 : this.f21679b) {
                Queue<Long> queue4 = this.f21688m;
                if (queue4 != null) {
                    queue4.add(Long.valueOf(num2.intValue() * 1000));
                }
            }
        }
        m26875b(i2, this.f21666Q);
    }

    /* renamed from: a */
    private boolean m26864a(int i2) {
        int i3;
        int i4;
        int i5;
        C7826a c7826a;
        int i6 = 0;
        if (C7847b.m26939b().containsKey(this.f21685j) && C7847b.m26939b().get(this.f21685j).booleanValue()) {
            Map<String, Map<Long, Object>> m26932a = C7847b.m26932a();
            Map<Long, Object> map = m26932a.get(i2 + "_" + this.f21685j);
            Integer num = C7847b.m26943d().get(this.f21685j);
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (num != null) {
                this.f21695t = num.intValue();
            }
            if (map != null && map.size() > 0) {
                Long next = map.keySet().iterator().next();
                long currentTimeMillis = System.currentTimeMillis();
                if (m24393b == null) {
                    m24393b = C7354f.m24384a().m24392b();
                }
                if (currentTimeMillis - next.longValue() >= m24393b.m24263W() * 1000) {
                    m26932a.remove(i2 + "_" + this.f21685j);
                } else {
                    if (i2 == 1) {
                        List<Frame> list = (List) map.get(next);
                        if (list == null || list.size() <= 0 || (c7826a = this.f21682g) == null) {
                            return false;
                        }
                        if (this.f21653D >= list.size()) {
                            m26932a.remove(i2 + "_" + this.f21685j);
                            c7826a.onAdFramesLoaded(list);
                            return true;
                        }
                        if (this.f21653D == 0) {
                            return false;
                        }
                        List<Frame> subList = list.subList(0, this.f21652C);
                        c7826a.onAdFramesLoaded(list);
                        list.removeAll(subList);
                        map.put(next, subList);
                        ArrayList arrayList = new ArrayList();
                        for (Frame frame : list) {
                            if (i6 >= this.f21653D) {
                                arrayList.add(frame);
                            }
                            i6++;
                        }
                        map.put(next, arrayList);
                        m26932a.put(i2 + "_" + this.f21685j, map);
                        c7826a.onAdFramesLoaded(subList);
                        return true;
                    }
                    List list2 = (List) map.get(next);
                    if (list2 != null && list2.size() > 0) {
                        List<Campaign> arrayList2 = new ArrayList<>();
                        if (((CampaignEx) list2.get(0)).getType() == 1) {
                            if (TextUtils.isEmpty(this.f21689n)) {
                                i3 = Math.min(this.f21651B, list2.size());
                            } else {
                                try {
                                    JSONArray jSONArray = new JSONArray(this.f21689n);
                                    if (jSONArray.length() > 0) {
                                        i4 = 0;
                                        i5 = 0;
                                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                                            JSONObject jSONObject = (JSONObject) jSONArray.opt(i7);
                                            int optInt = jSONObject.optInt("id", 0);
                                            if (2 == optInt) {
                                                i4 = jSONObject.optInt("ad_num");
                                            } else if (3 == optInt) {
                                                i5 = jSONObject.optInt("ad_num");
                                            }
                                        }
                                    } else {
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    if (3 == ((CampaignEx) list2.get(0)).getTemplate()) {
                                        i3 = Math.min(i5, list2.size());
                                    } else {
                                        i3 = Math.min(i4, list2.size());
                                    }
                                } catch (Exception unused) {
                                    C7712aa.m26198d(f21650e, "load from catch error in get nativeinfo adnum");
                                    i3 = 0;
                                }
                            }
                            if (i3 <= 0) {
                                return false;
                            }
                            Iterator it = list2.iterator();
                            while (it.hasNext() && i6 != i3) {
                                CampaignEx campaignEx = (CampaignEx) it.next();
                                campaignEx.getTemplate();
                                arrayList2.add(campaignEx);
                                it.remove();
                                i6++;
                            }
                        } else {
                            int min = Math.min(this.f21651B, list2.size());
                            if (min > 0) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext() && i6 != min) {
                                    CampaignEx campaignEx2 = (CampaignEx) it2.next();
                                    campaignEx2.getTemplate();
                                    arrayList2.add(campaignEx2);
                                    it2.remove();
                                    i6++;
                                }
                            }
                        }
                        m26867a(arrayList2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m26875b(int i2, String str) {
        C7826a c7826a;
        Queue<Integer> queue = this.f21687l;
        if (queue != null && queue.size() > 0) {
            int intValue = this.f21687l.poll().intValue();
            this.f21671V = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.f21688m;
            if (queue2 != null && queue2.size() > 0) {
                this.f21671V = this.f21688m.poll().longValue();
            }
            m26852a(intValue, this.f21671V, i2, str);
            return;
        }
        if (this.f21699x || (c7826a = this.f21682g) == null) {
            return;
        }
        this.f21699x = true;
        c7826a.onAdLoadError("no ad source");
    }

    /* renamed from: a */
    private void m26852a(int i2, long j2, int i3, String str) {
        AbstractC7823b<String, List<Campaign>> m26836a;
        if (i3 == 0 && (m26836a = C7824c.m26836a(i2)) != null) {
            if ((i2 == 1 || i2 == 2) && this.f21680d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                this.f21695t = this.f21660K;
            } else {
                this.f21695t = this.f21694s;
            }
            if (m26867a(m26849a(i2, m26885d(m26836a.mo26835b(this.f21685j, this.f21695t))))) {
                return;
            }
        }
        if (i2 == 1) {
            m26874b(1, j2, i3, this.f21666Q);
        } else if (i2 == 2) {
            m26874b(2, j2, i3, str);
        } else {
            m26874b(i2, j2, i3, str);
        }
    }

    /* renamed from: a */
    public final void m26907a(String str, int i2, String str2, CampaignEx campaignEx) {
        Queue<Integer> queue = this.f21687l;
        if ((queue != null && queue.size() <= 0) || this.f21687l == null) {
            C7826a c7826a = this.f21682g;
            if (c7826a == null || this.f21699x) {
                return;
            }
            this.f21699x = true;
            c7826a.m26838a(campaignEx, str);
            return;
        }
        m26875b(i2, str2);
    }

    /* renamed from: b */
    private synchronized void m26874b(int i2, long j2, int i3, String str) {
        C7598k c7598k;
        try {
            if (this.f21680d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                this.f21695t = Math.max(this.f21675Z, this.f21677aa);
            }
            if (i3 == 0) {
                AbstractC7823b<String, List<Campaign>> m26836a = C7824c.m26836a(i2);
                if (m26836a != null && m26867a(m26849a(1, m26885d(m26836a.mo26835b(this.f21685j, this.f21695t))))) {
                    return;
                }
                C7839a c7839a = this.f21662M;
                if (c7839a != null && !this.f21674Y) {
                    c7839a.m26920b(true);
                }
                if (this.f21674Y && !this.f21699x) {
                    m26907a("mb load failed", i3, str, (CampaignEx) null);
                }
                if (!this.f21678ab) {
                    return;
                }
            }
            int i4 = this.f21696u;
            if (i4 == -1) {
                this.f21696u = i2;
            } else if (i4 != i2) {
                this.f21697v = 0;
            }
            C7544f.m25294a(C7546h.m25341a(this.f21684i)).m25302a();
            C7853a c7853a = new C7853a(this.f21684i);
            C7663d c7663d = new C7663d();
            String m25239h = C7535b.m25216d().m25239h();
            String m25241j = C7535b.m25216d().m25241j();
            Map<String, Object> map = this.f21680d;
            if (map != null && map.containsKey("app_id") && this.f21680d.containsKey(MBridgeConstans.APP_KEY) && this.f21680d.containsKey(MBridgeConstans.KEY_WORD) && this.f21680d.get(MBridgeConstans.KEY_WORD) != null) {
                if (this.f21680d.get("app_id") instanceof String) {
                    m25239h = (String) this.f21680d.get("app_id");
                }
                if (this.f21680d.get(MBridgeConstans.APP_KEY) instanceof String) {
                    m25241j = (String) this.f21680d.get(MBridgeConstans.APP_KEY);
                }
                String str2 = this.f21680d.get(MBridgeConstans.KEY_WORD) instanceof String ? (String) this.f21680d.get(MBridgeConstans.KEY_WORD) : null;
                if (!TextUtils.isEmpty(str2)) {
                    c7663d.m25843a("smart", C7746u.m26414a(str2));
                }
            }
            c7663d.m25843a("app_id", m25239h);
            c7663d.m25843a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f21685j);
            if (!TextUtils.isEmpty(this.f21686k)) {
                c7663d.m25843a(MBridgeConstans.PLACEMENT_ID, this.f21686k);
            }
            c7663d.m25843a("req_type", "2");
            if (!TextUtils.isEmpty(this.f21698w)) {
                c7663d.m25843a("category", this.f21698w);
            }
            c7663d.m25843a("sign", SameMD5.getMD5(m25239h + m25241j));
            if (this.f21673X > 0 && i3 == 0) {
                c7663d.m25843a("ad_num", this.f21673X + "");
            } else {
                c7663d.m25843a("ad_num", this.f21694s + "");
            }
            String m26297h = C7717af.m26297h(this.f21685j);
            if (!TextUtils.isEmpty(m26297h)) {
                c7663d.m25843a("j", m26297h);
            }
            c7663d.m25843a("only_impression", "1");
            c7663d.m25843a("ping_mode", "1");
            if (this.f21653D != 0) {
                c7663d.m25843a("frame_num", this.f21653D + "");
            }
            if (!TextUtils.isEmpty(this.f21689n)) {
                c7663d.m25843a(MBridgeConstans.NATIVE_INFO, this.f21689n);
                if (i2 == 1 && !C7357a.f19116a) {
                    c7663d.m25843a("tnum", this.f21660K + "");
                }
            } else if (i2 == 1 && !C7357a.f19116a) {
                c7663d.m25843a("tnum", this.f21694s + "");
            }
            String m25658a = C7608d.m25658a(this.f21685j, "native");
            if (!TextUtils.isEmpty(m25658a)) {
                c7663d.m25843a(C7663d.f20789b, m25658a);
            }
            if (this.f21680d.containsKey(MBridgeConstans.NATIVE_VIDEO_WIDTH) && (this.f21680d.get(MBridgeConstans.NATIVE_VIDEO_WIDTH) instanceof Integer)) {
                c7663d.m25843a("video_width", ((Integer) this.f21680d.get(MBridgeConstans.NATIVE_VIDEO_WIDTH)).intValue() + "");
            }
            if (this.f21680d.containsKey(MBridgeConstans.NATIVE_VIDEO_HEIGHT) && (this.f21680d.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT) instanceof Integer)) {
                c7663d.m25843a("video_height", ((Integer) this.f21680d.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT)).intValue() + "");
            }
            if (this.f21680d.containsKey(MBridgeConstans.NATIVE_VIDEO_SUPPORT) && (this.f21680d.get(MBridgeConstans.NATIVE_VIDEO_SUPPORT) instanceof Boolean)) {
                ((Boolean) this.f21680d.get(MBridgeConstans.NATIVE_VIDEO_SUPPORT)).booleanValue();
            }
            c7663d.m25843a("video_version", "2.0");
            if (C7354f.m24384a().m24393b(C7535b.m25216d().m25239h()) == null) {
                C7354f.m24384a().m24392b();
            }
            if (!m26868a(this.f21680d)) {
                JSONArray m26255a = C7717af.m26255a(this.f21684i, this.f21685j);
                if (m26255a.length() > 0) {
                    c7663d.m25843a(C7663d.f20790c, C7717af.m26253a(m26255a));
                }
            }
            if (C7847b.m26939b().containsKey(this.f21685j) && C7847b.m26939b().get(this.f21685j).booleanValue() && C7847b.m26942c().get(this.f21685j) != null && (c7598k = C7847b.m26942c().get(this.f21685j)) != null) {
                if (i2 == 1) {
                    this.f21697v = c7598k.m25560b();
                } else if (i2 == 2) {
                    this.f21697v = c7598k.m25558a();
                }
            }
            c7663d.m25843a(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f21697v + "");
            c7663d.m25843a("ad_type", RoomMasterTable.DEFAULT_ID);
            c7663d.m25843a(CampaignEx.JSON_KEY_AD_SOURCE_ID, i2 + "");
            if (!TextUtils.isEmpty(this.f21692q)) {
                c7663d.m25843a(C7663d.f20788a, this.f21692q);
            }
            C7839a c7839a2 = new C7839a();
            c7839a2.m26917a(m26873b(this.f21680d));
            c7839a2.setUnitId(this.f21685j);
            c7839a2.setPlacementId(this.f21686k);
            c7839a2.setAdType(42);
            c7839a2.m26920b(true);
            RunnableC7841c runnableC7841c = new RunnableC7841c(1, c7839a2, i3, str);
            c7839a2.m26916a(runnableC7841c);
            c7839a2.m27004e(i3);
            c7839a2.m27002a(str);
            if (i3 == 0) {
                if (!TextUtils.isEmpty(str)) {
                    c7663d.m25843a("token", str);
                }
                c7853a.choiceV3OrV5BySetting(1, c7663d, c7839a2, str);
            }
            if (i3 == 1) {
                c7853a.getLoadOrSetting(1, C7658d.m25828a().f20780u, c7663d, c7839a2);
            }
            this.f21690o.postDelayed(runnableC7841c, j2);
        } catch (Exception e2) {
            String str3 = f21650e;
            C7712aa.m26198d(str3, C7825a.m26837a(e2));
            C7712aa.m26198d(str3, e2.getMessage());
        }
    }

    /* renamed from: a */
    private void m26854a(final View view, CampaignEx campaignEx) {
        BitmapDrawable m25217a;
        final ImageView imageView;
        if (!(view instanceof FrameLayout) || (m25217a = C7535b.m25216d().m25217a(this.f21685j, campaignEx.getAdType())) == null) {
            return;
        }
        try {
            int childCount = ((ViewGroup) view).getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    imageView = null;
                    break;
                }
                View childAt = ((ViewGroup) view).getChildAt(i2);
                if ((childAt instanceof ImageView) && childAt.getTag() != null && "mb_wm".equals((String) childAt.getTag())) {
                    ((ImageView) childAt).setLayoutParams(new FrameLayout.LayoutParams(view.getWidth(), view.getHeight()));
                    imageView = (ImageView) childAt;
                    break;
                }
                i2++;
            }
            if (imageView == null) {
                imageView = new ImageView(C7535b.m25216d().m25238g());
                imageView.setTag("mb_wm");
                C7717af.m26247a(imageView, m25217a, view.getResources().getDisplayMetrics());
                if (imageView.getParent() == null) {
                    ((FrameLayout) view).addView(imageView, new FrameLayout.LayoutParams(view.getWidth(), view.getHeight()));
                }
            }
            this.f21669T = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (imageView != null) {
                        imageView.setLayoutParams(new FrameLayout.LayoutParams(view.getWidth(), view.getHeight()));
                    }
                }
            };
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f21669T);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m26906a(Campaign campaign, View view, List<View> list) {
        Class<?> cls;
        try {
            m26854a(view, (CampaignEx) campaign);
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f21683h;
            if (nativeTrackingListener != null) {
                this.f21693r.m24486a(nativeTrackingListener);
            }
            C7824c.m26836a(campaign.getType()).mo26834a(this.f21685j, campaign, this.f21666Q);
            final CampaignEx campaignEx = (CampaignEx) campaign;
            try {
                cls = Class.forName("com.mbridge.msdk.nativex.view.MBMediaView");
            } catch (Throwable unused) {
                cls = null;
            }
            C7608d.m25660a(this.f21685j, campaignEx, "native");
            if (campaignEx != null) {
                if (view != null) {
                    if (cls != null && cls.isInstance(view)) {
                        return;
                    } else {
                        view.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.5
                            @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                            /* renamed from: a */
                            protected final void mo26913a(View view2) {
                                C7357a unused2 = NativeController.this.f21693r;
                                C7357a.f19116a = false;
                                NativeController.this.f21693r.m24484a(campaignEx, NativeController.this.f21682g);
                                NativeController.m26858a(NativeController.this, campaignEx);
                            }
                        });
                    }
                }
                if (list != null && list.size() > 0) {
                    for (View view2 : list) {
                        if (cls != null && cls.isInstance(view2)) {
                            break;
                        } else {
                            view2.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.6
                                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                                /* renamed from: a */
                                protected final void mo26913a(View view3) {
                                    C7357a unused2 = NativeController.this.f21693r;
                                    C7357a.f19116a = false;
                                    NativeController.this.f21693r.m24484a(campaignEx, NativeController.this.f21682g);
                                    NativeController.m26858a(NativeController.this, campaignEx);
                                }
                            });
                        }
                    }
                }
                if (campaignEx.isReport()) {
                    return;
                }
                m26856a(campaignEx, view, list);
                Log.e(f21650e, "sendImpression" + campaignEx);
            }
        } catch (Exception unused2) {
            C7712aa.m26198d(f21650e, "registerview exception!");
        }
    }

    /* renamed from: a */
    public final void m26905a(Campaign campaign, View view) {
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f21683h;
            if (nativeTrackingListener != null) {
                this.f21693r.m24486a(nativeTrackingListener);
            }
            C7824c.m26836a(campaign.getType()).mo26834a(this.f21685j, campaign, this.f21666Q);
            final CampaignEx campaignEx = (CampaignEx) campaign;
            C7608d.m25660a(this.f21685j, campaignEx, "native");
            if (campaignEx != null) {
                AbstractViewOnClickListenerC8540a abstractViewOnClickListenerC8540a = new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.7
                    @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                    /* renamed from: a */
                    protected final void mo26913a(View view2) {
                        C7357a unused = NativeController.this.f21693r;
                        C7357a.f19116a = false;
                        NativeController.this.f21693r.m24484a(campaignEx, NativeController.this.f21682g);
                        NativeController.m26858a(NativeController.this, campaignEx);
                    }
                };
                try {
                    m26853a(view, abstractViewOnClickListenerC8540a, Class.forName("com.mbridge.msdk.nativex.view.MBMediaView"));
                } catch (Throwable unused) {
                    m26853a(view, abstractViewOnClickListenerC8540a, (Class) null);
                }
                m26854a(view, (CampaignEx) campaign);
                if (campaignEx.isReport()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                m26856a(campaignEx, view, (List<View>) arrayList);
                C7712aa.m26195b(f21650e, "sendImpression" + campaignEx);
            }
        } catch (Exception unused2) {
            C7712aa.m26198d(f21650e, "registerview exception!");
        }
    }

    /* renamed from: a */
    private AdSession m26846a(CampaignEx campaignEx) {
        if (this.f21659J == null) {
            this.f21659J = new Hashtable<>();
        }
        String requestIdNotice = campaignEx.getRequestIdNotice();
        AdSession adSession = this.f21659J.get(requestIdNotice);
        if (adSession == null && campaignEx.isActiveOm()) {
            adSession = C7312b.m23962a(this.f21684i, true, campaignEx.getOmid(), campaignEx.getRequestId(), campaignEx.getId(), this.f21685j, "", campaignEx.getRequestIdNotice());
        }
        if (adSession != null) {
            this.f21659J.put(requestIdNotice, adSession);
        }
        return adSession;
    }

    /* renamed from: a */
    private void m26856a(CampaignEx campaignEx, View view, List<View> list) {
        AdSession adSession;
        try {
            if (this.f21684i == null || campaignEx == null) {
                adSession = null;
            } else {
                adSession = m26846a(campaignEx);
                if (adSession != null) {
                    adSession.registerAdView(view);
                    adSession.start();
                }
            }
            AdSession adSession2 = adSession;
            C7356h c7356h = this.f21670U;
            int m24432e = c7356h != null ? c7356h.m24432e() : 0;
            if (campaignEx != null && campaignEx.getImpReportType() == 1) {
                m24432e = 0;
            }
            final C7844f c7844f = new C7844f(campaignEx, view, list, this, adSession2);
            if (this.f21658I == null) {
                this.f21658I = new CopyOnWriteArrayList<>();
            }
            this.f21658I.add(c7844f);
            c7844f.f20611d = new AbstractRunnableC7625a.a() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.8
                @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a.a
                /* renamed from: a */
                public final void mo24618a(AbstractRunnableC7625a.b bVar) {
                    if (bVar != AbstractRunnableC7625a.b.FINISH || NativeController.this.f21658I == null || NativeController.this.f21658I.size() <= 0 || !NativeController.this.f21658I.contains(c7844f)) {
                        return;
                    }
                    NativeController.this.f21658I.remove(c7844f);
                }
            };
            HandlerC7843e handlerC7843e = this.f21690o;
            if (handlerC7843e != null) {
                handlerC7843e.postDelayed(c7844f, m24432e * 1000);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(f21650e, C7825a.m26837a(e2));
        }
    }

    /* renamed from: a */
    private void m26853a(View view, View.OnClickListener onClickListener, Class cls) {
        if (view == null || onClickListener == null) {
            return;
        }
        if (cls != null) {
            try {
                if (cls.isInstance(view)) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        view.setOnClickListener(onClickListener);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m26853a(viewGroup.getChildAt(i2), onClickListener, cls);
            }
        }
    }

    /* renamed from: com.mbridge.msdk.mbnative.controller.NativeController$f */
    private static class C7844f extends AbstractRunnableC7625a {

        /* renamed from: a */
        private CampaignEx f21752a;

        /* renamed from: e */
        private WeakReference<View> f21753e;

        /* renamed from: f */
        private WeakReference<List<View>> f21754f;

        /* renamed from: g */
        private WeakReference<NativeController> f21755g;

        /* renamed from: h */
        private WeakReference<AdSession> f21756h;

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: b */
        public final void mo24573b() {
        }

        public C7844f(CampaignEx campaignEx, View view, List<View> list, NativeController nativeController, AdSession adSession) {
            this.f21752a = campaignEx;
            this.f21753e = new WeakReference<>(view);
            this.f21754f = new WeakReference<>(list);
            this.f21755g = new WeakReference<>(nativeController);
            this.f21756h = new WeakReference<>(adSession);
        }

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: a */
        public final void mo24570a() {
            WeakReference<View> weakReference;
            try {
                if (this.f21755g == null || (weakReference = this.f21753e) == null || this.f21754f == null) {
                    return;
                }
                View view = weakReference.get();
                List<View> list = this.f21754f.get();
                NativeController nativeController = this.f21755g.get();
                WeakReference<AdSession> weakReference2 = this.f21756h;
                AdSession adSession = weakReference2 != null ? weakReference2.get() : null;
                if (view == null || nativeController == null) {
                    return;
                }
                NativeController.m26859a(nativeController, this.f21752a, view, list, adSession);
            } catch (Exception e2) {
                C7712aa.m26198d(NativeController.f21650e, C7825a.m26837a(e2));
            }
        }
    }

    /* renamed from: b */
    public final void m26909b(Campaign campaign, View view) {
        m26910b(campaign, view, null);
    }

    /* renamed from: b */
    public final void m26910b(Campaign campaign, View view, List<View> list) {
        Class<?> cls;
        if (view != null && this.f21669T != null) {
            try {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f21669T);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (campaign != null) {
            int type = campaign.getType();
            if (type == 1 || type == 2) {
                try {
                    cls = Class.forName("com.mbridge.msdk.nativex.view.MBMediaView");
                } catch (Throwable unused) {
                    cls = null;
                }
                if (list == null || list.size() <= 0) {
                    if (view != null) {
                        m26855a(view, cls);
                    }
                } else {
                    Iterator<View> it = list.iterator();
                    while (it.hasNext()) {
                        m26855a(it.next(), cls);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m26855a(View view, Class cls) {
        if (view == null) {
            return;
        }
        if (cls != null) {
            try {
                if (cls.isInstance(view)) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        view.setOnClickListener(null);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m26855a(viewGroup.getChildAt(i2), cls);
            }
        }
    }

    /* renamed from: a */
    public final void m26903a() {
        AbstractRunnableC7625a next;
        C7626b c7626b = this.f21655F;
        if (c7626b != null) {
            c7626b.m25745a();
            this.f21655F = null;
        }
        Hashtable<String, AdSession> hashtable = this.f21659J;
        if (hashtable != null) {
            for (AdSession adSession : hashtable.values()) {
                if (adSession != null) {
                    adSession.finish();
                }
            }
            this.f21659J.clear();
        }
        HandlerC7843e handlerC7843e = this.f21690o;
        if (handlerC7843e != null) {
            handlerC7843e.removeCallbacksAndMessages(null);
        }
        this.f21683h = null;
        this.f21693r.m24480a();
        try {
            Context context = this.f21684i;
            if (context != null) {
                C7617b.m25692a(context).m25707c();
            }
            List<C7846a> list = this.f21656G;
            if (list != null && list.size() > 0) {
                Iterator<C7846a> it = this.f21656G.iterator();
                while (it.hasNext()) {
                    it.next().m26928a();
                }
                this.f21656G.clear();
                this.f21656G = null;
            }
            List<C7846a.a> list2 = this.f21657H;
            if (list2 != null && list2.size() > 0) {
                for (C7846a.a aVar : this.f21657H) {
                }
                this.f21657H.clear();
                this.f21657H = null;
            }
            CopyOnWriteArrayList<AbstractRunnableC7625a> copyOnWriteArrayList = this.f21658I;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return;
            }
            Iterator<AbstractRunnableC7625a> it2 = this.f21658I.iterator();
            if (it2.hasNext() && (next = it2.next()) != null) {
                next.m25743d();
                this.f21690o.removeCallbacks(next);
            }
            this.f21658I.clear();
        } catch (Exception unused) {
        }
    }

    /* renamed from: com.mbridge.msdk.mbnative.controller.NativeController$c */
    public class RunnableC7841c implements Runnable {

        /* renamed from: b */
        private int f21743b;

        /* renamed from: c */
        private InterfaceC7628d f21744c;

        /* renamed from: d */
        private int f21745d;

        /* renamed from: e */
        private String f21746e;

        public RunnableC7841c(int i2, InterfaceC7628d interfaceC7628d, int i3, String str) {
            this.f21743b = i2;
            this.f21744c = interfaceC7628d;
            this.f21745d = i3;
            this.f21746e = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f21744c.mo25750a(true);
            int i2 = this.f21743b;
            if (i2 == 1) {
                NativeController.this.f21674Y = true;
                NativeController.this.m26907a("REQUEST_TIMEOUT", this.f21745d, this.f21746e, (CampaignEx) null);
            } else {
                if (i2 != 2) {
                    return;
                }
                if (!NativeController.this.f21699x || this.f21745d == 1) {
                    NativeController.this.m26907a("REQUEST_TIMEOUT", this.f21745d, this.f21746e, (CampaignEx) null);
                }
            }
        }
    }

    /* renamed from: com.mbridge.msdk.mbnative.controller.NativeController$a */
    public class C7839a extends AbstractC7854b implements InterfaceC7628d {

        /* renamed from: c */
        private Runnable f21739c;

        /* renamed from: b */
        private boolean f21738b = false;

        /* renamed from: d */
        private boolean f21740d = true;

        /* renamed from: e */
        private List<String> f21741e = null;

        public C7839a() {
        }

        /* renamed from: b */
        public final void m26920b(boolean z) {
            this.f21740d = z;
        }

        @Override // com.mbridge.msdk.foundation.same.p343e.InterfaceC7628d
        /* renamed from: a */
        public final void mo25750a(boolean z) {
            this.f21738b = z;
        }

        /* renamed from: a */
        public final void m26917a(List<String> list) {
            this.f21741e = list;
        }

        @Override // com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b
        /* renamed from: a */
        public final void mo26918a(List<C7642b> list, CampaignUnit campaignUnit) {
            NativeController.this.f21674Y = true;
            C7549k m25353a = C7549k.m25353a(C7546h.m25341a(NativeController.this.f21684i));
            m25353a.m25358b();
            if (this.f21739c != null) {
                NativeController.this.f21690o.removeCallbacks(this.f21739c);
            }
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                NativeController.this.f21692q = campaignUnit.getSessionId();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (NativeController.this.f21672W <= 0) {
                    if (NativeController.this.f21672W == -3) {
                        NativeController.this.f21672W = campaignUnit.getAds().size();
                    } else {
                        NativeController nativeController = NativeController.this;
                        nativeController.f21672W = nativeController.f21695t;
                    }
                    if (NativeController.this.f21675Z != 0 && campaignUnit.getTemplate() == 2) {
                        NativeController nativeController2 = NativeController.this;
                        nativeController2.f21672W = nativeController2.f21675Z;
                    }
                    if (NativeController.this.f21677aa != 0 && campaignUnit.getTemplate() == 3) {
                        NativeController nativeController3 = NativeController.this;
                        nativeController3.f21672W = nativeController3.f21677aa;
                    }
                }
                for (int i2 = 0; i2 < campaignUnit.getAds().size(); i2++) {
                    CampaignEx campaignEx = campaignUnit.getAds().get(i2);
                    campaignEx.setCampaignUnitId(this.unitId);
                    if (!TextUtils.isEmpty(NativeController.this.f21666Q)) {
                        campaignEx.setBidToken(NativeController.this.f21666Q);
                        campaignEx.setIsBidCampaign(true);
                    }
                    if (NativeController.f21648A) {
                        campaignEx.loadIconUrlAsyncWithBlock(null);
                        campaignEx.loadImageUrlAsyncWithBlock(null);
                    }
                    if (campaignEx != null) {
                        boolean m26282c = C7717af.m26282c(NativeController.this.f21684i, campaignEx.getPackageName());
                        if (i2 < NativeController.this.f21695t && campaignEx.getOfferType() != 99) {
                            if (C7717af.m26274b(campaignEx)) {
                                campaignEx.setRtinsType(m26282c ? 1 : 2);
                            }
                            if (campaignEx.getWtick() == 1 || !m26282c) {
                                arrayList.add(campaignEx);
                                if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                    arrayList3.add(campaignEx);
                                }
                            } else if (C7717af.m26274b(campaignEx)) {
                                arrayList.add(campaignEx);
                                if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                    arrayList3.add(campaignEx);
                                }
                            } else {
                                C7717af.m26260a(this.unitId, campaignEx, C7604a.f20499w);
                            }
                        }
                        if (i2 < NativeController.this.f21672W && campaignEx.getOfferType() != 99) {
                            if (C7717af.m26274b(campaignEx)) {
                                campaignEx.setRtinsType(m26282c ? 1 : 2);
                            }
                            if (!m26282c) {
                                arrayList2.add(campaignEx);
                            } else if (C7717af.m26274b(campaignEx)) {
                                arrayList2.add(campaignEx);
                            }
                        }
                        if (!m25353a.m25356a(campaignEx.getId())) {
                            C7594g c7594g = new C7594g();
                            c7594g.m25485a(campaignEx.getId());
                            c7594g.m25483a(campaignEx.getFca());
                            c7594g.m25487b(campaignEx.getFcb());
                            c7594g.m25491d(0);
                            c7594g.m25489c(0);
                            c7594g.m25484a(System.currentTimeMillis());
                            m25353a.m25355a(c7594g);
                        }
                        C7361b.m24531a(NativeController.this.f21684i, campaignEx.getMaitve(), campaignEx.getMaitve_src());
                    }
                }
                NativeController.m26876b(NativeController.this, arrayList3);
                int type = campaignUnit.getAds().get(0) != null ? campaignUnit.getAds().get(0).getType() : 1;
                AbstractC7823b<String, List<Campaign>> m26836a = C7824c.m26836a(type);
                if (m26836a != null) {
                    m26836a.mo26833a((AbstractC7823b<String, List<Campaign>>) this.unitId, (String) arrayList2, NativeController.this.f21666Q);
                }
                if (arrayList.size() == 0) {
                    NativeController.this.m26907a("APP ALREADY INSTALLED", m27003b(), m27001a(), campaignUnit.getAds().get(0));
                    try {
                        C7701q.m26138a(C7535b.m25216d().m25238g(), new C7592e(11, "APP ALREADY INSTALLED"), this.unitId, NativeController.this.f21682g != null ? NativeController.this.f21682g.m26841a() : false, campaignUnit);
                        return;
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                            return;
                        }
                        return;
                    }
                }
                NativeController nativeController4 = NativeController.this;
                nativeController4.m26867a((List<Campaign>) nativeController4.m26849a(type, (List<Campaign>) nativeController4.m26885d(arrayList)));
                if (C7847b.m26939b().containsKey(this.unitId) && C7847b.m26939b().get(this.unitId).booleanValue()) {
                    C7847b.m26936a(NativeController.this.f21696u, this.unitId);
                    return;
                }
                int intValue = C7847b.m26944e().containsKey(this.unitId) ? C7847b.m26944e().get(this.unitId).intValue() : 1;
                int i3 = NativeController.this.f21695t + NativeController.this.f21697v;
                NativeController.this.f21697v = i3 <= intValue ? i3 : 0;
                return;
            }
            this.unitId = "0_" + this.unitId;
            C7847b.m26940b(NativeController.this.f21696u, this.unitId);
            NativeController.this.f21697v = 0;
        }

        @Override // com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b
        /* renamed from: a */
        public final void mo26915a(int i2, String str) {
            NativeController.this.f21674Y = true;
            if (this.f21738b) {
                if (NativeController.this.f21699x || !this.f21740d) {
                    return;
                }
                NativeController.this.m26907a(str, m27003b(), m27001a(), (CampaignEx) null);
                return;
            }
            if (i2 == -1) {
                C7847b.m26940b(NativeController.this.f21696u, this.unitId);
                NativeController.this.f21697v = 0;
            }
            if (this.f21739c != null) {
                NativeController.this.f21690o.removeCallbacks(this.f21739c);
            }
            if (NativeController.this.f21699x) {
                return;
            }
            if (m27003b() == 1 || this.f21740d) {
                NativeController.this.m26907a(str, m27003b(), m27001a(), (CampaignEx) null);
            }
        }

        /* renamed from: a */
        public final void m26916a(Runnable runnable) {
            this.f21739c = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.p376e.p377a.AbstractC7854b
        /* renamed from: b */
        public final void mo26919b(List<Frame> list) {
            if (this.f21738b) {
                return;
            }
            if (this.f21739c != null) {
                NativeController.this.f21690o.removeCallbacks(this.f21739c);
            }
            if (list == null || list.size() == 0) {
                if (NativeController.this.f21682g != null) {
                    NativeController.this.f21699x = true;
                    NativeController.this.f21682g.onAdLoadError("frame is empty");
                    return;
                }
                return;
            }
            Iterator<Frame> it = list.iterator();
            while (it.hasNext()) {
                List<CampaignEx> campaigns = it.next().getCampaigns();
                if (campaigns == null || campaigns.size() == 0) {
                    if (NativeController.this.f21682g != null) {
                        NativeController.this.f21699x = true;
                        NativeController.this.f21682g.onAdLoadError("ads in frame is empty");
                        return;
                    }
                    return;
                }
                for (CampaignEx campaignEx : campaigns) {
                    if (NativeController.f21648A) {
                        campaignEx.loadImageUrlAsyncWithBlock(null);
                        campaignEx.loadIconUrlAsyncWithBlock(null);
                    }
                }
            }
            if (NativeController.this.f21682g != null) {
                NativeController.this.f21682g.onAdFramesLoaded(list);
            }
        }
    }

    /* renamed from: a */
    public final List<Campaign> m26902a(String str, int i2, String str2) {
        int i3;
        int i4;
        List<Campaign> list = null;
        if (this.f21676a != null) {
            ArrayList arrayList = new ArrayList(this.f21676a);
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                AbstractC7823b<String, List<Campaign>> m26836a = C7824c.m26836a(((Integer) arrayList.get(i5)).intValue());
                if (m26836a != null) {
                    if ((((Integer) arrayList.get(i5)).intValue() == 1 || ((Integer) arrayList.get(i5)).intValue() == 2) && this.f21680d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                        i4 = this.f21660K;
                    } else {
                        i4 = this.f21694s;
                    }
                    list = m26849a(((Integer) arrayList.get(i5)).intValue(), m26836a.mo26835b(str, i4));
                    if (list != null) {
                        break;
                    }
                }
            }
            if (list == null) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    AbstractC7823b<String, List<Campaign>> m26836a2 = C7824c.m26836a(((Integer) arrayList.get(i6)).intValue());
                    if ((((Integer) arrayList.get(i6)).intValue() == 1 || ((Integer) arrayList.get(i6)).intValue() == 2) && this.f21680d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                        i3 = this.f21660K;
                    } else {
                        i3 = this.f21694s;
                    }
                    list = m26849a(((Integer) arrayList.get(i6)).intValue(), m26836a2.mo26831a((AbstractC7823b<String, List<Campaign>>) str, i3));
                    if (list != null) {
                        break;
                    }
                }
            }
        }
        return m26885d(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m26867a(final List<Campaign> list) {
        if ((!TextUtils.isEmpty(this.f21666Q) && list != null && list.size() == 0) || list == null || list.size() <= 0) {
            return false;
        }
        final C7826a c7826a = this.f21682g;
        if (c7826a == null) {
            return true;
        }
        CampaignEx campaignEx = (CampaignEx) list.get(0);
        final int template = campaignEx != null ? campaignEx.getTemplate() : 2;
        C7549k m25353a = C7549k.m25353a(C7546h.m25341a(this.f21684i));
        m25353a.m25358b();
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx2 = (CampaignEx) list.get(i2);
            if (!m25353a.m25356a(campaignEx2.getId())) {
                C7594g c7594g = new C7594g();
                c7594g.m25485a(campaignEx2.getId());
                c7594g.m25483a(campaignEx2.getFca());
                c7594g.m25487b(campaignEx2.getFcb());
                c7594g.m25491d(0);
                c7594g.m25489c(0);
                c7594g.m25484a(System.currentTimeMillis());
                m25353a.m25355a(c7594g);
            }
        }
        campaignEx.getType();
        if (this.f21664O && this.f21663N) {
            if (m26888f().m24436h() == 3) {
                final List<Campaign> m26872b = m26872b(list);
                if (list != null && list.size() > 0) {
                    m26863a(list, new InterfaceC7840b() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.10
                        @Override // com.mbridge.msdk.mbnative.controller.NativeController.InterfaceC7840b
                        /* renamed from: a */
                        public final void mo26912a() {
                            List m26851a = NativeController.m26851a(NativeController.this, m26872b, true);
                            if (m26851a == null || m26851a.size() <= 0) {
                                NativeController.this.m26857a(c7826a, "has no ads", (CampaignEx) list.get(0));
                            } else {
                                NativeController.this.m26862a((List<Campaign>) m26851a, template, c7826a);
                            }
                        }
                    });
                    return true;
                }
                m26857a(c7826a, "has no ads", (CampaignEx) null);
                return true;
            }
            List<Campaign> m26880c = m26880c(list);
            if (m26880c != null && m26880c.size() > 0) {
                m26863a(m26880c, new InterfaceC7840b() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.11
                    @Override // com.mbridge.msdk.mbnative.controller.NativeController.InterfaceC7840b
                    /* renamed from: a */
                    public final void mo26912a() {
                        List m26851a = NativeController.m26851a(NativeController.this, list, false);
                        if (m26851a == null || m26851a.size() <= 0) {
                            NativeController.this.m26857a(c7826a, "has no ads", (CampaignEx) null);
                        } else {
                            NativeController.this.m26862a((List<Campaign>) m26851a, template, c7826a);
                        }
                    }
                });
                return true;
            }
            m26862a(list, template, c7826a);
            return true;
        }
        if (list != null && list.size() > 0) {
            Iterator<Campaign> it = list.iterator();
            while (it.hasNext()) {
                it.next().setVideoLength(0);
            }
            m26862a(list, template, c7826a);
            return true;
        }
        m26857a(c7826a, "has no ads", (CampaignEx) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26862a(final List<Campaign> list, final int i2, final NativeListener.NativeAdListener nativeAdListener) {
        this.f21690o.post(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.12
            @Override // java.lang.Runnable
            public final void run() {
                List list2 = list;
                if (list2 != null && list2.size() > 0) {
                    CampaignEx campaignEx = (CampaignEx) list.get(0);
                    NativeController.this.f21667R = campaignEx.getRequestId();
                    NativeController.this.f21668S = list;
                }
                NativeController.this.f21699x = true;
                nativeAdListener.onAdLoaded(list, i2);
                C7850a.m26978a(NativeController.this.f21684i, list, NativeController.this.f21685j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26857a(final C7826a c7826a, final String str, final CampaignEx campaignEx) {
        this.f21690o.post(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.2
            @Override // java.lang.Runnable
            public final void run() {
                c7826a.m26838a(campaignEx, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List<Campaign> m26849a(int i2, List<Campaign> list) {
        if (i2 != 1 || !this.f21680d.containsKey(MBridgeConstans.NATIVE_INFO) || list == null || list.size() <= 0) {
            return list;
        }
        CampaignEx campaignEx = (CampaignEx) list.get(0);
        int template = campaignEx != null ? campaignEx.getTemplate() : 1;
        if (template == 2) {
            if (list == null) {
                return list;
            }
            int size = list.size();
            int i3 = this.f21675Z;
            return size >= i3 ? list.subList(0, i3) : list;
        }
        if (template != 3 || list == null) {
            return list;
        }
        int size2 = list.size();
        int i4 = this.f21677aa;
        return size2 >= i4 ? list.subList(0, i4) : list;
    }

    /* renamed from: a */
    public static boolean m26868a(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        try {
            if (map.containsKey("app_id") && map.containsKey(MBridgeConstans.APP_KEY) && map.containsKey(MBridgeConstans.KEY_WORD)) {
                return map.get(MBridgeConstans.KEY_WORD) != null;
            }
            return false;
        } catch (Exception e2) {
            C7712aa.m26198d(f21650e, C7825a.m26837a(e2));
            return false;
        }
    }

    /* renamed from: b */
    public static List<String> m26873b(Map<String, Object> map) {
        ArrayList arrayList = null;
        try {
            if (!(map.get(MBridgeConstans.KEY_WORD) instanceof String)) {
                return null;
            }
            String str = (String) map.get(MBridgeConstans.KEY_WORD);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("p");
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList2.add(optString);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    arrayList = arrayList2;
                    C7712aa.m26198d(f21650e, C7825a.m26837a(e));
                    return arrayList;
                }
            }
            return arrayList2;
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: com.mbridge.msdk.mbnative.controller.NativeController$d */
    private static class C7842d implements C8528g.b {

        /* renamed from: a */
        private String f21747a;

        /* renamed from: b */
        private CampaignEx f21748b;

        /* renamed from: c */
        private long f21749c = System.currentTimeMillis();

        /* renamed from: d */
        private boolean f21750d;

        public C7842d(String str, CampaignEx campaignEx, boolean z) {
            this.f21750d = true;
            this.f21747a = str;
            this.f21748b = campaignEx;
            this.f21750d = z;
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24034a(String str, String str2, boolean z) {
            try {
                if (this.f21750d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.f21749c;
                    C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                    C7601n c7601n = new C7601n("2000043", 20, currentTimeMillis + "", str, this.f21748b.getId(), this.f21747a, "", "2");
                    CampaignEx campaignEx = this.f21748b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        c7601n.m25642r(this.f21748b.getId());
                    }
                    CampaignEx campaignEx2 = this.f21748b;
                    if (campaignEx2 != null) {
                        c7601n.m25634n(campaignEx2.getRequestId());
                        c7601n.m25638p(this.f21748b.getRequestIdNotice());
                        c7601n.m25636o(this.f21748b.getCurrentLRid());
                        c7601n.m25609c(this.f21748b.getAdSpaceT());
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        c7601n.m25632m(str2);
                    }
                    c7601n.m25622h("1");
                    C7698n.m26103a(c7601n, this.f21747a, this.f21748b);
                }
            } catch (Exception e2) {
                C7712aa.m26198d(NativeController.f21650e, C7825a.m26837a(e2));
            }
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24033a(String str, String str2) {
            try {
                if (this.f21750d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.f21749c;
                    C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                    C7601n c7601n = new C7601n("2000043", 21, currentTimeMillis + "", str, this.f21748b.getId(), this.f21747a, str2, "2");
                    c7601n.m25634n(this.f21748b.getRequestId());
                    c7601n.m25636o(this.f21748b.getCurrentLRid());
                    c7601n.m25638p(this.f21748b.getRequestIdNotice());
                    CampaignEx campaignEx = this.f21748b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        c7601n.m25642r(this.f21748b.getId());
                    }
                    CampaignEx campaignEx2 = this.f21748b;
                    if (campaignEx2 != null) {
                        c7601n.m25609c(campaignEx2.getAdSpaceT());
                    }
                    c7601n.m25622h("1");
                    C7698n.m26103a(c7601n, this.f21747a, this.f21748b);
                }
            } catch (Exception e2) {
                C7712aa.m26198d(NativeController.f21650e, C7825a.m26837a(e2));
            }
        }
    }

    /* renamed from: com.mbridge.msdk.mbnative.controller.NativeController$g */
    private static final class C7845g implements C8528g.d {

        /* renamed from: a */
        String f21757a;

        /* renamed from: b */
        CampaignEx f21758b;

        /* renamed from: c */
        private long f21759c = System.currentTimeMillis();

        /* renamed from: d */
        private boolean f21760d;

        public C7845g(String str, CampaignEx campaignEx, boolean z) {
            this.f21760d = true;
            this.f21757a = str;
            this.f21758b = campaignEx;
            this.f21760d = z;
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24034a(String str, String str2, boolean z) {
            try {
                if (this.f21760d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.f21759c;
                    C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                    C7601n c7601n = new C7601n("2000043", 14, currentTimeMillis + "", str, this.f21758b.getId(), this.f21757a, "", "1");
                    CampaignEx campaignEx = this.f21758b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        c7601n.m25642r(this.f21758b.getId());
                    }
                    CampaignEx campaignEx2 = this.f21758b;
                    if (campaignEx2 != null) {
                        c7601n.m25634n(campaignEx2.getRequestId());
                        c7601n.m25636o(this.f21758b.getCurrentLRid());
                        c7601n.m25638p(this.f21758b.getRequestIdNotice());
                        c7601n.m25609c(this.f21758b.getAdSpaceT());
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        c7601n.m25632m(str2);
                    }
                    c7601n.m25622h("2");
                    C7698n.m26103a(c7601n, this.f21757a, this.f21758b);
                }
            } catch (Exception e2) {
                C7712aa.m26198d(NativeController.f21650e, C7825a.m26837a(e2));
            }
        }

        @Override // com.mbridge.msdk.videocommon.download.C8528g.a
        /* renamed from: a */
        public final void mo24033a(String str, String str2) {
            try {
                if (this.f21760d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.f21759c;
                    C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                    C7601n c7601n = new C7601n("2000043", 3, currentTimeMillis + "", str2, this.f21758b.getId(), this.f21757a, str, "1");
                    CampaignEx campaignEx = this.f21758b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        c7601n.m25642r(this.f21758b.getId());
                    }
                    CampaignEx campaignEx2 = this.f21758b;
                    if (campaignEx2 != null) {
                        c7601n.m25634n(campaignEx2.getRequestId());
                        c7601n.m25636o(this.f21758b.getCurrentLRid());
                        c7601n.m25638p(this.f21758b.getRequestIdNotice());
                        c7601n.m25609c(this.f21758b.getAdSpaceT());
                    }
                    c7601n.m25622h("2");
                    C7698n.m26103a(c7601n, this.f21757a, this.f21758b);
                }
            } catch (Exception e2) {
                C7712aa.m26198d(NativeController.f21650e, C7825a.m26837a(e2));
            }
        }
    }

    public static void insertExcludeId(String str, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(str) || campaignEx == null || C7535b.m25216d().m25238g() == null) {
            return;
        }
        C7548j m25349a = C7548j.m25349a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        C7593f c7593f = new C7593f();
        c7593f.m25476a(System.currentTimeMillis());
        c7593f.m25479b(str);
        c7593f.m25477a(campaignEx.getId());
        m25349a.m25351a(c7593f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public C7356h m26888f() {
        C7356h m24399e = C7354f.m24384a().m24399e("", this.f21685j);
        this.f21670U = m24399e;
        if (m24399e == null) {
            this.f21670U = C7356h.m24420d(this.f21685j);
        }
        return this.f21670U;
    }

    /* renamed from: b */
    private List<Campaign> m26872b(List<Campaign> list) {
        if (list != null) {
            CampaignEx campaignEx = null;
            for (int size = list.size() - 1; size >= 0; size--) {
                try {
                    campaignEx = (CampaignEx) list.get(size);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (campaignEx != null && TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                    Campaign remove = list.remove(size);
                    C7824c.m26836a(campaignEx.getType()).mo26834a(this.f21685j, remove, this.f21666Q);
                    C7712aa.m26192a(f21650e, "remove no videoURL ads:" + remove);
                }
            }
        }
        return list;
    }

    /* renamed from: c */
    private List<Campaign> m26880c(List<Campaign> list) {
        ArrayList arrayList = null;
        if (list != null) {
            for (Campaign campaign : list) {
                if (campaign instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    if (TextUtils.isEmpty(campaignEx.getImageUrl()) && !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(campaign);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m26863a(final List<Campaign> list, final InterfaceC7840b interfaceC7840b) {
        m26891g();
        final long currentTimeMillis = System.currentTimeMillis();
        Timer timer = new Timer();
        this.f21665P = timer;
        timer.schedule(new TimerTask() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                boolean z;
                if (System.currentTimeMillis() - currentTimeMillis < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
                    int m26456r = C7748w.m26456r(NativeController.this.f21684i);
                    int m24439k = NativeController.this.m26888f().m24439k();
                    if (m26456r != 9 && m24439k == 2) {
                        interfaceC7840b.mo26912a();
                        NativeController.this.m26891g();
                        return;
                    }
                    if (m24439k == 3) {
                        interfaceC7840b.mo26912a();
                        NativeController.this.m26891g();
                        return;
                    }
                    loop0: while (true) {
                        z = false;
                        for (Campaign campaign : list) {
                            String id = campaign.getId();
                            if (campaign instanceof CampaignEx) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(id);
                                CampaignEx campaignEx = (CampaignEx) campaign;
                                sb.append(campaignEx.getVideoUrlEncode());
                                sb.append(campaignEx.getBidToken());
                                id = sb.toString();
                            }
                            C8522a m28919a = C8524c.getInstance().m28919a(NativeController.this.f21685j, id);
                            if (m28919a != null && C8535n.m28990a(m28919a, NativeController.this.m26888f().m24433f())) {
                                z = true;
                            }
                        }
                        break loop0;
                    }
                    if (z) {
                        interfaceC7840b.mo26912a();
                        NativeController.this.m26891g();
                        return;
                    }
                    return;
                }
                interfaceC7840b.mo26912a();
                NativeController.this.m26891g();
            }
        }, 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m26891g() {
        Timer timer = this.f21665P;
        if (timer != null) {
            timer.cancel();
            this.f21665P = null;
        }
    }

    /* renamed from: b */
    public final String m26908b() {
        return this.f21667R;
    }

    /* renamed from: c */
    public final String m26911c() {
        ArrayList arrayList = new ArrayList();
        List<Campaign> list = this.f21668S;
        if (list != null) {
            for (Campaign campaign : list) {
                CampaignEx campaignEx = new CampaignEx();
                campaignEx.setCreativeId(campaign.getCreativeId());
                arrayList.add(campaignEx);
            }
        }
        return C7609b.m25670a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public List<Campaign> m26885d(List<Campaign> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (Campaign campaign : list) {
            if (campaign instanceof CampaignEx) {
                CampaignEx campaignEx = (CampaignEx) campaign;
                if (TextUtils.isEmpty(this.f21666Q) && TextUtils.isEmpty(campaignEx.getBidToken()) && !campaignEx.isBidCampaign()) {
                    arrayList2.add(campaignEx);
                } else if (!TextUtils.isEmpty(this.f21666Q) && TextUtils.equals(campaignEx.getBidToken(), this.f21666Q)) {
                    arrayList.add(campaign);
                }
            } else {
                arrayList2.add(campaign);
            }
        }
        return TextUtils.isEmpty(this.f21666Q) ? arrayList2 : arrayList;
    }

    /* renamed from: a */
    static /* synthetic */ void m26858a(NativeController nativeController, CampaignEx campaignEx) {
        if (campaignEx.isReportClick()) {
            return;
        }
        campaignEx.setReportClick(true);
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25536l() == null) {
            return;
        }
        C7357a.m24459a(nativeController.f21684i, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25536l(), false, false);
    }

    /* renamed from: a */
    static /* synthetic */ void m26859a(NativeController nativeController, final CampaignEx campaignEx, View view, List list, AdSession adSession) {
        try {
            C7846a.a aVar = new C7846a.a() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.9
                @Override // com.mbridge.msdk.mbnative.controller.C7846a.a
                /* renamed from: a */
                public final void mo26914a(ArrayList<View> arrayList, ArrayList<View> arrayList2) {
                    if (arrayList == null || arrayList.size() <= 0) {
                        return;
                    }
                    C7851b.m26981a(campaignEx, NativeController.this.f21684i, NativeController.this.f21685j, NativeController.this.f21682g);
                }
            };
            C7846a c7846a = new C7846a(list, aVar, new Handler(Looper.getMainLooper()), campaignEx.getImpReportType());
            c7846a.m26929a(view);
            List<C7846a> list2 = nativeController.f21656G;
            if (list2 != null) {
                list2.add(c7846a);
            }
            List<C7846a.a> list3 = nativeController.f21657H;
            if (list3 != null) {
                list3.add(aVar);
            }
            if (adSession != null) {
                AdEvents.createAdEvents(adSession).impressionOccurred();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m26876b(NativeController nativeController, List list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        Class.forName("com.mbridge.msdk.nativex.view.MBMediaView");
                        Class.forName("com.mbridge.msdk.videocommon.download.c");
                        Class<?> cls = Class.forName("com.mbridge.msdk.videocommon.download.c");
                        Class<?> cls2 = Class.forName("com.mbridge.msdk.videocommon.listener.a");
                        Object invoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                        if (invoke != null) {
                            cls.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, cls2).invoke(invoke, nativeController.f21684i, nativeController.f21685j, new CopyOnWriteArrayList(list), 1, null);
                            cls.getMethod("load", String.class).invoke(invoke, nativeController.f21685j);
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            CampaignEx campaignEx = (CampaignEx) it.next();
                            if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getImageUrl())) {
                                C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(campaignEx.getImageUrl(), new InterfaceC7618c() { // from class: com.mbridge.msdk.mbnative.controller.NativeController.3
                                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                                    public final void onFailedLoad(String str, String str2) {
                                    }

                                    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                                    public final void onSuccessLoad(Bitmap bitmap, String str) {
                                    }
                                });
                            }
                            try {
                                Class.forName("com.mbridge.msdk.videocommon.download.g");
                                String str = campaignEx.getendcard_url();
                                if (!TextUtils.isEmpty(str)) {
                                    HashMap hashMap = new HashMap();
                                    hashMap.put(MBridgeConstans.KEY_H3C, String.valueOf(campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0));
                                    if (str.contains(".zip") && str.contains("md5filename")) {
                                        C8528g.m28933a().m28938a(hashMap, str, new C7845g(nativeController.f21685j, campaignEx, TextUtils.isEmpty(C8528g.m28933a().m28939b(str))));
                                    } else {
                                        C8528g.m28933a().m28938a(hashMap, str, new C7842d(nativeController.f21685j, campaignEx, TextUtils.isEmpty(C8529h.m28940a().m28944b(str))));
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                        C7712aa.m26198d(f21650e, "please import the videocommon and nativex aar");
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ List m26851a(NativeController nativeController, List list, boolean z) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                Campaign campaign = (Campaign) list.get(size);
                String id = campaign.getId();
                boolean z2 = campaign instanceof CampaignEx;
                if (z2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(id);
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    sb.append(campaignEx.getVideoUrlEncode());
                    sb.append(campaignEx.getBidToken());
                    id = sb.toString();
                }
                C8522a m28919a = C8524c.getInstance().m28919a(nativeController.f21685j, id);
                if (z) {
                    if (m28919a == null || !C8535n.m28990a(m28919a, nativeController.m26888f().m24433f())) {
                        C7824c.m26836a(campaign.getType()).mo26834a(nativeController.f21685j, (Campaign) list.remove(size), nativeController.f21666Q);
                    }
                } else if (z2) {
                    CampaignEx campaignEx2 = (CampaignEx) campaign;
                    if (TextUtils.isEmpty(campaignEx2.getImageUrl()) && !TextUtils.isEmpty(campaignEx2.getVideoUrlEncode()) && (m28919a == null || !C8535n.m28990a(m28919a, nativeController.m26888f().m24433f()))) {
                        C7824c.m26836a(campaign.getType()).mo26834a(nativeController.f21685j, (Campaign) list.remove(size), nativeController.f21666Q);
                    }
                }
            }
        }
        return list;
    }
}
