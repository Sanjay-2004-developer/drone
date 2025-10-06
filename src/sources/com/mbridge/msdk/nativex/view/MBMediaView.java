package com.mbridge.msdk.nativex.view;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.PlayerState;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7725an;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.mbnative.p375d.C7851b;
import com.mbridge.msdk.mbsignalcommon.base.InterfaceC7861a;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.p379b.C7858b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.nativex.listener.AbstractC7891b;
import com.mbridge.msdk.nativex.listener.InterfaceC7890a;
import com.mbridge.msdk.nativex.view.MediaViewPlayerView;
import com.mbridge.msdk.nativex.view.mbfullview.BaseView;
import com.mbridge.msdk.nativex.view.mbfullview.C7928a;
import com.mbridge.msdk.nativex.view.mbfullview.MBridgeFullView;
import com.mbridge.msdk.nativex.view.mbfullview.MBridgeTopFullView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.out.OnMBMediaViewListenerPlus;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.signal.communication.IRewardCommunication;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.download.C8529h;
import com.mbridge.msdk.videocommon.download.C8535n;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.view.MyImageView;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a;
import com.mbridge.msdk.widget.MBAdChoice;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBMediaView extends LinearLayout implements VideoPlayerStatusListener, IRewardCommunication {
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_1_LANDING_PAGE = 1;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_2_NORMAL_FULLSCREEN = 2;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_3_NORMAL_FULLSCREEN_ENDCARD = 3;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_4_NORMAL_FULLSCREEN_LP = 4;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_6_SMALLVIDEO = 6;
    public static final String TAG = "MBMediaView";
    public static final int WHAT_VIEW_FULL_SCREEN = 2;
    public static final int WHAT_VIEW_SMALL_SCREEN = 1;

    /* renamed from: o */
    private static int f21963o = 2;

    /* renamed from: p */
    private static int f21964p = 1;

    /* renamed from: A */
    private WindVaneWebViewForNV f21965A;

    /* renamed from: B */
    private WindVaneWebViewForNV f21966B;

    /* renamed from: C */
    private MyImageView f21967C;

    /* renamed from: D */
    private ProgressBar f21968D;

    /* renamed from: E */
    private View f21969E;

    /* renamed from: F */
    private BaseView f21970F;

    /* renamed from: G */
    private RelativeLayout f21971G;

    /* renamed from: H */
    private RelativeLayout f21972H;

    /* renamed from: I */
    private TextView f21973I;

    /* renamed from: J */
    private ProgressBar f21974J;

    /* renamed from: K */
    private RelativeLayout f21975K;

    /* renamed from: L */
    private int f21976L;

    /* renamed from: M */
    private Handler f21977M;

    /* renamed from: N */
    private CampaignEx f21978N;

    /* renamed from: O */
    private int f21979O;

    /* renamed from: P */
    private int f21980P;

    /* renamed from: Q */
    private double f21981Q;

    /* renamed from: R */
    private double f21982R;

    /* renamed from: S */
    private int f21983S;

    /* renamed from: T */
    private int f21984T;

    /* renamed from: U */
    private C7914e f21985U;

    /* renamed from: V */
    private SensorManager f21986V;

    /* renamed from: W */
    private Sensor f21987W;

    /* renamed from: a */
    private boolean f21988a;

    /* renamed from: aa */
    private C8522a f21989aa;

    /* renamed from: ab */
    private EnumC7910a f21990ab;

    /* renamed from: ac */
    private OnMBMediaViewListener f21991ac;

    /* renamed from: ad */
    private OnMBMediaViewListenerPlus f21992ad;

    /* renamed from: ae */
    private int f21993ae;

    /* renamed from: af */
    private boolean f21994af;

    /* renamed from: ag */
    private boolean f21995ag;

    /* renamed from: ah */
    private RelativeLayout f21996ah;

    /* renamed from: ai */
    private ImageView f21997ai;

    /* renamed from: aj */
    private int f21998aj;

    /* renamed from: ak */
    private boolean f21999ak;

    /* renamed from: al */
    private Context f22000al;

    /* renamed from: am */
    private boolean f22001am;

    /* renamed from: an */
    private Runnable f22002an;

    /* renamed from: b */
    private boolean f22003b;

    /* renamed from: c */
    private boolean f22004c;

    /* renamed from: d */
    private boolean f22005d;

    /* renamed from: e */
    private boolean f22006e;

    /* renamed from: f */
    private boolean f22007f;

    /* renamed from: g */
    private boolean f22008g;

    /* renamed from: h */
    private boolean f22009h;

    /* renamed from: i */
    private volatile boolean f22010i;

    /* renamed from: j */
    private volatile boolean f22011j;

    /* renamed from: k */
    private boolean f22012k;

    /* renamed from: l */
    private boolean f22013l;

    /* renamed from: m */
    private ArrayList<String> f22014m;

    /* renamed from: n */
    private ArrayList<String> f22015n;

    /* renamed from: q */
    private boolean f22016q;

    /* renamed from: r */
    private boolean f22017r;

    /* renamed from: s */
    private AdSession f22018s;

    /* renamed from: t */
    private AdEvents f22019t;

    /* renamed from: u */
    private MediaEvents f22020u;

    /* renamed from: v */
    private int f22021v;

    /* renamed from: w */
    private MediaViewPlayerView f22022w;

    /* renamed from: x */
    private RelativeLayout f22023x;

    /* renamed from: y */
    private RelativeLayout f22024y;

    /* renamed from: z */
    private RelativeLayout f22025z;

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$a */
    private enum EnumC7910a {
        BIG_IMAGE,
        VIDEO,
        GIF
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void handlerPlayableException(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void notifyCloseBtn(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgressMS(int i2, int i3) {
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void setOrientation(Object obj, String str) {
    }

    public MBMediaView(Context context) {
        super(context);
        this.f21988a = true;
        this.f22003b = true;
        this.f22004c = true;
        this.f22005d = true;
        this.f22006e = true;
        this.f22007f = false;
        this.f22008g = true;
        this.f22009h = false;
        this.f22010i = false;
        this.f22011j = false;
        this.f22012k = true;
        this.f22013l = true;
        this.f22014m = new ArrayList<>();
        this.f22015n = new ArrayList<>();
        this.f22016q = false;
        this.f22017r = false;
        this.f22018s = null;
        this.f22019t = null;
        this.f22020u = null;
        this.f22021v = 0;
        this.f21989aa = null;
        this.f21990ab = null;
        this.f21994af = false;
        this.f21995ag = false;
        this.f21999ak = false;
        this.f22001am = false;
        this.f22002an = new Runnable() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.9
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!MBMediaView.this.f22009h) {
                        MBMediaView mBMediaView = MBMediaView.this;
                        if (!mBMediaView.m27137a((View) mBMediaView)) {
                            MBMediaView.m27123S(MBMediaView.this);
                        } else {
                            MBMediaView.m27124T(MBMediaView.this);
                        }
                    }
                    MBMediaView.this.f21977M.postDelayed(this, 300L);
                } catch (Exception e2) {
                    C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
                }
            }
        };
        m27131a(context);
    }

    public MBMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21988a = true;
        this.f22003b = true;
        this.f22004c = true;
        this.f22005d = true;
        this.f22006e = true;
        this.f22007f = false;
        this.f22008g = true;
        this.f22009h = false;
        this.f22010i = false;
        this.f22011j = false;
        this.f22012k = true;
        this.f22013l = true;
        this.f22014m = new ArrayList<>();
        this.f22015n = new ArrayList<>();
        this.f22016q = false;
        this.f22017r = false;
        this.f22018s = null;
        this.f22019t = null;
        this.f22020u = null;
        this.f22021v = 0;
        this.f21989aa = null;
        this.f21990ab = null;
        this.f21994af = false;
        this.f21995ag = false;
        this.f21999ak = false;
        this.f22001am = false;
        this.f22002an = new Runnable() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.9
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!MBMediaView.this.f22009h) {
                        MBMediaView mBMediaView = MBMediaView.this;
                        if (!mBMediaView.m27137a((View) mBMediaView)) {
                            MBMediaView.m27123S(MBMediaView.this);
                        } else {
                            MBMediaView.m27124T(MBMediaView.this);
                        }
                    }
                    MBMediaView.this.f21977M.postDelayed(this, 300L);
                } catch (Exception e2) {
                    C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
                }
            }
        };
        m27131a(context);
    }

    /* renamed from: a */
    private void m27131a(Context context) {
        try {
            m27148c();
            m27141b();
            this.f22000al = context;
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: a */
    private void m27130a() {
        C8522a c8522a = this.f21989aa;
        if (c8522a != null) {
            c8522a.m28887b((InterfaceC8536a) null);
        }
    }

    /* renamed from: b */
    private void m27141b() {
        int m26412a = C7745t.m26412a(getContext(), "mbridge_nativex_mbmediaview", TtmlNode.TAG_LAYOUT);
        if (m26412a == -1) {
            C7712aa.m26198d(TAG, "can not find mediaview resource");
            return;
        }
        View inflate = LayoutInflater.from(getContext()).inflate(m26412a, (ViewGroup) null);
        this.f22024y = (RelativeLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_rl_mediaview_root", "id"));
        this.f22023x = (RelativeLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_ll_playerview_container", "id"));
        this.f21967C = (MyImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_my_big_img", "id"));
        this.f21968D = (ProgressBar) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_native_pb", "id"));
        this.f22025z = (RelativeLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_nativex_webview_layout", "id"));
        this.f21965A = (WindVaneWebViewForNV) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_nativex_webview_layout_webview", "id"));
        this.f22024y.setClickable(true);
        addView(inflate, -1, -1);
    }

    /* renamed from: c */
    private void m27148c() {
        this.f21977M = new Handler() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Object obj;
                if (message != null) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            MBMediaView.this.m27180q();
                        } else if (i2 == 3 && (obj = message.obj) != null && (obj instanceof View)) {
                            if (MBMediaView.this.m27137a((View) obj)) {
                                MBMediaView.m27144b(MBMediaView.this);
                            }
                        }
                    } catch (Exception e2) {
                        C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
                    }
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.f22004c) {
                try {
                    SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
                    this.f21986V = sensorManager;
                    this.f21987W = sensorManager.getDefaultSensor(1);
                    C7914e c7914e = new C7914e();
                    this.f21985U = c7914e;
                    this.f21986V.registerListener(c7914e, this.f21987W, 2);
                } catch (Throwable th) {
                    C7712aa.m26198d(TAG, th.getMessage());
                }
            }
            this.f22008g = isHardwareAccelerated();
            this.f21998aj = getOrientation();
            m27153d();
            this.f21977M.postDelayed(this.f22002an, 300L);
        } catch (Throwable th2) {
            C7712aa.m26198d(TAG, th2.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        C7914e c7914e;
        super.onDetachedFromWindow();
        try {
            if (this.f22018s != null) {
                MediaViewPlayerView mediaViewPlayerView = this.f22022w;
                if (mediaViewPlayerView != null) {
                    mediaViewPlayerView.unregisterView();
                }
                this.f22018s.finish();
                this.f22018s = null;
            }
            if (this.f22020u != null) {
                this.f22020u = null;
            }
            if (this.f22019t != null) {
                this.f22019t = null;
            }
            this.f21977M.removeCallbacks(this.f22002an);
            Handler handler = this.f21977M;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            try {
                SensorManager sensorManager = this.f21986V;
                if (sensorManager != null && (c7914e = this.f21985U) != null) {
                    sensorManager.unregisterListener(c7914e);
                }
            } catch (Throwable th) {
                C7712aa.m26198d(TAG, th.getMessage());
            }
            m27130a();
        } catch (Throwable th2) {
            C7712aa.m26198d(TAG, th2.getMessage());
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        MediaViewPlayerView mediaViewPlayerView;
        super.onWindowFocusChanged(z);
        try {
            this.f22006e = z;
            if (this.f21990ab == EnumC7910a.VIDEO && (mediaViewPlayerView = this.f22022w) != null) {
                mediaViewPlayerView.setIsFrontDesk(z);
            }
            try {
                if (this.f22009h) {
                    MediaViewPlayerView mediaViewPlayerView2 = this.f22022w;
                    if (mediaViewPlayerView2 != null) {
                        if (this.f22006e) {
                            if (mediaViewPlayerView2.isPlaying()) {
                                C7712aa.m26195b(TAG, "fullscreen windowfocuse true isPlaying do nothing return");
                            } else {
                                MediaViewPlayerView mediaViewPlayerView3 = this.f22022w;
                                if (mediaViewPlayerView3 != null && !mediaViewPlayerView3.isComplete() && !this.f22022w.getIsActiviePause()) {
                                    this.f22022w.onClickPlayButton();
                                }
                            }
                        } else {
                            mediaViewPlayerView2.pause();
                        }
                    } else {
                        C7712aa.m26198d(TAG, "fullscreen playerview is null return");
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26198d(TAG, th.getMessage());
            }
            requestLayout();
        } catch (Throwable th2) {
            C7712aa.m26198d(TAG, th2.getMessage());
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        try {
            this.f21979O = getHeight();
            int width = getWidth();
            this.f21980P = width;
            if (width == 0) {
                this.f21980P = getMeasuredWidth();
            }
            if (this.f21979O == 0) {
                this.f21979O = getMeasuredHeight();
            }
            if (this.f21980P == 0 && this.f21979O == 0) {
                this.f21980P = (int) m27099A();
            }
            if (this.f21990ab == EnumC7910a.VIDEO && !this.f22009h) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (this.f21979O == 0 || ((layoutParams != null && layoutParams.height == -2) || (layoutParams != null && layoutParams.height == -1))) {
                    this.f21979O = (int) ((this.f21980P * this.f21982R) / this.f21981Q);
                }
                m27162h();
                return;
            }
            if (this.f21990ab == EnumC7910a.BIG_IMAGE && !this.f22009h) {
                m27158f();
            } else {
                if (this.f21990ab != EnumC7910a.GIF || this.f22009h) {
                    return;
                }
                m27161g();
            }
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7 A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:5:0x0003, B:9:0x000a, B:11:0x0025, B:12:0x0037, B:14:0x0041, B:17:0x004c, B:18:0x0095, B:20:0x00a7, B:22:0x00ac, B:24:0x00b0, B:25:0x00b3, B:26:0x00ba, B:28:0x00be, B:29:0x00c0, B:31:0x00c4, B:32:0x00c6, B:34:0x00ca, B:36:0x00d0, B:37:0x0102, B:39:0x0106, B:43:0x0071), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106 A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #0 {all -> 0x010a, blocks: (B:5:0x0003, B:9:0x000a, B:11:0x0025, B:12:0x0037, B:14:0x0041, B:17:0x004c, B:18:0x0095, B:20:0x00a7, B:22:0x00ac, B:24:0x00b0, B:25:0x00b3, B:26:0x00ba, B:28:0x00be, B:29:0x00c0, B:31:0x00c4, B:32:0x00c6, B:34:0x00ca, B:36:0x00d0, B:37:0x0102, B:39:0x0106, B:43:0x0071), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setNativeAd(com.mbridge.msdk.out.Campaign r9) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.MBMediaView.setNativeAd(com.mbridge.msdk.out.Campaign):void");
    }

    public void setOnMediaViewListener(OnMBMediaViewListener onMBMediaViewListener) {
        this.f21991ac = onMBMediaViewListener;
    }

    public void setOnMediaViewListener(OnMBMediaViewListenerPlus onMBMediaViewListenerPlus) {
        this.f21992ad = onMBMediaViewListenerPlus;
    }

    public void setIsAllowFullScreen(boolean z) {
        this.f22005d = z;
    }

    public void setAllowVideoRefresh(boolean z) {
        this.f21988a = z;
    }

    public void setAllowLoopPlay(boolean z) {
        this.f22003b = z;
    }

    public void setAllowScreenChange(boolean z) {
        this.f22004c = z;
    }

    public void destory() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.f22022w;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.release();
            }
            m27130a();
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: d */
    private void m27153d() {
        AdSession adSession;
        try {
            this.f21990ab = m27127a(true);
            changeNoticeURL();
            if (this.f21990ab == EnumC7910a.BIG_IMAGE) {
                CampaignEx campaignEx = this.f21978N;
                if (campaignEx != null && TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) && (adSession = this.f22018s) != null) {
                    try {
                        adSession.registerAdView(this.f21967C);
                        this.f22019t = AdEvents.createAdEvents(this.f22018s);
                        this.f22018s.start();
                        AdEvents adEvents = this.f22019t;
                        if (adEvents != null) {
                            adEvents.impressionOccurred();
                        }
                    } catch (Exception e2) {
                        C7712aa.m26192a("omsdk", e2.getMessage());
                    }
                }
                m27167j();
                m27173m();
            } else if (this.f21990ab == EnumC7910a.VIDEO) {
                m27157e();
            } else if (this.f21990ab == EnumC7910a.GIF) {
                m27174n();
                m27171l();
            }
            this.f22016q = true;
        } catch (Throwable th) {
            C7712aa.m26196b(TAG, th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m27157e() {
        m27198z();
        m27169k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m27158f() {
        int i2;
        int i3;
        int i4;
        try {
            if (this.f21990ab != EnumC7910a.BIG_IMAGE || (i2 = this.f21980P) == 0 || (i3 = this.f21984T) == 0 || (i4 = this.f21983S) == 0) {
                return;
            }
            int i5 = (i2 * i3) / i4;
            MyImageView myImageView = this.f21967C;
            if (myImageView == null || i5 == 0) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) myImageView.getLayoutParams();
            layoutParams.width = this.f21980P;
            layoutParams.height = i5;
            this.f21967C.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m27161g() {
        RelativeLayout relativeLayout;
        int i2;
        int i3;
        try {
            if (this.f21990ab == EnumC7910a.GIF) {
                int i4 = this.f21980P;
                if (i4 != 0 && (i2 = this.f21984T) != 0 && (i3 = this.f21983S) != 0) {
                    int i5 = (i4 * i2) / i3;
                    RelativeLayout relativeLayout2 = this.f22025z;
                    if (relativeLayout2 != null && i5 != 0) {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout2.getLayoutParams();
                        layoutParams.width = this.f21980P;
                        layoutParams.height = i5;
                        layoutParams.addRule(13);
                        this.f22025z.setLayoutParams(layoutParams);
                    }
                } else if (i4 != 0 && (relativeLayout = this.f22025z) != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                    layoutParams2.width = this.f21980P;
                    layoutParams2.height = (this.f21980P * 627) / 1200;
                    layoutParams2.addRule(13);
                    this.f22025z.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m27162h() {
        try {
            if (this.f21990ab != EnumC7910a.VIDEO || this.f22023x == null) {
                return;
            }
            int m27099A = (int) m27099A();
            int m26304k = C7717af.m26304k(getContext());
            if (!this.f22009h) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f22023x.getLayoutParams();
                layoutParams.width = this.f21980P;
                layoutParams.height = this.f21979O;
                layoutParams.addRule(13);
                this.f22023x.setLayoutParams(layoutParams);
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f21971G.getLayoutParams();
                layoutParams2.width = m27099A;
                layoutParams2.height = m26304k;
                layoutParams2.addRule(13);
                this.f21971G.setLayoutParams(layoutParams2);
            }
            m27180q();
            if (!this.f22009h) {
                m27132a(this.f22022w, this.f21980P, this.f21979O);
            } else {
                m27132a(this.f22022w, m27099A, m26304k);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: i */
    private void m27164i() {
        try {
            this.f22022w.showSoundIndicator(this.f22013l);
            this.f22022w.showProgressView(this.f22012k);
            OnMBMediaViewListener onMBMediaViewListener = this.f21991ac;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onExitFullscreen();
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f21992ad;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onExitFullscreen();
            }
            MediaEvents mediaEvents = this.f22020u;
            if (mediaEvents != null) {
                mediaEvents.playerStateChange(PlayerState.NORMAL);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: a */
    protected final void m27200a(String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f22014m.contains(str)) {
                return;
            }
            this.f22014m.add(str);
            OnMBMediaViewListener onMBMediaViewListener = this.f21991ac;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onVideoStart();
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f21992ad;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onVideoStart();
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: b */
    protected final void m27201b(String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f22015n.contains(str)) {
                return;
            }
            this.f22015n.add(str);
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f21992ad;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onVideoComplete();
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: j */
    private void m27167j() {
        try {
            C7717af.m26258a((ImageView) this.f21967C);
            this.f21967C.setVisibility(0);
            this.f22023x.setVisibility(8);
            this.f22025z.setVisibility(8);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: k */
    private void m27169k() {
        try {
            this.f22023x.setVisibility(0);
            this.f21967C.setVisibility(8);
            this.f22025z.setVisibility(8);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m27171l() {
        try {
            this.f22023x.setVisibility(8);
            this.f21967C.setVisibility(8);
            this.f22025z.setVisibility(0);
            this.f21965A.setVisibility(0);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: m */
    private void m27173m() {
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx == null) {
                return;
            }
            String imageUrl = campaignEx.getImageUrl();
            if (C7722ak.m26317a(imageUrl) || getContext() == null) {
                return;
            }
            C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(imageUrl, new InterfaceC7618c() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.12
                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onSuccessLoad(Bitmap bitmap, String str) {
                    if (MBMediaView.this.f21967C == null || MBMediaView.this.f21990ab != EnumC7910a.BIG_IMAGE) {
                        return;
                    }
                    if (bitmap != null) {
                        MBMediaView.this.f21983S = bitmap.getWidth();
                        MBMediaView.this.f21984T = bitmap.getHeight();
                        MBMediaView.this.f21967C.setImageUrl(str);
                        MBMediaView.this.f21967C.setImageBitmap(bitmap);
                    }
                    MBMediaView.this.f21967C.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.12.1
                        @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                        /* renamed from: a */
                        protected final void mo26913a(View view) {
                            if (MBMediaView.this.f22000al != null) {
                                MBMediaView.this.m27142b(MBMediaView.this.f22000al);
                            } else {
                                MBMediaView.this.m27142b(view.getContext());
                            }
                        }
                    });
                }
            });
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: n */
    private void m27174n() {
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx == null) {
                return;
            }
            String gifUrl = campaignEx.getGifUrl();
            if (C7722ak.m26317a(gifUrl) || getContext() == null) {
                return;
            }
            this.f21965A.loadDataWithBaseURL(null, "<!DOCTYPE html><html lang=\"en\"><head>  <meta charset=\"UTF-8\">  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><meta http-equiv=\"X-UA-Compatible\" content=\"ie=edge\">  <title>Document</title>  <style>  *{    margin: 0;    padding: 0;  }  html, body{    width: 100%;    height: 100%;  }  body{    background-image: url('gifUrl');    background-position: center;    background-size: contain;    background-repeat: no-repeat;  }  </style></head><body></body></html>".replace("gifUrl", gifUrl), "text/html", C7199b.f17716L, null);
            this.f21965A.setInterceptTouch(true);
            this.f22025z.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.13
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    if (MBMediaView.this.f22000al == null) {
                        MBMediaView.this.m27142b(view.getContext());
                    } else {
                        MBMediaView mBMediaView = MBMediaView.this;
                        mBMediaView.m27142b(mBMediaView.f22000al);
                    }
                    C7712aa.m26195b(MBMediaView.TAG, "CLICK WEBVIEW LAYOUT ");
                }
            });
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public String m27176o() {
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx == null || !C7722ak.m26318b(campaignEx.getCampaignUnitId())) {
                return null;
            }
            return this.f21978N.getCampaignUnitId();
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private EnumC7910a m27127a(boolean z) {
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx == null) {
                return null;
            }
            if (C7722ak.m26317a(campaignEx.getVideoUrlEncode())) {
                EnumC7910a enumC7910a = C7722ak.m26318b(this.f21978N.getImageUrl()) ? EnumC7910a.BIG_IMAGE : null;
                if (!C7722ak.m26318b(this.f21978N.getGifUrl())) {
                    return enumC7910a;
                }
                if (C7722ak.m26317a(this.f21978N.getImageUrl())) {
                    enumC7910a = EnumC7910a.GIF;
                }
                this.f21965A.setWebViewClient(new C7916g(this));
                m27174n();
                return enumC7910a;
            }
            if (this.f22008g && this.f21989aa != null) {
                if (C7722ak.m26318b(this.f21978N.getVideoUrlEncode()) && C7722ak.m26317a(this.f21978N.getImageUrl())) {
                    return EnumC7910a.VIDEO;
                }
                if (!C7722ak.m26318b(this.f21978N.getVideoUrlEncode()) || !C7722ak.m26318b(this.f21978N.getImageUrl())) {
                    return null;
                }
                if (C8535n.m28990a(this.f21989aa, m27184s())) {
                    return EnumC7910a.VIDEO;
                }
                EnumC7910a enumC7910a2 = EnumC7910a.BIG_IMAGE;
                if (z && this.f21988a) {
                    this.f21989aa.m28887b(new C7915f(this));
                }
                return enumC7910a2;
            }
            return EnumC7910a.BIG_IMAGE;
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
            return EnumC7910a.BIG_IMAGE;
        }
    }

    /* renamed from: p */
    private void m27178p() {
        try {
            if (this.f21978N == null) {
                C7712aa.m26195b(TAG, "campaign is null addPlayerView return");
            }
            MediaViewPlayerView mediaViewPlayerView = this.f22022w;
            if (mediaViewPlayerView != null && mediaViewPlayerView.getParent() != null) {
                ((ViewGroup) this.f22022w.getParent()).removeView(this.f22022w);
            }
            m27169k();
            MediaViewPlayerView mediaViewPlayerView2 = new MediaViewPlayerView(getContext());
            this.f22022w = mediaViewPlayerView2;
            mediaViewPlayerView2.showProgressView(this.f22012k);
            this.f22022w.showSoundIndicator(this.f22013l);
            if (this.f22007f) {
                this.f22022w.openSound();
            } else {
                this.f22022w.closeSound();
            }
            this.f22022w.setAllowLoopPlay(this.f22003b);
            this.f22022w.initPlayerViewData(m27182r(), this.f21978N, m27189u(), this, this.f21989aa, m27176o());
            this.f22022w.setOnMediaViewPlayerViewListener(new C7912c(this));
            this.f22023x.addView(this.f22022w, -1, -1);
            try {
                MediaViewPlayerView mediaViewPlayerView3 = this.f22022w;
                if (mediaViewPlayerView3 != null) {
                    mediaViewPlayerView3.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.11
                        @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                        /* renamed from: a */
                        protected final void mo26913a(View view) {
                            try {
                                if (!MBMediaView.this.f22009h) {
                                    MBMediaView.m27154d(MBMediaView.this);
                                }
                                MBMediaView.this.f22022w.showSoundIndicator(true);
                                MBMediaView.this.f22022w.showProgressView(true);
                                if (!MBMediaView.this.f22005d || MBMediaView.this.f22009h || (MBMediaView.this.f21969E != null && MBMediaView.this.f21969E.getParent() != null)) {
                                    if (!MBMediaView.this.f22009h) {
                                        if (MBMediaView.this.f22000al == null) {
                                            MBMediaView.this.m27142b(view.getContext());
                                        } else {
                                            MBMediaView mBMediaView = MBMediaView.this;
                                            mBMediaView.m27142b(mBMediaView.f22000al);
                                        }
                                        if (MBMediaView.this.f22020u != null) {
                                            MBMediaView.this.f22020u.adUserInteraction(InteractionType.CLICK);
                                            return;
                                        }
                                        return;
                                    }
                                    C7712aa.m26195b(MBMediaView.TAG, "fullScreenShowUI");
                                    MBMediaView.m27165i(MBMediaView.this);
                                    return;
                                }
                                if (!MBMediaView.this.f22022w.halfLoadingViewisVisible() && MBMediaView.this.f22022w.isPlaying()) {
                                    MBMediaView.m27163h(MBMediaView.this);
                                    return;
                                }
                                C7712aa.m26195b(MBMediaView.TAG, "is loading or no playing return;");
                            } catch (Throwable th) {
                                C7712aa.m26196b(MBMediaView.TAG, th.getMessage(), th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                C7712aa.m26198d(TAG, th.getMessage());
            }
            AdSession adSession = this.f22018s;
            if (adSession != null) {
                MediaViewPlayerView mediaViewPlayerView4 = this.f22022w;
                if (mediaViewPlayerView4 != null) {
                    mediaViewPlayerView4.registerView(adSession);
                }
                this.f22019t = AdEvents.createAdEvents(this.f22018s);
                this.f22020u = MediaEvents.createMediaEvents(this.f22018s);
                this.f22018s.start();
                this.f22019t.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
                this.f22022w.setVideoEvents(this.f22020u);
                try {
                    AdEvents adEvents = this.f22019t;
                    if (adEvents != null) {
                        adEvents.impressionOccurred();
                    }
                } catch (Exception e2) {
                    C7712aa.m26192a("omsdk", e2.getMessage());
                }
            }
        } catch (Throwable th2) {
            C7712aa.m26198d(TAG, th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m27180q() {
        try {
            if (getVisibility() != 0) {
                return;
            }
            if (m27137a((View) this)) {
                C7356h m27186t = m27186t();
                int i2 = 0;
                int m24432e = m27186t != null ? m27186t.m24432e() : 0;
                CampaignEx campaignEx = this.f21978N;
                if (campaignEx == null || campaignEx.getImpReportType() != 1) {
                    i2 = m24432e;
                }
                Message obtainMessage = this.f21977M.obtainMessage();
                obtainMessage.what = 3;
                obtainMessage.obj = this;
                this.f21977M.sendMessageDelayed(obtainMessage, (i2 == 0 ? 0L : i2 * 1000) + 300);
            }
            if (this.f21990ab == EnumC7910a.VIDEO) {
                MediaViewPlayerView mediaViewPlayerView = this.f22022w;
                if (mediaViewPlayerView == null) {
                    m27178p();
                    return;
                }
                if (this.f21978N != mediaViewPlayerView.getCampaign()) {
                    this.f22022w.release();
                    m27178p();
                    if (getParent() != null) {
                        ((View) getParent()).invalidate();
                    }
                    requestLayout();
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: r */
    private String m27182r() {
        try {
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
        if (this.f21978N == null) {
            return null;
        }
        C8522a c8522a = this.f21989aa;
        if (c8522a != null && c8522a.m28905j() == 5) {
            String m28903h = this.f21989aa.m28903h();
            if (new File(m28903h).exists() && this.f21989aa.m28904i() == C7717af.m26246a(new File(m28903h))) {
                return m28903h;
            }
        }
        String videoUrlEncode = this.f21978N.getVideoUrlEncode();
        if (C7722ak.m26318b(videoUrlEncode)) {
            return videoUrlEncode;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m27137a(View view) {
        try {
            return !C7725an.m26334a(view, this.f21978N == null ? 0 : r1.getImpReportType());
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
            return false;
        }
    }

    /* renamed from: s */
    private int m27184s() {
        if (m27186t() != null) {
            return m27186t().m24433f();
        }
        return 100;
    }

    /* renamed from: t */
    private C7356h m27186t() {
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx != null && !C7722ak.m26317a(campaignEx.getCampaignUnitId())) {
                String campaignUnitId = this.f21978N.getCampaignUnitId();
                String m25239h = C7535b.m25216d().m25239h();
                if (!C7722ak.m26317a(campaignUnitId) && !C7722ak.m26317a(m25239h)) {
                    C7356h m24399e = C7354f.m24384a().m24399e(m25239h, campaignUnitId);
                    return m24399e != null ? m24399e : C7356h.m24420d(campaignUnitId);
                }
                return C7356h.m24420d(campaignUnitId);
            }
            return null;
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
            return null;
        }
    }

    /* renamed from: u */
    private boolean m27189u() {
        C7356h m27186t;
        try {
            m27186t = m27186t();
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
        if (m27186t == null) {
            return false;
        }
        int m24438j = m27186t.m24438j();
        if (m24438j == 1) {
            return C7717af.m26273b(getContext());
        }
        if (m24438j == 2) {
            return false;
        }
        return m24438j == 3 ? C7717af.m26281c(getContext()) : C7717af.m26273b(getContext());
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i2) {
        MediaEvents mediaEvents = this.f22020u;
        if (mediaEvents != null) {
            try {
                mediaEvents.start(i2, this.f22007f ? 1.0f : 0.0f);
            } catch (IllegalArgumentException e2) {
                C7712aa.m26192a("omsdk", e2.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayCompleted() {
        MediaEvents mediaEvents = this.f22020u;
        if (mediaEvents != null) {
            mediaEvents.complete();
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayError(final String str) {
        try {
            C7712aa.m26195b("error", str);
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.15
                @Override // java.lang.Runnable
                public final void run() {
                    MBMediaView.m27183r(MBMediaView.this);
                    MBMediaView.m27136a(MBMediaView.this, str);
                    NativeController.insertExcludeId(MBMediaView.this.f21978N.getCampaignUnitId(), MBMediaView.this.f21978N);
                }
            };
            C7536c.m25244a();
            C7630b.m25751a().execute(runnable);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingStart(String str) {
        C7712aa.m26195b("bufferMsg", str);
        MediaEvents mediaEvents = this.f22020u;
        if (mediaEvents != null) {
            mediaEvents.bufferStart();
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingEnd() {
        C7712aa.m26195b("bufferend", "bufferend");
        MediaEvents mediaEvents = this.f22020u;
        if (mediaEvents != null) {
            mediaEvents.bufferFinish();
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlaySetDataSourceError(String str) {
        C7712aa.m26195b("errorstr", str);
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$10 */
    static /* synthetic */ class C789310 {

        /* renamed from: a */
        static final /* synthetic */ int[] f22027a;

        static {
            int[] iArr = new int[BaseView.EnumC7927a.values().length];
            f22027a = iArr;
            try {
                iArr[BaseView.EnumC7927a.FULL_MIDDLE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22027a[BaseView.EnumC7927a.FULL_TOP_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public View m27190v() {
        try {
            this.f21996ah = new RelativeLayout(getContext());
            this.f21996ah.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            ImageView imageView = new ImageView(getContext());
            this.f21997ai = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 30.0f), C7717af.m26267b(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = C7717af.m26267b(getContext(), 8.0f);
            layoutParams.rightMargin = C7717af.m26267b(getContext(), 8.0f);
            this.f21997ai.setLayoutParams(layoutParams);
            this.f21997ai.setBackgroundResource(C7745t.m26412a(getContext(), "mbridge_nativex_close", "drawable"));
            this.f21997ai.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBMediaView.this.exitFullScreen();
                }
            });
            this.f21966B.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f21996ah.addView(this.f21966B);
            this.f21996ah.addView(this.f21997ai);
            return this.f21996ah;
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
            return null;
        }
    }

    public void exitFullScreen() {
        try {
            m27193w();
            if (this.f22003b) {
                this.f22022w.onClickPlayButton();
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    public void showEndCardWebViewCloseBtn() {
        ImageView imageView = this.f21997ai;
        if (imageView == null || imageView.getVisibility() == 0) {
            return;
        }
        this.f21997ai.setVisibility(0);
    }

    public void hideEndCardWebViewCloseBtn() {
        ImageView imageView = this.f21997ai;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        this.f21997ai.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m27193w() {
        try {
            FrameLayout frameLayout = (FrameLayout) getRootView().findViewById(R.id.content);
            FrameLayout frameLayout2 = (FrameLayout) getRootView().findViewById(100);
            RelativeLayout relativeLayout = (RelativeLayout) getRootView().findViewById(101);
            RelativeLayout relativeLayout2 = (RelativeLayout) getRootView().findViewById(103);
            if (relativeLayout2 == null && relativeLayout != null) {
                relativeLayout2 = (RelativeLayout) relativeLayout.findViewById(103);
            }
            RelativeLayout relativeLayout3 = (RelativeLayout) getRootView().findViewById(C7745t.m26412a(getContext(), "mbridge_full_rl_playcontainer", "id"));
            if (relativeLayout3 == null && relativeLayout2 != null) {
                relativeLayout3 = (RelativeLayout) relativeLayout2.findViewById(C7745t.m26412a(getContext(), "mbridge_full_rl_playcontainer", "id"));
            }
            RelativeLayout relativeLayout4 = (RelativeLayout) getRootView().findViewById(C7745t.m26412a(getContext(), "mbridge_full_player_parent", "id"));
            if (relativeLayout4 == null && relativeLayout3 != null) {
                relativeLayout4 = (RelativeLayout) relativeLayout3.findViewById(C7745t.m26412a(getContext(), "mbridge_full_player_parent", "id"));
            }
            ProgressBar progressBar = (ProgressBar) getRootView().findViewById(C7745t.m26412a(getContext(), "mbridge_full_pb_loading", "id"));
            RelativeLayout relativeLayout5 = (RelativeLayout) getRootView().findViewById(C7745t.m26412a(getContext(), "mbridge_full_rl_install", "id"));
            LinearLayout linearLayout = (LinearLayout) getRootView().findViewById(C7745t.m26412a(getContext(), "mbridge_full_ll_pro_dur", "id"));
            ViewGroup viewGroup = frameLayout2 != null ? (ViewGroup) frameLayout2.getParent() : null;
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(linearLayout);
            } else if (linearLayout != null && linearLayout.getParent() != null) {
                ((ViewGroup) linearLayout.getParent()).removeView(linearLayout);
            }
            RelativeLayout relativeLayout6 = this.f21996ah;
            if (relativeLayout6 != null) {
                if (relativeLayout2 != null) {
                    relativeLayout2.removeView(relativeLayout6);
                } else if (relativeLayout6.getParent() != null) {
                    ((ViewGroup) this.f21996ah.getParent()).removeView(this.f21996ah);
                }
                this.f21966B.setBackListener(null);
                this.f21966B.setObject(null);
                this.f21966B = null;
                this.f21996ah = null;
            }
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(relativeLayout5);
            } else if (relativeLayout5 != null && relativeLayout5.getParent() != null) {
                ((ViewGroup) relativeLayout5.getParent()).removeView(relativeLayout5);
            }
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(progressBar);
            } else if (progressBar != null && progressBar.getParent() != null) {
                ((ViewGroup) progressBar.getParent()).removeView(progressBar);
            }
            if (relativeLayout4 != null) {
                relativeLayout4.removeView(this.f22022w);
            }
            if (relativeLayout3 != null) {
                relativeLayout3.removeView(relativeLayout4);
            } else if (relativeLayout4 != null && relativeLayout4.getParent() != null) {
                ViewGroup viewGroup2 = (ViewGroup) relativeLayout4.getParent();
                ViewGroup viewGroup3 = viewGroup2;
                viewGroup2.removeView(relativeLayout4);
            }
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(relativeLayout3);
            } else if (relativeLayout3 != null && relativeLayout3.getParent() != null) {
                ViewGroup viewGroup4 = (ViewGroup) relativeLayout3.getParent();
                ViewGroup viewGroup5 = viewGroup4;
                viewGroup4.removeView(relativeLayout3);
            } else {
                BaseView baseView = this.f21970F;
                if (baseView != null) {
                    baseView.removeView(this.f21971G);
                }
            }
            if (relativeLayout != null) {
                relativeLayout.removeView(relativeLayout2);
            } else if (relativeLayout2 != null && relativeLayout2.getParent() != null) {
                ViewGroup viewGroup6 = (ViewGroup) relativeLayout2.getParent();
                ViewGroup viewGroup7 = viewGroup6;
                viewGroup6.removeView(relativeLayout2);
            } else {
                View view = this.f21969E;
                if (view != null) {
                    ((ViewGroup) view).removeView(this.f21970F);
                    ((ViewGroup) this.f21969E.getParent()).removeView(this.f21969E);
                }
            }
            if (frameLayout != null) {
                if (relativeLayout != null) {
                    frameLayout.removeView(relativeLayout);
                } else {
                    frameLayout.removeView(this.f21969E);
                    if (this.f21969E.getParent() != null) {
                        ((ViewGroup) this.f21969E.getParent()).removeView(this.f21969E);
                        this.f21969E.setVisibility(8);
                    }
                }
            }
            setVisibility(0);
            requestLayout();
            if (viewGroup != null) {
                if (this.f22022w.getParent() != null && this.f22022w.getParent() != viewGroup) {
                    ((ViewGroup) this.f22022w.getParent()).removeView(this.f22022w);
                }
                viewGroup.addView(this.f22022w, this.f21976L);
                viewGroup.removeView(frameLayout2);
                viewGroup.invalidate();
            }
            m27164i();
            this.f22009h = false;
            MediaViewPlayerView mediaViewPlayerView = this.f22022w;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.setExitFullScreen();
                if (this.f22007f) {
                    this.f22022w.openSound();
                } else {
                    this.f22022w.closeSound();
                }
                this.f22022w.gonePauseView();
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: x */
    private boolean m27195x() {
        try {
            this.f21971G = this.f21970F.getMBridgeFullPlayContainer();
            this.f21975K = this.f21970F.getMBridgeFullPlayerParent();
            this.f21972H = this.f21970F.getMBridgeFullClose();
            this.f21973I = this.f21970F.getMBridgeFullTvInstall();
            this.f21974J = this.f21970F.getMBridgeFullPb();
            return true;
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
            return false;
        }
    }

    /* renamed from: y */
    private void m27197y() {
        try {
            this.f22010i = C7717af.m26302j(getContext()) >= C7717af.m26304k(getContext());
            this.f22011j = this.f22010i;
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: z */
    private void m27198z() {
        String[] split;
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx == null || C7722ak.m26317a(campaignEx.getVideoResolution()) || (split = this.f21978N.getVideoResolution().split("x")) == null || split.length != 2) {
                return;
            }
            String str = split[0];
            String str2 = split[1];
            double m26277c = C7717af.m26277c(str);
            double m26277c2 = C7717af.m26277c(str2);
            if (m26277c <= 0.0d || m26277c2 <= 0.0d) {
                return;
            }
            this.f21981Q = m26277c;
            this.f21982R = m26277c2;
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public float m27099A() {
        try {
            float m26302j = C7717af.m26302j(getContext());
            return this.f22010i ? m26302j + C7717af.m26306l(getContext()) : m26302j;
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
            return 0.0f;
        }
    }

    /* renamed from: B */
    private float m27101B() {
        try {
            float m26304k = C7717af.m26304k(getContext());
            return !this.f22010i ? m26304k + C7717af.m26306l(getContext()) : m26304k;
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
            return 0.0f;
        }
    }

    /* renamed from: c */
    private boolean m27150c(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: a */
    private void m27132a(View view, float f2, float f3) {
        if (view == null) {
            return;
        }
        try {
            double d2 = this.f21981Q;
            double d3 = 0.0d;
            if (d2 > 0.0d) {
                double d4 = this.f21982R;
                if (d4 > 0.0d) {
                    double d5 = d2 / d4;
                    if (f2 > 0.0f && f3 > 0.0f) {
                        d3 = f2 / f3;
                    }
                    double m26242a = C7717af.m26242a(Double.valueOf(d5));
                    double m26242a2 = C7717af.m26242a(Double.valueOf(d3));
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f22023x.getLayoutParams();
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
                    boolean z = m27150c(getContext()) && this.f22010i;
                    int i2 = -1;
                    if (m26242a > m26242a2) {
                        double d6 = (f2 * this.f21982R) / this.f21981Q;
                        layoutParams2.width = -1;
                        if (!z) {
                            i2 = (int) d6;
                        }
                        layoutParams2.height = i2;
                        layoutParams2.addRule(13);
                        layoutParams.width = this.f21980P;
                        layoutParams.height = (int) d6;
                        layoutParams.addRule(13);
                    } else if (m26242a < m26242a2) {
                        double d7 = f3 * d5;
                        layoutParams2.width = z ? -1 : (int) d7;
                        layoutParams2.height = -1;
                        layoutParams2.addRule(13);
                        layoutParams.width = (int) d7;
                        layoutParams.height = this.f21979O;
                        layoutParams.addRule(13);
                    } else {
                        layoutParams2.width = -1;
                        layoutParams2.height = -1;
                        layoutParams.width = this.f21980P;
                        layoutParams.height = this.f21979O;
                        layoutParams.addRule(13);
                    }
                    if (!this.f22009h) {
                        this.f22023x.setLayoutParams(layoutParams);
                    }
                    view.setLayoutParams(layoutParams2);
                    return;
                }
            }
            m27143b(view);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: b */
    private void m27143b(View view) {
        if (view == null) {
            return;
        }
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = -1;
            if (this.f22010i) {
                layoutParams.height = -1;
            } else {
                layoutParams.height = (((int) m27099A()) * 9) / 16;
                layoutParams.addRule(13);
            }
            view.setLayoutParams(layoutParams);
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void m27103C() {
        try {
            if (this.f21972H == null && this.f21997ai == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 30.0f), C7717af.m26267b(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = C7717af.m26267b(getContext(), 8.0f);
            layoutParams.rightMargin = C7717af.m26267b(getContext(), 8.0f);
            RelativeLayout relativeLayout = this.f21972H;
            if (relativeLayout != null) {
                relativeLayout.setLayoutParams(layoutParams);
            }
            ImageView imageView = this.f21997ai;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            updateViewManger(false);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void m27106D() {
        try {
            if (this.f21972H == null && this.f21997ai == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 30.0f), C7717af.m26267b(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            if (this.f21993ae == 0 && C7717af.m26360a(getContext())) {
                layoutParams.rightMargin = C7717af.m26306l(getContext()) + C7717af.m26267b(getContext(), 8.0f);
            } else {
                layoutParams.rightMargin = C7717af.m26267b(getContext(), 8.0f);
            }
            layoutParams.topMargin = C7717af.m26267b(getContext(), 8.0f);
            RelativeLayout relativeLayout = this.f21972H;
            if (relativeLayout != null) {
                relativeLayout.setLayoutParams(layoutParams);
            }
            ImageView imageView = this.f21997ai;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            updateViewManger(true);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    public void updateViewManger(boolean z) {
        C7928a m27241a = C7928a.m27241a(getContext());
        boolean z2 = true;
        int i2 = 0;
        if (m27241a != null) {
            try {
                this.f21970F.getmAnimationPlayer().clearAnimation();
                m27241a.m27247a(z, !this.f22022w.isComplete(), this.f21970F);
                m27241a.m27246a(z, this.f21970F, this.f21993ae);
            } catch (NullPointerException e2) {
                e2.printStackTrace();
                return;
            }
        }
        BaseView baseView = this.f21970F;
        if (!(baseView instanceof MBridgeTopFullView) || m27241a == null) {
            return;
        }
        if (z) {
            z2 = false;
        }
        if (baseView instanceof MBridgeTopFullView) {
            MBridgeTopFullView mBridgeTopFullView = (MBridgeTopFullView) baseView;
            if (!z2) {
                i2 = 8;
            }
            mBridgeTopFullView.getMBridgeFullViewDisplayIcon().setVisibility(i2);
            mBridgeTopFullView.getMBridgeFullViewDisplayTitle().setVisibility(i2);
            mBridgeTopFullView.getMBridgeFullViewDisplayDscription().setVisibility(i2);
            mBridgeTopFullView.getStarLevelLayoutView().setVisibility(i2);
        }
    }

    /* renamed from: E */
    private void m27107E() {
        int i2;
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx == null || campaignEx.getNativeVideoTracking() == null) {
                return;
            }
            String[] m25518c = this.f21978N.getNativeVideoTracking().m25518c();
            if (this.f22010i) {
                i2 = f21963o;
            } else {
                i2 = f21964p;
            }
            for (String str : m25518c) {
                if (!TextUtils.isEmpty(str)) {
                    Context context = getContext();
                    CampaignEx campaignEx2 = this.f21978N;
                    C7357a.m24457a(context, campaignEx2, campaignEx2.getCampaignUnitId(), str + "&orienation=" + i2, false, false);
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    public void changeNoticeURL() {
        String str;
        CampaignEx campaignEx = this.f21978N;
        if (campaignEx != null) {
            String noticeUrl = campaignEx.getNoticeUrl();
            if (TextUtils.isEmpty(noticeUrl)) {
                return;
            }
            if (noticeUrl.contains("is_video")) {
                if (this.f21990ab == EnumC7910a.VIDEO) {
                    if (noticeUrl.contains("is_video=2")) {
                        noticeUrl = noticeUrl.replace("is_video=2", "is_video=1");
                    }
                } else if (this.f21990ab == EnumC7910a.BIG_IMAGE && noticeUrl.contains("is_video=1")) {
                    noticeUrl = noticeUrl.replace("is_video=1", "is_video=2");
                }
            } else {
                if (this.f21990ab == EnumC7910a.VIDEO) {
                    str = "1";
                } else {
                    str = this.f21990ab == EnumC7910a.BIG_IMAGE ? "2" : "";
                }
                StringBuilder sb = new StringBuilder(noticeUrl);
                if (noticeUrl.contains("?")) {
                    sb.append("&is_video=");
                    sb.append(str);
                } else {
                    sb.append("?is_video=");
                    sb.append(str);
                }
                noticeUrl = sb.toString();
            }
            this.f21978N.setNoticeUrl(noticeUrl);
        }
    }

    public String getAddNVT2ToNoticeURL() {
        CampaignEx campaignEx = this.f21978N;
        if (campaignEx == null) {
            return null;
        }
        String noticeUrl = campaignEx.getNoticeUrl();
        if (TextUtils.isEmpty(noticeUrl) || noticeUrl.contains(CampaignEx.JSON_KEY_NV_T2)) {
            return noticeUrl;
        }
        return noticeUrl + "&nv_t2=" + this.f21978N.getNvT2();
    }

    public boolean canShowVideo() {
        return m27127a(false) == EnumC7910a.VIDEO;
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$e */
    private class C7914e implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i2) {
        }

        private C7914e() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            int i2;
            if (MBMediaView.this.f21999ak) {
                return;
            }
            try {
                float[] fArr = sensorEvent.values;
                float f2 = -fArr[0];
                float f3 = -fArr[1];
                float f4 = -fArr[2];
                if (((f2 * f2) + (f3 * f3)) * 4.0f >= f4 * f4) {
                    i2 = 90 - Math.round(((float) Math.atan2(-f3, f2)) * 57.29578f);
                    while (i2 >= 360) {
                        i2 -= 360;
                    }
                    while (i2 < 0) {
                        i2 += 360;
                    }
                } else {
                    i2 = -1;
                }
                float m27099A = MBMediaView.this.m27099A();
                int m26304k = C7717af.m26304k(MBMediaView.this.getContext());
                if ((i2 <= 45 || i2 >= 135) && (i2 <= 225 || i2 >= 315)) {
                    if (((i2 <= 135 || i2 >= 225) && ((i2 <= 315 || i2 >= 360) && ((i2 < 0 || i2 > 45) && i2 != -1))) || m27099A > m26304k || !MBMediaView.this.f22011j) {
                        return;
                    }
                    MBMediaView.this.f22010i = false;
                    MBMediaView.this.f22011j = false;
                    MBMediaView.this.f21977M.postDelayed(new Runnable() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.e.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                C7928a.m27241a(MBMediaView.this.getContext()).m27245a(MBMediaView.this.f21970F, MBMediaView.this.f22010i);
                                MBMediaView.this.m27103C();
                                MBMediaView.this.m27162h();
                                MBMediaView.this.m27158f();
                                MBMediaView.this.m27161g();
                                if (MBMediaView.this.f21966B != null) {
                                    MBMediaView.this.f21966B.orientation(MBMediaView.this.f22010i);
                                }
                            } catch (Exception e2) {
                                C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
                            }
                        }
                    }, 200L);
                    return;
                }
                if (m27099A < m26304k || MBMediaView.this.f22011j) {
                    return;
                }
                MBMediaView.this.f22010i = true;
                MBMediaView.this.f22011j = true;
                MBMediaView.this.f21977M.postDelayed(new Runnable() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.e.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C7928a.m27241a(MBMediaView.this.getContext()).m27245a(MBMediaView.this.f21970F, MBMediaView.this.f22010i);
                            MBMediaView.this.m27106D();
                            MBMediaView.this.m27162h();
                            MBMediaView.this.m27158f();
                            MBMediaView.this.m27161g();
                            if (MBMediaView.this.f21966B != null) {
                                MBMediaView.this.f21966B.orientation(MBMediaView.this.f22010i);
                            }
                        } catch (Exception e2) {
                            C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
                        }
                    }
                }, 200L);
            } catch (Throwable th) {
                C7712aa.m26196b(MBMediaView.TAG, th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public WindVaneWebViewForNV m27109F() {
        try {
            WindVaneWebViewForNV windVaneWebViewForNV = this.f21966B;
            if (windVaneWebViewForNV != null && this.f21995ag) {
                return windVaneWebViewForNV;
            }
            if (this.f21995ag) {
                return null;
            }
            m27146b(true);
            return null;
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private void m27146b(boolean z) {
        try {
            int nvT2 = this.f21978N.getNvT2();
            if (this.f21966B == null) {
                WindVaneWebViewForNV windVaneWebViewForNV = new WindVaneWebViewForNV(getContext());
                this.f21966B = windVaneWebViewForNV;
                windVaneWebViewForNV.setObject(this);
                this.f21966B.setBackListener(new AbstractC7891b() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.6
                    @Override // com.mbridge.msdk.nativex.listener.AbstractC7891b
                    /* renamed from: a */
                    public final void mo27098a() {
                        MBMediaView.this.exitFullScreen();
                    }
                });
                this.f21966B.setWebViewListener(new C7858b() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.7
                    @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                    /* renamed from: a */
                    public final void mo24038a(WebView webView, String str) {
                        super.mo24038a(webView, str);
                        MBMediaView.this.f21994af = true;
                    }

                    @Override // com.mbridge.msdk.mbsignalcommon.p379b.C7858b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
                    /* renamed from: a */
                    public final void mo24036a(WebView webView, int i2, String str, String str2) {
                        super.mo24036a(webView, i2, str, str2);
                        MBMediaView.this.f21994af = false;
                    }
                });
            }
            if (nvT2 != 3) {
                if (nvT2 == 4) {
                    this.f21995ag = true;
                    if (this.f21978N != null) {
                        BrowserView.MBDownloadListener mBDownloadListener = new BrowserView.MBDownloadListener(this.f21978N);
                        mBDownloadListener.setTitle(this.f21978N.getAppName());
                        this.f21966B.setDownloadListener(mBDownloadListener);
                        this.f21966B.setFilter(new C7913d());
                        return;
                    }
                    return;
                }
                return;
            }
            String str = this.f21978N.getendcard_url();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f21978N.getMediaViewHolder();
            if (str.contains(".zip") && str.contains("md5filename")) {
                String m28939b = C8528g.m28933a().m28939b(str);
                if (C7722ak.m26318b(m28939b)) {
                    this.f21995ag = true;
                    this.f21966B.loadUrl(m28939b);
                    return;
                }
                return;
            }
            String m28944b = C8529h.m28940a().m28944b(str);
            if (C7722ak.m26318b(m28944b)) {
                C7712aa.m26192a(TAG, "load html...");
                this.f21995ag = true;
                this.f21966B.loadDataWithBaseURL(str, m28944b, "text/html", C7963C.UTF8_NAME, null);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$g */
    private static final class C7916g extends WebViewClient {

        /* renamed from: a */
        WeakReference<MBMediaView> f22056a;

        public C7916g(MBMediaView mBMediaView) {
            this.f22056a = new WeakReference<>(mBMediaView);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                MBMediaView mBMediaView = this.f22056a.get();
                if (mBMediaView == null || mBMediaView.f21990ab == null || mBMediaView.f21990ab != EnumC7910a.BIG_IMAGE) {
                    return;
                }
                mBMediaView.m27171l();
                mBMediaView.f21990ab = EnumC7910a.GIF;
                mBMediaView.changeNoticeURL();
            } catch (Exception e2) {
                C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
            }
        }
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$f */
    private static final class C7915f implements InterfaceC8536a {

        /* renamed from: a */
        WeakReference<MBMediaView> f22055a;

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
        /* renamed from: a */
        public final void mo24040a(String str, String str2) {
        }

        public C7915f(MBMediaView mBMediaView) {
            this.f22055a = new WeakReference<>(mBMediaView);
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
        /* renamed from: a */
        public final void mo24039a(String str) {
            MBMediaView mBMediaView = this.f22055a.get();
            if (mBMediaView != null) {
                mBMediaView.f21977M.post(new RunnableC7911b(mBMediaView));
            }
        }
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$b */
    private static final class RunnableC7911b implements Runnable {

        /* renamed from: a */
        WeakReference<MBMediaView> f22050a;

        public RunnableC7911b(MBMediaView mBMediaView) {
            this.f22050a = new WeakReference<>(mBMediaView);
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBMediaView mBMediaView = this.f22050a.get();
            if (mBMediaView != null) {
                try {
                    if (mBMediaView.f21990ab == null || mBMediaView.f21990ab != EnumC7910a.BIG_IMAGE) {
                        return;
                    }
                    mBMediaView.m27157e();
                    mBMediaView.f21990ab = EnumC7910a.VIDEO;
                    mBMediaView.changeNoticeURL();
                } catch (Throwable th) {
                    C7712aa.m26196b(MBMediaView.TAG, th.getMessage(), th);
                }
            }
        }
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$c */
    private static final class C7912c implements InterfaceC7890a {

        /* renamed from: a */
        WeakReference<MBMediaView> f22051a;

        public C7912c(MBMediaView mBMediaView) {
            this.f22051a = new WeakReference<>(mBMediaView);
        }

        @Override // com.mbridge.msdk.nativex.listener.InterfaceC7890a
        /* renamed from: a */
        public final void mo27092a() {
            MBMediaView mBMediaView = this.f22051a.get();
            if (mBMediaView != null) {
                MBMediaView.m27118N(mBMediaView);
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.InterfaceC7890a
        /* renamed from: b */
        public final void mo27094b() {
            MBMediaView mBMediaView = this.f22051a.get();
            if (mBMediaView != null) {
                MBMediaView.m27119O(mBMediaView);
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.InterfaceC7890a
        /* renamed from: c */
        public final void mo27096c() {
            MBMediaView mBMediaView = this.f22051a.get();
            if (mBMediaView != null) {
                MBMediaView.m27120P(mBMediaView);
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.InterfaceC7890a
        /* renamed from: d */
        public final void mo27097d() {
            MBMediaView mBMediaView = this.f22051a.get();
            if (mBMediaView != null) {
                MBMediaView.m27121Q(mBMediaView);
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.InterfaceC7890a
        /* renamed from: a */
        public final void mo27093a(String str) {
            MBMediaView mBMediaView = this.f22051a.get();
            if (mBMediaView != null) {
                mBMediaView.m27200a(str);
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.InterfaceC7890a
        /* renamed from: b */
        public final void mo27095b(String str) {
            MBMediaView mBMediaView = this.f22051a.get();
            if (mBMediaView != null) {
                mBMediaView.m27201b(str);
            }
        }
    }

    public BaseView.EnumC7927a handleViewStyleResult(Context context) {
        int nvT2 = this.f21978N.getNvT2();
        if (nvT2 == 1) {
            m27142b(context);
        } else {
            if (nvT2 == 2 || nvT2 == 3 || nvT2 == 4) {
                return BaseView.EnumC7927a.FULL_MIDDLE_VIEW;
            }
            if (nvT2 == 6) {
                return BaseView.EnumC7927a.FULL_TOP_VIEW;
            }
        }
        return null;
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MBMediaView$d */
    private static final class C7913d implements InterfaceC7861a {
        private C7913d() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.base.InterfaceC7861a
        /* renamed from: a */
        public final boolean mo27017a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (C7716ae.a.m26238a(str)) {
                        C7716ae.m26231a(C7535b.m25216d().m25238g(), str, (NativeListener.NativeTrackingListener) null);
                        return true;
                    }
                    if (URLUtil.isNetworkUrl(str)) {
                        return false;
                    }
                    C7716ae.m26229a(C7535b.m25216d().m25238g(), str, (BaseTrackingListener) null);
                    return true;
                }
            } catch (Exception e2) {
                C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
            }
            return false;
        }
    }

    public void setProgressVisibility(boolean z) {
        this.f22012k = z;
        MediaViewPlayerView mediaViewPlayerView = this.f22022w;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.showProgressView(z);
        }
    }

    public void setSoundIndicatorVisibility(boolean z) {
        this.f22013l = z;
        MediaViewPlayerView mediaViewPlayerView = this.f22022w;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.showSoundIndicator(z);
        }
    }

    public void setVideoSoundOnOff(boolean z) {
        this.f22007f = z;
        MediaViewPlayerView mediaViewPlayerView = this.f22022w;
        if (mediaViewPlayerView != null) {
            if (z) {
                mediaViewPlayerView.openSound();
            } else {
                mediaViewPlayerView.closeSound();
            }
        }
    }

    public BaseView getFullScreenViewByStyle(Context context, BaseView.EnumC7927a enumC7927a) {
        BaseView mBridgeFullView;
        BaseView baseView;
        int i2 = C789310.f22027a[enumC7927a.ordinal()];
        if (i2 == 1) {
            mBridgeFullView = new MBridgeFullView(context);
        } else if (i2 == 2) {
            mBridgeFullView = new MBridgeTopFullView(context);
        } else {
            baseView = null;
            baseView.setStytle(enumC7927a);
            return baseView;
        }
        baseView = mBridgeFullView;
        baseView.setStytle(enumC7927a);
        return baseView;
    }

    public void setFullScreenViewBackgroundColor(int i2) {
        this.f22021v = i2;
    }

    public void setFollowActivityOrientation(boolean z) {
        this.f21999ak = z;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.f21999ak || this.f21998aj == configuration.orientation) {
            return;
        }
        int i2 = configuration.orientation;
        this.f21998aj = i2;
        this.f22010i = i2 == 0;
        this.f22011j = this.f21998aj == 0;
        this.f21977M.postDelayed(new Runnable() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.8
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C7928a.m27241a(MBMediaView.this.getContext()).m27245a(MBMediaView.this.f21970F, MBMediaView.this.f22010i);
                    if (MBMediaView.this.f21998aj == 0) {
                        MBMediaView.this.m27106D();
                    } else {
                        MBMediaView.this.m27103C();
                    }
                    MBMediaView.this.m27162h();
                    MBMediaView.this.m27158f();
                    MBMediaView.this.m27161g();
                    if (MBMediaView.this.f21966B != null) {
                        MBMediaView.this.f21966B.orientation(MBMediaView.this.f22010i);
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d(MBMediaView.TAG, e2.getMessage());
                }
            }
        }, 200L);
    }

    public boolean ismCurIsFullScreen() {
        return this.f22009h;
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void cai(Object obj, String str) {
        C7712aa.m26192a(TAG, "cai:" + str);
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String optString = new JSONObject(str).optString("packageName");
            if (TextUtils.isEmpty(optString)) {
                C7868b.m27036a(obj, "packageName is empty");
            }
            int i2 = C7717af.m26282c(C7535b.m25216d().m25238g(), optString) ? 1 : 2;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", C7868b.f21881b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", i2);
                jSONObject.put("data", jSONObject2);
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception e2) {
                C7868b.m27036a(obj, e2.getMessage());
                C7712aa.m26192a(TAG, e2.getMessage());
            }
        } catch (JSONException e3) {
            C7868b.m27036a(obj, "exception: " + e3.getLocalizedMessage());
            C7712aa.m26196b(TAG, "cai", e3);
        } catch (Throwable th) {
            C7868b.m27036a(obj, "exception: " + th.getLocalizedMessage());
            C7712aa.m26196b(TAG, "cai", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void getEndScreenInfo(Object obj, String str) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f21978N);
            String m27129a = m27129a(arrayList, m27176o(), "MAL_16.5.81,3.0.1");
            String encodeToString = !TextUtils.isEmpty(m27129a) ? Base64.encodeToString(m27129a.getBytes(), 2) : "";
            C7712aa.m26198d(TAG, "getEndScreenInfo-mCampaign.name:" + this.f21978N.getAppName());
            C7883g.m27078a().m27081a(obj, encodeToString);
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void install(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        try {
            Context context = this.f22000al;
            if (context != null) {
                m27142b(context);
            } else {
                if (!(obj instanceof C7877a) || (windVaneWebView = ((C7877a) obj).f21918a) == null) {
                    return;
                }
                m27142b(windVaneWebView.getContext());
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void openURL(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        C7712aa.m26198d(TAG, "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is null");
            return;
        }
        Context m25238g = C7535b.m25216d().m25238g();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m25238g == null) {
            try {
                if ((obj instanceof C7877a) && (windVaneWebView = ((C7877a) obj).f21918a) != null) {
                    m25238g = windVaneWebView.getContext();
                }
            } catch (Exception e2) {
                C7712aa.m26198d(TAG, e2.getMessage());
            }
        }
        if (m25238g == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("url");
            int optInt = jSONObject.optInt("type");
            if (optInt == 1) {
                C7361b.m24532a(m25238g, optString);
            } else if (optInt == 2) {
                C7361b.m24534b(m25238g, optString);
            }
        } catch (JSONException e3) {
            C7712aa.m26198d(TAG, e3.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    new JSONObject(str).optInt("state", 1);
                } catch (Exception e2) {
                    C7712aa.m26198d(TAG, e2.getMessage());
                }
            }
            C7712aa.m26198d(TAG, "SHOW CLOSE BTN ");
            showEndCardWebViewCloseBtn();
            C7883g.m27078a().m27081a(obj, m27128a(0));
        } catch (Exception e3) {
            C7712aa.m26198d(TAG, e3.getMessage());
            C7883g.m27078a().m27083b(obj, m27128a(1));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void triggerCloseBtn(Object obj, String str) {
        try {
            exitFullScreen();
            C7883g.m27078a().m27081a(obj, m27128a(0));
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
            C7883g.m27078a().m27083b(obj, m27128a(1));
        }
    }

    /* renamed from: a */
    private String m27128a(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            return !TextUtils.isEmpty(jSONObject2) ? Base64.encodeToString(jSONObject2.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C7712aa.m26198d(TAG, "code to string is error");
            return "";
        }
    }

    /* renamed from: a */
    private String m27129a(List<CampaignEx> list, String str, String str2) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            JSONArray parseCamplistToJson = CampaignEx.parseCamplistToJson(list);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("campaignList", parseCamplistToJson);
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put("sdk_info", str2);
            return jSONObject.toString();
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27142b(Context context) {
        try {
            try {
                OnMBMediaViewListener onMBMediaViewListener = this.f21991ac;
                if (onMBMediaViewListener != null) {
                    onMBMediaViewListener.onVideoAdClicked(this.f21978N);
                }
                OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f21992ad;
                if (onMBMediaViewListenerPlus != null) {
                    onMBMediaViewListenerPlus.onVideoAdClicked(this.f21978N);
                }
            } catch (Exception e2) {
                C7712aa.m26198d(TAG, e2.getMessage());
            }
            if (this.f21978N != null && !C7722ak.m26317a(m27176o())) {
                if (!this.f21978N.isReportClick()) {
                    this.f21978N.setReportClick(true);
                    CampaignEx campaignEx = this.f21978N;
                    if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && this.f21978N.getNativeVideoTracking().m25536l() != null) {
                        Context context2 = getContext();
                        CampaignEx campaignEx2 = this.f21978N;
                        C7357a.m24459a(context2, campaignEx2, campaignEx2.getCampaignUnitId(), this.f21978N.getNativeVideoTracking().m25536l(), false, false);
                    }
                }
                C7357a c7357a = new C7357a(getContext(), m27176o());
                c7357a.m24486a(new NativeListener.NativeTrackingListener() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.14
                    @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDismissLoading(Campaign campaign) {
                    }

                    @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDownloadFinish(Campaign campaign) {
                    }

                    @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDownloadProgress(int i2) {
                    }

                    @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDownloadStart(Campaign campaign) {
                    }

                    @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                    public final boolean onInterceptDefaultLoadingDialog() {
                        return true;
                    }

                    @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
                    public final void onShowLoading(Campaign campaign) {
                    }

                    @Override // com.mbridge.msdk.out.BaseTrackingListener
                    public final void onStartRedirection(Campaign campaign, String str) {
                        try {
                            MBMediaView.m27175n(MBMediaView.this);
                            MBMediaView.m27177o(MBMediaView.this);
                            MBMediaView.m27135a(MBMediaView.this, campaign, str);
                        } catch (Exception e3) {
                            C7712aa.m26198d(MBMediaView.TAG, e3.getMessage());
                        }
                    }

                    @Override // com.mbridge.msdk.out.BaseTrackingListener
                    public final void onRedirectionFailed(Campaign campaign, String str) {
                        try {
                            MBMediaView.m27179p(MBMediaView.this);
                            MBMediaView.m27181q(MBMediaView.this);
                            MBMediaView.m27145b(MBMediaView.this, campaign, str);
                        } catch (Exception e3) {
                            C7712aa.m26198d(MBMediaView.TAG, e3.getMessage());
                        }
                    }

                    @Override // com.mbridge.msdk.out.BaseTrackingListener
                    public final void onFinishRedirection(Campaign campaign, String str) {
                        try {
                            MBMediaView.m27179p(MBMediaView.this);
                            MBMediaView.m27181q(MBMediaView.this);
                            MBMediaView.m27149c(MBMediaView.this, campaign, str);
                        } catch (Exception e3) {
                            C7712aa.m26198d(MBMediaView.TAG, e3.getMessage());
                        }
                    }
                });
                c7357a.m24483a(this.f21978N);
            }
        } catch (Exception e3) {
            C7712aa.m26198d(TAG, e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i2, int i3) {
        int i4;
        String str;
        CampaignEx.C7586b mediaViewHolder;
        CampaignEx.C7586b mediaViewHolder2;
        try {
            CampaignEx campaignEx = this.f21978N;
            if (campaignEx != null && (mediaViewHolder2 = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder2.f20313h && mediaViewHolder2.f20317l != null && mediaViewHolder2.f20317l.size() > 0) {
                Map<Integer, String> map = mediaViewHolder2.f20317l;
                Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, String> next = it.next();
                    Integer key = next.getKey();
                    String value = next.getValue();
                    if (i2 >= key.intValue() && !TextUtils.isEmpty(value)) {
                        Context context = getContext();
                        CampaignEx campaignEx2 = this.f21978N;
                        C7357a.m24457a(context, campaignEx2, campaignEx2.getCampaignUnitId(), value, false, false);
                        it.remove();
                    }
                }
                if (map.size() <= 0) {
                    mediaViewHolder2.f20313h = true;
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
        try {
            CampaignEx campaignEx3 = this.f21978N;
            if (campaignEx3 != null && (mediaViewHolder = campaignEx3.getMediaViewHolder()) != null && !mediaViewHolder.f20314i && i3 != 0) {
                List<Map<Integer, String>> m25529i = this.f21978N.getNativeVideoTracking().m25529i();
                int i5 = ((i2 + 1) * 100) / i3;
                if (m25529i != null) {
                    int i6 = 0;
                    while (i6 < m25529i.size()) {
                        Map<Integer, String> map2 = m25529i.get(i6);
                        if (map2 != null && map2.size() > 0) {
                            Iterator<Map.Entry<Integer, String>> it2 = map2.entrySet().iterator();
                            while (it2.hasNext()) {
                                Map.Entry<Integer, String> next2 = it2.next();
                                int intValue = next2.getKey().intValue();
                                String value2 = next2.getValue();
                                if (intValue <= i5 && !TextUtils.isEmpty(value2)) {
                                    Context context2 = getContext();
                                    CampaignEx campaignEx4 = this.f21978N;
                                    C7357a.m24459a(context2, campaignEx4, campaignEx4.getCampaignUnitId(), new String[]{value2}, false, true);
                                    it2.remove();
                                    m25529i.remove(i6);
                                    i6--;
                                }
                            }
                        }
                        i6++;
                    }
                    if (m25529i.size() <= 0) {
                        mediaViewHolder.f20314i = true;
                    }
                }
            }
        } catch (Throwable unused) {
            C7712aa.m26198d(TAG, "reportPlayPercentageData error");
        }
        MediaEvents mediaEvents = this.f22020u;
        if (mediaEvents != null) {
            int i7 = (i2 * 100) / i3;
            int i8 = ((i2 + 1) * 100) / i3;
            if (i7 <= 25 && 25 < i8) {
                mediaEvents.firstQuartile();
            } else if (i7 <= 50 && 50 < i8) {
                mediaEvents.midpoint();
            } else if (i7 <= 75 && 75 < i8) {
                mediaEvents.thirdQuartile();
            }
        }
        if (m27184s() == 100 || this.f22001am) {
            return;
        }
        int m24434g = m27186t() != null ? m27186t().m24434g() : 0;
        int m27184s = m27184s();
        if (m27184s == 0) {
            return;
        }
        if (m24434g > m27184s) {
            m24434g = m27184s / 2;
        }
        if (m24434g < 0 || i2 < (i4 = (m24434g * i3) / 100)) {
            return;
        }
        if (this.f21978N.getAdType() == 94 || this.f21978N.getAdType() == 287) {
            str = this.f21978N.getRequestId() + this.f21978N.getId() + this.f21978N.getVideoUrlEncode();
        } else {
            str = this.f21978N.getId() + this.f21978N.getVideoUrlEncode() + this.f21978N.getBidToken();
        }
        C8522a m28919a = C8524c.getInstance().m28919a(m27176o(), str);
        if (m28919a != null) {
            m28919a.m28910o();
            this.f22001am = true;
            C7712aa.m26198d(TAG, "CDRate is : " + i4 + " and start download !");
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m27144b(MBMediaView mBMediaView) {
        CampaignEx campaignEx = mBMediaView.f21978N;
        if (campaignEx == null || campaignEx.getMediaViewHolder() == null) {
            return;
        }
        C7535b.m25216d().m25221a(mBMediaView.getContext());
        C7851b.m26981a(mBMediaView.f21978N, mBMediaView.getContext(), mBMediaView.m27176o(), null);
        CampaignEx.C7586b mediaViewHolder = mBMediaView.f21978N.getMediaViewHolder();
        if (!mediaViewHolder.f20306a && mBMediaView.f21990ab == EnumC7910a.VIDEO && C7722ak.m26318b(mBMediaView.f21978N.getImpressionURL())) {
            mediaViewHolder.f20306a = true;
            String impressionURL = mBMediaView.f21978N.getImpressionURL();
            if (!impressionURL.contains("is_video=1")) {
                StringBuilder sb = new StringBuilder(impressionURL);
                if (impressionURL.contains("?")) {
                    sb.append("&is_video=1");
                } else {
                    sb.append("?is_video=1");
                }
                impressionURL = sb.toString();
            }
            Context context = mBMediaView.getContext();
            CampaignEx campaignEx2 = mBMediaView.f21978N;
            C7357a.m24458a(context, campaignEx2, campaignEx2.getCampaignUnitId(), impressionURL, false, true, C7358a.f19152g);
        }
    }

    /* renamed from: d */
    static /* synthetic */ void m27154d(MBMediaView mBMediaView) {
        CampaignEx.C7586b mediaViewHolder;
        CampaignEx campaignEx = mBMediaView.f21978N;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f20312g || mBMediaView.f21978N.getNativeVideoTracking() == null || mBMediaView.f21978N.getNativeVideoTracking().m25552t() == null) {
            return;
        }
        mediaViewHolder.f20312g = true;
        Context context = mBMediaView.getContext();
        CampaignEx campaignEx2 = mBMediaView.f21978N;
        C7357a.m24459a(context, campaignEx2, campaignEx2.getCampaignUnitId(), mBMediaView.f21978N.getNativeVideoTracking().m25552t(), false, false);
    }

    /* renamed from: h */
    static /* synthetic */ void m27163h(MBMediaView mBMediaView) {
        BitmapDrawable m25217a;
        CampaignEx campaignEx;
        try {
            if (mBMediaView.getRootView() != null && (mBMediaView.getRootView() instanceof ViewGroup)) {
                BaseView.EnumC7927a handleViewStyleResult = mBMediaView.handleViewStyleResult(mBMediaView.getContext());
                if (handleViewStyleResult == null) {
                    return;
                }
                BaseView fullScreenViewByStyle = mBMediaView.getFullScreenViewByStyle(mBMediaView.getContext(), handleViewStyleResult);
                mBMediaView.f21970F = fullScreenViewByStyle;
                if (fullScreenViewByStyle != null && mBMediaView.m27195x()) {
                    C7928a.m27241a(mBMediaView.getContext()).m27244a(mBMediaView.f21970F.style, mBMediaView.f21978N, mBMediaView.f21970F);
                    mBMediaView.f22009h = true;
                    mBMediaView.f22017r = false;
                    MediaViewPlayerView mediaViewPlayerView = mBMediaView.f22022w;
                    if (mediaViewPlayerView != null) {
                        mediaViewPlayerView.setEnterFullScreen();
                        mBMediaView.f22022w.setIsActivePause(false);
                    }
                    try {
                        OnMBMediaViewListener onMBMediaViewListener = mBMediaView.f21991ac;
                        if (onMBMediaViewListener != null) {
                            onMBMediaViewListener.onEnterFullscreen();
                        }
                        OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = mBMediaView.f21992ad;
                        if (onMBMediaViewListenerPlus != null) {
                            onMBMediaViewListenerPlus.onEnterFullscreen();
                        }
                        MediaEvents mediaEvents = mBMediaView.f22020u;
                        if (mediaEvents != null) {
                            mediaEvents.playerStateChange(PlayerState.FULLSCREEN);
                        }
                    } catch (Exception e2) {
                        C7712aa.m26198d(TAG, e2.getMessage());
                    }
                    FrameLayout frameLayout = (FrameLayout) mBMediaView.getRootView().findViewById(R.id.content);
                    RelativeLayout relativeLayout = new RelativeLayout(mBMediaView.getContext());
                    mBMediaView.f21969E = relativeLayout;
                    relativeLayout.setClickable(true);
                    ViewGroup viewGroup = (ViewGroup) mBMediaView.f22022w.getParent();
                    int childCount = viewGroup.getChildCount();
                    int i2 = 0;
                    while (i2 < childCount && viewGroup.getChildAt(i2) != mBMediaView.f22022w) {
                        i2++;
                    }
                    mBMediaView.f21976L = i2;
                    FrameLayout frameLayout2 = new FrameLayout(mBMediaView.getContext());
                    frameLayout2.setId(100);
                    viewGroup.addView(frameLayout2, i2, new ViewGroup.LayoutParams(mBMediaView.getWidth(), mBMediaView.getHeight()));
                    viewGroup.removeView(mBMediaView.f22022w);
                    ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    relativeLayout.setId(101);
                    new RelativeLayout.LayoutParams(-1, -1);
                    mBMediaView.f21975K.addView(mBMediaView.f22022w, new RelativeLayout.LayoutParams(-1, -1));
                    if (mBMediaView.f21975K != null && (campaignEx = mBMediaView.f21978N) != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
                        try {
                            MBAdChoice mBAdChoice = new MBAdChoice(C7535b.m25216d().m25238g());
                            mBAdChoice.setCampaign(mBMediaView.f21978N);
                            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f), C7717af.m26267b(C7535b.m25216d().m25238g(), 12.0f));
                            layoutParams2.addRule(11);
                            layoutParams2.addRule(12);
                            mBMediaView.f21975K.addView(mBAdChoice, layoutParams2);
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (frameLayout != null && (m25217a = C7535b.m25216d().m25217a(mBMediaView.m27176o(), mBMediaView.f21978N.getAdType())) != null) {
                        ImageView imageView = new ImageView(C7535b.m25216d().m25238g());
                        C7717af.m26247a(imageView, m25217a, mBMediaView.getResources().getDisplayMetrics());
                        mBMediaView.f21970F.addView(imageView, new RelativeLayout.LayoutParams(-1, -1));
                    }
                    frameLayout.addView(relativeLayout, layoutParams);
                    int i3 = C789310.f22027a[mBMediaView.f21970F.style.ordinal()] != 2 ? ViewCompat.MEASURED_STATE_MASK : -1;
                    int i4 = mBMediaView.f22021v;
                    if (i4 != 0) {
                        relativeLayout.setBackgroundColor(i4);
                    } else {
                        relativeLayout.setBackgroundColor(i3);
                    }
                    mBMediaView.f21970F.setId(103);
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                    int[] iArr = new int[2];
                    frameLayout.getLocationInWindow(iArr);
                    int i5 = iArr[1];
                    mBMediaView.f21993ae = i5;
                    if (i5 == 0) {
                        if (Build.VERSION.SDK_INT >= 23) {
                            WindowInsets rootWindowInsets = mBMediaView.getRootWindowInsets();
                            if (rootWindowInsets != null) {
                                layoutParams3.setMargins(0, rootWindowInsets.getStableInsetTop(), 0, 0);
                            }
                        } else {
                            layoutParams3.setMargins(0, C7717af.m26291f(mBMediaView.getContext()), 0, 0);
                        }
                    }
                    relativeLayout.addView(mBMediaView.f21970F, layoutParams3);
                    try {
                        mBMediaView.m27197y();
                        mBMediaView.m27132a(mBMediaView.f21971G, mBMediaView.m27099A(), mBMediaView.m27101B());
                        C7928a.m27241a(mBMediaView.getContext()).m27245a(mBMediaView.f21970F, mBMediaView.f22010i);
                        if (mBMediaView.f22010i) {
                            mBMediaView.m27106D();
                        } else {
                            mBMediaView.m27103C();
                        }
                        mBMediaView.f21977M.postDelayed(new Runnable() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.5
                            @Override // java.lang.Runnable
                            public final void run() {
                                MBMediaView.this.f22017r = true;
                                if (MBMediaView.this.f22009h) {
                                    TextView unused = MBMediaView.this.f21973I;
                                }
                            }
                        }, 3000L);
                    } catch (Throwable th) {
                        C7712aa.m26198d(TAG, th.getMessage());
                    }
                    try {
                        mBMediaView.f21969E.setFocusableInTouchMode(true);
                        mBMediaView.f21969E.requestFocus();
                        mBMediaView.f21969E.setOnKeyListener(new View.OnKeyListener() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.18
                            @Override // android.view.View.OnKeyListener
                            public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
                                try {
                                    if (keyEvent.getKeyCode() != 4) {
                                        return false;
                                    }
                                    MBMediaView.this.m27193w();
                                    return true;
                                } catch (Throwable th2) {
                                    C7712aa.m26198d(MBMediaView.TAG, th2.getMessage());
                                    return false;
                                }
                            }
                        });
                        mBMediaView.f21969E.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MBMediaView.m27165i(MBMediaView.this);
                            }
                        });
                        mBMediaView.f21972H.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.3
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MBMediaView.this.m27193w();
                            }
                        });
                        mBMediaView.f21973I.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.nativex.view.MBMediaView.4
                            @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                            /* renamed from: a */
                            protected final void mo26913a(View view) {
                                try {
                                    MBMediaView.this.m27142b(view.getContext());
                                    if (MBMediaView.this.f22020u != null) {
                                        MBMediaView.this.f22020u.adUserInteraction(InteractionType.CLICK);
                                    }
                                } catch (Exception e4) {
                                    C7712aa.m26198d(MBMediaView.TAG, e4.getMessage());
                                }
                            }
                        });
                    } catch (Exception e4) {
                        C7712aa.m26198d(TAG, e4.getMessage());
                    }
                    MediaViewPlayerView mediaViewPlayerView2 = mBMediaView.f22022w;
                    if (mediaViewPlayerView2 != null) {
                        mediaViewPlayerView2.openSound();
                    }
                    MediaViewPlayerView mediaViewPlayerView3 = mBMediaView.f22022w;
                    mediaViewPlayerView3.setMediaViewPlayListener(new MediaViewPlayerView.C7925a(mediaViewPlayerView3) { // from class: com.mbridge.msdk.nativex.view.MBMediaView.16
                        @Override // com.mbridge.msdk.nativex.view.MediaViewPlayerView.C7925a
                        /* renamed from: a */
                        public final void mo27202a() {
                            int nvT2 = MBMediaView.this.f21978N.getNvT2();
                            if (MBMediaView.this.f22009h && (nvT2 == 3 || nvT2 == 4)) {
                                WindVaneWebViewForNV m27109F = MBMediaView.this.m27109F();
                                if (m27109F != null) {
                                    View m27190v = MBMediaView.this.m27190v();
                                    if (m27190v != null) {
                                        if (nvT2 == 3 && MBMediaView.this.f21994af) {
                                            C7928a.m27241a(MBMediaView.this.getContext()).m27243a(m27190v, MBMediaView.this.f21970F);
                                            Context context = MBMediaView.this.getContext();
                                            CampaignEx campaignEx2 = MBMediaView.this.f21978N;
                                            String campaignUnitId = MBMediaView.this.f21978N.getCampaignUnitId();
                                            if (campaignEx2 != null) {
                                                try {
                                                    if (campaignEx2.getNativeVideoTracking() != null && campaignEx2.getNativeVideoTracking().m25548r() != null) {
                                                        for (String str : campaignEx2.getNativeVideoTracking().m25548r()) {
                                                            if (!TextUtils.isEmpty(str)) {
                                                                C7357a.m24457a(context, campaignEx2, campaignUnitId, str, false, true);
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e5) {
                                                    e5.printStackTrace();
                                                }
                                            }
                                        } else if (nvT2 == 4) {
                                            C7928a.m27241a(MBMediaView.this.getContext()).m27243a(m27190v, MBMediaView.this.f21970F);
                                            String clickURL = MBMediaView.this.f21978N.getClickURL();
                                            if (!TextUtils.isEmpty(clickURL)) {
                                                C7357a.m24458a(MBMediaView.this.getContext(), MBMediaView.this.f21978N, MBMediaView.this.m27176o(), MBMediaView.this.getAddNVT2ToNoticeURL(), true, false, C7358a.f19154i);
                                                MBMediaView.this.f21966B.loadUrl(clickURL);
                                            }
                                        } else {
                                            super.mo27202a();
                                            return;
                                        }
                                        m27109F.webViewShow(MBMediaView.this.f21978N, MBMediaView.this.m27176o());
                                        m27109F.orientation(MBMediaView.this.f22010i);
                                        return;
                                    }
                                    super.mo27202a();
                                    return;
                                }
                                super.mo27202a();
                                return;
                            }
                            super.mo27202a();
                        }
                    });
                    mBMediaView.m27146b(false);
                    CampaignEx campaignEx2 = mBMediaView.f21978N;
                    if (campaignEx2 == null || campaignEx2.getMediaViewHolder() == null || mBMediaView.f21978N.getMediaViewHolder().f20316k || TextUtils.isEmpty(mBMediaView.f21978N.getCampaignUnitId()) || mBMediaView.f21978N.getNativeVideoTracking() == null || mBMediaView.f21978N.getNativeVideoTracking().m25518c() == null) {
                        return;
                    }
                    mBMediaView.f21978N.getMediaViewHolder().f20316k = true;
                    mBMediaView.m27107E();
                    return;
                }
                return;
            }
            C7712aa.m26195b(TAG, "rootView is null");
        } catch (Exception e5) {
            C7712aa.m26198d(TAG, e5.getMessage());
        }
    }

    /* renamed from: i */
    static /* synthetic */ void m27165i(MBMediaView mBMediaView) {
        try {
            MediaViewPlayerView mediaViewPlayerView = mBMediaView.f22022w;
            if (mediaViewPlayerView == null) {
                return;
            }
            mediaViewPlayerView.onClickPlayerView();
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    /* renamed from: n */
    static /* synthetic */ void m27175n(MBMediaView mBMediaView) {
        try {
            ProgressBar progressBar = mBMediaView.f21968D;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: o */
    static /* synthetic */ void m27177o(MBMediaView mBMediaView) {
        try {
            ProgressBar progressBar = mBMediaView.f21974J;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27135a(MBMediaView mBMediaView, Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = mBMediaView.f21991ac;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onStartRedirection(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = mBMediaView.f21992ad;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onStartRedirection(campaign, str);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: p */
    static /* synthetic */ void m27179p(MBMediaView mBMediaView) {
        try {
            ProgressBar progressBar = mBMediaView.f21968D;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: q */
    static /* synthetic */ void m27181q(MBMediaView mBMediaView) {
        try {
            ProgressBar progressBar = mBMediaView.f21974J;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m27145b(MBMediaView mBMediaView, Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = mBMediaView.f21991ac;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onRedirectionFailed(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = mBMediaView.f21992ad;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onRedirectionFailed(campaign, str);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: c */
    static /* synthetic */ void m27149c(MBMediaView mBMediaView, Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = mBMediaView.f21991ac;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onFinishRedirection(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = mBMediaView.f21992ad;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onFinishRedirection(campaign, str);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: r */
    static /* synthetic */ void m27183r(MBMediaView mBMediaView) {
        CampaignEx campaignEx = mBMediaView.f21978N;
        if (campaignEx == null || campaignEx.getMediaViewHolder() == null || mBMediaView.f21978N.getMediaViewHolder().f20309d || TextUtils.isEmpty(mBMediaView.f21978N.getCampaignUnitId()) || mBMediaView.f21978N.getNativeVideoTracking() == null || mBMediaView.f21978N.getNativeVideoTracking().m25542o() == null) {
            return;
        }
        mBMediaView.f21978N.getMediaViewHolder().f20309d = true;
        Context context = mBMediaView.getContext();
        CampaignEx campaignEx2 = mBMediaView.f21978N;
        C7357a.m24459a(context, campaignEx2, campaignEx2.getCampaignUnitId(), mBMediaView.f21978N.getNativeVideoTracking().m25542o(), false, false);
    }

    /* renamed from: a */
    static /* synthetic */ void m27136a(MBMediaView mBMediaView, String str) {
        C7601n c7601n;
        try {
            C7555q m25390a = C7555q.m25390a(C7546h.m25341a(mBMediaView.getContext()));
            if (!TextUtils.isEmpty(mBMediaView.f21978N.getNoticeUrl())) {
                int m26456r = C7748w.m26456r(mBMediaView.getContext());
                c7601n = new C7601n("2000021", m26456r, mBMediaView.f21978N.getNoticeUrl(), str, C7748w.m26421a(mBMediaView.getContext(), m26456r));
            } else if (TextUtils.isEmpty(mBMediaView.f21978N.getClickURL())) {
                c7601n = null;
            } else {
                int m26456r2 = C7748w.m26456r(mBMediaView.getContext());
                c7601n = new C7601n("2000021", m26456r2, mBMediaView.f21978N.getClickURL(), str, C7748w.m26421a(mBMediaView.getContext(), m26456r2));
            }
            if (c7601n != null) {
                c7601n.m25642r(mBMediaView.f21978N.getId());
                c7601n.m25616e(mBMediaView.f21978N.getVideoUrlEncode());
                c7601n.m25646t(str);
                c7601n.m25634n(mBMediaView.f21978N.getRequestId());
                c7601n.m25638p(mBMediaView.f21978N.getRequestIdNotice());
                c7601n.m25640q(mBMediaView.m27176o());
                m25390a.m25392a(c7601n);
            }
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    /* renamed from: N */
    static /* synthetic */ void m27118N(MBMediaView mBMediaView) {
        CampaignEx.C7586b mediaViewHolder;
        CampaignEx campaignEx = mBMediaView.f21978N;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f20307b || mBMediaView.f21978N.getNativeVideoTracking() == null || mBMediaView.f21978N.getNativeVideoTracking().m25532j() == null) {
            return;
        }
        mediaViewHolder.f20307b = true;
        Context context = mBMediaView.getContext();
        CampaignEx campaignEx2 = mBMediaView.f21978N;
        C7357a.m24459a(context, campaignEx2, campaignEx2.getCampaignUnitId(), mBMediaView.f21978N.getNativeVideoTracking().m25532j(), false, false);
    }

    /* renamed from: O */
    static /* synthetic */ void m27119O(MBMediaView mBMediaView) {
        CampaignEx.C7586b mediaViewHolder;
        CampaignEx campaignEx = mBMediaView.f21978N;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f20308c || mBMediaView.f21978N.getNativeVideoTracking() == null || mBMediaView.f21978N.getNativeVideoTracking().m25534k() == null) {
            return;
        }
        mediaViewHolder.f20308c = true;
        Context context = mBMediaView.getContext();
        CampaignEx campaignEx2 = mBMediaView.f21978N;
        C7357a.m24459a(context, campaignEx2, campaignEx2.getCampaignUnitId(), mBMediaView.f21978N.getNativeVideoTracking().m25534k(), false, false);
    }

    /* renamed from: P */
    static /* synthetic */ void m27120P(MBMediaView mBMediaView) {
        CampaignEx.C7586b mediaViewHolder;
        CampaignEx campaignEx = mBMediaView.f21978N;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f20310e || mBMediaView.f21978N.getNativeVideoTracking() == null || mBMediaView.f21978N.getNativeVideoTracking().m25538m() == null) {
            return;
        }
        mediaViewHolder.f20310e = true;
        Context context = mBMediaView.getContext();
        CampaignEx campaignEx2 = mBMediaView.f21978N;
        C7357a.m24459a(context, campaignEx2, campaignEx2.getCampaignUnitId(), mBMediaView.f21978N.getNativeVideoTracking().m25538m(), false, false);
    }

    /* renamed from: Q */
    static /* synthetic */ void m27121Q(MBMediaView mBMediaView) {
        CampaignEx.C7586b mediaViewHolder;
        CampaignEx campaignEx = mBMediaView.f21978N;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f20311f || mBMediaView.f21978N.getNativeVideoTracking() == null || mBMediaView.f21978N.getNativeVideoTracking().m25540n() == null) {
            return;
        }
        mediaViewHolder.f20311f = true;
        Context context = mBMediaView.getContext();
        CampaignEx campaignEx2 = mBMediaView.f21978N;
        C7357a.m24459a(context, campaignEx2, campaignEx2.getCampaignUnitId(), mBMediaView.f21978N.getNativeVideoTracking().m25540n(), false, false);
    }

    /* renamed from: S */
    static /* synthetic */ void m27123S(MBMediaView mBMediaView) {
        try {
            MediaViewPlayerView mediaViewPlayerView = mBMediaView.f22022w;
            if (mediaViewPlayerView != null && mediaViewPlayerView.hasPrepare() && mBMediaView.f22022w.isPlaying()) {
                try {
                    MediaViewPlayerView mediaViewPlayerView2 = mBMediaView.f22022w;
                    if (mediaViewPlayerView2 != null) {
                        mediaViewPlayerView2.pause();
                    }
                } catch (Throwable th) {
                    C7712aa.m26198d(TAG, th.getMessage());
                }
            }
        } catch (Throwable th2) {
            C7712aa.m26198d(TAG, th2.getMessage());
        }
    }

    /* renamed from: T */
    static /* synthetic */ void m27124T(MBMediaView mBMediaView) {
        try {
            MediaViewPlayerView mediaViewPlayerView = mBMediaView.f22022w;
            if (mediaViewPlayerView == null || !mediaViewPlayerView.hasPrepare() || mBMediaView.f22022w.isPlaying() || mBMediaView.f22022w.isComplete() || !mBMediaView.f22022w.hasPrepare()) {
                return;
            }
            mBMediaView.f22022w.startOrPlayVideo();
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }
}
